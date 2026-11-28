package com.apple.mediaservices.amskit.device;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.provider.Settings;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a&\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007¨\u0006\b"}, m26487d2 = {"getAppleStableIdentifier", "", "context", "Landroid/content/Context;", "findStableIdFromPackage", "packageName", "expectedSignatureHashes", "", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AMSStableIdentifierKt {
    public static final String findStableIdFromPackage(Context context, String packageName, List<String> expectedSignatureHashes) {
        int columnIndex;
        String string;
        C19981l.m26525g(context, "context");
        C19981l.m26525g(packageName, "packageName");
        C19981l.m26525g(expectedSignatureHashes, "expectedSignatureHashes");
        try {
            if (packageName.equals(context.getPackageName()) || !AMSStableIdentifier.INSTANCE.verifyPackageSignature(context, packageName, expectedSignatureHashes)) {
                return null;
            }
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://" + packageName.concat(".ams.stable") + "/identifier"), null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex(AMSStableIdentifier.COLUMN_IDENTIFIER)) != -1 && (string = cursorQuery.getString(columnIndex)) != null && string.length() != 0) {
                        cursorQuery.close();
                        return string;
                    }
                    Unit unit = Unit.f64582a;
                    cursorQuery.close();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C0354c.m563g(cursorQuery, th2);
                        throw th3;
                    }
                }
                e.getMessage();
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        return null;
    }

    @SuppressLint({"HardwareIds"})
    public static final String getAppleStableIdentifier(Context context) {
        C19981l.m26525g(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(AMSStableIdentifier.PREFS_NAME, 0);
        String string = sharedPreferences.getString(AMSStableIdentifier.KEY_STABLE_ID, null);
        if (string != null) {
            return string;
        }
        for (Map.Entry<String, List<String>> entry : AMSStableIdentifier.INSTANCE.getKNOWN_APPLE_APPS().entrySet()) {
            String strFindStableIdFromPackage = findStableIdFromPackage(context, entry.getKey(), entry.getValue());
            if (strFindStableIdFromPackage != null) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(AMSStableIdentifier.KEY_STABLE_ID, strFindStableIdFromPackage);
                editorEdit.apply();
                return strFindStableIdFromPackage;
            }
        }
        String string2 = Settings.Secure.getString(context.getContentResolver(), "android_id");
        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
        editorEdit2.putString(AMSStableIdentifier.KEY_STABLE_ID, string2);
        editorEdit2.apply();
        C19981l.m26522d(string2);
        return string2;
    }
}
