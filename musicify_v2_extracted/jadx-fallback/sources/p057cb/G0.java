package p057cb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class G0 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ab.f.e f36707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.String, kotlin.Unit> f36708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.String, kotlin.Unit> f36709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> f36710d;

    public G0(ab.f.e r1, p308oi.l r2, p308oi.l r3, p308oi.p r4) {
            r0 = this;
            r0.<init>()
            r0.f36707a = r1
            r0.f36708b = r2
            r0.f36709c = r3
            r0.f36710d = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r21, java.lang.Integer r22) {
            r20 = this;
            r0 = r20
            r15 = r21
            z0.n r15 = (p506z0.InterfaceC6988n) r15
            r1 = r22
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r1 = r1 & 3
            r2 = 2
            if (r1 != r2) goto L1f
            boolean r1 = r15.j()
            if (r1 != 0) goto L1a
            goto L1f
        L1a:
            r15.I()
            goto La5
        L1f:
            ab.f$e r1 = r0.f36707a
            java.lang.String r2 = r1.f28957a
            W8.c r4 = W8.c.f24809c
            r3 = 1944221411(0x73e276e3, float:3.5884717E31)
            r15.P(r3)
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            boolean r5 = r1.f28960d
            if (r5 == 0) goto L59
            r5 = 1944223529(0x73e27f29, float:3.5889838E31)
            r15.P(r5)
            oi.l<java.lang.String, kotlin.Unit> r5 = r0.f36708b
            boolean r6 = r15.O(r5)
            boolean r7 = r15.O(r1)
            r6 = r6 | r7
            java.lang.Object r7 = r15.A()
            if (r6 != 0) goto L4a
            if (r7 != r3) goto L52
        L4a:
            cb.E0 r7 = new cb.E0
            r7.<init>(r5, r1)
            r15.t(r7)
        L52:
            oi.a r7 = (p308oi.a) r7
            r15.J()
        L57:
            r11 = r7
            goto L5b
        L59:
            r7 = 0
            goto L57
        L5b:
            r15.J()
            r5 = 1944228426(0x73e2924a, float:3.5901678E31)
            r15.P(r5)
            oi.l<java.lang.String, kotlin.Unit> r5 = r0.f36709c
            boolean r6 = r15.O(r5)
            java.lang.Object r7 = r15.A()
            if (r6 != 0) goto L72
            if (r7 != r3) goto L7a
        L72:
            cb.F0 r7 = new cb.F0
            r7.<init>(r5)
            r15.t(r7)
        L7a:
            r12 = r7
            oi.q r12 = (p308oi.q) r12
            r15.J()
            r17 = 0
            r18 = 36813(0x8fcd, float:5.1586E-41)
            r3 = 0
            r5 = r2
            r2 = 0
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r1.f28958b
            r6 = r3
            r3 = r1
            r1 = r5
            r5 = 0
            r7 = r6
            r6 = 0
            r8 = r7
            r7 = 0
            r9 = r8
            r8 = 0
            r10 = r9
            r9 = 0
            r13 = r10
            r10 = 0
            oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r0 = r0.f36710d
            r14 = 0
            r16 = 196608(0x30000, float:2.75506E-40)
            r19 = r13
            r13 = r0
            r0 = r19
            Sb.I4.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
        La5:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
