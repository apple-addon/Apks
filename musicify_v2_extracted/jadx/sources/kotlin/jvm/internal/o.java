package kotlin.jvm.internal;

import p466x0.v0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class o extends s implements p445vi.i {
    @Override // kotlin.jvm.internal.AbstractC5259c
    public final p445vi.c computeReflected() {
        return G.f62970a.d(this);
    }

    @Override // p308oi.a
    public final Object invoke() {
        return ((v0) this).get();
    }

    @Override // p445vi.h
    public final vi.i.a e() {
        return ((p445vi.i) getReflected()).e();
    }

    @Override // p445vi.l
    public final vi.m.a getGetter() {
        return ((p445vi.i) getReflected()).getGetter();
    }
}
