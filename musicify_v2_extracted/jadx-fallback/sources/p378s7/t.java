package p378s7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class t implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p378s7.C6283b f75438a;

    public t(p378s7.C6283b r1) {
            r0 = this;
            r0.<init>()
            r0.f75438a = r1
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
            goto L33
        L19:
            r9 = 2131231672(0x7f0803b8, float:1.8079432E38)
            r10 = 54
            b1.d r0 = p411u1.f.b(r9, r5, r10)
            r9 = 2132019162(0x7f1407da, float:1.9676651E38)
            java.lang.String r1 = O1.q.s(r5, r9)
            s7.b r8 = r8.f75438a
            long r3 = r8.f75352e
            r2 = 0
            r6 = 0
            r7 = 4
            p446w0.R1.c(r0, r1, r2, r3, r5, r6, r7)
        L33:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
