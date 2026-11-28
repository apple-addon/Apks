package p202ja;

import Eg.b;
import H4.a;
import K2.InterfaceC1581i;
import N2.c;
import O2.e;
import Sa.C2151z;
import android.content.Context;
import com.apple.android.music.common.views.N0;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.x;
import p445vi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ l<Object>[] f60403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f60404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f60405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f60406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f60407e;

    static {
        x xVar = new x(C0.class, "settingsDataStore", "getSettingsDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1);
        H h3 = G.f62970a;
        f60403a = new l[]{h3.g(xVar), a.c(C0.class, "navigationDataStore", "getNavigationDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1, h3), a.c(C0.class, "mediaPreferencesDataStore", "getMediaPreferencesDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1, h3), a.c(C0.class, "encryptedTokensDataStore", "getEncryptedTokensDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1, h3)};
        f60404b = b.e("settings", null, new C2151z(5), 10);
        f60405c = b.e("navigation", null, null, 14);
        f60406d = b.e("media_preferences", null, new N0(4), 10);
        f60407e = b.e("encrypted_tokens", null, null, 14);
    }

    public static final InterfaceC1581i<e> a(Context context) {
        return (InterfaceC1581i) f60405c.a(context, f60403a[1]);
    }
}
