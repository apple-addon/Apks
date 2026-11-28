package com.apple.android.music.storeapi.stores.migrators;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p306Oc.C4446c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tR\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/migrators/DeviceStoreMigrator;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "convert", "", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DeviceStoreMigrator {
    private final String TAG = "DeviceStoreMigrator";

    public final Map<String, String> convert() {
        String string;
        String string2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        File file = new File(((Context) C4446c.m6770h().m26776a().f2300a).getFilesDir(), "/mpl_db/kvs.sqlitedb");
        file.toString();
        if (file.exists()) {
            Cursor cursorRawQuery = SQLiteDatabase.openDatabase(file.getAbsolutePath(), null, 1).rawQuery("SELECT * FROM value;", null);
            C19981l.m26524f(cursorRawQuery, "rawQuery(...)");
            cursorRawQuery.getCount();
            while (cursorRawQuery.moveToNext()) {
                try {
                    string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("key"));
                } catch (Exception unused) {
                    string = null;
                }
                if (string != null) {
                    try {
                        string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("value"));
                    } catch (Exception unused2) {
                        string2 = null;
                    }
                    if (string2 == null) {
                        string2 = "";
                    }
                    linkedHashMap.put(string, string2);
                }
            }
        }
        return linkedHashMap;
    }
}
