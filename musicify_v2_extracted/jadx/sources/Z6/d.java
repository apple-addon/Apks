package Z6;

import N8.q;
import android.content.Context;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.common.r;
import com.apple.android.music.common.views.C3549k0;
import com.apple.android.music.common.views.C3551l0;
import com.apple.android.music.library.fragments.LibraryDetailsFragment;
import com.apple.android.music.library.fragments.LibraryShowsDetailBaseFragment;
import com.apple.android.music.library2.LibraryTabbedContentFragment;
import com.apple.android.music.model.Album;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ConnectPost;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p338q8.InterfaceC6171w0;
import p338q8.W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class d extends RecyclerView.f<b> implements f.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f28203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C3568x f28204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p119f8.g f28205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f28206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f28207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f28208i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f28209j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public R0 f28210k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public N8.d f28211m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p239l7.b f28212n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f28213o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final RecyclerView.t f28214p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C3551l0 f28215q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final a f28216r = new a();
    public InterfaceC6171w0 l = new W2();

    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            N8.d dVar = d.this.f28211m;
            if (dVar == null || !(view instanceof RecyclerView)) {
                return;
            }
            dVar.a((RecyclerView) view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            N8.d dVar = d.this.f28211m;
            if (dVar == null || !(view instanceof RecyclerView)) {
                return;
            }
            dVar.m((RecyclerView) view);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends RecyclerView.D {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public Object f28218A;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public ViewDataBinding f28219u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public ArrayList f28220v;
        public String w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public RecyclerView.t f28221x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public C3551l0 f28222y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public RecyclerView f28223z;

        public static RecyclerView t(View view) {
            if (view instanceof RecyclerView) {
                return (RecyclerView) view;
            }
            if (!(view instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                RecyclerView recyclerViewT = t(viewGroup.getChildAt(i10));
                if (recyclerViewT != null) {
                    return recyclerViewT;
                }
            }
            return null;
        }

        public static String u(CollectionItemView collectionItemView) {
            if (collectionItemView instanceof PageModule) {
                PageModule pageModule = (PageModule) collectionItemView;
                if (collectionItemView.getId() != null || collectionItemView.getSectionName() != null || collectionItemView.getNameRaw() != null || pageModule.getRecoId() != null || pageModule.getModuleType() != null || pageModule.getTitle() != null) {
                    return collectionItemView.getId() + ":" + collectionItemView.getSectionName() + ":" + collectionItemView.getNameRaw() + ":" + pageModule.getRecoId() + ":" + pageModule.getModuleType() + ":" + pageModule.getTitle();
                }
            }
            if (collectionItemView.getId() == null && collectionItemView.getNameRaw() == null && collectionItemView.getSectionName() == null) {
                return null;
            }
            return collectionItemView.getId() + ":" + collectionItemView.getNameRaw() + ":" + collectionItemView.getSectionName();
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0038  */
        public final void s(CollectionItemView collectionItemView, R0 r10, InterfaceC6171w0 interfaceC6171w0, p119f8.g gVar) {
            ViewDataBinding viewDataBinding = this.f28219u;
            viewDataBinding.j0(92, collectionItemView);
            boolean zIsGroupedCollection = collectionItemView.isGroupedCollection();
            ArrayList arrayList = this.f28220v;
            if (zIsGroupedCollection && (collectionItemView instanceof PageModule)) {
                PageModule pageModule = (PageModule) collectionItemView;
                if (pageModule.getContentItems() != null) {
                    Iterator<CollectionItemView> it = pageModule.getContentItems().iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().getId());
                    }
                } else {
                    arrayList.add(collectionItemView.getId());
                }
            } else {
                arrayList.add(collectionItemView.getId());
            }
            viewDataBinding.j0(95, r10);
            viewDataBinding.j0(336, Integer.valueOf(c()));
            viewDataBinding.j0(45, interfaceC6171w0);
            viewDataBinding.j0(BR.moduleFcKind, 0);
            viewDataBinding.j0(BR.structureController, gVar);
            viewDataBinding.j0(BR.recyclerViewPool, this.f28221x);
            viewDataBinding.n();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.D
        public final String toString() {
            return super.toString() + " context = " + this.w;
        }

        public final String v() {
            Object obj = this.f28218A;
            if (obj instanceof CollectionItemView) {
                return u((CollectionItemView) obj);
            }
            if (!(obj instanceof List)) {
                if (obj != null) {
                    return obj.toString();
                }
                return null;
            }
            List list = (List) obj;
            if (list.size() > 0) {
                return u((CollectionItemView) list.get(0));
            }
            return null;
        }

        public final void w(Object obj) {
            C3551l0 c3551l0;
            String strV;
            RecyclerView.n layoutManager;
            this.f28218A = obj;
            RecyclerView recyclerView = this.f28223z;
            if (recyclerView == null || (c3551l0 = this.f28222y) == null || (strV = v()) == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
                return;
            }
            Parcelable parcelable = (Parcelable) c3551l0.f42611b.get(strV);
            if (parcelable != null) {
                layoutManager.v0(parcelable);
            } else {
                layoutManager.H0(0);
            }
            c3551l0.f42610a.remove(strV);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(Context context, f fVar, C3568x c3568x, C3551l0 c3551l0) {
        this.f28213o = "Unknown!";
        this.f28203d = fVar;
        this.f28204e = c3568x;
        if (context != 0) {
            N8.d metricImpressionLogger = null;
            if (context instanceof TopNavigationActivity) {
                BaseActivityFragment baseActivityFragmentY0 = ((TopNavigationActivity) context).Y0();
                if (baseActivityFragmentY0 != null && !(baseActivityFragmentY0 instanceof LibraryDetailsFragment) && !(baseActivityFragmentY0 instanceof LibraryTabbedContentFragment) && !(baseActivityFragmentY0 instanceof LibraryShowsDetailBaseFragment)) {
                    metricImpressionLogger = baseActivityFragmentY0.getMetricImpressionLogger();
                }
            } else if (context instanceof q) {
                metricImpressionLogger = ((q) context).getMetricImpressionLogger();
            }
            if (metricImpressionLogger != null) {
                this.f28211m = metricImpressionLogger;
            }
            this.f28213o = context.getClass().getSimpleName();
            this.f28214p = new RecyclerView.t();
        }
        this.f28215q = c3551l0;
    }

    public void A(f fVar) {
        f fVar2 = this.f28203d;
        if (fVar2 != null) {
            fVar2.removeObserver(this);
        }
        if (fVar != null) {
            fVar.addObserver(this);
        }
        this.f28203d = fVar;
    }

    public void B(boolean z10) {
        this.f28206g = z10;
        p080dc.c.d("BRVAdapter1", "notifyDataSetChanged:", true);
        g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
        f fVar = this.f28203d;
        if (fVar == null) {
            return 0;
        }
        return fVar.getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int f(int i10) {
        return this.f28204e.d(i10, this.f28203d.getItemAtIndex(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public void k(RecyclerView recyclerView) {
        N8.d dVar = this.f28211m;
        if (dVar != null) {
            dVar.a(recyclerView);
            recyclerView.addOnAttachStateChangeListener(this.f28216r);
        }
        f fVar = this.f28203d;
        if (fVar != null) {
            fVar.addObserver(this);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final RecyclerView.D n(ViewGroup viewGroup, int i10) {
        ViewDataBinding viewDataBindingD = androidx.databinding.g.d(LayoutInflater.from(viewGroup.getContext()), this.f28204e.b(i10), viewGroup, false, this.l);
        b bVar = new b(viewDataBindingD.f30564d);
        bVar.w = "";
        bVar.f28219u = viewDataBindingD;
        bVar.f28220v = new ArrayList();
        bVar.w = this.f28213o;
        bVar.f28221x = this.f28214p;
        C3551l0 c3551l0 = this.f28215q;
        bVar.f28222y = c3551l0;
        RecyclerView recyclerViewT = b.t(viewDataBindingD.f30564d);
        bVar.f28223z = recyclerViewT;
        if (recyclerViewT != null && c3551l0 != null) {
            recyclerViewT.j(new C3549k0(c3551l0, bVar));
        }
        return bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void o(RecyclerView recyclerView) {
        N8.d dVar = this.f28211m;
        if (dVar != null) {
            dVar.m(recyclerView);
            recyclerView.removeOnAttachStateChangeListener(this.f28216r);
        }
        f fVar = this.f28203d;
        if (fVar != null) {
            fVar.removeObserver(this);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void s(RecyclerView.D d10) {
        C3551l0 c3551l0;
        b bVar = (b) d10;
        RecyclerView recyclerView = bVar.f28223z;
        if (recyclerView != null && (c3551l0 = bVar.f28222y) != null) {
            c3551l0.a(recyclerView, bVar);
        }
        bVar.f28218A = null;
    }

    public final R0 w(Context context) {
        if (this.f28210k == null) {
            InterfaceC6171w0 interfaceC6171w0 = this.l;
            if (interfaceC6171w0 != null) {
                this.f28210k = interfaceC6171w0.f(context, this.f28203d);
            }
            if (this.f28210k == null) {
                this.f28210k = new r(context, this.f28203d);
            }
        }
        return this.f28210k;
    }

    public final void x(int i10, CollectionItemView collectionItemView) {
        String title;
        String strA;
        if (this.f28211m == null || collectionItemView == null || !collectionItemView.isImpressionEnabled()) {
            return;
        }
        if (collectionItemView.isGroupedCollection()) {
            if (collectionItemView instanceof PageModule) {
                PageModule pageModule = (PageModule) collectionItemView;
                if (pageModule.getContentItems() != null) {
                    for (CollectionItemView collectionItemView2 : pageModule.getContentItems()) {
                        this.f28211m.g(i10, 0, collectionItemView2.getContentType(), collectionItemView2.getId(), null);
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (this.f28211m == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(1);
        String id2 = collectionItemView.getId();
        String strValueOf = String.valueOf(0);
        int contentType = collectionItemView.getContentType();
        N8.c.Companion.getClass();
        String strA2 = N8.c.C0128c.a(contentType);
        if ((collectionItemView instanceof Playlist) || (collectionItemView instanceof Album)) {
            title = collectionItemView.getTitle();
            strA = N8.c.C0128c.a(collectionItemView.getContentType());
        } else {
            strA = null;
            title = null;
        }
        N8.d dVar = this.f28211m;
        N8.c cVar = new N8.c();
        new ArrayList();
        cVar.f13212a = id2;
        cVar.f13213b = 0;
        cVar.f13214c = strValueOf;
        cVar.f13215d = strA2;
        cVar.f13216e = i10;
        cVar.f13217f = arrayList;
        cVar.f13218g = null;
        cVar.f13220i = null;
        cVar.f13221j = null;
        cVar.f13224n = title;
        cVar.f13225o = strA;
        cVar.f13222k = arrayList2;
        cVar.f13226p = null;
        cVar.f13227q = null;
        cVar.f13228r = false;
        cVar.f13229s = false;
        cVar.l = null;
        cVar.f13223m = null;
        cVar.f13219h = null;
        cVar.f13230t = null;
        dVar.h(cVar, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void l(b bVar, int i10) {
        Context context = bVar.f28219u.f30564d.getContext();
        Boolean boolValueOf = Boolean.valueOf(this.f28207h);
        ViewDataBinding viewDataBinding = bVar.f28219u;
        viewDataBinding.j0(13, boolValueOf);
        viewDataBinding.j0(219, Boolean.valueOf(this.f28206g));
        viewDataBinding.j0(BR.isShowOffYourPlaylistMode, Boolean.FALSE);
        viewDataBinding.j0(BR.isMadeForYou, Boolean.valueOf(this.f28208i));
        viewDataBinding.j0(BR.hideSeparatorItemAtPosition, Integer.valueOf(this.f28209j));
        if (this.l.n(this.f28203d)) {
            List<CollectionItemView> groupedCollectionItemAtIndex = this.f28203d.getGroupedCollectionItemAtIndex(i10);
            Iterator<CollectionItemView> it = groupedCollectionItemAtIndex.iterator();
            while (it.hasNext()) {
                x(i10, it.next());
            }
            R0 r0W = w(context);
            InterfaceC6171w0 interfaceC6171w0 = this.l;
            p119f8.g gVar = this.f28205f;
            viewDataBinding.j0(85, groupedCollectionItemAtIndex);
            viewDataBinding.j0(95, r0W);
            viewDataBinding.j0(336, Integer.valueOf(bVar.c()));
            viewDataBinding.j0(45, interfaceC6171w0);
            viewDataBinding.j0(BR.moduleFcKind, 0);
            viewDataBinding.j0(BR.structureController, gVar);
            viewDataBinding.n();
            bVar.w(groupedCollectionItemAtIndex);
            return;
        }
        CollectionItemView itemAtIndex = this.f28203d.getItemAtIndex(i10);
        if (itemAtIndex instanceof Playlist) {
            viewDataBinding.j0(BR.isCollaborative, Boolean.valueOf(((Playlist) itemAtIndex).isCollaborative()));
        }
        p239l7.b bVar2 = this.f28212n;
        if (bVar2 != null && itemAtIndex != null && (this.f28206g || this.f28207h)) {
            viewDataBinding.j0(BR.isAvailable, Boolean.valueOf(bVar2.d(i10)));
            viewDataBinding.j0(BR.isItemSelected, Boolean.valueOf(this.f28212n.m(i10)));
        }
        if (itemAtIndex != null) {
            bVar.s(itemAtIndex, w(context), this.l, this.f28205f);
            x(i10, itemAtIndex);
        }
        if (itemAtIndex != null) {
            View view = bVar.f33215a;
            if (view.getLayoutParams() instanceof StaggeredGridLayoutManager.c) {
                StaggeredGridLayoutManager.c cVar = (StaggeredGridLayoutManager.c) view.getLayoutParams();
                if (!(itemAtIndex instanceof ConnectPost)) {
                    cVar.f33349f = true;
                }
            }
        }
        bVar.w(itemAtIndex);
    }

    public final void z(R0 r10) {
        this.f28210k = r10;
        if (r10 instanceof p239l7.b) {
            this.f28212n = (p239l7.b) r10;
        }
    }
}
