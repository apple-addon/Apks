package p134G4;

import android.graphics.Bitmap;
import com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment;
import com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.google.android.renderscript.Toolkit;
import kotlin.jvm.internal.C19981l;
import p025B3.C0231c;
import p047C3.C0497K;
import p047C3.C0549w;
import p069D3.C0782j;
import p083Dh.InterfaceC0873e;
import p521Z3.C8192f;
import p829q8.AbstractC22701w5;
import p911v6.C23672c;
import p987z3.C25703D;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: G4.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1517M implements C0782j.b, C0549w.a, PlayerTransitionImageView.InterfaceC13620b, InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4734a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4735b;

    public /* synthetic */ C1517M(Object obj, int i10) {
        this.f4734a = i10;
        this.f4735b = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        ((LibraryCollectionPlaybackQueueItemProvider) this.f4735b).lambda$listenForEntityChangeNotifications$7((C23672c) obj);
    }

    @Override // p069D3.C0782j.b
    /* JADX INFO: renamed from: b */
    public void mo828b(long j10, C0497K c0497k) {
        C8192f.m10722b(j10, c0497k, ((C1518N) this.f4735b).f4737b);
    }

    @Override // com.apple.android.music.player.PlayerTransitionImageView.InterfaceC13620b
    /* JADX INFO: renamed from: f */
    public void mo2618f(Bitmap bitmap) {
        String str = ShareLyricsActionSheetFragment.f42162b0;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        Toolkit toolkit = Toolkit.f56847a;
        Bitmap bitmapM22597b = Toolkit.m22597b(bitmap, bitmap.getWidth() / 2, bitmap.getHeight() / 2);
        AbstractC22701w5 abstractC22701w5 = ((ShareLyricsActionSheetFragment) this.f4735b).f42169M;
        if (abstractC22701w5 != null) {
            abstractC22701w5.f75453a0.setArtwork(bitmapM22597b);
        } else {
            C19981l.m26531m("mBinding");
            throw null;
        }
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        InterfaceC25705F.c cVar = (InterfaceC25705F.c) obj;
        switch (this.f4734a) {
            case 1:
                cVar.onCues((C0231c) this.f4735b);
                break;
            default:
                cVar.onPlayerError((C25703D) this.f4735b);
                break;
        }
    }
}
