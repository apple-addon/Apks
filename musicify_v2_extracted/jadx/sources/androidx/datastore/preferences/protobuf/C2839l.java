package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2839l implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2838k f30725a;

    public C2839l(AbstractC2838k abstractC2838k) {
        C2851y.a(abstractC2838k, "output");
        this.f30725a = abstractC2838k;
        abstractC2838k.f30717a = this;
    }

    public final void a(int i10, AbstractC2835h abstractC2835h) throws IOException {
        this.f30725a.o(i10, abstractC2835h);
    }

    public final void b(int i10, Object obj, f0 f0Var) throws IOException {
        AbstractC2838k abstractC2838k = this.f30725a;
        abstractC2838k.C(i10, 3);
        f0Var.h((Q) obj, abstractC2838k.f30717a);
        abstractC2838k.C(i10, 4);
    }

    public final void c(int i10, Object obj) throws IOException {
        boolean z10 = obj instanceof AbstractC2835h;
        AbstractC2838k abstractC2838k = this.f30725a;
        if (z10) {
            abstractC2838k.z(i10, (AbstractC2835h) obj);
        } else {
            abstractC2838k.y(i10, (Q) obj);
        }
    }
}
