package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.dynamite.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16486c implements DynamiteModule.InterfaceC16483b {
    /* JADX WARN: Code duplicated, block: B:7:0x001b A[DONT_INVERT, PHI: r3
      0x001b: PHI (r3v2 int) = (r3v1 int), (r3v3 int) binds: [B:3:0x0014, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    @Override // com.google.android.gms.dynamite.DynamiteModule.InterfaceC16483b
    /* JADX INFO: renamed from: a */
    public final DynamiteModule.InterfaceC16483b.b mo20362a(Context context, String str, DynamiteModule.InterfaceC16483b.a aVar) throws DynamiteModule.C16482a {
        DynamiteModule.InterfaceC16483b.b bVar = new DynamiteModule.InterfaceC16483b.b();
        bVar.f54293a = aVar.mo20364b(context, str);
        int i10 = 1;
        int iMo20363a = aVar.mo20363a(context, str, true);
        bVar.f54294b = iMo20363a;
        int i11 = bVar.f54293a;
        if (i11 == 0) {
            i11 = 0;
            if (iMo20363a == 0) {
                i10 = 0;
            } else if (i11 >= iMo20363a) {
                i10 = -1;
            }
        } else if (i11 >= iMo20363a) {
            i10 = -1;
        }
        bVar.f54295c = i10;
        return bVar;
    }
}
