package V;

/* JADX INFO: renamed from: V.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2528t implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f23161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f23162c;

    public /* synthetic */ C2528t(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f23160a = r2
            r0.f23161b = r1
            r0.f23162c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r15 = this;
            int r0 = r15.f23160a
            switch(r0) {
                case 0: goto Lfc;
                case 1: goto Lda;
                case 2: goto L48;
                case 3: goto L38;
                case 4: goto L17;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r15.f23162c
            com.apple.android.music.mediaapi.models.MusicSummaries r0 = (com.apple.android.music.mediaapi.models.MusicSummaries) r0
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.unwrapEntity()
            java.lang.Object r15 = r15.f23161b
            oi.l r15 = (p308oi.l) r15
            r15.invoke(r0)
            kotlin.Unit r15 = kotlin.Unit.f62964a
            return r15
        L17:
            java.lang.Object r0 = r15.f23161b
            sa.l r0 = (p381sa.l) r0
            wc.b r0 = r0.f75538d
            if (r0 == 0) goto L31
            java.lang.Object r15 = r15.f23162c
            pa.a r15 = (p320pa.a) r15
            java.lang.String r1 = r15.f68195a
            java.lang.String r2 = r15.f68198d
            java.lang.String r3 = r15.f68196b
            java.lang.String r15 = r15.f68197c
            r0.b(r1, r3, r15, r2)
            kotlin.Unit r15 = kotlin.Unit.f62964a
            return r15
        L31:
            java.lang.String r15 = "groupActivities"
            kotlin.jvm.internal.l.m(r15)
            r15 = 0
            throw r15
        L38:
            java.lang.Object r0 = r15.f23161b
            la.d r0 = (p242la.C5328d) r0
            Gj.l r0 = r0.f63896e
            java.lang.Object r15 = r15.f23162c
            com.apple.android.music.mediaapi.models.MediaEntity r15 = (com.apple.android.music.mediaapi.models.MediaEntity) r15
            r0.invoke(r15)
            kotlin.Unit r15 = kotlin.Unit.f62964a
            return r15
        L48:
            java.lang.Object r0 = r15.f23161b
            l0.m1 r0 = (p233l0.m1) r0
            r0.getClass()
            k0.e r1 = r0.f63325a
            k0.b r1 = r1.b()
            z0.C0 r0 = r0.f63329e
            java.lang.Object r0 = r0.getValue()
            l0.G0 r0 = (p233l0.G0) r0
            l0.D0 r2 = new l0.D0
            r2.<init>()
            r3 = 30
            int[] r3 = new int[r3]
            r2.f63026a = r3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r4 = 0
            r5 = r4
            r6 = r5
        L70:
            java.lang.CharSequence r7 = r1.f61738c
            int r7 = r7.length()
            if (r4 >= r7) goto La2
            int r7 = java.lang.Character.codePointAt(r1, r4)
            java.lang.Object r8 = r15.f23162c
            l0.o r8 = (p233l0.InterfaceC5296o) r8
            int r8 = r8.a(r6, r7)
            int r9 = java.lang.Character.charCount(r7)
            if (r8 == r7) goto L9b
            int r5 = java.lang.Character.charCount(r8)
            int r7 = r3.length()
            int r10 = r3.length()
            int r10 = r10 + r9
            r2.c(r7, r10, r5)
            r5 = 1
        L9b:
            r3.appendCodePoint(r8)
            int r4 = r4 + r9
            int r6 = r6 + 1
            goto L70
        La2:
            java.lang.String r15 = r3.toString()
            java.lang.String r3 = "toString(...)"
            kotlin.jvm.internal.l.f(r15, r3)
            if (r5 == 0) goto Laf
            r7 = r15
            goto Lb0
        Laf:
            r7 = r1
        Lb0:
            r15 = 0
            if (r7 != r1) goto Lb4
            goto Ld9
        Lb4:
            long r3 = r1.f61739d
            long r8 = l0.m1.a.a(r3, r2, r0)
            z1.W r1 = r1.f61740e
            if (r1 == 0) goto Lc9
            long r3 = r1.f86329a
            long r0 = l0.m1.a.a(r3, r2, r0)
            z1.W r15 = new z1.W
            r15.<init>(r0)
        Lc9:
            r10 = r15
            k0.b r6 = new k0.b
            r11 = 0
            r14 = 56
            r12 = 0
            r13 = 0
            r6.<init>(r7, r8, r10, r11, r12, r13, r14)
            l0.m1$b r15 = new l0.m1$b
            r15.<init>(r6, r2)
        Ld9:
            return r15
        Lda:
            bi.z r0 = p042bi.z.f36260a
            java.lang.Object r1 = r15.f23162c
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r1.setValue(r0)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DELETE
            r10 = 0
            r11 = 0
            java.lang.Object r15 = r15.f23161b
            r2 = r15
            N8.q r2 = (N8.q) r2
            java.lang.String r5 = "Clear"
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r12 = 992(0x3e0, float:1.39E-42)
            com.apple.android.music.metrics.c.h(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            kotlin.Unit r15 = kotlin.Unit.f62964a
            return r15
        Lfc:
            java.lang.Object r0 = r15.f23161b
            z0.M r0 = (p506z0.M) r0
            java.lang.Object r0 = r0.getValue()
            V.m r0 = (V.C2522m) r0
            W.z0 r1 = new W.z0
            java.lang.Object r15 = r15.f23162c
            V.Z r15 = (V.Z) r15
            V.N r2 = r15.f23083d
            W.a0 r2 = r2.f23047e
            java.lang.Object r2 = r2.getValue()
            ui.f r2 = (p425ui.f) r2
            r1.<init>(r2, r0)
            V.r r2 = new V.r
            r2.<init>(r15, r0, r1)
            return r2
    }
}
