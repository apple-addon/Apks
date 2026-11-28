package com.apple.android.music.storeapi.stores.migrators;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.apple.android.music.storeapi.model.Account;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import java.io.File;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p306Oc.C4446c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bH\u0007R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\f"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/migrators/AccountStoreMigrator;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "convert", "Ljava/util/ArrayList;", "Lcom/apple/android/music/storeapi/model/Account;", "Lkotlin/collections/ArrayList;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AccountStoreMigrator {
    private final String TAG = "AccountStoreMigrator";

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"Range"})
    public final ArrayList<Account> convert() {
        Integer numValueOf;
        String string;
        Long lValueOf;
        String string2;
        String string3;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        String string4;
        String string5;
        String string6;
        ArrayList<Account> arrayList = new ArrayList<>();
        File file = new File(((Context) C4446c.m6770h().m26776a().f2300a).getFilesDir(), "/mpl_db/accounts.sqlitedb");
        file.toString();
        if (file.exists()) {
            String absolutePath = file.getAbsolutePath();
            String str = null;
            Cursor cursorRawQuery = SQLiteDatabase.openDatabase(absolutePath, null, 1).rawQuery("SELECT * FROM account;", null);
            C19981l.m26524f(cursorRawQuery, "rawQuery(...)");
            cursorRawQuery.getCount();
            while (cursorRawQuery.moveToNext()) {
                try {
                    numValueOf = Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("active")));
                } catch (Exception unused) {
                    numValueOf = str;
                }
                int iIntValue = numValueOf != 0 ? numValueOf.intValue() : 0;
                try {
                    string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("creditString"));
                } catch (Exception unused2) {
                    string = str;
                }
                try {
                    lValueOf = Long.valueOf(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex(AccountProperties.DSID)));
                } catch (Exception unused3) {
                    lValueOf = str;
                }
                if (lValueOf != 0) {
                    long jLongValue = lValueOf.longValue();
                    try {
                        string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(AccountProperties.FirstName));
                    } catch (Exception unused4) {
                        string2 = str;
                    }
                    try {
                        string3 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id"));
                    } catch (Exception unused5) {
                        string3 = str;
                    }
                    try {
                        numValueOf2 = Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("im_can_subscribe")));
                    } catch (Exception unused6) {
                        numValueOf2 = str;
                    }
                    int iIntValue2 = numValueOf2 != 0 ? numValueOf2.intValue() : -1;
                    try {
                        numValueOf3 = Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("im_subscribed")));
                    } catch (Exception unused7) {
                        numValueOf3 = str;
                    }
                    int iIntValue3 = numValueOf3 != 0 ? numValueOf3.intValue() : -1;
                    try {
                        numValueOf4 = Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("im_supported")));
                    } catch (Exception unused8) {
                        numValueOf4 = str;
                    }
                    int iIntValue4 = numValueOf4 != 0 ? numValueOf4.intValue() : -1;
                    try {
                        string4 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(AccountProperties.LastName));
                    } catch (Exception unused9) {
                        string4 = str;
                    }
                    try {
                        string5 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("storeFront"));
                    } catch (Exception unused10) {
                        string5 = str;
                    }
                    try {
                        string6 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(AccountProperties.Flags));
                    } catch (Exception unused11) {
                        string6 = null;
                    }
                    Account account = new Account();
                    account.setDsid(jLongValue);
                    account.setActive(iIntValue > 0);
                    if (string == null) {
                        string = "";
                    }
                    account.setCreditString(string);
                    if (string2 == null) {
                        string2 = "";
                    }
                    account.setFirstName(string2);
                    if (string4 == null) {
                        string4 = "";
                    }
                    account.setLastName(string4);
                    if (string3 == null) {
                        string3 = "";
                    }
                    account.setId(string3);
                    account.setImCanSubscribe(iIntValue2);
                    account.setImSubscribed(iIntValue3);
                    account.setImSupported(iIntValue4);
                    if (string5 == null) {
                        string5 = "";
                    }
                    account.setStoreFront(string5);
                    if (string6 == null) {
                        string6 = "";
                    }
                    account.setAccountFlagsJson(string6);
                    account.toString();
                    arrayList.add(account);
                    str = null;
                }
            }
        }
        return arrayList;
    }
}
