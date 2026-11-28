package com.apple.android.music.storeapi.stores.migrators;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bH\u0007R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/apple/android/music/storeapi/stores/migrators/AccountStoreMigrator;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "convert", "Ljava/util/ArrayList;", "Lcom/apple/android/music/storeapi/model/Account;", "Lkotlin/collections/ArrayList;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountStoreMigrator {
    private final java.lang.String TAG;

    public AccountStoreMigrator() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "AccountStoreMigrator"
            r1.TAG = r0
            return
    }

    @android.annotation.SuppressLint({"Range"})
    public final java.util.ArrayList<com.apple.android.music.storeapi.model.Account> convert() {
            r16 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            lb.a r1 = Oc.c.h()
            Ck.b0 r1 = r1.a()
            java.lang.Object r1 = r1.f2301a
            android.content.Context r1 = (android.content.Context) r1
            java.io.File r1 = r1.getFilesDir()
            java.io.File r2 = new java.io.File
            java.lang.String r3 = "/mpl_db/accounts.sqlitedb"
            r2.<init>(r1, r3)
            r2.toString()
            boolean r1 = r2.exists()
            if (r1 != 0) goto L27
            goto L14a
        L27:
            java.lang.String r1 = r2.getAbsolutePath()
            r2 = 0
            r3 = 1
            android.database.sqlite.SQLiteDatabase r1 = android.database.sqlite.SQLiteDatabase.openDatabase(r1, r2, r3)
            java.lang.String r4 = "SELECT * FROM account;"
            android.database.Cursor r1 = r1.rawQuery(r4, r2)
            java.lang.String r4 = "rawQuery(...)"
            kotlin.jvm.internal.l.f(r1, r4)
            r1.getCount()
        L3f:
            boolean r4 = r1.moveToNext()
            if (r4 == 0) goto L14a
            java.lang.String r4 = "active"
            int r4 = r1.getColumnIndex(r4)     // Catch: java.lang.Exception -> L54
            int r4 = r1.getInt(r4)     // Catch: java.lang.Exception -> L54
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Exception -> L54
            goto L55
        L54:
            r4 = r2
        L55:
            r5 = 0
            if (r4 == 0) goto L5d
            int r4 = r4.intValue()
            goto L5e
        L5d:
            r4 = r5
        L5e:
            java.lang.String r6 = "creditString"
            int r6 = r1.getColumnIndex(r6)     // Catch: java.lang.Exception -> L69
            java.lang.String r6 = r1.getString(r6)     // Catch: java.lang.Exception -> L69
            goto L6a
        L69:
            r6 = r2
        L6a:
            java.lang.String r7 = "dsid"
            int r7 = r1.getColumnIndex(r7)     // Catch: java.lang.Exception -> L79
            long r7 = r1.getLong(r7)     // Catch: java.lang.Exception -> L79
            java.lang.Long r7 = java.lang.Long.valueOf(r7)     // Catch: java.lang.Exception -> L79
            goto L7a
        L79:
            r7 = r2
        L7a:
            if (r7 == 0) goto L3f
            long r7 = r7.longValue()
            java.lang.String r9 = "firstName"
            int r9 = r1.getColumnIndex(r9)     // Catch: java.lang.Exception -> L8b
            java.lang.String r9 = r1.getString(r9)     // Catch: java.lang.Exception -> L8b
            goto L8c
        L8b:
            r9 = r2
        L8c:
            java.lang.String r10 = "id"
            int r10 = r1.getColumnIndex(r10)     // Catch: java.lang.Exception -> L97
            java.lang.String r10 = r1.getString(r10)     // Catch: java.lang.Exception -> L97
            goto L98
        L97:
            r10 = r2
        L98:
            java.lang.String r11 = "im_can_subscribe"
            int r11 = r1.getColumnIndex(r11)     // Catch: java.lang.Exception -> La7
            int r11 = r1.getInt(r11)     // Catch: java.lang.Exception -> La7
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch: java.lang.Exception -> La7
            goto La8
        La7:
            r11 = r2
        La8:
            r12 = -1
            if (r11 == 0) goto Lb0
            int r11 = r11.intValue()
            goto Lb1
        Lb0:
            r11 = r12
        Lb1:
            java.lang.String r13 = "im_subscribed"
            int r13 = r1.getColumnIndex(r13)     // Catch: java.lang.Exception -> Lc0
            int r13 = r1.getInt(r13)     // Catch: java.lang.Exception -> Lc0
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)     // Catch: java.lang.Exception -> Lc0
            goto Lc1
        Lc0:
            r13 = r2
        Lc1:
            if (r13 == 0) goto Lc8
            int r13 = r13.intValue()
            goto Lc9
        Lc8:
            r13 = r12
        Lc9:
            java.lang.String r14 = "im_supported"
            int r14 = r1.getColumnIndex(r14)     // Catch: java.lang.Exception -> Ld8
            int r14 = r1.getInt(r14)     // Catch: java.lang.Exception -> Ld8
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch: java.lang.Exception -> Ld8
            goto Ld9
        Ld8:
            r14 = r2
        Ld9:
            if (r14 == 0) goto Ldf
            int r12 = r14.intValue()
        Ldf:
            java.lang.String r14 = "lastName"
            int r14 = r1.getColumnIndex(r14)     // Catch: java.lang.Exception -> Lea
            java.lang.String r14 = r1.getString(r14)     // Catch: java.lang.Exception -> Lea
            goto Leb
        Lea:
            r14 = r2
        Leb:
            java.lang.String r15 = "storeFront"
            int r15 = r1.getColumnIndex(r15)     // Catch: java.lang.Exception -> Lf6
            java.lang.String r15 = r1.getString(r15)     // Catch: java.lang.Exception -> Lf6
            goto Lf7
        Lf6:
            r15 = r2
        Lf7:
            java.lang.String r2 = "accountFlags"
            int r2 = r1.getColumnIndex(r2)     // Catch: java.lang.Exception -> L102
            java.lang.String r2 = r1.getString(r2)     // Catch: java.lang.Exception -> L102
            goto L103
        L102:
            r2 = 0
        L103:
            com.apple.android.music.storeapi.model.Account r3 = new com.apple.android.music.storeapi.model.Account
            r3.<init>()
            r3.setDsid(r7)
            if (r4 <= 0) goto L10e
            r5 = 1
        L10e:
            r3.setActive(r5)
            java.lang.String r4 = ""
            if (r6 != 0) goto L116
            r6 = r4
        L116:
            r3.setCreditString(r6)
            if (r9 != 0) goto L11c
            r9 = r4
        L11c:
            r3.setFirstName(r9)
            if (r14 != 0) goto L122
            r14 = r4
        L122:
            r3.setLastName(r14)
            if (r10 != 0) goto L128
            r10 = r4
        L128:
            r3.setId(r10)
            r3.setImCanSubscribe(r11)
            r3.setImSubscribed(r13)
            r3.setImSupported(r12)
            if (r15 != 0) goto L137
            r15 = r4
        L137:
            r3.setStoreFront(r15)
            if (r2 != 0) goto L13d
            r2 = r4
        L13d:
            r3.setAccountFlagsJson(r2)
            r3.toString()
            r0.add(r3)
            r2 = 0
            r3 = 1
            goto L3f
        L14a:
            return r0
    }
}
