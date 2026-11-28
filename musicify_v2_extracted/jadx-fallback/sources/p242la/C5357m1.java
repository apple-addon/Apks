package p242la;

/* JADX INFO: renamed from: la.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5357m1 implements p308oi.r<p268mh.C5525w, p242la.C5325c, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f64075a;

    public C5357m1(float r1) {
            r0 = this;
            r0.<init>()
            r0.f64075a = r1
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(p268mh.C5525w r8, p242la.C5325c r9, p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
            r7 = this;
            mh.w r8 = (p268mh.C5525w) r8
            la.c r9 = (p242la.C5325c) r9
            z0.n r10 = (p506z0.InterfaceC6988n) r10
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            java.lang.String r0 = "hazeState"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "geometry"
            kotlin.jvm.internal.l.g(r9, r0)
            r0 = r11 & 6
            if (r0 != 0) goto L25
            boolean r0 = r10.O(r8)
            if (r0 == 0) goto L22
            r0 = 4
            goto L23
        L22:
            r0 = 2
        L23:
            r0 = r0 | r11
            goto L26
        L25:
            r0 = r11
        L26:
            r11 = r11 & 48
            if (r11 != 0) goto L36
            boolean r11 = r10.O(r9)
            if (r11 == 0) goto L33
            r11 = 32
            goto L35
        L33:
            r11 = 16
        L35:
            r0 = r0 | r11
        L36:
            r11 = r0 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r11 != r1) goto L47
            boolean r11 = r10.j()
            if (r11 != 0) goto L43
            goto L47
        L43:
            r10.I()
            goto L5b
        L47:
            la.c r1 = new la.c
            float r3 = r9.f63876b
            float r4 = r9.f63877c
            float r2 = r9.f63875a
            float r5 = r9.f63878d
            float r6 = r7.f64075a
            r1.<init>(r2, r3, r4, r5, r6)
            r7 = r0 & 14
            p242la.C5365p0.b(r8, r1, r10, r7)
        L5b:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
