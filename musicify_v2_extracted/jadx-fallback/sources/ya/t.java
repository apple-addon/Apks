package ya;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class t extends ya.k {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f85182o = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final android.content.Context f85183j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f85184k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final J9.a f85185m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final java.util.LinkedHashSet f85186n;

    public t(android.content.Context r1, boolean r2, boolean r3, Xa.b r4, androidx.lifecycle.C r5, J9.a r6) {
            r0 = this;
            r0.<init>(r4, r5)
            r0.f85183j = r1
            r0.f85184k = r2
            r0.l = r3
            r0.f85185m = r6
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            r0.f85186n = r1
            return
    }

    public final java.lang.String c(com.apple.android.music.model.CollectionItemView r3) {
            r2 = this;
            java.lang.String r0 = r2.f85153g
            java.lang.String r1 = "MORE_TO_HEAR"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L2e
            int r2 = p338q8.H7.f70096c
            boolean r2 = r3 instanceof com.apple.android.music.model.RadioStation
            if (r2 == 0) goto L2c
            com.apple.android.music.model.RadioStation r3 = (com.apple.android.music.model.RadioStation) r3
            java.lang.String r2 = r3.getDescription()
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L2c
            com.apple.android.music.utils.i r3 = com.apple.android.music.utils.C4153i.f51285a
            r3 = 0
            android.text.Spanned r2 = android.text.Html.fromHtml(r2, r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r2 = r2.toUpperCase()
            return r2
        L2c:
            r2 = 0
            return r2
        L2e:
            android.content.Context r2 = r2.f85183j
            java.lang.String r2 = p338q8.H7.M(r2, r3)
            return r2
    }
}
