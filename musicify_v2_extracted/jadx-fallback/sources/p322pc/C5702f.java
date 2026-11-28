package p322pc;

/* JADX INFO: renamed from: pc.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5702f implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f68487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Intent f68488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f68489c;

    public C5702f(float r1, android.content.Intent r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f68487a = r1
            r0.f68488b = r2
            r0.f68489c = r3
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
            r6 = this;
            r3 = r7
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r8 = (java.lang.Number) r8
            int r7 = r8.intValue()
            r7 = r7 & 3
            r8 = 2
            if (r7 != r8) goto L19
            boolean r7 = r3.j()
            if (r7 != 0) goto L15
            goto L19
        L15:
            r3.I()
            goto L4a
        L19:
            X2.s$a r7 = X2.s.a.f25535a
            float r0 = r6.f68487a
            X2.s r7 = p135g3.B.e(r7, r0)
            float r8 = (float) r8
            float r8 = r0 / r8
            X2.s r7 = Z2.H.a(r7, r8)
            android.content.Intent r8 = r6.f68488b
            a3.m r8 = p005a3.n.a(r8)
            X2.s r7 = G4.L.b(r7, r8)
            g3.a r1 = p135g3.C4987a.f58549f
            pc.e r8 = new pc.e
            java.lang.String r6 = r6.f68489c
            r8.<init>(r6, r0)
            r6 = 1091473108(0x410e8ed4, float:8.90987)
            r0 = 1
            H0.h r2 = H0.i.c(r6, r0, r8, r3)
            r4 = 384(0x180, float:5.38E-43)
            r5 = 0
            r0 = r7
            p135g3.f.a(r0, r1, r2, r3, r4, r5)
        L4a:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
