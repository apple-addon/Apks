package Ka;

import F.AbstractC1097e;
import F.C1093a;
import android.content.Context;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.R;
import com.apple.android.music.common.C3466g;
import com.apple.android.music.common.w0;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class c extends C3466g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f10746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1093a<Integer, w0> f10748f = new C1093a<>(4);

    public c(Context context, int i10) {
        this.f10746d = context;
        this.f10747e = i10;
    }

    public final boolean r() {
        Iterator it = ((C1093a.e) this.f10748f.values()).iterator();
        boolean zIsEnabled = true;
        while (true) {
            AbstractC1097e abstractC1097e = (AbstractC1097e) it;
            if (!abstractC1097e.hasNext()) {
                return zIsEnabled;
            }
            w0 w0Var = (w0) abstractC1097e.next();
            zIsEnabled &= w0Var instanceof a ? ((a) w0Var).f10743g : w0Var.isEnabled();
        }
    }

    @Override // com.apple.android.music.common.w0
    public final void release() {
        Iterator it = ((C1093a.e) this.f10748f.values()).iterator();
        while (true) {
            AbstractC1097e abstractC1097e = (AbstractC1097e) it;
            if (!abstractC1097e.hasNext()) {
                return;
            } else {
                ((w0) abstractC1097e.next()).release();
            }
        }
    }

    public final void t(l lVar, int i10) {
        a aVar = new a();
        aVar.f10741e = 0;
        Context context = this.f10746d;
        aVar.f10739c = context;
        if (i10 == 1) {
            aVar.n(lVar);
            aVar.setTitle(context.getString(R.string.subsection_song));
        } else if (i10 == 2) {
            aVar.n(lVar);
            aVar.setTitle(context.getString(R.string.subsection_musicvideos));
        } else if (i10 == 3 || i10 == 5) {
            aVar.n(lVar);
            aVar.setTitle(context.getString(R.string.albums));
        } else if (i10 == 6) {
            aVar.n(lVar);
            aVar.setTitle(context.getString(R.string.artists));
        } else if (i10 == 27) {
            aVar.n(lVar);
            aVar.setTitle(context.getString(R.string.show_tv_shows_title_long));
        } else if (i10 == 30) {
            aVar.n(lVar);
            aVar.setTitle(context.getString(R.string.show_settings_movies_title));
        }
        this.f10748f.put(Integer.valueOf(i10), aVar);
    }

    @Override // com.apple.android.music.common.w0, p120f9.i
    public final void removeItem(int i10) {
    }
}
