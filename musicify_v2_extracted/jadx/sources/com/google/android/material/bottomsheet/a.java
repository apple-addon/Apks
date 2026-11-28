package com.google.android.material.bottomsheet;

import android.view.View;
import p468x2.InterfaceC6773q;
import p468x2.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements InterfaceC6773q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f54436a;

    public a(b bVar) {
        this.f54436a = bVar;
    }

    @Override // p468x2.InterfaceC6773q
    public final V f(View view, V v9) {
        b bVar = this.f54436a;
        b.C0632b c0632b = bVar.f54446y;
        if (c0632b != null) {
            bVar.f54440f.I(c0632b);
        }
        b.C0632b c0632b2 = new b.C0632b(bVar.f54443j, v9);
        bVar.f54446y = c0632b2;
        c0632b2.e(bVar.getWindow());
        bVar.f54440f.x(bVar.f54446y);
        return v9;
    }
}
