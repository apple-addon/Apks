package p132g0;

import R.d;
import p020ai.h;
import p252m1.A;
import p308oi.a;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: g0.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4986d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f58411b;

    public /* synthetic */ C4986d(InterfaceC7000t0 interfaceC7000t0, int i10) {
        this.f58410a = i10;
        this.f58411b = interfaceC7000t0;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f58410a) {
            case 0:
                A a10 = (A) this.f58411b.getValue();
                if (a10 != null) {
                    return a10;
                }
                d.d("Required value was null.");
                throw new h();
            default:
                A a11 = (A) this.f58411b.getValue();
                if (a11 != null) {
                    return a11;
                }
                d.d("Required value was null.");
                throw new h();
        }
    }
}
