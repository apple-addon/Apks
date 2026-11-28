package Aa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f405c;

    public /* synthetic */ m(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f403a = r2
            r0.f404b = r1
            r0.f405c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            java.lang.Object r0 = r6.f405c
            java.lang.Object r1 = r6.f404b
            int r6 = r6.f403a
            switch(r6) {
                case 0: goto L98;
                case 1: goto L8a;
                case 2: goto L5e;
                case 3: goto L1d;
                default: goto L9;
            }
        L9:
            Oa.d r7 = (Oa.d) r7
            java.lang.String r6 = "selectedSort"
            kotlin.jvm.internal.l.g(r7, r6)
            oi.l r1 = (p308oi.l) r1
            r1.invoke(r7)
            oi.a r0 = (p308oi.a) r0
            r0.invoke()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L1d:
            c3.b$a r7 = (c3.b.a) r7
            int r6 = androidx.glance.appwidget.a.f31181b
            c3.b$g$a r6 = c3.b.g.w()
            androidx.glance.appwidget.a r1 = (androidx.glance.appwidget.a) r1
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getCanonicalName()
            r6.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r2 = r6.f31385b
            c3.b$g r2 = (c3.b.g) r2
            c3.b.g.r(r2, r1)
            int[] r0 = (int[]) r0
            java.util.List r0 = p042bi.n.k0(r0)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            r6.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r1 = r6.f31385b
            c3.b$g r1 = (c3.b.g) r1
            c3.b.g.s(r1, r0)
            androidx.glance.appwidget.protobuf.x r6 = r6.c()
            c3.b$g r6 = (c3.b.g) r6
            r7.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r7 = r7.f31385b
            c3.b r7 = (p049c3.b) r7
            p049c3.b.r(r7, r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L5e:
            V0.M r7 = (V0.M) r7
            java.lang.String r6 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r7, r6)
            V0.n r1 = (V0.C2548n) r1
            r7.L(r1)
            Ta.k0 r0 = (Ta.k0) r0
            Ta.b$d r6 = r0.f21327a
            kotlin.Pair r6 = r6.b()
            java.lang.Object r6 = r6.getFirst()
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            r7.r(r6)
            r6 = 1
            r7.P(r6)
            r6 = 0
            r7.v0(r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L8a:
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            Oj.d r1 = (Oj.d) r1
            android.os.Handler r6 = r1.f15191b
            J4.w r0 = (J4.RunnableC1478w) r0
            r6.removeCallbacks(r0)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L98:
            V.M r7 = (V.M) r7
            java.lang.String r6 = "$this$StackedGridScreen"
            kotlin.jvm.internal.l.g(r7, r6)
            com.apple.android.music.room2.b$c r0 = (com.apple.android.music.room2.b.c) r0
            java.lang.String r6 = r0.f48694a
            r0 = r1
            com.apple.android.music.room2.PathRoomFragment r0 = (com.apple.android.music.room2.PathRoomFragment) r0
            if (r6 != 0) goto Lb4
            android.os.Bundle r6 = r0.getArguments()
            if (r6 == 0) goto Lb6
            java.lang.String r1 = "intent_key_action_bar_title"
            java.lang.String r6 = r6.getString(r1)
        Lb4:
            r2 = r6
            goto Lb8
        Lb6:
            r6 = 0
            goto Lb4
        Lb8:
            r4 = 2
            r5 = 0
            r3 = 0
            r1 = r7
            com.apple.android.music.room2.PathRoomFragment.headers$default(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
