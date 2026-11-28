package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6678c;

    public /* synthetic */ T(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f6676a = r2
            r0.f6677b = r1
            r0.f6678c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            java.lang.Object r0 = r2.f6678c
            java.lang.Object r1 = r2.f6677b
            int r2 = r2.f6676a
            switch(r2) {
                case 0: goto L5c;
                case 1: goto L2f;
                default: goto L9;
            }
        L9:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r2 = r3.booleanValue()
            int r3 = com.apple.android.music.profiles.CuratorLabelFragment.f47557c
            com.apple.android.music.profiles.CuratorLabelFragment r1 = (com.apple.android.music.profiles.CuratorLabelFragment) r1
            com.apple.android.music.viewmodel.FloatingElementsViewModel r3 = r1.getFloatingElementsViewModel()
            if (r2 == 0) goto L27
            com.apple.android.music.profiles.W$d r0 = (com.apple.android.music.profiles.W.d) r0
            com.apple.android.music.profiles.d0 r2 = r0.f47682c
            boolean r2 = r2.f47719h
            if (r2 == 0) goto L24
            com.apple.android.music.viewmodel.h r2 = com.apple.android.music.viewmodel.h.DARK
            goto L29
        L24:
            com.apple.android.music.viewmodel.h r2 = com.apple.android.music.viewmodel.h.LIGHT
            goto L29
        L27:
            com.apple.android.music.viewmodel.h r2 = com.apple.android.music.viewmodel.h.AUTO
        L29:
            r3.setSystemBarAppearance(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L2f:
            Nj.O r0 = (Nj.O) r0
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            Pb.a r1 = (Pb.a) r1
            r1.getClass()
            if (r3 != 0) goto L3d
            java.lang.String r2 = "null"
            goto L3e
        L3d:
            r2 = r3
        L3e:
            r2.toString()
            if (r3 != 0) goto L56
            java.lang.Object r2 = r0.Y()     // Catch: java.lang.Exception -> L51
            com.apple.android.music.storeapi.model.Bag r2 = (com.apple.android.music.storeapi.model.Bag) r2     // Catch: java.lang.Exception -> L51
            w2.a<com.apple.android.music.storeapi.model.Bag> r3 = r1.f15360b     // Catch: java.lang.Exception -> L51
            if (r3 == 0) goto L59
            r3.accept(r2)     // Catch: java.lang.Exception -> L51
            goto L59
        L51:
            r2 = move-exception
            r1.a(r2)
            goto L59
        L56:
            r1.a(r3)
        L59:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L5c:
            z0.S r3 = (p506z0.S) r3
            I.O r1 = (I.O) r1
            B0.c<I.O$a<?, ?>> r2 = r1.f6638a
            I.O$a r0 = (I.O.a) r0
            r2.e(r0)
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            z0.C0 r3 = r1.f6639b
            r3.setValue(r2)
            I.U r2 = new I.U
            r2.<init>(r1, r0)
            return r2
    }
}
