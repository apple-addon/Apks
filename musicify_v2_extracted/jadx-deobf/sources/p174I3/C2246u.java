package p174I3;

import android.graphics.Bitmap;
import android.os.RemoteException;
import androidx.media3.exoplayer.C9200c;
import androidx.paging.AbstractC9315e0;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.library.LibraryDetailsViewModel;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import com.apple.android.music.utils.C15493F;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p1000zh.InterfaceC25919e;
import p188Ih.C2407e;
import p196J4.C2694e1;
import p196J4.InterfaceC2770r;
import p525Z7.AbstractC8245d;
import p829q8.AbstractC22570oa;
import p987z3.C25738q;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: I3.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2246u implements C0549w.b, C2694e1.c, AbstractC8245d.a, InterfaceC25919e, InterfaceC0873e, PlayerTransitionImageView.InterfaceC13620b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f7237a;

    public /* synthetic */ C2246u(Object obj) {
        this.f7237a = obj;
    }

    @Override // p047C3.C0549w.b
    /* JADX INFO: renamed from: a */
    public void mo830a(Object obj, C25738q c25738q) {
        C9200c c9200c = (C9200c) this.f7237a;
        c9200c.getClass();
        ((InterfaceC25705F.c) obj).onEvents(c9200c.f32188f, new InterfaceC25705F.b(c25738q));
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        LibraryDetailsViewModel.reinitializeLibrary$lambda$10((LibraryDetailsViewModel) this.f7237a, (Throwable) obj);
    }

    @Override // p525Z7.AbstractC8245d.a
    /* JADX INFO: renamed from: b */
    public void mo3616b(List list) {
        ((AbstractC9315e0.c) this.f7237a).mo13197a(list);
    }

    @Override // p1000zh.InterfaceC25919e
    /* JADX INFO: renamed from: d */
    public void mo217d(C2407e.b bVar) {
        ((EnumC11551N) this.f7237a).streamInput = bVar;
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        interfaceC2770r.mo4391B3(((C2694e1) this.f7237a).f8594c, i10);
    }

    @Override // com.apple.android.music.player.PlayerTransitionImageView.InterfaceC13620b
    /* JADX INFO: renamed from: f */
    public void mo2618f(Bitmap bitmap) {
        String str = NewPlayerQueueViewFragment.f47753J0;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        final NewPlayerQueueViewFragment newPlayerQueueViewFragment = (NewPlayerQueueViewFragment) this.f7237a;
        BaseContentItem baseContentItem = newPlayerQueueViewFragment.f48090c;
        if (baseContentItem != null && C15493F.m19335o(baseContentItem.getArtworkBGColor()) == -1) {
            final int pixel = bitmap.getPixel(0, 0);
            AbstractC22570oa abstractC22570oa = newPlayerQueueViewFragment.f47770r0;
            if (abstractC22570oa == null) {
                C19981l.m26531m("queueSheetBinding");
                throw null;
            }
            abstractC22570oa.f74844Z.f73859b0.post(new Runnable() { // from class: com.apple.android.music.player.fragment.q
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC22570oa abstractC22570oa2 = newPlayerQueueViewFragment.f47770r0;
                    if (abstractC22570oa2 != null) {
                        abstractC22570oa2.f74844Z.f73859b0.setCardBackgroundColor(pixel);
                    } else {
                        C19981l.m26531m("queueSheetBinding");
                        throw null;
                    }
                }
            });
        }
        newPlayerQueueViewFragment.m17445g1();
    }
}
