package p517Z;

import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Transformations$switchMap$2;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.collection.mediaapi.fragment.AlbumFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment;
import com.apple.android.music.storeapi.model.Cookie;
import com.apple.android.music.storeapi.stores.CookieStore;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolder;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$createAndInitWebView$1$1;
import dk.C18173a;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p315P0.InterfaceC4570p;
import p347Qb.C4777a;
import p569bk.C10095g;
import p569bk.InterfaceC10091c;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import p964y1.EnumC25271a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Z.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8037k implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27882a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f27883b;

    public /* synthetic */ C8037k(Object obj, int i10) {
        this.f27882a = i10;
        this.f27883b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        boolean z10;
        Object obj2 = this.f27883b;
        switch (this.f27882a) {
            case 0:
                Boolean boolMo6863b = ((InterfaceC4570p) obj).mo6863b();
                if (boolMo6863b != null) {
                    C24249H.m30477q((InterfaceC24253L) obj2, boolMo6863b.booleanValue() ? EnumC25271a.f86678On : EnumC25271a.Off);
                    z10 = true;
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case 1:
                return Transformations$switchMap$2.onChanged$lambda$0((MediatorLiveData) obj2, obj);
            case 2:
                String it = (String) obj;
                C19981l.m26525g(it, "it");
                int i10 = ChildAccountCreationEmailFragment.f44539f;
                ((InterfaceC25623t0) obj2).setValue(it);
                return Unit.f64582a;
            case 3:
                C18173a buildSerialDescriptor = (C18173a) obj;
                C19981l.m26525g(buildSerialDescriptor, "$this$buildSerialDescriptor");
                for (Map.Entry entry : ((C10095g) obj2).f36918e.entrySet()) {
                    buildSerialDescriptor.m24194a((String) entry.getKey(), ((InterfaceC10091c) entry.getValue()).getDescriptor(), (12 & 8) == 0);
                }
                return Unit.f64582a;
            case 4:
                return AlbumFragment.m15446s1((AlbumFragment) obj2, (Pair) obj);
            case 5:
                return SelectPlaylistViewModel.libraryUserPlaylistWithAddToPlaylistItem$lambda$3((SelectPlaylistViewModel) obj2, (AbstractC10525l) obj);
            case 6:
                int i11 = MainActivity.f41689n1;
                MainActivity mainActivity = (MainActivity) obj2;
                if (((Boolean) obj).booleanValue()) {
                    C4777a.f15977a.getClass();
                    if (!C4777a.m7056j()) {
                        mainActivity.finish();
                        return null;
                    }
                }
                mainActivity.m15797i1().onConsumptionOnlyResolved();
                return null;
            case 7:
                return Boolean.valueOf(CookieStore.setCookieFromHeaderValue$lambda$5$lambda$3((Cookie) obj2, (Cookie) obj));
            default:
                return WebViewHolderImpl$createAndInitWebView$1$1.onSessionEvent$lambda$1((String) obj2, (WebViewHolder.Listener) obj);
        }
    }
}
