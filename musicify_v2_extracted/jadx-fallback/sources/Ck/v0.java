package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2428a;

    public /* synthetic */ v0(int r1) {
            r0 = this;
            r0.f2428a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r5 = this;
            r0 = 0
            int r5 = r5.f2428a
            switch(r5) {
                case 0: goto L74;
                case 1: goto L6f;
                case 2: goto L69;
                case 3: goto L64;
                case 4: goto L61;
                case 5: goto L5e;
                case 6: goto L55;
                case 7: goto L45;
                case 8: goto L40;
                case 9: goto L27;
                default: goto L6;
            }
        L6:
            java.lang.Object r5 = p335q5.d.f69373d     // Catch: java.lang.Throwable -> L26
            java.lang.Object r5 = r5.getValue()     // Catch: java.lang.Throwable -> L26
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch: java.lang.Throwable -> L26
            if (r5 == 0) goto L26
            java.lang.Class r5 = r5.getReturnType()     // Catch: java.lang.Throwable -> L26
            if (r5 == 0) goto L26
            java.lang.String r1 = "beginTransaction"
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> L26
            java.lang.Class<android.database.sqlite.SQLiteTransactionListener> r3 = android.database.sqlite.SQLiteTransactionListener.class
            java.lang.Class<android.os.CancellationSignal> r4 = android.os.CancellationSignal.class
            java.lang.Class[] r2 = new java.lang.Class[]{r2, r3, r2, r4}     // Catch: java.lang.Throwable -> L26
            java.lang.reflect.Method r0 = r5.getDeclaredMethod(r1, r2)     // Catch: java.lang.Throwable -> L26
        L26:
            return r0
        L27:
            ja.L0 r5 = p202ja.L0.f60507a
            ja.E0 r5 = p202ja.L0.a()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r1 = p202ja.L0.f60509c
            Qj.g r5 = r5.c(r1, r0)
            Uj.d r0 = p202ja.L0.f60508b
            E5.c r1 = Qj.u0.a.f16218a
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            Qj.l0 r5 = com.apple.android.music.library3.Q0.E(r5, r0, r1, r2)
            return r5
        L40:
            z0.C0 r5 = C4.f.h(r0)
            return r5
        L45:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r5 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            ai.t r5 = p202ja.C5107c.f60728X
            java.lang.Object r5 = r5.getValue()
            Qj.x0 r5 = (Qj.x0) r5
            r1 = 3
            androidx.lifecycle.CoroutineLiveData r5 = androidx.lifecycle.C2916n.b(r5, r0, r1)
            return r5
        L55:
            int r5 = com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.f43438f
            com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$a r5 = com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a.SEND_EMAIL
            z0.C0 r5 = C4.f.h(r5)
            return r5
        L5e:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            return r5
        L61:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L64:
            kotlin.Unit r5 = com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.D()
            return r5
        L69:
            java.lang.String r5 = "LocalAppleColors"
            Rb.n.a(r5)
            throw r0
        L6f:
            w9.a r5 = E.a.h()
            return r5
        L74:
            Ck.u0$b r5 = Ck.u0.b.f2418e
            r5 = 0
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            return r5
    }
}
