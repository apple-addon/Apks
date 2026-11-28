package p712ja;

import android.content.Context;
import com.apple.android.music.common.views.C12097N0;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19993x;
import p104Eg.C1097b;
import p155H4.C1893a;
import p215K2.InterfaceC3125i;
import p276N2.C3806c;
import p296O2.AbstractC4310e;
import p388Sa.C5821z;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: ja.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19370C0 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f61976a;

    /* JADX INFO: renamed from: b */
    public static final C3806c f61977b;

    /* JADX INFO: renamed from: c */
    public static final C3806c f61978c;

    /* JADX INFO: renamed from: d */
    public static final C3806c f61979d;

    /* JADX INFO: renamed from: e */
    public static final C3806c f61980e;

    static {
        C19993x c19993x = new C19993x(C19370C0.class, "settingsDataStore", "getSettingsDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1);
        C19966H c19966h = C19965G.f64588a;
        f61976a = new InterfaceC23823l[]{c19966h.mo26499g(c19993x), C1893a.m3195c(C19370C0.class, "navigationDataStore", "getNavigationDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1, c19966h), C1893a.m3195c(C19370C0.class, "mediaPreferencesDataStore", "getMediaPreferencesDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1, c19966h), C1893a.m3195c(C19370C0.class, "encryptedTokensDataStore", "getEncryptedTokensDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1, c19966h)};
        f61977b = C1097b.m1805e("settings", null, new C5821z(5), 10);
        f61978c = C1097b.m1805e("navigation", null, null, 14);
        f61979d = C1097b.m1805e("media_preferences", null, new C12097N0(4), 10);
        f61980e = C1097b.m1805e("encrypted_tokens", null, null, 14);
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC3125i<AbstractC4310e> m25675a(Context context) {
        return (InterfaceC3125i) f61978c.m5777a(context, f61976a[1]);
    }
}
