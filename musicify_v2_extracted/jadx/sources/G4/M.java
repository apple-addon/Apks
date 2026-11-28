package G4;

import C3.C1004w;
import Z3.C2798f;
import android.graphics.Bitmap;
import com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment;
import com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.google.android.renderscript.Toolkit;
import p338q8.AbstractC6176w5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class M implements D3.j.b, C1004w.a, PlayerTransitionImageView.b, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4713b;

    public /* synthetic */ M(Object obj, int i10) {
        this.f4712a = i10;
        this.f4713b = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        ((LibraryCollectionPlaybackQueueItemProvider) this.f4713b).lambda$listenForEntityChangeNotifications$7((p434v6.c) obj);
    }

    @Override // D3.j.b
    public void b(long j10, C3.K k10) {
        C2798f.b(j10, k10, ((N) this.f4713b).f4715b);
    }

    @Override // com.apple.android.music.player.PlayerTransitionImageView.b
    public void f(Bitmap bitmap) {
        String str = ShareLyricsActionSheetFragment.f40971b0;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        Toolkit toolkit = Toolkit.f55374a;
        Bitmap bitmapB = Toolkit.b(bitmap, bitmap.getWidth() / 2, bitmap.getHeight() / 2);
        AbstractC6176w5 abstractC6176w5 = ((ShareLyricsActionSheetFragment) this.f4713b).f40978M;
        if (abstractC6176w5 != null) {
            abstractC6176w5.f73745a0.setArtwork(bitmapB);
        } else {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        z3.F.c cVar = (z3.F.c) obj;
        switch (this.f4712a) {
            case 1:
                cVar.onCues((B3.c) this.f4713b);
                break;
            default:
                cVar.onPlayerError((p509z3.D) this.f4713b);
                break;
        }
    }
}
