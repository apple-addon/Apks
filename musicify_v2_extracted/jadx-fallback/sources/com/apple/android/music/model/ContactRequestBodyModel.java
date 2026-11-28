package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ContactRequestBodyModel {
    private java.util.List<java.lang.String> emails;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private java.lang.String f45526id;
    private transient java.lang.String name;
    private java.util.List<java.lang.String> phoneNumbers;
    private transient java.lang.String photoUri;

    public ContactRequestBodyModel() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.phoneNumbers = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.emails = r0
            return
    }

    public void addEmailId(java.lang.String r2, int r3) {
            r1 = this;
            java.util.List<java.lang.String> r0 = r1.emails
            if (r0 != 0) goto Lb
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.emails = r0
        Lb:
            if (r3 <= 0) goto L14
            java.util.List<java.lang.String> r1 = r1.emails
            r3 = 0
            r1.add(r3, r2)
            return
        L14:
            java.util.List<java.lang.String> r1 = r1.emails
            r1.add(r2)
            return
    }

    public void addPhoneNumber(java.lang.String r2) {
            r1 = this;
            java.util.List<java.lang.String> r0 = r1.phoneNumbers
            if (r0 != 0) goto Lb
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.phoneNumbers = r0
        Lb:
            java.util.List<java.lang.String> r1 = r1.phoneNumbers
            r1.add(r2)
            return
    }

    public java.util.List<java.lang.String> getEmails() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.emails
            return r0
    }

    public java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f45526id
            return r0
    }

    public java.lang.String getImageUrl() {
            r0 = this;
            java.lang.String r0 = r0.photoUri
            return r0
    }

    public java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public java.util.List<java.lang.String> getPhoneNumbers() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.phoneNumbers
            return r0
    }

    public void setId(java.lang.String r1) {
            r0 = this;
            r0.f45526id = r1
            return
    }

    public void setImageUrl(java.lang.String r1) {
            r0 = this;
            r0.photoUri = r1
            return
    }

    public void setName(java.lang.String r1) {
            r0 = this;
            r0.name = r1
            return
    }
}
