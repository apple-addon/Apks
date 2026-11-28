package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<java.lang.Object>[] f60403a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final N2.c f60404b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final N2.c f60405c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final N2.c f60406d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final N2.c f60407e = null;

    static {
            r0 = 4
            kotlin.jvm.internal.x r1 = new kotlin.jvm.internal.x
            java.lang.Class<ja.C0> r2 = p202ja.C0.class
            java.lang.String r3 = "settingsDataStore"
            java.lang.String r4 = "getSettingsDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;"
            r5 = 1
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
            vi.n r1 = r3.g(r1)
            java.lang.String r4 = "navigationDataStore"
            java.lang.String r6 = "getNavigationDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;"
            vi.n r4 = H4.a.c(r2, r4, r6, r5, r3)
            java.lang.String r6 = "mediaPreferencesDataStore"
            java.lang.String r7 = "getMediaPreferencesDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;"
            vi.n r6 = H4.a.c(r2, r6, r7, r5, r3)
            java.lang.String r7 = "encryptedTokensDataStore"
            java.lang.String r8 = "getEncryptedTokensDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;"
            vi.n r2 = H4.a.c(r2, r7, r8, r5, r3)
            vi.l[] r3 = new p445vi.l[r0]
            r7 = 0
            r3[r7] = r1
            r3[r5] = r4
            r1 = 2
            r3[r1] = r6
            r1 = 3
            r3[r1] = r2
            p202ja.C0.f60403a = r3
            Sa.z r1 = new Sa.z
            r2 = 5
            r1.<init>(r2)
            java.lang.String r2 = "settings"
            r3 = 0
            r4 = 10
            N2.c r1 = Eg.b.e(r2, r3, r1, r4)
            p202ja.C0.f60404b = r1
            java.lang.String r1 = "navigation"
            r2 = 14
            N2.c r1 = Eg.b.e(r1, r3, r3, r2)
            p202ja.C0.f60405c = r1
            com.apple.android.music.common.views.N0 r1 = new com.apple.android.music.common.views.N0
            r1.<init>(r0)
            java.lang.String r0 = "media_preferences"
            N2.c r0 = Eg.b.e(r0, r3, r1, r4)
            p202ja.C0.f60406d = r0
            java.lang.String r0 = "encrypted_tokens"
            N2.c r0 = Eg.b.e(r0, r3, r3, r2)
            p202ja.C0.f60407e = r0
            return
    }

    public static final K2.InterfaceC1581i<O2.e> a(android.content.Context r2) {
            vi.l<java.lang.Object>[] r0 = p202ja.C0.f60403a
            r1 = 1
            r0 = r0[r1]
            N2.c r1 = p202ja.C0.f60405c
            java.lang.Object r2 = r1.a(r2, r0)
            K2.i r2 = (K2.InterfaceC1581i) r2
            return r2
    }
}
