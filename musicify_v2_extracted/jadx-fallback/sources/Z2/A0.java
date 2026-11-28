package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.LayoutConfiguration$save$2", f = "WidgetLayout.kt", l = {}, m = "invokeSuspend", v = 1)
public final class A0 extends p150gi.i implements p308oi.p<p049c3.f, kotlin.coroutines.Continuation<? super p049c3.f>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f27622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Z2.C2792z0 f27623b;

    public A0(Z2.C2792z0 r1, kotlin.coroutines.Continuation<? super Z2.A0> r2) {
            r0 = this;
            r0.f27623b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            Z2.A0 r0 = new Z2.A0
            Z2.z0 r1 = r1.f27623b
            r0.<init>(r1, r3)
            r0.f27622a = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(p049c3.f r1, kotlin.coroutines.Continuation<? super p049c3.f> r2) {
            r0 = this;
            c3.f r1 = (p049c3.f) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Z2.A0 r0 = (Z2.A0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f27622a
            c3.f r6 = (p049c3.f) r6
            androidx.glance.appwidget.protobuf.x$f r0 = androidx.glance.appwidget.protobuf.AbstractC2900x.f.NEW_BUILDER
            java.lang.Object r0 = r6.i(r0)
            androidx.glance.appwidget.protobuf.x$a r0 = (androidx.glance.appwidget.protobuf.AbstractC2900x.a) r0
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r1 = r0.f31384a
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L1a
            goto L22
        L1a:
            r0.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r1 = r0.f31385b
            androidx.glance.appwidget.protobuf.AbstractC2900x.a.g(r1, r6)
        L22:
            c3.f$a r0 = (c3.f.a) r0
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r6 = r0.f31385b
            c3.f r6 = (p049c3.f) r6
            int r6 = r6.w()
            r0.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r1 = r0.f31385b
            c3.f r1 = (p049c3.f) r1
            p049c3.f.t(r1, r6)
            r0.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r6 = r0.f31385b
            c3.f r6 = (p049c3.f) r6
            p049c3.f.s(r6)
            Z2.z0 r5 = r5.f27623b
            java.util.LinkedHashMap r6 = r5.f27937b
            java.util.Set r6 = r6.entrySet()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L4e:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto La0
            java.lang.Object r1 = r6.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            c3.h r2 = (p049c3.h) r2
            java.lang.Object r1 = r1.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r1)
            java.util.LinkedHashSet r4 = r5.f27940e
            boolean r3 = r4.contains(r3)
            if (r3 == 0) goto L4e
            c3.g$a r3 = p049c3.g.v()
            r3.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r4 = r3.f31385b
            c3.g r4 = (p049c3.g) r4
            p049c3.g.r(r4, r2)
            r3.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r2 = r3.f31385b
            c3.g r2 = (p049c3.g) r2
            p049c3.g.s(r2, r1)
            r0.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r1 = r0.f31385b
            c3.f r1 = (p049c3.f) r1
            androidx.glance.appwidget.protobuf.x r2 = r3.c()
            c3.g r2 = (p049c3.g) r2
            p049c3.f.r(r1, r2)
            goto L4e
        La0:
            androidx.glance.appwidget.protobuf.x r5 = r0.c()
            return r5
    }
}
