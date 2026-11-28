package com.apple.android.music.storeapi.stores.migrators;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tR\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/apple/android/music/storeapi/stores/migrators/DeviceStoreMigrator;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "convert", "", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceStoreMigrator {
    private final java.lang.String TAG;

    public DeviceStoreMigrator() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "DeviceStoreMigrator"
            r1.TAG = r0
            return
    }

    public final java.util.Map<java.lang.String, java.lang.String> convert() {
            r4 = this;
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            lb.a r0 = Oc.c.h()
            Ck.b0 r0 = r0.a()
            java.lang.Object r0 = r0.f2301a
            android.content.Context r0 = (android.content.Context) r0
            java.io.File r0 = r0.getFilesDir()
            java.io.File r1 = new java.io.File
            java.lang.String r2 = "/mpl_db/kvs.sqlitedb"
            r1.<init>(r0, r2)
            r1.toString()
            boolean r0 = r1.exists()
            if (r0 != 0) goto L26
            goto L67
        L26:
            java.lang.String r0 = r1.getAbsolutePath()
            r1 = 0
            r2 = 1
            android.database.sqlite.SQLiteDatabase r0 = android.database.sqlite.SQLiteDatabase.openDatabase(r0, r1, r2)
            java.lang.String r2 = "SELECT * FROM value;"
            android.database.Cursor r0 = r0.rawQuery(r2, r1)
            java.lang.String r2 = "rawQuery(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            r0.getCount()
        L3e:
            boolean r2 = r0.moveToNext()
            if (r2 == 0) goto L67
            java.lang.String r2 = "key"
            int r2 = r0.getColumnIndex(r2)     // Catch: java.lang.Exception -> L4f
            java.lang.String r2 = r0.getString(r2)     // Catch: java.lang.Exception -> L4f
            goto L50
        L4f:
            r2 = r1
        L50:
            if (r2 != 0) goto L53
            goto L3e
        L53:
            java.lang.String r3 = "value"
            int r3 = r0.getColumnIndex(r3)     // Catch: java.lang.Exception -> L5e
            java.lang.String r3 = r0.getString(r3)     // Catch: java.lang.Exception -> L5e
            goto L5f
        L5e:
            r3 = r1
        L5f:
            if (r3 != 0) goto L63
            java.lang.String r3 = ""
        L63:
            r4.put(r2, r3)
            goto L3e
        L67:
            return r4
    }
}
