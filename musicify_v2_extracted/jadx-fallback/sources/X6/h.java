package X6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f25881a;

    public h(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f25881a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
            r9 = this;
            r6 = r10
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Number r11 = (java.lang.Number) r11
            int r10 = r11.intValue()
            r10 = r10 & 3
            r11 = 2
            if (r10 != r11) goto L19
            boolean r10 = r6.j()
            if (r10 != 0) goto L15
            goto L19
        L15:
            r6.I()
            goto L29
        L19:
            java.lang.String r1 = r9.f25881a
            if (r1 != 0) goto L1e
            goto L29
        L1e:
            r7 = 0
            r8 = 29
            r0 = 0
            r2 = 0
            r3 = 0
            r5 = 0
            p014ac.e.a(r0, r1, r2, r3, r5, r6, r7, r8)
        L29:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
