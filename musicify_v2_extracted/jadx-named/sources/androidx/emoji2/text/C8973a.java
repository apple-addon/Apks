package androidx.emoji2.text;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import p649g1.C18623c;
import p875t2.C23253f;

/* JADX INFO: renamed from: androidx.emoji2.text.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8973a {
    /* JADX INFO: renamed from: a */
    public static C8977e m12118a(Context context) {
        ProviderInfo providerInfo;
        C23253f c23253f;
        ApplicationInfo applicationInfo;
        PackageManager packageManager = context.getPackageManager();
        C18623c.m24751f(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            c23253f = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArr = packageManager.getPackageInfo(str2, 64).signatures;
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArr) {
                    arrayList.add(signature.toByteArray());
                }
                c23253f = new C23253f(str, str2, Collections.singletonList(arrayList), "emojicompat-emoji-font");
            } catch (PackageManager.NameNotFoundException unused) {
                c23253f = null;
            }
        }
        if (c23253f == null) {
            return null;
        }
        return new C8977e(new C8977e.b(context, c23253f));
    }
}
