package androidx.glance.appwidget.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2890m implements t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2889l f31345a;

    public C2890m(AbstractC2889l abstractC2889l) {
        C2902z.a(abstractC2889l, "output");
        this.f31345a = abstractC2889l;
        abstractC2889l.f31337a = this;
    }

    public final void a(int i10, AbstractC2886i abstractC2886i) throws IOException {
        this.f31345a.n(i10, abstractC2886i);
    }

    public final void b(int i10, Object obj, g0 g0Var) throws IOException {
        AbstractC2889l abstractC2889l = this.f31345a;
        abstractC2889l.y(i10, 3);
        g0Var.f((S) obj, abstractC2889l.f31337a);
        abstractC2889l.y(i10, 4);
    }

    public final void c(int i10, Object obj) throws IOException {
        boolean z10 = obj instanceof AbstractC2886i;
        AbstractC2889l abstractC2889l = this.f31345a;
        if (z10) {
            abstractC2889l.w(i10, (AbstractC2886i) obj);
        } else {
            abstractC2889l.v(i10, (S) obj);
        }
    }
}
