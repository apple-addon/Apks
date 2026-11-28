package p453w7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S implements p308oi.q<java.lang.String, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f80410a;

    public S(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.<init>()
            r0.f80410a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(java.lang.String r18, p506z0.InterfaceC6988n r19, java.lang.Integer r20) {
            r17 = this;
            r1 = r18
            java.lang.String r1 = (java.lang.String) r1
            r14 = r19
            z0.n r14 = (p506z0.InterfaceC6988n) r14
            r0 = r20
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            java.lang.String r2 = "title"
            kotlin.jvm.internal.l.g(r1, r2)
            r2 = r0 & 6
            if (r2 != 0) goto L23
            boolean r2 = r14.O(r1)
            if (r2 == 0) goto L21
            r2 = 4
            goto L22
        L21:
            r2 = 2
        L22:
            r0 = r0 | r2
        L23:
            r2 = r0 & 19
            r3 = 18
            if (r2 != r3) goto L34
            boolean r2 = r14.j()
            if (r2 != 0) goto L30
            goto L34
        L30:
            r14.I()
            goto L76
        L34:
            z0.E1 r2 = Rb.n.f17009d
            java.lang.Object r3 = r14.y(r2)
            bc.a r3 = (p036bc.a) r3
            long r5 = r3.l
            z0.E1 r3 = Rb.n.f17010e
            java.lang.Object r3 = r14.y(r3)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.f35713q
            z1.X r3 = r3.d(r14)
            r4 = r17
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.f80410a
            boolean r12 = r4.isExplicit()
            java.lang.Object r2 = r14.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r7 = r2.l
            r2 = 1058642330(0x3f19999a, float:0.6)
            long r9 = V0.C2558y.b(r7, r2)
            int r0 = r0 << 3
            r0 = r0 & 112(0x70, float:1.57E-43)
            r15 = r0 | 3072(0xc00, float:4.305E-42)
            r7 = 0
            r16 = 1361(0x551, float:1.907E-42)
            r0 = 0
            r2 = r3
            r3 = 1
            r4 = 0
            r11 = 0
            r13 = 0
            Xb.f.a(r0, r1, r2, r3, r4, r5, r7, r9, r11, r12, r13, r14, r15, r16)
        L76:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
