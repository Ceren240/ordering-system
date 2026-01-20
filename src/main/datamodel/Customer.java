package datamodel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Datamodel class Customer
 */
public class Customer {

    // --------------------------------------------------
    // fields
    // --------------------------------------------------

    private Long id = -1L;
    private String name = "";
    private String firstNames = "";
    private String contacts = "";

    // --------------------------------------------------
    // constructors
    // --------------------------------------------------

    public Customer() {
        // default constructor
    }

    public Customer(String name) {
        this.name = name == null ? "" : name;
    }

    // --------------------------------------------------
    // id
    // --------------------------------------------------

    public Long getId() {
        return id;
    }

    public Customer setId(Long id) {
        if (this.id != -1L) {
            return this; // id can only be set once
        }
        if (id == null) {
            return this;
        }
        this.id = id;
        return this;
    }

    // --------------------------------------------------
    // name
    // --------------------------------------------------

    public String getName() {
        return name;
    }

    public Customer setName(String name) {
        this.name = name == null ? "" : name;
        return this;
    }

    // chainable alias (used in tests)
    public Customer name(String name) {
        return setName(name);
    }

    // --------------------------------------------------
    // first names
    // --------------------------------------------------

    public String getFirstNames() {
        return firstNames;
    }

    public Customer setFirstNames(String firstNames) {
        this.firstNames = firstNames == null ? "" : firstNames;
        return this;
    }

    // --------------------------------------------------
    // contacts
    // --------------------------------------------------

    public String getContacts() {
        return contacts;
    }

    public Customer setContacts(String contacts) {
        this.contacts = contacts == null ? "" : contacts;
        return this;
    }

    public String contact(int i) {
        return ContactsSplitter.getInstance().contact(this, i);
    }

    public Customer addContact(String contact) {
        return ContactsSplitter.getInstance().addContact(this, contact);
    }

    public Customer removeContact(int i) {
        return ContactsSplitter.getInstance().removeContact(this, i);
    }

    public Iterable<String> getContactsAsIterable() {
        return ContactsSplitter.getInstance().contactsAsIterable(this);
    }

    // --------------------------------------------------
    // internal helpers (used by ContactsSplitterImpl)
    // --------------------------------------------------

    void _setContactsInternal(String contacts) {
        this.contacts = contacts == null ? "" : contacts;
    }

    String _getContactsInternal() {
        return contacts;
    }
}

