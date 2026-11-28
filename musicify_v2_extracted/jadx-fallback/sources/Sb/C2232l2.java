package Sb;

/* JADX INFO: renamed from: Sb.l2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2232l2 implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.settings2.model.b.AbstractC0601b f20303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O2.e f20304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p202ja.E0 f20305c;

    public C2232l2(com.apple.android.music.settings2.model.b.AbstractC0601b r1, O2.e r2, p202ja.E0 r3) {
            r0 = this;
            r0.<init>()
            r0.f20303a = r1
            r0.f20304b = r2
            r0.f20305c = r3
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r8, p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r7 = this;
            U.d r8 = (U.InterfaceC2404d) r8
            r4 = r9
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r10 = (java.lang.Number) r10
            int r9 = r10.intValue()
            java.lang.String r10 = "$this$item"
            kotlin.jvm.internal.l.g(r8, r10)
            r8 = r9 & 17
            r9 = 16
            if (r8 != r9) goto L21
            boolean r8 = r4.j()
            if (r8 != 0) goto L1d
            goto L21
        L1d:
            r4.I()
            goto L2e
        L21:
            r5 = 0
            r6 = 8
            com.apple.android.music.settings2.model.b$b r0 = r7.f20303a
            O2.e r1 = r7.f20304b
            ja.E0 r2 = r7.f20305c
            r3 = 0
            Sb.C2273r2.a(r0, r1, r2, r3, r4, r5, r6)
        L2e:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
