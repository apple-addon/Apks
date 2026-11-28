package p487Xa;

import android.content.Context;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.collection2.fragment.C11173A;
import com.apple.android.music.collection2.fragment.C11190B;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.C15533W0;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p105Eh.EnumC1101b;
import p209Jh.C2922b;
import p282N8.InterfaceC3945q;
import p465W7.C7421c;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Xa.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C7752a implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26450a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f26451b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f26452c;

    public /* synthetic */ C7752a(Object obj, int i10, Object obj2) {
        this.f26450a = i10;
        this.f26451b = obj;
        this.f26452c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        CollectionItemView collectionItemView;
        Object obj = this.f26452c;
        Object obj2 = this.f26451b;
        switch (this.f26450a) {
            case 0:
                C7753b.a aVar = new C7753b.a(0, (C7753b) obj, C7753b.class, "lookupVisibleProfiles", "lookupVisibleProfiles()V", 0);
                InterfaceC9131C owner = (InterfaceC9131C) obj2;
                C19981l.m26525g(owner, "owner");
                return new C15533W0(new C19964F(), owner, 500L, aVar);
            case 1:
                int i10 = AlbumPageFragment.f40849k;
                Album album = (Album) ((InterfaceC25623t0) obj).getValue();
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj2;
                if (album != null && (collectionItemView = album.toCollectionItemView(null, false)) != null) {
                    String shortUrl = collectionItemView.getShortUrl();
                    if (shortUrl == null) {
                        shortUrl = collectionItemView.getUrl();
                    }
                    if (shortUrl == null || shortUrl.length() == 0) {
                        Context context = albumPageFragment.getContext();
                        if (context != null) {
                            C2922b c2922b = albumPageFragment.f40855f;
                            if (c2922b != null) {
                                EnumC1101b.m1809a(c2922b);
                            }
                            albumPageFragment.f40855f = C7421c.m9861a(context, collectionItemView, true).m32271a(new C11173A(albumPageFragment, collectionItemView), C11190B.f40920a);
                        }
                    } else {
                        albumPageFragment.m15601C1(collectionItemView);
                    }
                }
                return Unit.f64582a;
            case 2:
                ((InterfaceC25623t0) obj2).setValue(Boolean.FALSE);
                C13332c.m16937h((InterfaceC3945q) obj, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DISMISS, "Close", null, null, null, null, null, null, 1008);
                return Unit.f64582a;
            default:
                ((InterfaceC21222a) obj2).invoke();
                C13332c.m16937h((InterfaceC3945q) obj, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "LocationFilter", null, null, null, null, null, null, 1008);
                return Unit.f64582a;
        }
    }
}
