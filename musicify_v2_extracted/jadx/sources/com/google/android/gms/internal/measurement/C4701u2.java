package com.google.android.gms.internal.measurement;

import android.net.Uri;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4701u2 implements A2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.b0<String, F.b0<String, String>> f53891a;

    public C4701u2(F.b0<String, F.b0<String, String>> b0Var) {
        this.f53891a = b0Var;
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final String a(Uri uri, String str, String str2) {
        F.b0<String, String> b0Var;
        if (uri != null) {
            b0Var = this.f53891a.get(uri.toString());
        } else {
            b0Var = null;
        }
        if (b0Var == null) {
            return null;
        }
        if (str != null) {
            str2 = A.c.d(str, str2);
        }
        return b0Var.get(str2);
    }
}
