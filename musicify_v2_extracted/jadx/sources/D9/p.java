package D9;

import Qj.k0;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.common.D0;
import com.apple.android.music.common.activity.F;
import com.apple.android.music.common.v0;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.medialibrary.events.ItemLoveSuccessMLEvent;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.BasePlaybackItem;
import java.util.Collections;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class p extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MediaLibrary.f f2826e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2827f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f2828g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BaseContentItem f2829h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2830i;

    public p(BaseContentItem baseContentItem, MediaLibrary.f fVar, int i10) {
        this.f2828g = false;
        this.f2824c = baseContentItem.getId();
        this.f2826e = fVar;
        this.f2825d = baseContentItem.getContentType();
        this.f2829h = baseContentItem;
        this.f2827f = i10;
        if (!((baseContentItem instanceof BasePlaybackItem) && ((BasePlaybackItem) baseContentItem).getPlaybackEndpointType() == 2) && (baseContentItem.getContentType() != 6 || baseContentItem.getPersistentId() <= 0)) {
            return;
        }
        this.f2828g = true;
        this.f2824c = String.valueOf(baseContentItem.getPersistentId());
    }

    @Override // D9.e
    public final void e(Dh.e<SVMediaError> eVar) {
        String str = this.f2824c;
        boolean z10 = this.f2828g;
        int i10 = this.f2825d;
        BaseContentItem baseContentItem = this.f2829h;
        M6.d dVarK = F9.o.k(str, i10, z10, baseContentItem);
        if (dVarK != null) {
            dVarK.f12307a.get().setLikeState(this.f2826e.e());
        }
        ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).b(Collections.singletonList(dVarK), Collections.singletonList(baseContentItem)).j(new o(this, 0), new D0().a());
    }

    @Override // D9.e
    public final Object f() {
        return new E9.a(this.f2824c);
    }

    @Override // D9.e
    public final Object h() {
        BaseContentItem baseContentItem = this.f2829h;
        baseContentItem.getTitle();
        baseContentItem.getId();
        int i10 = this.f2827f;
        baseContentItem.setLikeState(i10);
        if (i10 == 1) {
            if (this.f2830i) {
                p248lh.b.b().f(new SnackBarEvent(W7.d.c.UNDO_FAVORITE, baseContentItem.getContentType()));
            }
            v0 v0Var = new v0(baseContentItem.getId(), 1);
            k0 k0Var = F.f41212a;
            P9.f.a(new P9.c(v0Var));
        } else if (i10 == 2) {
            p248lh.b.b().f(new SnackBarEvent(W7.d.c.FAVORITE, baseContentItem.getContentType()));
            v0 v0Var2 = new v0(baseContentItem.getId(), 2);
            k0 k0Var2 = F.f41212a;
            P9.f.a(new P9.c(v0Var2));
        } else if (i10 == 3) {
            p248lh.b.b().f(new SnackBarEvent(W7.d.c.SUGGEST_LESS, baseContentItem.getContentType()));
            v0 v0Var3 = new v0(baseContentItem.getId(), 3);
            k0 k0Var3 = F.f41212a;
            P9.f.a(new P9.c(v0Var3));
        }
        return new ItemLoveSuccessMLEvent(this.f2824c, this.f2826e);
    }

    @Override // D9.e
    public final int i() {
        return 86;
    }

    @Override // D9.e
    public final int k() {
        return 33;
    }
}
