package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements DynamiteModule.b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0629b a(Context context, String str, DynamiteModule.b.a aVar) throws DynamiteModule.a {
        int iA;
        DynamiteModule.b.C0629b c0629b = new DynamiteModule.b.C0629b();
        int iB = aVar.b(context, str);
        c0629b.f52857a = iB;
        int i10 = 1;
        int i11 = 0;
        if (iB != 0) {
            iA = aVar.a(context, str, false);
            c0629b.f52858b = iA;
        } else {
            iA = aVar.a(context, str, true);
            c0629b.f52858b = iA;
        }
        int i12 = c0629b.f52857a;
        if (i12 == 0) {
            if (iA == 0) {
                i10 = 0;
            }
            c0629b.f52859c = i10;
            return c0629b;
        }
        i11 = i12;
        if (i11 >= iA) {
            i10 = -1;
        }
        c0629b.f52859c = i10;
        return c0629b;
    }
}
