package K;

/* JADX INFO: renamed from: K.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1523a0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9576a;

    public /* synthetic */ C1523a0(int r1) {
            r0 = this;
            r0.f9576a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            r0 = 0
            int r6 = r6.f9576a
            switch(r6) {
                case 1: goto L81;
                case 2: goto L7c;
                case 3: goto L5c;
                case 4: goto L54;
                case 5: goto L4f;
                case 6: goto L45;
                case 7: goto L3b;
                case 8: goto L34;
                case 9: goto L2d;
                case 10: goto L25;
                default: goto L6;
            }
        L6:
            G1.b r6 = new G1.b
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.l.e(r7, r0)
            java.lang.String r7 = (java.lang.String) r7
            G1.a r0 = G1.d.f4540a
            r0.getClass()
            java.util.Locale r7 = java.util.Locale.forLanguageTag(r7)
            java.lang.String r0 = r7.toLanguageTag()
            java.lang.String r1 = "und"
            kotlin.jvm.internal.l.c(r0, r1)
            r6.<init>(r7)
            return r6
        L25:
            w1.L r7 = (p447w1.L) r7
            p447w1.H.n(r7, r0)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L2d:
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$OptionsBuilder r7 = (com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.OptionsBuilder) r7
            kotlin.Unit r6 = com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.a(r7)
            return r6
        L34:
            java.lang.String r7 = (java.lang.String) r7
            java.lang.CharSequence r6 = com.apple.android.music.listennow.ListenNowEpoxyController.f(r7)
            return r6
        L3b:
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r6 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            java.util.Objects.toString(r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L45:
            java.lang.Integer r7 = (java.lang.Integer) r7
            r7.intValue()
            java.util.HashMap<java.lang.String, java.lang.String> r6 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L4f:
            java.lang.Integer r7 = (java.lang.Integer) r7
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L54:
            java.lang.Long r7 = (java.lang.Long) r7
            r7.longValue()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L5c:
            p0.g0 r7 = (p311p0.g0) r7
            java.lang.Integer r6 = r7.d()
            if (r6 == 0) goto L7a
            int r6 = r6.intValue()
            E1.h r1 = new E1.h
            long r2 = r7.f67632f
            int r7 = p507z1.W.f86328c
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r7 = (int) r2
            int r7 = r7 - r6
            r1.<init>(r7, r0)
            goto L7b
        L7a:
            r1 = 0
        L7b:
            return r1
        L7c:
            i1.I r7 = (p173i1.I) r7
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        L81:
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.String r6 = "<destruct>"
            kotlin.jvm.internal.l.g(r7, r6)
            java.lang.Object r6 = r7.getKey()
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r7.getValue()
            java.lang.String r0 = " : "
            java.lang.StringBuilder r6 = A.e.e(r6, r0)
            boolean r0 = r7 instanceof java.lang.Object[]
            if (r0 == 0) goto La7
            java.lang.Object[] r7 = (java.lang.Object[]) r7
            java.lang.String r7 = java.util.Arrays.toString(r7)
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r7, r0)
        La7:
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            return r6
    }
}
