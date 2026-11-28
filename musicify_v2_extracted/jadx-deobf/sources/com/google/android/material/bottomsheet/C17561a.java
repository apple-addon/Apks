package com.google.android.material.bottomsheet;

import android.view.View;
import p943x2.C24877V;
import p943x2.InterfaceC24895q;

/* JADX INFO: renamed from: com.google.android.material.bottomsheet.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17561a implements InterfaceC24895q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DialogC17562b f55886a;

    public C17561a(DialogC17562b dialogC17562b) {
        this.f55886a = dialogC17562b;
    }

    @Override // p943x2.InterfaceC24895q
    /* JADX INFO: renamed from: f */
    public final C24877V mo223f(View view, C24877V c24877v) {
        DialogC17562b dialogC17562b = this.f55886a;
        DialogC17562b.b bVar = dialogC17562b.f55897y;
        if (bVar != null) {
            dialogC17562b.f55890f.m22235I(bVar);
        }
        DialogC17562b.b bVar2 = new DialogC17562b.b(dialogC17562b.f55893j, c24877v);
        dialogC17562b.f55897y = bVar2;
        bVar2.m22259e(dialogC17562b.getWindow());
        dialogC17562b.f55890f.m22251x(dialogC17562b.f55897y);
        return c24877v;
    }
}
