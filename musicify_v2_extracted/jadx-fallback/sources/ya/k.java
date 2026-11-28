package ya;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Xa.b f85147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.C f85148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p338q8.W2 f85149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.LinkedHashMap f85150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ya.k.a f85151e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.music.player.C3882a f85152f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.String f85153g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f85154h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f85155i;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements com.airbnb.epoxy.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ya.k f85156a;

        public a(ya.k r1) {
                r0 = this;
                r0.<init>()
                r0.f85156a = r1
                return
        }

        @Override // com.airbnb.epoxy.c0
        public final void a(com.airbnb.epoxy.C3238o r2) {
                r1 = this;
                java.lang.String r0 = "result"
                kotlin.jvm.internal.l.g(r2, r0)
                ya.k r1 = r1.f85156a
                java.util.LinkedHashMap r1 = r1.f85150d
                r1.clear()
                return
        }
    }

    public k(Xa.b r1, androidx.lifecycle.C r2) {
            r0 = this;
            r0.<init>()
            r0.f85147a = r1
            r0.f85148b = r2
            q8.W2 r1 = new q8.W2
            r1.<init>()
            r0.f85149c = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r0.f85150d = r1
            ya.k$a r1 = new ya.k$a
            r1.<init>(r0)
            r0.f85151e = r1
            com.apple.android.music.player.a r1 = com.apple.android.music.player.C3882a.f46318g
            r0.f85152f = r1
            return
    }

    public final java.lang.String a(com.apple.android.music.mediaapi.models.MediaEntity r5) {
            r4 = this;
            java.util.LinkedHashMap r4 = r4.f85150d
            r0 = 0
            if (r5 == 0) goto La
            java.lang.String r1 = r5.getId()
            goto Lb
        La:
            r1 = r0
        Lb:
            java.lang.Object r1 = r4.get(r1)
            if (r1 != 0) goto L16
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
        L16:
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int r1 = r1 + 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            if (r5 == 0) goto L29
            java.lang.String r3 = r5.getId()
            goto L2a
        L29:
            r3 = r0
        L2a:
            r4.put(r3, r2)
            if (r5 == 0) goto L33
            java.lang.String r0 = r5.getId()
        L33:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "entity: "
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r5 = "-"
            r4.append(r5)
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            return r4
    }

    public final int b(int r1) {
            r0 = this;
            int r0 = r0.f85155i
            int r1 = r1 - r0
            if (r1 >= 0) goto L7
            r0 = 0
            return r0
        L7:
            return r1
    }
}
