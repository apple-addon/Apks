package H;

/* JADX INFO: renamed from: H.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1151a implements O3.n.b, Dh.e, Dh.g, rf.j.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5732a;

    public /* synthetic */ C1151a(int r1) {
            r0 = this;
            r0.f5732a = r1
            r0.<init>()
            return
    }

    public static com.apple.android.music.storeapi.model.BagConfig b() {
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r0 = r0.d()
            com.apple.android.music.storeapi.model.BagConfig r0 = r0.lastBagConfig()
            return r0
    }

    public static java.lang.String c(androidx.recyclerview.widget.RecyclerView r0, java.lang.StringBuilder r1) {
            java.lang.String r0 = r0.C()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            return r0
    }

    public static java.lang.String d(java.lang.Class r0, java.lang.StringBuilder r1) {
            java.lang.String r0 = r0.getCanonicalName()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            return r0
    }

    public static java.lang.String e(java.lang.StringBuilder r0, float r1, char r2) {
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
    }

    public static java.lang.String f(java.lang.StringBuilder r0, java.lang.String r1, char r2) {
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
    }

    public static java.lang.StringBuilder g(long r1, java.lang.String r3, java.lang.String r4) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r3)
            r0.append(r1)
            r0.append(r4)
            return r0
    }

    public static java.lang.StringBuilder h(java.lang.String r1, java.lang.String r2, java.lang.String r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r2)
            r0.append(r3)
            return r0
    }

    public static void i(X0.a.b r1, long r2) {
            V0.x r0 = r1.a()
            r0.g()
            r1.h(r2)
            return
    }

    @Override // rf.j.a
    public void a(android.animation.ValueAnimator r1, android.view.View r2) {
            r0 = this;
            java.lang.Object r0 = r1.getAnimatedValue()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            r2.setAlpha(r0)
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f5732a
            switch(r0) {
                case 6: goto Lb;
                default: goto L5;
            }
        L5:
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            r1.getMessage()
            return
        Lb:
            com.apple.android.medialibrary.results.c r1 = (com.apple.android.medialibrary.results.c) r1
            java.util.Objects.toString(r1)
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            int r0 = com.apple.android.music.library.fragments.LibraryDetailsPageFragment.f43795w0
            Kh.i r0 = Kh.i.f11080a
            return r0
    }
}
