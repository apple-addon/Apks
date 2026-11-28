package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class S implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ba.C.d f1045a;

    public S(Ba.C.d r1) {
            r0 = this;
            r0.<init>()
            r0.f1045a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r8 = this;
            r5 = r9
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r10 = (java.lang.Number) r10
            int r9 = r10.intValue()
            r9 = r9 & 3
            r10 = 2
            if (r9 != r10) goto L19
            boolean r9 = r5.j()
            if (r9 != 0) goto L15
            goto L19
        L15:
            r5.I()
            goto L2d
        L19:
            Ba.C$d r8 = r8.f1045a
            int r9 = r8.f1003b
            r10 = 6
            b1.d r0 = p411u1.f.b(r9, r5, r10)
            r6 = 0
            r7 = 12
            java.lang.String r1 = r8.f1002a
            r2 = 0
            r3 = 0
            p446w0.R1.c(r0, r1, r2, r3, r5, r6, r7)
        L2d:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
