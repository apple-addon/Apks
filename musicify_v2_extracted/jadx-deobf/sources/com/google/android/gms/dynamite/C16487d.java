package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.dynamite.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16487d implements DynamiteModule.InterfaceC16483b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.InterfaceC16483b
    /* JADX INFO: renamed from: a */
    public final DynamiteModule.InterfaceC16483b.b mo20362a(Context context, String str, DynamiteModule.InterfaceC16483b.a aVar) throws DynamiteModule.C16482a {
        int iMo20363a;
        DynamiteModule.InterfaceC16483b.b bVar = new DynamiteModule.InterfaceC16483b.b();
        int iMo20364b = aVar.mo20364b(context, str);
        bVar.f54293a = iMo20364b;
        int i10 = 1;
        int i11 = 0;
        if (iMo20364b != 0) {
            iMo20363a = aVar.mo20363a(context, str, false);
            bVar.f54294b = iMo20363a;
        } else {
            iMo20363a = aVar.mo20363a(context, str, true);
            bVar.f54294b = iMo20363a;
        }
        int i12 = bVar.f54293a;
        if (i12 == 0) {
            if (iMo20363a == 0) {
                i10 = 0;
            }
            bVar.f54295c = i10;
            return bVar;
        }
        i11 = i12;
        if (i11 >= iMo20363a) {
            i10 = -1;
        }
        bVar.f54295c = i10;
        return bVar;
    }
}
