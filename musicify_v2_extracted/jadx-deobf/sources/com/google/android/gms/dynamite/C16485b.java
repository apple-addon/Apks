package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.dynamite.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16485b implements DynamiteModule.InterfaceC16483b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.InterfaceC16483b
    /* JADX INFO: renamed from: a */
    public final DynamiteModule.InterfaceC16483b.b mo20362a(Context context, String str, DynamiteModule.InterfaceC16483b.a aVar) throws DynamiteModule.C16482a {
        DynamiteModule.InterfaceC16483b.b bVar = new DynamiteModule.InterfaceC16483b.b();
        int iMo20363a = aVar.mo20363a(context, str, true);
        bVar.f54294b = iMo20363a;
        if (iMo20363a != 0) {
            bVar.f54295c = 1;
            return bVar;
        }
        int iMo20364b = aVar.mo20364b(context, str);
        bVar.f54293a = iMo20364b;
        if (iMo20364b != 0) {
            bVar.f54295c = -1;
        }
        return bVar;
    }
}
