package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements DynamiteModule.b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0629b a(Context context, String str, DynamiteModule.b.a aVar) throws DynamiteModule.a {
        DynamiteModule.b.C0629b c0629b = new DynamiteModule.b.C0629b();
        int iA = aVar.a(context, str, true);
        c0629b.f52858b = iA;
        if (iA != 0) {
            c0629b.f52859c = 1;
            return c0629b;
        }
        int iB = aVar.b(context, str);
        c0629b.f52857a = iB;
        if (iB != 0) {
            c0629b.f52859c = -1;
        }
        return c0629b;
    }
}
