package Z;

import P0.p;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Transformations$switchMap$2;
import com.apple.android.music.collection.mediaapi.fragment.AlbumFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment;
import com.apple.android.music.storeapi.model.Cookie;
import com.apple.android.music.storeapi.stores.CookieStore;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolder;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$createAndInitWebView$1$1;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import p447w1.H;
import p447w1.L;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f27496b;

    public /* synthetic */ k(Object obj, int i10) {
        this.f27495a = i10;
        this.f27496b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        boolean z10;
        Object obj2 = this.f27496b;
        switch (this.f27495a) {
            case 0:
                Boolean boolB = ((p) obj).b();
                if (boolB != null) {
                    H.q((L) obj2, boolB.booleanValue() ? p487y1.a.On : p487y1.a.Off);
                    z10 = true;
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case 1:
                return Transformations$switchMap$2.onChanged$lambda$0((MediatorLiveData) obj2, obj);
            case 2:
                String it = (String) obj;
                kotlin.jvm.internal.l.g(it, "it");
                int i10 = ChildAccountCreationEmailFragment.f43321f;
                ((InterfaceC7000t0) obj2).setValue(it);
                return Unit.f62964a;
            case 3:
                p088dk.a buildSerialDescriptor = (p088dk.a) obj;
                kotlin.jvm.internal.l.g(buildSerialDescriptor, "$this$buildSerialDescriptor");
                for (Map.Entry entry : ((p044bk.g) obj2).f36354e.entrySet()) {
                    buildSerialDescriptor.a((String) entry.getKey(), ((p044bk.c) entry.getValue()).getDescriptor(), (12 & 8) == 0);
                }
                return Unit.f62964a;
            case 4:
                return AlbumFragment.s1((AlbumFragment) obj2, (Pair) obj);
            case 5:
                return SelectPlaylistViewModel.libraryUserPlaylistWithAddToPlaylistItem$lambda$3((SelectPlaylistViewModel) obj2, (com.apple.android.medialibrary.results.l) obj);
            case 6:
                int i11 = MainActivity.f40503n1;
                MainActivity mainActivity = (MainActivity) obj2;
                if (((Boolean) obj).booleanValue()) {
                    Qb.a.f15781a.getClass();
                    if (!Qb.a.j()) {
                        mainActivity.finish();
                        return null;
                    }
                }
                mainActivity.i1().onConsumptionOnlyResolved();
                return null;
            case 7:
                return Boolean.valueOf(CookieStore.setCookieFromHeaderValue$lambda$5$lambda$3((Cookie) obj2, (Cookie) obj));
            default:
                return WebViewHolderImpl$createAndInitWebView$1$1.onSessionEvent$lambda$1((String) obj2, (WebViewHolder.Listener) obj);
        }
    }
}
