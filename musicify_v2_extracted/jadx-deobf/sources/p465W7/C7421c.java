package p465W7;

import android.content.Context;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.model.Song;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import p006A6.C0076b;
import p094E6.C1002a;
import p1000zh.AbstractC25921g;
import p1000zh.AbstractC25927m;
import p134G4.C1521c;
import p134G4.C1524f;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p147Gh.InterfaceC1702b;
import p177I6.AbstractC2287V;
import p177I6.C2312y;
import p195J3.C2448C;
import p195J3.C2513n;
import p209Jh.C2923c;
import p209Jh.C2924d;
import p209Jh.C2925e;
import p209Jh.C2926f;
import p209Jh.C2927g;
import p259M6.C3651d;
import p270Mh.C3747a;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p270Mh.C3761o;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p475Wh.C7482a;
import p658gc.C18715d;

/* JADX INFO: renamed from: W7.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7421c {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static AbstractC25921g<String> m9861a(Context context, CollectionItemView collectionItemView, boolean z10) {
        AbstractC25927m abstractC25927mM32286e;
        if (z10) {
            C18715d.m24829d().getClass();
            if (!C18715d.m24831f(context)) {
                C18715d.m24829d().getClass();
                C18715d.m24834i(context);
                return new C2924d(new Throwable("ShareUrlHelper Not connected to Internet"));
            }
        }
        if (!(collectionItemView instanceof PlaylistCollectionItem) || !((PlaylistCollectionItem) collectionItemView).isOwner()) {
            String id2 = collectionItemView.getId();
            if (collectionItemView instanceof Song) {
                Song song = (Song) collectionItemView;
                if (song.getPlaybackEndpointType() == 2) {
                    id2 = song.getSubscriptionStoreId();
                }
            }
            if (id2 == null || id2.isEmpty()) {
                return C2923c.f9499a;
            }
            C3747a c3747a = new C3747a(new C2513n(id2, 6));
            AbstractC25921g abstractC25921gM2847a = c3747a instanceof InterfaceC1702b ? ((InterfaceC1702b) c3747a).m2847a() : new C2926f(c3747a);
            C2448C c2448c = new C2448C();
            abstractC25921gM2847a.getClass();
            return new C2927g(abstractC25921gM2847a, c2448c);
        }
        C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, collectionItemView.getPersistentId());
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return new C2924d(new Throwable("ShareUrlHelper MediaLibrary instance is null"));
        }
        C10503a c10503a = (C10503a) mediaLibraryM15114d0;
        if (c10503a.isReady()) {
            SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = c10503a.f38371g;
            C2312y c2312y = new C2312y(((AtomicInteger) c10503a.f38369e.f3199a).getAndIncrement(), "y", c10503a);
            c2312y.f7442f = sVMediaLibraryPtr;
            c2312y.f7443g = c3651d;
            ExecutorService executorService = AbstractC2287V.f7345e;
            C4518o c4518o = C7482a.f25397a;
            C3761o c3761oM32296l = c2312y.m32296l(new C4507d(executorService));
            C1002a c1002a = c10503a.f38368d;
            abstractC25927mM32286e = new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c2312y, c1002a)), new C1569h(c2312y, c1002a)), new C1571j(c2312y, c1002a));
        } else {
            abstractC25927mM32286e = AbstractC25927m.m32286e(new C0076b("publishPlaylist error, state = " + c10503a.f38372h));
        }
        return new C2927g(new C2925e(abstractC25927mM32286e, new C1521c()), new C1524f(3));
    }
}
