package p426uj;

/* JADX INFO: renamed from: uj.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6309a extends p426uj.AbstractC6323o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p426uj.H f77033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p426uj.H f77034c;

    public C6309a(p426uj.H r2, p426uj.H r3) {
            r1 = this;
            java.lang.String r0 = "delegate"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "abbreviation"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f77033b = r2
            r1.f77034c = r3
            return
    }

    @Override // p426uj.AbstractC6323o, p426uj.AbstractC6333z
    public final /* bridge */ /* synthetic */ p426uj.AbstractC6333z J0(vj.g r1) {
            r0 = this;
            uj.a r0 = r0.U0(r1)
            return r0
    }

    @Override // p426uj.H, p426uj.o0
    public final /* bridge */ /* synthetic */ p426uj.o0 L0(boolean r1) {
            r0 = this;
            uj.a r0 = r0.T0(r1)
            return r0
    }

    @Override // p426uj.AbstractC6323o, p426uj.o0
    public final /* bridge */ /* synthetic */ p426uj.o0 M0(vj.g r1) {
            r0 = this;
            uj.a r0 = r0.U0(r1)
            return r0
    }

    @Override // p426uj.H
    public final /* bridge */ /* synthetic */ p426uj.H O0(boolean r1) {
            r0 = this;
            uj.a r0 = r0.T0(r1)
            return r0
    }

    @Override // p426uj.H
    public final p426uj.H P0(p426uj.W r3) {
            r2 = this;
            java.lang.String r0 = "newAttributes"
            kotlin.jvm.internal.l.g(r3, r0)
            uj.a r0 = new uj.a
            uj.H r1 = r2.f77033b
            uj.H r3 = r1.P0(r3)
            uj.H r2 = r2.f77034c
            r0.<init>(r3, r2)
            return r0
    }

    @Override // p426uj.AbstractC6323o
    public final p426uj.H Q0() {
            r0 = this;
            uj.H r0 = r0.f77033b
            return r0
    }

    @Override // p426uj.AbstractC6323o
    public final /* bridge */ /* synthetic */ p426uj.H R0(vj.g r1) {
            r0 = this;
            uj.a r0 = r0.U0(r1)
            return r0
    }

    @Override // p426uj.AbstractC6323o
    public final p426uj.AbstractC6323o S0(p426uj.H r2) {
            r1 = this;
            uj.a r0 = new uj.a
            uj.H r1 = r1.f77034c
            r0.<init>(r2, r1)
            return r0
    }

    public final p426uj.C6309a T0(boolean r3) {
            r2 = this;
            uj.a r0 = new uj.a
            uj.H r1 = r2.f77033b
            uj.H r1 = r1.O0(r3)
            uj.H r2 = r2.f77034c
            uj.H r2 = r2.O0(r3)
            r0.<init>(r1, r2)
            return r0
    }

    public final p426uj.C6309a U0(vj.g r3) {
            r2 = this;
            java.lang.String r0 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r3, r0)
            uj.a r0 = new uj.a
            uj.H r1 = r2.f77033b
            uj.z r1 = r3.h(r1)
            uj.H r1 = (p426uj.H) r1
            uj.H r2 = r2.f77034c
            uj.z r2 = r3.h(r2)
            uj.H r2 = (p426uj.H) r2
            r0.<init>(r1, r2)
            return r0
    }
}
