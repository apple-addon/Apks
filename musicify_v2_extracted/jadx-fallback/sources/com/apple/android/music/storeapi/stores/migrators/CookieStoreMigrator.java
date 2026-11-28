package com.apple.android.music.storeapi.stores.migrators;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rH\u0007R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/apple/android/music/storeapi/stores/migrators/CookieStoreMigrator;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "UnitTimestampToCFTimestampDiffInSeconds", "", "convert", "Ljava/util/ArrayList;", "Lcom/apple/android/music/storeapi/model/Cookie;", "Lkotlin/collections/ArrayList;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CookieStoreMigrator {
    private final java.lang.String TAG;
    private final int UnitTimestampToCFTimestampDiffInSeconds;

    public CookieStoreMigrator() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "CookieStoreMigrator"
            r1.TAG = r0
            r0 = 978307200(0x3a4fc880, float:7.9263E-4)
            r1.UnitTimestampToCFTimestampDiffInSeconds = r0
            return
    }

    @android.annotation.SuppressLint({"Range"})
    public final java.util.ArrayList<com.apple.android.music.storeapi.model.Cookie> convert() {
            r20 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            lb.a r1 = Oc.c.h()
            Ck.b0 r1 = r1.a()
            java.lang.Object r1 = r1.f2301a
            android.content.Context r1 = (android.content.Context) r1
            java.io.File r1 = r1.getFilesDir()
            java.io.File r2 = new java.io.File
            java.lang.String r3 = "/mpl_db/cookies.sqlitedb"
            r2.<init>(r1, r3)
            r2.toString()
            boolean r1 = r2.exists()
            if (r1 != 0) goto L27
            goto L15a
        L27:
            java.lang.String r1 = r2.getAbsolutePath()
            r2 = 0
            r3 = 1
            android.database.sqlite.SQLiteDatabase r1 = android.database.sqlite.SQLiteDatabase.openDatabase(r1, r2, r3)
            java.lang.String r4 = "SELECT * FROM cookies;"
            android.database.Cursor r1 = r1.rawQuery(r4, r2)
            java.lang.String r4 = "rawQuery(...)"
            kotlin.jvm.internal.l.f(r1, r4)
            r1.getCount()
        L3f:
            boolean r4 = r1.moveToNext()
            if (r4 == 0) goto L15a
            java.lang.String r4 = "discard"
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
            java.lang.String r6 = "domain"
            int r6 = r1.getColumnIndex(r6)     // Catch: java.lang.Exception -> L69
            java.lang.String r6 = r1.getString(r6)     // Catch: java.lang.Exception -> L69
            goto L6a
        L69:
            r6 = r2
        L6a:
            if (r6 != 0) goto L6d
            goto L3f
        L6d:
            java.lang.String r7 = "expire_time"
            int r7 = r1.getColumnIndex(r7)     // Catch: java.lang.Exception -> L7c
            double r7 = r1.getDouble(r7)     // Catch: java.lang.Exception -> L7c
            java.lang.Double r7 = java.lang.Double.valueOf(r7)     // Catch: java.lang.Exception -> L7c
            goto L7d
        L7c:
            r7 = r2
        L7d:
            if (r7 != 0) goto L83
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
        L83:
            java.lang.String r8 = "name"
            int r8 = r1.getColumnIndex(r8)     // Catch: java.lang.Exception -> L8e
            java.lang.String r8 = r1.getString(r8)     // Catch: java.lang.Exception -> L8e
            goto L8f
        L8e:
            r8 = r2
        L8f:
            if (r8 != 0) goto L92
            goto L3f
        L92:
            java.lang.String r9 = "path"
            int r9 = r1.getColumnIndex(r9)     // Catch: java.lang.Exception -> L9d
            java.lang.String r9 = r1.getString(r9)     // Catch: java.lang.Exception -> L9d
            goto L9e
        L9d:
            r9 = r2
        L9e:
            if (r9 != 0) goto La1
            goto L3f
        La1:
            java.lang.String r10 = "secure"
            int r10 = r1.getColumnIndex(r10)     // Catch: java.lang.Exception -> Lb0
            int r10 = r1.getInt(r10)     // Catch: java.lang.Exception -> Lb0
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Exception -> Lb0
            goto Lb1
        Lb0:
            r10 = r2
        Lb1:
            if (r10 != 0) goto Lbd
            java.lang.String r10 = "https"
            boolean r10 = Gj.A.F(r6, r10, r3)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
        Lbd:
            java.lang.String r11 = "user"
            int r11 = r1.getColumnIndex(r11)     // Catch: java.lang.Exception -> Lcc
            long r11 = r1.getLong(r11)     // Catch: java.lang.Exception -> Lcc
            java.lang.Long r11 = java.lang.Long.valueOf(r11)     // Catch: java.lang.Exception -> Lcc
            goto Lcd
        Lcc:
            r11 = r2
        Lcd:
            if (r11 == 0) goto Ld4
            long r11 = r11.longValue()
            goto Ld6
        Ld4:
            r11 = 0
        Ld6:
            java.lang.String r13 = "value"
            int r13 = r1.getColumnIndex(r13)     // Catch: java.lang.Exception -> Le1
            java.lang.String r13 = r1.getString(r13)     // Catch: java.lang.Exception -> Le1
            goto Le2
        Le1:
            r13 = r2
        Le2:
            if (r13 != 0) goto Le6
            java.lang.String r13 = ""
        Le6:
            java.lang.String r14 = "version"
            int r14 = r1.getColumnIndex(r14)     // Catch: java.lang.Exception -> Lf5
            int r14 = r1.getInt(r14)     // Catch: java.lang.Exception -> Lf5
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch: java.lang.Exception -> Lf5
            goto Lf6
        Lf5:
            r14 = r2
        Lf6:
            if (r14 == 0) goto Lfd
            int r14 = r14.intValue()
            goto Lfe
        Lfd:
            r14 = r3
        Lfe:
            com.apple.android.music.storeapi.model.Cookie r15 = new com.apple.android.music.storeapi.model.Cookie
            r15.<init>()
            if (r4 == 0) goto L107
            r4 = r3
            goto L108
        L107:
            r4 = r5
        L108:
            r15.setDiscard(r4)
            com.apple.android.music.storeapi.model.Cookie$Companion r4 = com.apple.android.music.storeapi.model.Cookie.Companion
            java.lang.String r4 = r4.normalizeDomain(r6)
            r15.setDomain(r4)
            long r16 = r7.longValue()
            r18 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r4 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            long r6 = r7.longValue()
            if (r4 != 0) goto L128
            r17 = r3
            goto L130
        L128:
            r4 = r20
            int r2 = r4.UnitTimestampToCFTimestampDiffInSeconds
            r17 = r3
            long r3 = (long) r2
            long r6 = r6 + r3
        L130:
            r15.setExpiration(r6)
            r15.setName(r8)
            r15.setPath(r9)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
            boolean r2 = r10.equals(r2)
            r2 = r2 ^ 1
            r15.setSecure(r2)
            r15.setUserDsid(r11)
            r15.setValue(r13)
            r15.setVersion(r14)
            r15.toString()
            r0.add(r15)
            r3 = r17
            r2 = 0
            goto L3f
        L15a:
            return r0
    }
}
