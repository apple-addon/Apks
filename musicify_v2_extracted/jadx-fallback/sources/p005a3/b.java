package p005a3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f28743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f28744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f28745d;

    public /* synthetic */ b(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f28742a = r4
            r0.f28743b = r1
            r0.f28744c = r2
            r0.f28745d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            java.lang.Object r0 = r5.f28744c
            java.lang.Object r1 = r5.f28743b
            java.lang.Object r2 = r5.f28745d
            int r5 = r5.f28742a
            switch(r5) {
                case 0: goto L21;
                default: goto Lb;
            }
        Lb:
            java.lang.String r6 = (java.lang.String) r6
            java.util.HashMap<java.lang.String, java.lang.String> r5 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            java.lang.Object r5 = r2.getValue()
            java.lang.String r5 = (java.lang.String) r5
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment) r1
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.w1(r1, r6, r5, r0)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L21:
            c3.b$a r6 = (c3.b.a) r6
            int r5 = androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver.f31208a
            c3.b$f$a r5 = c3.b.f.x()
            r5.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r3 = r5.f31385b
            c3.b$f r3 = (c3.b.f) r3
            java.lang.String r1 = (java.lang.String) r1
            c3.b.f.r(r3, r1)
            Z2.i r0 = (Z2.C2758i) r0
            r5.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r1 = r5.f31385b
            c3.b$f r1 = (c3.b.f) r1
            int r0 = r0.f27770a
            c3.b.f.s(r1, r0)
            Y2.f r2 = (Y2.f) r2
            java.util.LinkedHashMap r0 = r2.f26606a
            java.util.Map r0 = java.util.Collections.unmodifiableMap(r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.size()
            r1.<init>(r2)
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L5c:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L7d
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            Y2.c$a r3 = (Y2.c.a) r3
            java.lang.Object r2 = r2.getValue()
            java.lang.String r3 = r3.f26603a
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r3, r2)
            r1.add(r4)
            goto L5c
        L7d:
            r0 = 0
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.Object[] r1 = r1.toArray(r2)
            kotlin.Pair[] r1 = (kotlin.Pair[]) r1
            int r2 = r1.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            kotlin.Pair[] r1 = (kotlin.Pair[]) r1
            android.os.Bundle r1 = p352r2.c.a(r1)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "ActionCallbackBroadcastReceiver:parameters"
            r2.<init>(r3, r1)
            kotlin.Pair[] r1 = new kotlin.Pair[]{r2}
            android.os.Bundle r1 = p352r2.c.a(r1)
            android.os.Parcel r2 = android.os.Parcel.obtain()
            r1.writeToParcel(r2, r0)
            byte[] r1 = r2.marshall()
            r2.recycle()
            androidx.glance.appwidget.protobuf.i$f r2 = androidx.glance.appwidget.protobuf.AbstractC2886i.f31288b
            int r2 = r1.length
            androidx.glance.appwidget.protobuf.i$f r0 = androidx.glance.appwidget.protobuf.AbstractC2886i.f(r1, r0, r2)
            r5.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r1 = r5.f31385b
            c3.b$f r1 = (c3.b.f) r1
            c3.b.f.t(r1, r0)
            androidx.glance.appwidget.protobuf.x r5 = r5.c()
            c3.b$f r5 = (c3.b.f) r5
            r6.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r6 = r6.f31385b
            c3.b r6 = (p049c3.b) r6
            p049c3.b.v(r6, r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
