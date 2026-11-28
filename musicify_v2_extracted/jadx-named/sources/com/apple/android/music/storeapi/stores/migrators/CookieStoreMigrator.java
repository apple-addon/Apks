package com.apple.android.music.storeapi.stores.migrators;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.apple.android.music.storeapi.model.Cookie;
import java.io.File;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p306Oc.C4446c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rH\u0007R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/migrators/CookieStoreMigrator;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "UnitTimestampToCFTimestampDiffInSeconds", "", "convert", "Ljava/util/ArrayList;", "Lcom/apple/android/music/storeapi/model/Cookie;", "Lkotlin/collections/ArrayList;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CookieStoreMigrator {
    private final String TAG = "CookieStoreMigrator";
    private final int UnitTimestampToCFTimestampDiffInSeconds = 978307200;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r7v8 */
    @SuppressLint({"Range"})
    public final ArrayList<Cookie> convert() {
        ?? ValueOf;
        String string;
        ?? ValueOf2;
        String string2;
        String string3;
        Object objValueOf;
        ?? ValueOf3;
        String string4;
        ?? ValueOf4;
        ArrayList<Cookie> arrayList = new ArrayList<>();
        File file = new File(((Context) C4446c.m6770h().m26776a().f2300a).getFilesDir(), "/mpl_db/cookies.sqlitedb");
        file.toString();
        if (file.exists()) {
            String absolutePath = file.getAbsolutePath();
            String str = null;
            boolean z10 = true;
            Cursor cursorRawQuery = SQLiteDatabase.openDatabase(absolutePath, null, 1).rawQuery("SELECT * FROM cookies;", null);
            C19981l.m26524f(cursorRawQuery, "rawQuery(...)");
            cursorRawQuery.getCount();
            while (cursorRawQuery.moveToNext()) {
                try {
                    ValueOf = Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("discard")));
                } catch (Exception unused) {
                    ValueOf = str;
                }
                int iIntValue = ValueOf != 0 ? ValueOf.intValue() : 0;
                try {
                    string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("domain"));
                } catch (Exception unused2) {
                    string = str;
                }
                if (string != null) {
                    try {
                        ValueOf2 = Double.valueOf(cursorRawQuery.getDouble(cursorRawQuery.getColumnIndex("expire_time")));
                    } catch (Exception unused3) {
                        ValueOf2 = str;
                    }
                    if (ValueOf2 == 0) {
                        ValueOf2 = 0;
                    }
                    try {
                        string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name"));
                    } catch (Exception unused4) {
                        string2 = str;
                    }
                    if (string2 != null) {
                        try {
                            string3 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("path"));
                        } catch (Exception unused5) {
                            string3 = str;
                        }
                        if (string3 != null) {
                            try {
                                objValueOf = Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("secure")));
                            } catch (Exception unused6) {
                                objValueOf = str;
                            }
                            if (objValueOf == null) {
                                objValueOf = Boolean.valueOf(C1708A.m2849F(string, "https", z10));
                            }
                            try {
                                ValueOf3 = Long.valueOf(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("user")));
                            } catch (Exception unused7) {
                                ValueOf3 = str;
                            }
                            long jLongValue = ValueOf3 != 0 ? ValueOf3.longValue() : 0L;
                            try {
                                string4 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("value"));
                            } catch (Exception unused8) {
                                string4 = str;
                            }
                            if (string4 == null) {
                                string4 = "";
                            }
                            try {
                                ValueOf4 = Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("version")));
                            } catch (Exception unused9) {
                                ValueOf4 = str;
                            }
                            int iIntValue2 = ValueOf4 != 0 ? ValueOf4.intValue() : z10;
                            Cookie cookie = new Cookie();
                            cookie.setDiscard(iIntValue != 0 ? z10 : false);
                            cookie.setDomain(Cookie.INSTANCE.normalizeDomain(string));
                            long jLongValue2 = ValueOf2.longValue();
                            long jLongValue3 = ValueOf2.longValue();
                            if (jLongValue2 != Long.MAX_VALUE) {
                                jLongValue3 += (long) this.UnitTimestampToCFTimestampDiffInSeconds;
                            }
                            cookie.setExpiration(jLongValue3);
                            cookie.setName(string2);
                            cookie.setPath(string3);
                            cookie.setSecure(!objValueOf.equals(0));
                            cookie.setUserDsid(jLongValue);
                            cookie.setValue(string4);
                            cookie.setVersion(iIntValue2);
                            cookie.toString();
                            arrayList.add(cookie);
                            z10 = z10;
                            str = null;
                        }
                    }
                }
            }
        }
        return arrayList;
    }
}
