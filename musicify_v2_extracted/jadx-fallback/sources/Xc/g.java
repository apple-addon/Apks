package Xc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap f26293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Xc.i.b f26294b;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Xc.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.AbstractC2922u f26295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Xc.g f26296b;

        public a(Xc.g r1, androidx.lifecycle.AbstractC2922u r2) {
                r0 = this;
                r0.<init>()
                r0.f26296b = r1
                r0.f26295a = r2
                return
        }

        @Override // Xc.f
        public final void a() {
                r0 = this;
                return
        }

        @Override // Xc.f
        public final void k() {
                r0 = this;
                return
        }

        @Override // Xc.f
        public final void onDestroy() {
                r1 = this;
                Xc.g r0 = r1.f26296b
                java.util.HashMap r0 = r0.f26293a
                androidx.lifecycle.u r1 = r1.f26295a
                r0.remove(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements Xc.j {
    }

    public g(Xc.i.b r2) {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f26293a = r0
            r1.f26294b = r2
            return
    }

    public final com.bumptech.glide.l a(android.content.Context r4, com.bumptech.glide.c r5, androidx.lifecycle.AbstractC2922u r6, androidx.fragment.app.G r7, boolean r8) {
            r3 = this;
            p103ed.l.a()
            p103ed.l.a()
            java.util.HashMap r7 = r3.f26293a
            java.lang.Object r0 = r7.get(r6)
            com.bumptech.glide.l r0 = (com.bumptech.glide.l) r0
            if (r0 != 0) goto L31
            Xc.e r0 = new Xc.e
            r0.<init>(r6)
            Xc.g$b r1 = new Xc.g$b
            r1.<init>()
            Xc.i$b r2 = r3.f26294b
            com.bumptech.glide.l r4 = r2.a(r5, r0, r1, r4)
            r7.put(r6, r4)
            Xc.g$a r5 = new Xc.g$a
            r5.<init>(r3, r6)
            r0.c(r5)
            if (r8 == 0) goto L30
            r4.k()
        L30:
            return r4
        L31:
            return r0
    }
}
