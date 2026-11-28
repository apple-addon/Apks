package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class J4 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19593b;

    public /* synthetic */ J4(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f19592a = r2
            r0.f19593b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f19592a
            switch(r0) {
                case 0: goto L77;
                case 1: goto L4d;
                case 2: goto L3d;
                case 3: goto L31;
                case 4: goto L15;
                default: goto L5;
            }
        L5:
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.lang.Object r2 = r2.f19593b
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r2 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r2
            r2.setTypingSpeed(r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L15:
            Sb.P1 r3 = (Sb.P1) r3
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r3, r0)
            Sb.P1 r0 = Sb.P1.Start
            if (r3 != r0) goto L22
            r3 = 1
            goto L23
        L22:
            r3 = 0
        L23:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.Object r2 = r2.f19593b
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            r2.setValue(r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L31:
            java.lang.Integer r3 = (java.lang.Integer) r3
            java.lang.Object r2 = r2.f19593b
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            r2.S()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L3d:
            U0.c r3 = (U0.c) r3
            long r0 = r3.f21743a
            J3.k r3 = p0.E.a.f67503a
            java.lang.Object r2 = r2.f19593b
            b0.m1 r2 = (p024b0.InterfaceC3024m1) r2
            r2.c(r0, r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L4d:
            Y2.c r3 = (Y2.c) r3
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 >= r1) goto L76
            Y2.f r0 = new Y2.f
            java.util.Map r3 = r3.a()
            java.util.LinkedHashMap r3 = p042bi.H.B(r3)
            r0.<init>(r3)
            Y2.c$a<java.lang.Boolean> r3 = p005a3.t.f28750a
            java.lang.Object r2 = r2.f19593b
            a3.f r2 = (p005a3.f) r2
            r2.getClass()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            java.util.LinkedHashMap r1 = r0.f26606a
            r1.get(r3)
            r1.put(r3, r2)
            r3 = r0
        L76:
            return r3
        L77:
            w1.L r3 = (p447w1.L) r3
            java.lang.String r0 = "$this$semantics"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 2
            p447w1.H.n(r3, r0)
            java.lang.Object r2 = r2.f19593b
            java.lang.String r2 = (java.lang.String) r2
            p447w1.H.p(r2, r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
