package com.google.android.gms.internal.measurement;

import android.net.Uri;
import p000A.C0002c;
import p108F.C1202b0;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17260u2 implements InterfaceC16933A2 {

    /* JADX INFO: renamed from: a */
    public final C1202b0<String, C1202b0<String, String>> f55336a;

    public C17260u2(C1202b0<String, C1202b0<String, String>> c1202b0) {
        this.f55336a = c1202b0;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC16933A2
    /* JADX INFO: renamed from: a */
    public final String mo20732a(Uri uri, String str, String str2) {
        C1202b0<String, String> c1202b0;
        if (uri != null) {
            c1202b0 = this.f55336a.get(uri.toString());
        } else {
            c1202b0 = null;
        }
        if (c1202b0 == null) {
            return null;
        }
        if (str != null) {
            str2 = C0002c.m10d(str, str2);
        }
        return c1202b0.get(str2);
    }
}
