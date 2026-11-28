package p223Ka;

import android.content.Context;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.R;
import com.apple.android.music.common.C11909g;
import com.apple.android.music.common.C12174w0;
import java.util.Iterator;
import p108F.AbstractC1207e;
import p108F.C1199a;

/* JADX INFO: renamed from: Ka.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class C3256c extends C11909g {

    /* JADX INFO: renamed from: d */
    public final Context f10868d;

    /* JADX INFO: renamed from: e */
    public final int f10869e;

    /* JADX INFO: renamed from: f */
    public final C1199a<Integer, C12174w0> f10870f = new C1199a<>(4);

    public C3256c(Context context, int i10) {
        this.f10868d = context;
        this.f10869e = i10;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m5111r() {
        Iterator it = ((C1199a.e) this.f10870f.values()).iterator();
        boolean zIsEnabled = true;
        while (true) {
            AbstractC1207e abstractC1207e = (AbstractC1207e) it;
            if (!abstractC1207e.hasNext()) {
                return zIsEnabled;
            }
            C12174w0 c12174w0 = (C12174w0) abstractC1207e.next();
            zIsEnabled &= c12174w0 instanceof C3254a ? ((C3254a) c12174w0).f10865g : c12174w0.isEnabled();
        }
    }

    @Override // com.apple.android.music.common.C12174w0
    public final void release() {
        Iterator it = ((C1199a.e) this.f10870f.values()).iterator();
        while (true) {
            AbstractC1207e abstractC1207e = (AbstractC1207e) it;
            if (!abstractC1207e.hasNext()) {
                return;
            } else {
                ((C12174w0) abstractC1207e.next()).release();
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m5112t(AbstractC10525l abstractC10525l, int i10) {
        C3254a c3254a = new C3254a();
        c3254a.f10863e = 0;
        Context context = this.f10868d;
        c3254a.f10861c = context;
        if (i10 == 1) {
            c3254a.m5110n(abstractC10525l);
            c3254a.setTitle(context.getString(R.string.subsection_song));
        } else if (i10 == 2) {
            c3254a.m5110n(abstractC10525l);
            c3254a.setTitle(context.getString(R.string.subsection_musicvideos));
        } else if (i10 == 3 || i10 == 5) {
            c3254a.m5110n(abstractC10525l);
            c3254a.setTitle(context.getString(R.string.albums));
        } else if (i10 == 6) {
            c3254a.m5110n(abstractC10525l);
            c3254a.setTitle(context.getString(R.string.artists));
        } else if (i10 == 27) {
            c3254a.m5110n(abstractC10525l);
            c3254a.setTitle(context.getString(R.string.show_tv_shows_title_long));
        } else if (i10 == 30) {
            c3254a.m5110n(abstractC10525l);
            c3254a.setTitle(context.getString(R.string.show_settings_movies_title));
        }
        this.f10870f.put(Integer.valueOf(i10), c3254a);
    }

    @Override // com.apple.android.music.common.C12174w0, p638f9.InterfaceC18430i
    public final void removeItem(int i10) {
    }
}
