package Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends O0.i.c {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Y.a f26509L;

    public f(Y.a r1) {
            r0 = this;
            r0.<init>()
            r0.f26509L = r1
            return
    }

    @Override // O0.i.c
    public final boolean g2() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // O0.i.c
    public final void j2() {
            r1 = this;
            Y.a r0 = r1.f26509L
            r1.r2(r0)
            return
    }

    @Override // O0.i.c
    public final void k2() {
            r2 = this;
            Y.a r0 = r2.f26509L
            boolean r1 = r0 instanceof Y.d
            if (r1 == 0) goto L12
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl"
            kotlin.jvm.internal.l.e(r0, r1)
            Y.d r0 = (Y.d) r0
            B0.c<Y.f> r0 = r0.f26508a
            r0.s(r2)
        L12:
            return
    }

    public final void r2(Y.a r3) {
            r2 = this;
            Y.a r0 = r2.f26509L
            boolean r1 = r0 instanceof Y.d
            if (r1 == 0) goto L12
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl"
            kotlin.jvm.internal.l.e(r0, r1)
            Y.d r0 = (Y.d) r0
            B0.c<Y.f> r0 = r0.f26508a
            r0.s(r2)
        L12:
            boolean r0 = r3 instanceof Y.d
            if (r0 == 0) goto L1e
            r0 = r3
            Y.d r0 = (Y.d) r0
            B0.c<Y.f> r0 = r0.f26508a
            r0.e(r2)
        L1e:
            r2.f26509L = r3
            return
    }
}
