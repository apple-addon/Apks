package com.google.android.gms.internal.measurement;

import android.net.Uri;
import p108F.C1199a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.D2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16954D2 {

    /* JADX INFO: renamed from: a */
    public static final C1199a<String, Uri> f54865a = new C1199a<>();

    /* JADX INFO: renamed from: a */
    public static synchronized Uri m20761a(String str) {
        Uri uri;
        C1199a<String, Uri> c1199a = f54865a;
        uri = c1199a.get(str);
        if (uri == null) {
            uri = Uri.parse("content://com.google.android.gms.phenotype/" + Uri.encode(str));
            c1199a.put(str, uri);
        }
        return uri;
    }
}
