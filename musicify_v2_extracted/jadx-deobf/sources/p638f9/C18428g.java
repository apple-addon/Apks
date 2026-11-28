package p638f9;

import android.content.Context;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.R;
import com.apple.android.music.common.C11508J;
import com.apple.android.music.common.C11909g;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: f9.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18428g extends C11909g {

    /* JADX INFO: renamed from: d */
    public final Context f59594d;

    /* JADX INFO: renamed from: e */
    public C12174w0 f59595e;

    /* JADX INFO: renamed from: f */
    public C12174w0 f59596f;

    /* JADX INFO: renamed from: g */
    public C12174w0 f59597g;

    /* JADX INFO: renamed from: h */
    public C12174w0 f59598h;

    /* JADX INFO: renamed from: j */
    public C18423b f59599j;

    /* JADX INFO: renamed from: k */
    public boolean f59600k;

    /* JADX INFO: renamed from: l */
    public boolean f59601l;

    /* JADX INFO: renamed from: x */
    public boolean f59602x;

    /* JADX INFO: renamed from: y */
    public C12174w0 f59603y;

    /* JADX INFO: renamed from: f9.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C12174w0 {
        @Override // com.apple.android.music.common.C12174w0, com.apple.android.music.InterfaceC10579L1
        /* JADX INFO: renamed from: f */
        public final int mo7344f(int i10) {
            return 52;
        }
    }

    /* JADX INFO: renamed from: f9.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends C12174w0 {
        @Override // com.apple.android.music.common.C12174w0, com.apple.android.music.InterfaceC10579L1
        /* JADX INFO: renamed from: f */
        public final int mo7344f(int i10) {
            return 100;
        }
    }

    /* JADX INFO: renamed from: f9.g$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends C12174w0 {

        /* JADX INFO: renamed from: c */
        public C18428g f59604c;

        @Override // com.apple.android.music.common.C12174w0, com.apple.android.music.InterfaceC10579L1
        /* JADX INFO: renamed from: f */
        public final int mo7344f(int i10) {
            return 101;
        }

        @Override // com.apple.android.music.common.C12174w0
        /* JADX INFO: renamed from: k */
        public final void mo16047k(int i10, CollectionItemView collectionItemView) {
            C18428g c18428g = this.f59604c;
            if (c18428g == null || collectionItemView == null || c18428g.f59600k) {
                return;
            }
            collectionItemView.setInLibrary(true);
            C12174w0 c12174w0 = c18428g.f59603y;
            c12174w0.f43896a = collectionItemView;
            c12174w0.f43897b = true;
        }

        @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
        public final void removeItemAt(int i10) {
            C18428g c18428g = this.f59604c;
            if (c18428g == null || !c18428g.f59603y.isEnabled()) {
                return;
            }
            c18428g.f59603y.getItemAtIndex(0).setInLibrary(false);
            c18428g.f59603y.f43897b = false;
        }
    }

    public C18428g(Context context, AbstractC10525l abstractC10525l, C18422a c18422a, C12174w0 c12174w0) {
        this(context, abstractC10525l, c18422a, c12174w0, R.string.recently_added);
    }

    /* JADX INFO: renamed from: r */
    public final int m24586r() {
        return this.f59603y.getItemCount() + this.f59598h.getItemCount() + this.f59597g.getItemCount() + this.f59595e.getItemCount();
    }

    @Override // com.apple.android.music.common.C12174w0
    public final void release() {
        C18423b c18423b = this.f59599j;
        if (c18423b != null) {
            c18423b.release();
            this.f59599j.f43897b = false;
            this.f59598h.f43897b = false;
        }
    }

    @Override // com.apple.android.music.common.C12174w0, p638f9.InterfaceC18430i
    public final void removeItem(int i10) {
        removeItemAt(i10);
    }

    /* JADX INFO: renamed from: t */
    public final void m24587t(C18422a c18422a) {
        C12174w0 c12174w0 = c18422a;
        if (c18422a == null) {
            c12174w0 = new C12174w0();
        }
        this.f59597g = c12174w0;
        this.f42813c = new ArrayList(Arrays.asList(this.f59595e, this.f59596f, this.f59603y, this.f59597g, this.f59598h, this.f59599j));
    }

    /* JADX INFO: renamed from: v */
    public final void m24588v(boolean z10) {
        this.f59600k = z10;
        C18423b c18423b = this.f59599j;
        c18423b.f43897b = !z10 && c18423b.getItemCount() > 0;
        this.f59598h.f43897b = this.f59599j.isEnabled();
        C12174w0 c12174w0 = this.f59603y;
        if (c12174w0 == null || c12174w0.getItemAtIndex(0) == null) {
            return;
        }
        C12174w0 c12174w1 = this.f59603y;
        c12174w1.f43897b = !z10 && c12174w1.getItemAtIndex(0).isInLibrary();
    }

    public C18428g(Context context, AbstractC10525l abstractC10525l, C18422a c18422a, C12174w0 c12174w0, int i10) {
        this.f59594d = context;
        m24587t(c18422a);
        this.f59595e = new C11508J(new CommonHeaderCollectionItem(this.f59602x ? context.getString(R.string.playlist_edit_add_music) : context.getString(R.string.setting_library)), true);
        this.f59596f = new a(new C18429h(this), false);
        if (c12174w0 == null) {
            c cVar = new c(new BaseCollectionItemView(), true);
            cVar.f59604c = this;
            this.f59603y = cVar;
            cVar.f43897b = false;
        } else {
            this.f59603y = c12174w0;
        }
        if (this.f59598h == null) {
            this.f59598h = new b(new CommonHeaderCollectionItem(context.getString(i10)), true);
        }
        C18423b c18423b = new C18423b(context, abstractC10525l, (String) null, 0);
        this.f59599j = c18423b;
        this.f59598h.f43897b = c18423b.isEnabled();
        this.f42813c = new ArrayList(Arrays.asList(this.f59595e, this.f59596f, this.f59603y, this.f59597g, this.f59598h, this.f59599j));
    }

    @Override // com.apple.android.music.common.C11909g, com.apple.android.music.common.C12174w0, com.apple.android.music.model.BaseCollectionItemView
    /* JADX INFO: renamed from: clone */
    public final CollectionItemView mo32323clone() {
        CollectionItemView collectionItemViewMo32323clone = super.mo32323clone();
        if (collectionItemViewMo32323clone instanceof C18428g) {
            C18428g c18428g = (C18428g) collectionItemViewMo32323clone;
            int iM16050o = m16050o(this.f59595e);
            int iM16050o2 = m16050o(this.f59596f);
            int iM16050o3 = m16050o(this.f59603y);
            int iM16050o4 = m16050o(this.f59597g);
            int iM16050o5 = m16050o(this.f59598h);
            int iM16050o6 = m16050o(this.f59599j);
            c18428g.f59595e = c18428g.m16049n(iM16050o);
            c18428g.f59596f = c18428g.m16049n(iM16050o2);
            C12174w0 c12174w0M16049n = c18428g.m16049n(iM16050o3);
            c18428g.f59603y = c12174w0M16049n;
            if (c12174w0M16049n instanceof c) {
                ((c) c12174w0M16049n).f59604c = c18428g;
            }
            c18428g.f59597g = c18428g.m16049n(iM16050o4);
            c18428g.f59598h = c18428g.m16049n(iM16050o5);
            c18428g.f59599j = (C18423b) c18428g.m16049n(iM16050o6);
        }
        return collectionItemViewMo32323clone;
    }
}
