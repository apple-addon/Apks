package I3;

import C3.C1004w;
import J4.C1391e1;
import android.graphics.Bitmap;
import android.os.RemoteException;
import com.apple.android.music.library.LibraryDetailsViewModel;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import java.util.List;
import p338q8.AbstractC6046oa;
import p509z3.C7054q;

/* JADX INFO: renamed from: I3.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1299u implements C1004w.b, C1391e1.c, Z7.d.a, p522zh.e, Dh.e, PlayerTransitionImageView.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f7164a;

    public /* synthetic */ C1299u(Object obj) {
        this.f7164a = obj;
    }

    @Override // C3.C1004w.b
    public void a(Object obj, C7054q c7054q) {
        androidx.media3.exoplayer.c cVar = (androidx.media3.exoplayer.c) this.f7164a;
        cVar.getClass();
        ((z3.F.c) obj).onEvents(cVar.f31719f, new z3.F.b(c7054q));
    }

    @Override // Dh.e
    public void accept(Object obj) {
        LibraryDetailsViewModel.reinitializeLibrary$lambda$10((LibraryDetailsViewModel) this.f7164a, (Throwable) obj);
    }

    @Override // Z7.d.a
    public void b(List list) {
        ((androidx.paging.e0.c) this.f7164a).a(list);
    }

    @Override // p522zh.e
    public void d(Ih.e.b bVar) {
        ((com.apple.android.music.common.N) this.f7164a).streamInput = bVar;
    }

    @Override // J4.C1391e1.c
    public void e(J4.r rVar, int i10) throws RemoteException {
        rVar.B3(((C1391e1) this.f7164a).f8499c, i10);
    }

    @Override // com.apple.android.music.player.PlayerTransitionImageView.b
    public void f(Bitmap bitmap) {
        String str = NewPlayerQueueViewFragment.f46482J0;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        final NewPlayerQueueViewFragment newPlayerQueueViewFragment = (NewPlayerQueueViewFragment) this.f7164a;
        BaseContentItem baseContentItem = newPlayerQueueViewFragment.f46818c;
        if (baseContentItem != null && com.apple.android.music.utils.F.o(baseContentItem.getArtworkBGColor()) == -1) {
            final int pixel = bitmap.getPixel(0, 0);
            AbstractC6046oa abstractC6046oa = newPlayerQueueViewFragment.f46499r0;
            if (abstractC6046oa == null) {
                kotlin.jvm.internal.l.m("queueSheetBinding");
                throw null;
            }
            abstractC6046oa.f73136Z.f72151b0.post(new Runnable() { // from class: com.apple.android.music.player.fragment.q
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC6046oa abstractC6046oa2 = newPlayerQueueViewFragment.f46499r0;
                    if (abstractC6046oa2 != null) {
                        abstractC6046oa2.f73136Z.f72151b0.setCardBackgroundColor(pixel);
                    } else {
                        kotlin.jvm.internal.l.m("queueSheetBinding");
                        throw null;
                    }
                }
            });
        }
        newPlayerQueueViewFragment.g1();
    }
}
