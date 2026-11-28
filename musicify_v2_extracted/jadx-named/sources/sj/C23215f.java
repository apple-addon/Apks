package sj;

import bi.C10083v;
import p803oi.InterfaceC21222a;
import p980yi.AbstractC25459a0;
import p980yi.C25461b0;

/* JADX INFO: renamed from: sj.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23215f implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f77450a;

    /* JADX INFO: renamed from: b */
    public final Object f77451b;

    public /* synthetic */ C23215f(Object obj, int i10) {
        this.f77450a = i10;
        this.f77451b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f77450a) {
            case 0:
                C23219j c23219j = (C23219j) this.f77451b;
                return C10083v.m14426M0(c23219j.f77474x.f76176a.f76159e.mo9917a(c23219j.f77465Y));
            default:
                return C25461b0.m31600a((AbstractC25459a0.c) this.f77451b, false);
        }
    }
}
