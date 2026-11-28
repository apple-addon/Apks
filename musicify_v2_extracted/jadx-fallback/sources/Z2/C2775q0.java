package Z2;

/* JADX INFO: renamed from: Z2.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2775q0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f27871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f27872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ android.os.Parcelable f27873d;

    public /* synthetic */ C2775q0(java.lang.Object r1, int r2, android.os.Parcelable r3, int r4) {
            r0 = this;
            r0.f27870a = r4
            r0.f27872c = r1
            r0.f27871b = r2
            r0.f27873d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f27871b
            java.lang.Object r1 = r4.f27872c
            android.os.Parcelable r2 = r4.f27873d
            int r4 = r4.f27870a
            switch(r4) {
                case 0: goto L23;
                default: goto Lb;
            }
        Lb:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            r5.getClass()
            z0.C0 r2 = (p506z0.C0) r2
            r2.setValue(r5)
            q7.k r1 = (p337q7.k) r1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            oi.p<java.lang.Integer, java.lang.Boolean, kotlin.Unit> r0 = r1.f69515f
            r0.invoke(r4, r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L23:
            c3.b$a r5 = (c3.b.a) r5
            int r4 = androidx.glance.appwidget.a.f31181b
            c3.b$e$a r4 = c3.b.e.y()
            androidx.glance.appwidget.a r1 = (androidx.glance.appwidget.a) r1
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getCanonicalName()
            r4.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r3 = r4.f31385b
            c3.b$e r3 = (c3.b.e) r3
            c3.b.e.r(r3, r1)
            r4.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r1 = r4.f31385b
            c3.b$e r1 = (c3.b.e) r1
            c3.b.e.s(r1, r0)
            android.os.Parcel r0 = android.os.Parcel.obtain()
            android.os.Bundle r2 = (android.os.Bundle) r2
            r1 = 0
            r2.writeToParcel(r0, r1)
            byte[] r2 = r0.marshall()
            r0.recycle()
            androidx.glance.appwidget.protobuf.i$f r0 = androidx.glance.appwidget.protobuf.AbstractC2886i.f31288b
            int r0 = r2.length
            androidx.glance.appwidget.protobuf.i$f r0 = androidx.glance.appwidget.protobuf.AbstractC2886i.f(r2, r1, r0)
            r4.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r1 = r4.f31385b
            c3.b$e r1 = (c3.b.e) r1
            c3.b.e.t(r1, r0)
            androidx.glance.appwidget.protobuf.x r4 = r4.c()
            c3.b$e r4 = (c3.b.e) r4
            r5.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r5 = r5.f31385b
            c3.b r5 = (p049c3.b) r5
            p049c3.b.s(r5, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
