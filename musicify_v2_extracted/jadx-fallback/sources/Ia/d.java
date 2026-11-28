package Ia;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final android.graphics.drawable.Drawable f7557a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final android.graphics.drawable.Drawable f7558b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final android.graphics.drawable.Drawable f7559c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final android.graphics.drawable.Drawable f7560d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final android.graphics.drawable.Drawable f7561e = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static com.apple.android.music.mediaapi.models.MediaEntity a(com.airbnb.epoxy.AbstractC3245w r2) {
                boolean r0 = r2 instanceof Fa.l
                if (r0 == 0) goto La
                r0 = r2
                Fa.l r0 = (Fa.l) r0
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f4190x
                goto Lb
            La:
                r0 = 0
            Lb:
                boolean r1 = r2 instanceof Fa.g
                if (r1 == 0) goto L14
                r0 = r2
                Fa.g r0 = (Fa.g) r0
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f4171x
            L14:
                boolean r1 = r2 instanceof Fa.n
                if (r1 == 0) goto L1d
                r0 = r2
                Fa.n r0 = (Fa.n) r0
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f4200x
            L1d:
                boolean r1 = r2 instanceof p337q7.c
                if (r1 == 0) goto L26
                r0 = r2
                q7.c r0 = (p337q7.c) r0
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f69435k
            L26:
                boolean r1 = r2 instanceof p337q7.e
                if (r1 == 0) goto L2f
                q7.e r2 = (p337q7.e) r2
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.f69464x
                return r2
            L2f:
                return r0
        }

        public static void b(androidx.recyclerview.widget.RecyclerView r3, Ha.a r4) {
                java.util.ArrayList r0 = new java.util.ArrayList
                r1 = 1
                r0.<init>(r1)
                java.lang.Class<com.airbnb.epoxy.w> r1 = com.airbnb.epoxy.AbstractC3245w.class
                r0.add(r1)
                Ia.b$a r1 = new Ia.b$a
                r1.<init>(r3, r0)
                Ia.c r0 = new Ia.c
                r0.<init>(r4)
                androidx.recyclerview.widget.p r4 = new androidx.recyclerview.widget.p
                Ia.a r2 = new Ia.a
                r2.<init>(r1, r0)
                r4.<init>(r2)
                r4.i(r3)
                return
        }
    }

    static {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            r1 = 2131232319(0x7f08063f, float:1.8080744E38)
            android.graphics.drawable.Drawable r0 = r0.getDrawable(r1)
            Ia.d.f7557a = r0
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            r1 = 2131232317(0x7f08063d, float:1.808074E38)
            android.graphics.drawable.Drawable r0 = r0.getDrawable(r1)
            Ia.d.f7558b = r0
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            r1 = 2131232320(0x7f080640, float:1.8080746E38)
            android.graphics.drawable.Drawable r0 = r0.getDrawable(r1)
            Ia.d.f7559c = r0
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            r1 = 2131232321(0x7f080641, float:1.8080748E38)
            android.graphics.drawable.Drawable r0 = r0.getDrawable(r1)
            Ia.d.f7560d = r0
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            r1 = 2131232318(0x7f08063e, float:1.8080742E38)
            android.graphics.drawable.Drawable r0 = r0.getDrawable(r1)
            Ia.d.f7561e = r0
            return
    }
}
