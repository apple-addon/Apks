package Xa;

import android.content.Context;
import androidx.lifecycle.C;
import com.apple.android.music.collection2.fragment.A;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.collection2.fragment.B;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.W0;
import kotlin.Unit;
import kotlin.jvm.internal.F;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f26103c;

    public /* synthetic */ a(Object obj, int i10, Object obj2) {
        this.f26101a = i10;
        this.f26102b = obj;
        this.f26103c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        CollectionItemView collectionItemView;
        Object obj = this.f26103c;
        Object obj2 = this.f26102b;
        switch (this.f26101a) {
            case 0:
                b.a aVar = new b.a(0, (b) obj, b.class, "lookupVisibleProfiles", "lookupVisibleProfiles()V", 0);
                C owner = (C) obj2;
                kotlin.jvm.internal.l.g(owner, "owner");
                return new W0(new F(), owner, 500L, aVar);
            case 1:
                int i10 = AlbumPageFragment.f39671k;
                Album album = (Album) ((InterfaceC7000t0) obj).getValue();
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj2;
                if (album != null && (collectionItemView = album.toCollectionItemView(null, false)) != null) {
                    String shortUrl = collectionItemView.getShortUrl();
                    if (shortUrl == null) {
                        shortUrl = collectionItemView.getUrl();
                    }
                    if (shortUrl == null || shortUrl.length() == 0) {
                        Context context = albumPageFragment.getContext();
                        if (context != null) {
                            Jh.b bVar = albumPageFragment.f39677f;
                            if (bVar != null) {
                                Eh.b.a(bVar);
                            }
                            albumPageFragment.f39677f = W7.c.a(context, collectionItemView, true).a(new A(albumPageFragment, collectionItemView), B.f39740a);
                        }
                    } else {
                        albumPageFragment.C1(collectionItemView);
                    }
                }
                return Unit.f62964a;
            case 2:
                ((InterfaceC7000t0) obj2).setValue(Boolean.FALSE);
                com.apple.android.music.metrics.c.h((N8.q) obj, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DISMISS, "Close", null, null, null, null, null, null, 1008);
                return Unit.f62964a;
            default:
                ((p308oi.a) obj2).invoke();
                com.apple.android.music.metrics.c.h((N8.q) obj, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "LocationFilter", null, null, null, null, null, null, 1008);
                return Unit.f62964a;
        }
    }
}
