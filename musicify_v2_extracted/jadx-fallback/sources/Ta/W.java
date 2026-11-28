package Ta;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class W implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f21246c;

    public /* synthetic */ W(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f21244a = r2
            r0.f21246c = r3
            r0.f21245b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r12) {
            r11 = this;
            int r0 = r11.f21244a
            switch(r0) {
                case 0: goto L4c;
                default: goto L5;
            }
        L5:
            I.X$b r12 = (I.X.b) r12
            java.lang.String r0 = "$this$keyframes"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.Object r0 = r11.f21246c
            com.apple.android.music.common.views.Z r0 = (com.apple.android.music.common.views.Z) r0
            com.apple.android.music.common.EmojiModel r1 = r0.f42545k
            int r1 = r1.getMDurationMillis()
            r12.f6689a = r1
            com.apple.android.music.common.EmojiModel r0 = r0.f42545k
            java.util.List r0 = r0.getMDelayMillis()
            int r11 = r11.f21245b
            java.lang.Object r11 = r0.get(r11)
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            r12.f6690b = r11
            r11 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r0 = java.lang.Float.valueOf(r11)
            r1 = 0
            r12.b(r1, r0)
            java.lang.Float r11 = java.lang.Float.valueOf(r11)
            r0 = 620(0x26c, float:8.69E-43)
            r12.b(r0, r11)
            r11 = 0
            java.lang.Float r11 = java.lang.Float.valueOf(r11)
            r0 = 920(0x398, float:1.289E-42)
            r12.b(r0, r11)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L4c:
            r0 = r12
            X0.c r0 = (X0.c) r0
            java.lang.String r12 = "$this$onDrawWithContent"
            kotlin.jvm.internal.l.g(r0, r12)
            java.lang.Object r12 = r11.f21246c
            Ta.h r12 = (Ta.AbstractC2383h) r12
            boolean r1 = r12 instanceof Ta.AbstractC2383h.a
            int r8 = r11.f21245b
            if (r1 == 0) goto L70
            Ta.h$a r12 = (Ta.AbstractC2383h.a) r12
            r7 = 0
            r9 = r8
            r8 = 0
            V0.v r1 = r12.f21302a
            r2 = 0
            r4 = 0
            r6 = 0
            r10 = 62
            X0.e.J1(r0, r1, r2, r4, r6, r7, r8, r9, r10)
            goto L84
        L70:
            r9 = r8
            boolean r11 = r12 instanceof Ta.AbstractC2383h.b
            if (r11 == 0) goto L87
            Ta.h$b r12 = (Ta.AbstractC2383h.b) r12
            r5 = 0
            r7 = 0
            long r1 = r12.f21303a
            r3 = 0
            r8 = r9
            r9 = 62
            X0.e.u1(r0, r1, r3, r5, r7, r8, r9)
        L84:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L87:
            ai.n r11 = new ai.n
            r11.<init>()
            throw r11
    }
}
