package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12997a;

    public /* synthetic */ U(int r1) {
            r0 = this;
            r0.f12997a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ U(androidx.work.impl.WorkDatabase_Impl r1) {
            r0 = this;
            r1 = 0
            r0.f12997a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            int r4 = r4.f12997a
            switch(r4) {
                case 0: goto Laa;
                case 1: goto La6;
                case 2: goto L9e;
                case 3: goto L5f;
                case 4: goto L5a;
                case 5: goto L29;
                case 6: goto La;
                default: goto L5;
            }
        L5:
            androidx.lifecycle.MutableLiveData r4 = com.apple.android.music.room.viewmodel.PidRoomViewModel.c()
            return r4
        La:
            ja.L0 r4 = p202ja.L0.f60507a
            ja.E0 r4 = p202ja.L0.a()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r1 = p202ja.L0.f60515i
            Qj.g r4 = r4.c(r1, r0)
            Uj.d r0 = p202ja.L0.f60508b
            E5.c r1 = Qj.u0.a.f16218a
            boolean r2 = p202ja.L0.f()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            Qj.l0 r4 = com.apple.android.music.library3.Q0.E(r4, r0, r1, r2)
            return r4
        L29:
            com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r4 = r4.getResources()
            r0 = 2130903064(0x7f030018, float:1.7412935E38)
            int[] r4 = r4.getIntArray(r0)
            java.lang.String r0 = "getIntArray(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2130903063(0x7f030017, float:1.7412933E38)
            int[] r1 = r1.getIntArray(r2)
            kotlin.jvm.internal.l.f(r1, r0)
            Sb.d3 r0 = com.apple.android.music.utils.i1.f51304e
            java.lang.Object r4 = r0.invoke(r4, r1)
            java.util.NavigableMap r4 = (java.util.NavigableMap) r4
            return r4
        L5a:
            w9.a r4 = com.apple.android.music.connect.activity.ReportConcernViewModel.b()
            return r4
        L5f:
            jk.y$a r4 = new jk.y$a
            r4.<init>()
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            r1 = 30
            r4.b(r1, r0)
            r4.a(r1, r0)
            r1 = 15
            r4.c(r1, r0)
            I.k1 r0 = new I.k1
            ja.c r1 = p202ja.C5107c.f60731a
            ja.E0 r1 = p202ja.B.b()
            O2.e$a<java.lang.String> r2 = p202ja.B.f60388o
            java.lang.String r3 = "5"
            java.lang.Object r1 = r1.d(r2, r3)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Integer r1 = Gj.v.q(r1)
            if (r1 == 0) goto L90
            int r1 = r1.intValue()
            goto L91
        L90:
            r1 = 5
        L91:
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MINUTES
            r0.<init>(r1, r2)
            r4.f61524b = r0
            jk.y r0 = new jk.y
            r0.<init>(r4)
            return r0
        L9e:
            int r4 = com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.f38618a0
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            return r4
        La6:
            z0.E1 r4 = p024b0.V.f34415a
            r4 = 0
            return r4
        Laa:
            U5.l r4 = new U5.l
            r4.<init>()
            return r4
    }
}
