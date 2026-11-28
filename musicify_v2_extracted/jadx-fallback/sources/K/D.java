package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9435a;

    public /* synthetic */ D(int r1) {
            r0 = this;
            r0.f9435a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            int r6 = r6.f9435a
            switch(r6) {
                case 0: goto Lac;
                case 1: goto La2;
                case 2: goto L95;
                case 3: goto L90;
                case 4: goto L89;
                case 5: goto L82;
                case 6: goto L73;
                case 7: goto L58;
                case 8: goto L50;
                case 9: goto L46;
                default: goto L5;
            }
        L5:
            java.lang.String r6 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>"
            kotlin.jvm.internal.l.e(r7, r6)
            java.util.List r7 = (java.util.List) r7
            java.util.ArrayList r6 = new java.util.ArrayList
            int r0 = r7.size()
            r6.<init>(r0)
            r0 = r7
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r1 = 0
        L1d:
            if (r1 >= r0) goto L45
            java.lang.Object r2 = r7.get(r1)
            L0.u r3 = p507z1.H.f86249c
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            boolean r4 = kotlin.jvm.internal.l.c(r2, r4)
            r5 = 0
            if (r4 == 0) goto L2f
            goto L3c
        L2f:
            if (r2 == 0) goto L3c
            java.lang.Object r3 = r3.f11357b
            oi.l r3 = (p308oi.l) r3
            java.lang.Object r2 = r3.invoke(r2)
            r5 = r2
            z1.c$d r5 = (p507z1.C7015c.d) r5
        L3c:
            kotlin.jvm.internal.l.d(r5)
            r6.add(r5)
            int r1 = r1 + 1
            goto L1d
        L45:
            return r6
        L46:
            w1.L r7 = (p447w1.L) r7
            java.lang.String r6 = "$this$semantics"
            kotlin.jvm.internal.l.g(r7, r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L50:
            w1.L r7 = (p447w1.L) r7
            p447w1.H.f(r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L58:
            o5.a r7 = (p295o5.a) r7
            java.lang.String r6 = "_connection"
            kotlin.jvm.internal.l.g(r7, r6)
            java.lang.String r6 = "DELETE FROM cachedaudioanalysis"
            o5.c r6 = r7.J0(r6)
            r6.H0()     // Catch: java.lang.Throwable -> L6e
            r6.close()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L6e:
            r7 = move-exception
            r6.close()
            throw r7
        L73:
            V0.M r7 = (V0.M) r7
            java.lang.String r6 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r7, r6)
            r6 = 15
            r7.e(r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L82:
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r7 = (com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor) r7
            com.apple.mediaservices.amskit.accounts.MediaAccount r6 = com.apple.mediaservices.amskit.privacy.SyncPrivacyTask.a(r7)
            return r6
        L89:
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            kotlin.Unit r6 = com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider.d(r7)
            return r6
        L90:
            X2.s$b r7 = (X2.s.b) r7
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        L95:
            w1.L r7 = (p447w1.L) r7
            java.lang.String r6 = "$this$semantics"
            kotlin.jvm.internal.l.g(r7, r6)
            p447w1.H.c(r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        La2:
            w1.L r7 = (p447w1.L) r7
            java.lang.String r6 = "$this$semantics"
            kotlin.jvm.internal.l.g(r7, r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        Lac:
            X0.c r7 = (X0.c) r7
            r7.Z1()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
