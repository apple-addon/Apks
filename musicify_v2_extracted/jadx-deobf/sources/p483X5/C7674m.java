package p483X5;

import p067D1.C0767v;
import p292Nj.InterfaceC4046D;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: X5.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7674m extends AbstractC18306a implements InterfaceC4046D {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7675n f26182a;

    /* JADX WARN: Illegal instructions before constructor call */
    public C7674m(C7675n c7675n) {
        InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
        this.f26182a = c7675n;
        super(aVar);
    }

    @Override // p292Nj.InterfaceC4046D
    public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
        C0767v c0767v = this.f26182a.f26187e;
        if (c0767v != null) {
            c0767v.m1402h("RealImageLoader", 6, null, th2);
        }
    }
}
