package Aa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f402c;

    public /* synthetic */ l(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f400a = r2
            r0.f401b = r1
            r0.f402c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            java.lang.Object r0 = r3.f402c
            java.lang.Object r1 = r3.f401b
            int r3 = r3.f400a
            switch(r3) {
                case 0: goto Lc5;
                case 1: goto L5c;
                case 2: goto L1b;
                default: goto L9;
            }
        L9:
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.intValue()
            oi.l r1 = (p308oi.l) r1
            r1.invoke(r4)
            oi.a r0 = (p308oi.a) r0
            r0.invoke()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L1b:
            c3.b$a r4 = (c3.b.a) r4
            int r3 = androidx.glance.appwidget.a.f31181b
            c3.b$b$a r3 = p049c3.b.C0445b.w()
            androidx.glance.appwidget.a r1 = (androidx.glance.appwidget.a) r1
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getCanonicalName()
            r3.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r2 = r3.f31385b
            c3.b$b r2 = (p049c3.b.C0445b) r2
            p049c3.b.C0445b.r(r2, r1)
            int[] r0 = (int[]) r0
            java.util.List r0 = p042bi.n.k0(r0)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            r3.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r1 = r3.f31385b
            c3.b$b r1 = (p049c3.b.C0445b) r1
            p049c3.b.C0445b.s(r1, r0)
            androidx.glance.appwidget.protobuf.x r3 = r3.c()
            c3.b$b r3 = (p049c3.b.C0445b) r3
            r4.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r4 = r4.f31385b
            c3.b r4 = (p049c3.b) r4
            p049c3.b.t(r4, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L5c:
            X0.g r4 = (X0.g) r4
            java.lang.String r3 = "$this$colorBlob"
            kotlin.jvm.internal.l.g(r4, r3)
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r3 = r1.getSecond()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            r2 = -1098907648(0xffffffffbe800000, float:-0.25)
            float r3 = r3 * r2
            java.lang.Object r1 = r1.getSecond()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            Ta.f r0 = (Ta.C2381f) r0
            Ta.b r2 = r0.f21290c
            kotlin.Pair r2 = r2.b()
            java.lang.Object r2 = r2.getSecond()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            float r2 = -r2
            float r1 = r1 * r2
            float r1 = r1 + r3
            r3 = 0
            r4.a(r3, r1)
            Ta.b r3 = r0.f21289b
            kotlin.Pair r0 = r3.b()
            java.lang.Object r0 = r0.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r1 = 1040355164(0x3e028f5c, float:0.1275)
            float r0 = r0 * r1
            kotlin.Pair r3 = r3.b()
            java.lang.Object r3 = r3.getSecond()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            r1 = 1051931443(0x3eb33333, float:0.35)
            float r3 = r3 * r1
            long r1 = r4.t()
            r4.b(r0, r3, r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        Lc5:
            V.M r4 = (V.M) r4
            java.lang.String r3 = "$this$StackedGridScreen"
            kotlin.jvm.internal.l.g(r4, r3)
            com.apple.android.music.room2.b$c r0 = (com.apple.android.music.room2.b.c) r0
            java.lang.String r3 = r0.f48695b
            com.apple.android.music.room2.PathRoomFragment r1 = (com.apple.android.music.room2.PathRoomFragment) r1
            java.lang.String r0 = r0.f48696c
            r1.headers(r4, r3, r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
