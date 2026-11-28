package p268mh;

/* JADX INFO: renamed from: mh.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lmh/l;", "Lo1/Y;", "Lmh/k;", "haze_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class C5515l extends p291o1.Y<p268mh.C5514k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p268mh.C5525w f65589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p268mh.x f65590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.l<p268mh.InterfaceC5518o, kotlin.Unit> f65591c;

    public C5515l(p268mh.C5525w r2, p268mh.x r3, p308oi.l<? super p268mh.InterfaceC5518o, kotlin.Unit> r4) {
            r1 = this;
            java.lang.String r0 = "style"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f65589a = r2
            r1.f65590b = r3
            r1.f65591c = r4
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r3 = this;
            mh.k r0 = new mh.k
            mh.w r1 = r3.f65589a
            mh.x r2 = r3.f65590b
            oi.l<mh.o, kotlin.Unit> r3 = r3.f65591c
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r3) {
            r2 = this;
            mh.k r3 = (p268mh.C5514k) r3
            java.lang.String r0 = "node"
            kotlin.jvm.internal.l.g(r3, r0)
            mh.w r0 = r2.f65589a
            r3.f65564L = r0
            java.lang.String r0 = "value"
            mh.x r1 = r2.f65590b
            kotlin.jvm.internal.l.g(r1, r0)
            mh.x r0 = r3.f65569V
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L21
            mh.x r0 = r3.f65569V
            r3.t2(r0, r1)
            r3.f65569V = r1
        L21:
            oi.l<mh.o, kotlin.Unit> r2 = r2.f65591c
            r3.f65565M = r2
            r3.u0()
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p268mh.C5515l
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            mh.l r5 = (p268mh.C5515l) r5
            mh.w r1 = r5.f65589a
            mh.w r3 = r4.f65589a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            mh.x r1 = r4.f65590b
            mh.x r3 = r5.f65590b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            oi.l<mh.o, kotlin.Unit> r4 = r4.f65591c
            oi.l<mh.o, kotlin.Unit> r5 = r5.f65591c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            mh.w r1 = r3.f65589a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            mh.x r2 = r3.f65590b
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            int r2 = r2 * 31
            oi.l<mh.o, kotlin.Unit> r3 = r3.f65591c
            if (r3 != 0) goto L1b
            goto L1f
        L1b:
            int r0 = r3.hashCode()
        L1f:
            int r2 = r2 + r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "HazeEffectNodeElement(state="
            r0.<init>(r1)
            mh.w r1 = r2.f65589a
            r0.append(r1)
            java.lang.String r1 = ", style="
            r0.append(r1)
            mh.x r1 = r2.f65590b
            r0.append(r1)
            java.lang.String r1 = ", block="
            r0.append(r1)
            oi.l<mh.o, kotlin.Unit> r2 = r2.f65591c
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
