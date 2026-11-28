package androidx.navigation.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f32433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f32434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f32435d;

    public /* synthetic */ f(O4.C1808s r1, O4.C1812w.a r2, androidx.navigation.fragment.FragmentNavigator r3, androidx.fragment.app.ComponentCallbacksC2867o r4) {
            r0 = this;
            r1 = 0
            r0.f32432a = r1
            r0.<init>()
            r0.f32433b = r2
            r0.f32434c = r3
            r0.f32435d = r4
            return
    }

    public /* synthetic */ f(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f32432a = r4
            r0.f32433b = r1
            r0.f32434c = r2
            r0.f32435d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r20 = this;
            r0 = r20
            int r1 = r0.f32432a
            switch(r1) {
                case 0: goto L6a;
                case 1: goto L48;
                default: goto L7;
            }
        L7:
            java.lang.Object r1 = r0.f32434c
            com.apple.android.music.concerts.l r1 = (com.apple.android.music.concerts.l) r1
            com.apple.android.music.concerts.l$c r1 = (com.apple.android.music.concerts.l.c) r1
            java.lang.String r2 = r1.f42880a
            if (r2 != 0) goto L17
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r1.f42884e
            java.lang.String r2 = r2.getTitle()
        L17:
            r4 = r2
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r1.f42885f
            java.lang.String r8 = r2.getTitle()
            java.time.LocalDateTime r6 = r1.f42882c
            java.time.ZoneId r7 = r1.f42883d
            java.time.LocalDateTime r5 = r1.f42881b
            java.lang.Object r1 = r0.f32433b
            r3 = r1
            oi.s r3 = (p308oi.s) r3
            r3.k(r4, r5, r6, r7, r8)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r10 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r11 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.Object r0 = r0.f32435d
            r9 = r0
            N8.q r9 = (N8.q) r9
            r17 = 0
            r18 = 0
            java.lang.String r12 = "ConcertDate"
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r19 = 1008(0x3f0, float:1.413E-42)
            com.apple.android.music.metrics.c.h(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L48:
            com.apple.android.music.player2.v$c r1 = new com.apple.android.music.player2.v$c
            java.lang.Object r2 = r0.f32434c
            w0.n4 r2 = (p446w0.C6461n4) r2
            r3 = 0
            r1.<init>(r2, r3)
            r4 = 3
            java.lang.Object r5 = r0.f32433b
            Nj.G r5 = (Nj.G) r5
            Nj.J0 r1 = Nj.C1699g.c(r5, r3, r3, r1, r4)
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.d r3 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.d
            java.lang.Object r0 = r0.f32435d
            com.apple.android.music.player2.FullScreenVideoViewModel r0 = (com.apple.android.music.player2.FullScreenVideoViewModel) r0
            r4 = 2
            r3.<init>(r2, r4, r0)
            Nj.a0 r0 = r1.G(r3)
            return r0
        L6a:
            java.lang.Object r1 = r0.f32433b
            O4.w$a r1 = (O4.C1812w.a) r1
            Qj.l0 r2 = r1.f14703f
            Qj.j0 r2 = r2.f16135a
            java.lang.Object r2 = r2.getValue()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L7c:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto La3
            java.lang.Object r3 = r2.next()
            O4.s r3 = (O4.C1808s) r3
            java.lang.Object r4 = r0.f32434c
            androidx.navigation.fragment.FragmentNavigator r4 = (androidx.navigation.fragment.FragmentNavigator) r4
            r4.getClass()
            boolean r4 = androidx.navigation.fragment.FragmentNavigator.n()
            if (r4 == 0) goto L9f
            java.util.Objects.toString(r3)
            java.lang.Object r4 = r0.f32435d
            androidx.fragment.app.o r4 = (androidx.fragment.app.ComponentCallbacksC2867o) r4
            java.util.Objects.toString(r4)
        L9f:
            r1.b(r3)
            goto L7c
        La3:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
