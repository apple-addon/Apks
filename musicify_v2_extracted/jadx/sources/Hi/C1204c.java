package Hi;

import p503yi.C6951y;

/* JADX INFO: renamed from: Hi.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1204c implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6481b;

    public /* synthetic */ C1204c(Object obj, int i10) {
        this.f6480a = i10;
        this.f6481b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f6480a) {
            case 0:
                return new E((AbstractC1205d) this.f6481b);
            default:
                C6951y c6951y = (C6951y) this.f6481b;
                return c6951y.r(c6951y.getDescriptor().m().l(), yi.E.c.INHERITED);
        }
    }
}
