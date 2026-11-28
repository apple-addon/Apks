package com.bumptech.glide.load.data;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n extends com.bumptech.glide.load.data.l<java.io.InputStream> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final android.content.UriMatcher f52451d = null;

    static {
            android.content.UriMatcher r0 = new android.content.UriMatcher
            r1 = -1
            r0.<init>(r1)
            com.bumptech.glide.load.data.n.f52451d = r0
            java.lang.String r1 = "com.android.contacts"
            java.lang.String r2 = "contacts/lookup/*/#"
            r3 = 1
            r0.addURI(r1, r2, r3)
            java.lang.String r2 = "contacts/lookup/*"
            r0.addURI(r1, r2, r3)
            java.lang.String r2 = "contacts/#/photo"
            r3 = 2
            r0.addURI(r1, r2, r3)
            java.lang.String r2 = "contacts/#"
            r3 = 3
            r0.addURI(r1, r2, r3)
            java.lang.String r2 = "contacts/#/display_photo"
            r3 = 4
            r0.addURI(r1, r2, r3)
            java.lang.String r2 = "phone_lookup/*"
            r3 = 5
            r0.addURI(r1, r2, r3)
            return
    }

    @Override // com.bumptech.glide.load.data.d
    public final java.lang.Class<java.io.InputStream> a() {
            r0 = this;
            java.lang.Class<java.io.InputStream> r0 = java.io.InputStream.class
            return r0
    }

    @Override // com.bumptech.glide.load.data.l
    public final void c(java.io.InputStream r1) throws java.io.IOException {
            r0 = this;
            java.io.InputStream r1 = (java.io.InputStream) r1
            r1.close()
            return
    }

    @Override // com.bumptech.glide.load.data.l
    public final java.lang.Object f(android.content.ContentResolver r3, android.net.Uri r4) throws java.io.FileNotFoundException {
            r2 = this;
            android.content.UriMatcher r2 = com.bumptech.glide.load.data.n.f52451d
            int r2 = r2.match(r4)
            r0 = 1
            if (r2 == r0) goto L19
            r1 = 3
            if (r2 == r1) goto L14
            r1 = 5
            if (r2 == r1) goto L19
            java.io.InputStream r2 = r3.openInputStream(r4)
            goto L23
        L14:
            java.io.InputStream r2 = android.provider.ContactsContract.Contacts.openContactPhotoInputStream(r3, r4, r0)
            goto L23
        L19:
            android.net.Uri r2 = android.provider.ContactsContract.Contacts.lookupContact(r3, r4)
            if (r2 == 0) goto L32
            java.io.InputStream r2 = android.provider.ContactsContract.Contacts.openContactPhotoInputStream(r3, r2, r0)
        L23:
            if (r2 == 0) goto L26
            return r2
        L26:
            java.io.FileNotFoundException r2 = new java.io.FileNotFoundException
            java.lang.String r3 = "InputStream is null for "
            java.lang.String r3 = J3.C.e(r4, r3)
            r2.<init>(r3)
            throw r2
        L32:
            java.io.FileNotFoundException r2 = new java.io.FileNotFoundException
            java.lang.String r3 = "Contact cannot be found"
            r2.<init>(r3)
            throw r2
    }
}
