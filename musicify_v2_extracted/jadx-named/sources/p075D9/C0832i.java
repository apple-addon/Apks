package p075D9;

import android.view.View;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.R;
import com.apple.android.music.medialibrary.events.RemoveFromPlaylistSuccessMLEvent;
import com.apple.android.music.model.BaseContentItem;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.C19981l;
import p006A6.C0076b;
import p046C2.C0479e;
import p083Dh.InterfaceC0873e;
import p093E5.C1000b;
import p094E6.C1002a;
import p097E9.C1040b;
import p097E9.C1041c;
import p1000zh.AbstractC25927m;
import p105Eh.EnumC1101b;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p167Hh.C1973f;
import p177I6.AbstractC2287V;
import p177I6.C2268B;
import p259M6.C3651d;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p475Wh.C7482a;

/* JADX INFO: renamed from: D9.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0832i extends AbstractC0840q {

    /* JADX INFO: renamed from: g */
    public final String f2811g;

    /* JADX INFO: renamed from: h */
    public final long f2812h;

    /* JADX INFO: renamed from: i */
    public final BaseContentItem f2813i;

    /* JADX INFO: renamed from: j */
    public C1973f f2814j;

    /* JADX INFO: renamed from: D9.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends C1040b {
    }

    public C0832i(String playlistId, long j10, BaseContentItem item) {
        C19981l.m26525g(playlistId, "playlistId");
        C19981l.m26525g(item, "item");
        this.f2811g = playlistId;
        this.f2812h = j10;
        this.f2813i = item;
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: e */
    public final void mo1480e(InterfaceC0873e<SVMediaError> interfaceC0873e) {
        AbstractC25927m abstractC25927mM32286e;
        int positionInPlaylist = this.f2813i.getPositionInPlaylist();
        C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, this.f2812h);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 != null) {
            C10503a c10503a = (C10503a) mediaLibraryM15114d0;
            if (c10503a.isReady()) {
                int i10 = C2268B.f7286i;
                SVMediaLibrary.SVMediaLibraryPtr library = c10503a.f38371g;
                C19981l.m26525g(library, "library");
                C1002a operationManager = c10503a.f38368d;
                C19981l.m26525g(operationManager, "operationManager");
                C1000b idGenerator = c10503a.f38369e;
                C19981l.m26525g(idGenerator, "idGenerator");
                C2268B c2268b = new C2268B(library, c3651d, positionInPlaylist, c10503a, ((AtomicInteger) idGenerator.f3199a).getAndIncrement());
                ExecutorService executorService = AbstractC2287V.f7345e;
                C4518o c4518o = C7482a.f25397a;
                abstractC25927mM32286e = new C3753g(new C3750d(new C3752f(c2268b.m32296l(new C4507d(executorService)), new C1570i(c2268b, operationManager)), new C1569h(c2268b, operationManager)), new C1571j(c2268b, operationManager));
            } else {
                abstractC25927mM32286e = AbstractC25927m.m32286e(new C0076b("removeItemFromPlaylist error, state = " + c10503a.f38372h));
            }
        } else {
            abstractC25927mM32286e = AbstractC25927m.m32286e(new Throwable("i".concat(" : removeFromPlaylist: MediaLibrary is null")));
        }
        this.f2814j = abstractC25927mM32286e.m32295j(interfaceC0873e, new C0479e(this, 1));
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: f */
    public final Object mo1481f() {
        C1973f c1973f;
        BaseContentItem baseContentItem = this.f2813i;
        baseContentItem.setLoading(false);
        C1973f c1973f2 = this.f2814j;
        if (c1973f2 != null && !c1973f2.mo318e() && (c1973f = this.f2814j) != null) {
            EnumC1101b.m1809a(c1973f);
        }
        return new C1041c(this.f2811g, baseContentItem.getPersistentId());
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: g */
    public final Object mo1482g() {
        BaseContentItem baseContentItem = this.f2813i;
        baseContentItem.setLoading(true);
        String id2 = baseContentItem.getId();
        return new a(baseContentItem.getContentType(), baseContentItem.getPersistentId(), id2);
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: h */
    public final Object mo1483h() {
        C1973f c1973f;
        BaseContentItem baseContentItem = this.f2813i;
        RemoveFromPlaylistSuccessMLEvent removeFromPlaylistSuccessMLEvent = new RemoveFromPlaylistSuccessMLEvent(baseContentItem.getContentType(), baseContentItem.getPersistentId(), baseContentItem.getId(), this.f2836f);
        baseContentItem.getCollectionId();
        C1973f c1973f2 = this.f2814j;
        if (c1973f2 != null && !c1973f2.mo318e() && (c1973f = this.f2814j) != null) {
            EnumC1101b.m1809a(c1973f);
        }
        return removeFromPlaylistSuccessMLEvent;
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: i */
    public final int mo1484i() {
        return 84;
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: j */
    public final int mo1485j() {
        return 85;
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: k */
    public final int mo1486k() {
        return 73;
    }

    @Override // p075D9.AbstractC0840q
    /* JADX INFO: renamed from: l */
    public final View.OnClickListener mo1471l() {
        return new ViewOnClickListenerC0831h(this, 0);
    }

    @Override // p075D9.AbstractC0840q
    /* JADX INFO: renamed from: n */
    public final int mo1487n() {
        this.f2813i.getContentType();
        return R.string.snackbar_removed_playlist_default;
    }
}
