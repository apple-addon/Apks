package p120f9;

import android.content.Context;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.R;
import com.apple.android.music.common.C3466g;
import com.apple.android.music.common.J;
import com.apple.android.music.common.w0;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends C3466g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f58050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public w0 f58051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public w0 f58052f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public w0 f58053g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public w0 f58054h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p120f9.b f58055j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f58056k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f58057x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public w0 f58058y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends w0 {
        @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
        public final int f(int i10) {
            return 52;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends w0 {
        @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
        public final int f(int i10) {
            return 100;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends w0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public g f58059c;

        @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
        public final int f(int i10) {
            return 101;
        }

        @Override // com.apple.android.music.common.w0
        public final void k(int i10, CollectionItemView collectionItemView) {
            g gVar = this.f58059c;
            if (gVar == null || collectionItemView == null || gVar.f58056k) {
                return;
            }
            collectionItemView.setInLibrary(true);
            w0 w0Var = gVar.f58058y;
            w0Var.f42690a = collectionItemView;
            w0Var.f42691b = true;
        }

        @Override // com.apple.android.music.common.w0, Z6.f
        public final void removeItemAt(int i10) {
            g gVar = this.f58059c;
            if (gVar == null || !gVar.f58058y.isEnabled()) {
                return;
            }
            gVar.f58058y.getItemAtIndex(0).setInLibrary(false);
            gVar.f58058y.f42691b = false;
        }
    }

    public g(Context context, l lVar, p120f9.a aVar, w0 w0Var) {
        this(context, lVar, aVar, w0Var, R.string.recently_added);
    }

    public final int r() {
        return this.f58058y.getItemCount() + this.f58054h.getItemCount() + this.f58053g.getItemCount() + this.f58051e.getItemCount();
    }

    @Override // com.apple.android.music.common.w0
    public final void release() {
        p120f9.b bVar = this.f58055j;
        if (bVar != null) {
            bVar.release();
            this.f58055j.f42691b = false;
            this.f58054h.f42691b = false;
        }
    }

    @Override // com.apple.android.music.common.w0, p120f9.i
    public final void removeItem(int i10) {
        removeItemAt(i10);
    }

    public final void t(p120f9.a aVar) {
        w0 w0Var = aVar;
        if (aVar == null) {
            w0Var = new w0();
        }
        this.f58053g = w0Var;
        this.f41620c = new ArrayList(Arrays.asList(this.f58051e, this.f58052f, this.f58058y, this.f58053g, this.f58054h, this.f58055j));
    }

    public final void v(boolean z10) {
        this.f58056k = z10;
        p120f9.b bVar = this.f58055j;
        bVar.f42691b = !z10 && bVar.getItemCount() > 0;
        this.f58054h.f42691b = this.f58055j.isEnabled();
        w0 w0Var = this.f58058y;
        if (w0Var == null || w0Var.getItemAtIndex(0) == null) {
            return;
        }
        w0 w0Var2 = this.f58058y;
        w0Var2.f42691b = !z10 && w0Var2.getItemAtIndex(0).isInLibrary();
    }

    public g(Context context, l lVar, p120f9.a aVar, w0 w0Var, int i10) {
        this.f58050d = context;
        t(aVar);
        this.f58051e = new J(new CommonHeaderCollectionItem(this.f58057x ? context.getString(R.string.playlist_edit_add_music) : context.getString(R.string.setting_library)), true);
        this.f58052f = new a(new h(this), false);
        if (w0Var == null) {
            c cVar = new c(new BaseCollectionItemView(), true);
            cVar.f58059c = this;
            this.f58058y = cVar;
            cVar.f42691b = false;
        } else {
            this.f58058y = w0Var;
        }
        if (this.f58054h == null) {
            this.f58054h = new b(new CommonHeaderCollectionItem(context.getString(i10)), true);
        }
        p120f9.b bVar = new p120f9.b(context, lVar, (String) null, 0);
        this.f58055j = bVar;
        this.f58054h.f42691b = bVar.isEnabled();
        this.f41620c = new ArrayList(Arrays.asList(this.f58051e, this.f58052f, this.f58058y, this.f58053g, this.f58054h, this.f58055j));
    }

    @Override // com.apple.android.music.common.C3466g, com.apple.android.music.common.w0, com.apple.android.music.model.BaseCollectionItemView
    /* JADX INFO: renamed from: clone */
    public final CollectionItemView mo18clone() {
        CollectionItemView collectionItemViewMo18clone = super.mo18clone();
        if (collectionItemViewMo18clone instanceof g) {
            g gVar = (g) collectionItemViewMo18clone;
            int iO = o(this.f58051e);
            int iO2 = o(this.f58052f);
            int iO3 = o(this.f58058y);
            int iO4 = o(this.f58053g);
            int iO5 = o(this.f58054h);
            int iO6 = o(this.f58055j);
            gVar.f58051e = gVar.n(iO);
            gVar.f58052f = gVar.n(iO2);
            w0 w0VarN = gVar.n(iO3);
            gVar.f58058y = w0VarN;
            if (w0VarN instanceof c) {
                ((c) w0VarN).f58059c = gVar;
            }
            gVar.f58053g = gVar.n(iO4);
            gVar.f58054h = gVar.n(iO5);
            gVar.f58055j = (p120f9.b) gVar.n(iO6);
        }
        return collectionItemViewMo18clone;
    }
}
