package p263mc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.widget.WidgetHelper$refreshPlaybackInfo$1", f = "WidgetHelper.kt", l = {566}, m = "invokeSuspend")
public final class S extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ mc.O.d f65329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f65330c;

    public S(mc.O.d r1, android.content.Context r2, kotlin.coroutines.Continuation<? super p263mc.S> r3) {
            r0 = this;
            r0.f65329b = r1
            r0.f65330c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            mc.S r2 = new mc.S
            mc.O$d r0 = r1.f65329b
            android.content.Context r1 = r1.f65330c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            mc.S r0 = (p263mc.S) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f65328a
            mc.O$d r2 = r12.f65329b
            android.content.Context r4 = r12.f65330c
            r10 = 0
            r11 = 1
            if (r1 == 0) goto L1a
            if (r1 != r11) goto L12
            p020ai.r.b(r13)
            goto L3d
        L12:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L1a:
            p020ai.r.b(r13)
            java.lang.String r13 = r2.f65288e
            if (r13 == 0) goto L91
            boolean r13 = Gj.A.Q(r13)
            if (r13 == 0) goto L29
            goto L91
        L29:
            mc.O r3 = p263mc.O.f65263a
            int r13 = p263mc.O.f65267e
            float r5 = (float) r13
            java.lang.String r6 = r2.f65288e
            r12.f65328a = r11
            r7 = 0
            r9 = 24
            r8 = r12
            java.lang.Object r13 = p263mc.O.n(r3, r4, r5, r6, r7, r8, r9)
            if (r13 != r0) goto L3d
            return r0
        L3d:
            r3 = r13
            android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3
            r2.f65290g = r3
            if (r3 == 0) goto L68
            r12 = 1143111680(0x44228000, float:650.0)
            float r12 = com.apple.android.music.utils.f1.b(r12, r4)
            int r12 = (int) r12
            r6 = 0
            r5 = r12
            r8 = r4
            r4 = r12
            android.graphics.Bitmap r12 = com.apple.android.music.player.LyricsBackgroundLayerView.b(r3, r4, r5, r6, r8)
            r4 = r8
            r13 = 1119092736(0x42b40000, float:90.0)
            float r13 = com.apple.android.music.utils.f1.b(r13, r4)
            int r13 = (int) r13
            kotlin.jvm.internal.l.d(r12)
            android.graphics.Bitmap r13 = android.graphics.Bitmap.createScaledBitmap(r12, r13, r13, r11)
            r12.recycle()
            goto L69
        L68:
            r13 = r10
        L69:
            if (r13 == 0) goto L8a
            V4.b$b r12 = new V4.b$b
            r12.<init>(r13)
            V4.b r12 = r12.a()
            r0 = -1
            V4.b$d r12 = r12.f23474d
            if (r12 == 0) goto L7c
            int r12 = r12.f23484d
            goto L7d
        L7c:
            r12 = r0
        L7d:
            if (r12 != r0) goto L8d
            int r12 = r13.getHeight()
            int r12 = r12 / 2
            int r12 = r13.getPixel(r12, r12)
            goto L8d
        L8a:
            r12 = -12303292(0xffffffffff444444, float:-2.6088314E38)
        L8d:
            r2.f65289f = r12
            r2.f65291h = r13
        L91:
            Qj.y0 r12 = p263mc.O.f65272j
            r12.getClass()
            r12.j(r10, r2)
            mc.O r12 = p263mc.O.f65263a
            boolean r13 = r2.f65292i
            r12.getClass()
            android.os.Handler r12 = p263mc.O.f65277p
            if (r13 == 0) goto Lb4
            Qj.y0 r13 = p263mc.O.l
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r13.getClass()
            r13.j(r10, r0)
            if (r12 == 0) goto Lc1
            r12.removeCallbacksAndMessages(r10)
            goto Lc1
        Lb4:
            if (r12 == 0) goto Lc1
            mc.N r13 = new mc.N
            r13.<init>()
            r0 = 480000(0x75300, double:2.371515E-318)
            r12.postDelayed(r13, r0)
        Lc1:
            p263mc.O.l()
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
