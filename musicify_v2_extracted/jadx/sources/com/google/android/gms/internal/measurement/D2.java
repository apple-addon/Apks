package com.google.android.gms.internal.measurement;

import F.C1093a;
import android.net.Uri;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1093a<String, Uri> f53424a = new C1093a<>();

    public static synchronized Uri a(String str) {
        Uri uri;
        C1093a<String, Uri> c1093a = f53424a;
        uri = c1093a.get(str);
        if (uri == null) {
            uri = Uri.parse("content://com.google.android.gms.phenotype/" + Uri.encode(str));
            c1093a.put(str, uri);
        }
        return uri;
    }
}
