package p807p0;

import p051C7.C0564a;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: p0.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C21302F implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f69190a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f69191b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f69192c;

    public /* synthetic */ C21302F(int i10, C0564a c0564a) {
        this.f69191b = i10;
        this.f69192c = c0564a;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f69190a) {
            case 0:
                return Integer.valueOf(((C21297B) this.f69192c).f69174d.f88232b.m32039d(this.f69191b));
            default:
                return "related-shelf index=" + this.f69191b + " key=" + ((C0564a) this.f69192c).f1911a;
        }
    }

    public /* synthetic */ C21302F(C21297B c21297b, int i10) {
        this.f69192c = c21297b;
        this.f69191b = i10;
    }
}
