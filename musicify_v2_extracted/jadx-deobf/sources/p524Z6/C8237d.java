package p524Z6;

import android.content.Context;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.common.views.C12142k0;
import com.apple.android.music.common.views.C12144l0;
import com.apple.android.music.library.fragments.LibraryDetailsFragment;
import com.apple.android.music.library.fragments.LibraryShowsDetailBaseFragment;
import com.apple.android.music.library2.LibraryTabbedContentFragment;
import com.apple.android.music.model.Album;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ConnectPost;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.playback.C13449BR;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p282N8.C3931c;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p603dc.C18088c;
import p637f8.InterfaceC18421g;
import p747l7.InterfaceC20132b;
import p829q8.C22245W2;
import p829q8.InterfaceC22696w0;

/* JADX INFO: renamed from: Z6.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C8237d extends RecyclerView.AbstractC9405f<b> implements InterfaceC8239f.a {

    /* JADX INFO: renamed from: d */
    public InterfaceC8239f f28603d;

    /* JADX INFO: renamed from: e */
    public C12175x f28604e;

    /* JADX INFO: renamed from: f */
    public InterfaceC18421g f28605f;

    /* JADX INFO: renamed from: g */
    public boolean f28606g;

    /* JADX INFO: renamed from: h */
    public boolean f28607h;

    /* JADX INFO: renamed from: i */
    public boolean f28608i;

    /* JADX INFO: renamed from: j */
    public int f28609j;

    /* JADX INFO: renamed from: k */
    public InterfaceC11571R0 f28610k;

    /* JADX INFO: renamed from: m */
    public C3932d f28612m;

    /* JADX INFO: renamed from: n */
    public InterfaceC20132b f28613n;

    /* JADX INFO: renamed from: o */
    public final String f28614o;

    /* JADX INFO: renamed from: p */
    public final RecyclerView.C9419t f28615p;

    /* JADX INFO: renamed from: q */
    public final C12144l0 f28616q;

    /* JADX INFO: renamed from: r */
    public final a f28617r = new a();

    /* JADX INFO: renamed from: l */
    public InterfaceC22696w0 f28611l = new C22245W2();

    /* JADX INFO: renamed from: Z6.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            C3932d c3932d = C8237d.this.f28612m;
            if (c3932d == null || !(view instanceof RecyclerView)) {
                return;
            }
            c3932d.m6028a((RecyclerView) view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            C3932d c3932d = C8237d.this.f28612m;
            if (c3932d == null || !(view instanceof RecyclerView)) {
                return;
            }
            c3932d.m6040m((RecyclerView) view);
        }
    }

    /* JADX INFO: renamed from: Z6.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends RecyclerView.AbstractC9399D {

        /* JADX INFO: renamed from: A */
        public Object f28619A;

        /* JADX INFO: renamed from: u */
        public ViewDataBinding f28620u;

        /* JADX INFO: renamed from: v */
        public ArrayList f28621v;

        /* JADX INFO: renamed from: w */
        public String f28622w;

        /* JADX INFO: renamed from: x */
        public RecyclerView.C9419t f28623x;

        /* JADX INFO: renamed from: y */
        public C12144l0 f28624y;

        /* JADX INFO: renamed from: z */
        public RecyclerView f28625z;

        /* JADX INFO: renamed from: t */
        public static RecyclerView m10772t(View view) {
            if (view instanceof RecyclerView) {
                return (RecyclerView) view;
            }
            if (!(view instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                RecyclerView recyclerViewM10772t = m10772t(viewGroup.getChildAt(i10));
                if (recyclerViewM10772t != null) {
                    return recyclerViewM10772t;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: u */
        public static String m10773u(CollectionItemView collectionItemView) {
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
        /* JADX INFO: renamed from: s */
        public final void m10774s(CollectionItemView collectionItemView, InterfaceC11571R0 interfaceC11571R0, InterfaceC22696w0 interfaceC22696w0, InterfaceC18421g interfaceC18421g) {
            ViewDataBinding viewDataBinding = this.f28620u;
            viewDataBinding.mo11688j0(92, collectionItemView);
            boolean zIsGroupedCollection = collectionItemView.isGroupedCollection();
            ArrayList arrayList = this.f28621v;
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
            viewDataBinding.mo11688j0(95, interfaceC11571R0);
            viewDataBinding.mo11688j0(336, Integer.valueOf(m13514c()));
            viewDataBinding.mo11688j0(45, interfaceC22696w0);
            viewDataBinding.mo11688j0(C13449BR.moduleFcKind, 0);
            viewDataBinding.mo11688j0(C13449BR.structureController, interfaceC18421g);
            viewDataBinding.mo11688j0(C13449BR.recyclerViewPool, this.f28623x);
            viewDataBinding.m11694n();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9399D
        public final String toString() {
            return super.toString() + " context = " + this.f28622w;
        }

        /* JADX INFO: renamed from: v */
        public final String m10775v() {
            Object obj = this.f28619A;
            if (obj instanceof CollectionItemView) {
                return m10773u((CollectionItemView) obj);
            }
            if (!(obj instanceof List)) {
                if (obj != null) {
                    return obj.toString();
                }
                return null;
            }
            List list = (List) obj;
            if (list.size() > 0) {
                return m10773u((CollectionItemView) list.get(0));
            }
            return null;
        }

        /* JADX INFO: renamed from: w */
        public final void m10776w(Object obj) {
            C12144l0 c12144l0;
            String strM10775v;
            RecyclerView.AbstractC9413n layoutManager;
            this.f28619A = obj;
            RecyclerView recyclerView = this.f28625z;
            if (recyclerView == null || (c12144l0 = this.f28624y) == null || (strM10775v = m10775v()) == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
                return;
            }
            Parcelable parcelable = (Parcelable) c12144l0.f43817b.get(strM10775v);
            if (parcelable != null) {
                layoutManager.mo13419v0(parcelable);
            } else {
                layoutManager.mo13384H0(0);
            }
            c12144l0.f43816a.remove(strM10775v);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C8237d(Context context, InterfaceC8239f interfaceC8239f, C12175x c12175x, C12144l0 c12144l0) {
        this.f28614o = "Unknown!";
        this.f28603d = interfaceC8239f;
        this.f28604e = c12175x;
        if (context != 0) {
            C3932d metricImpressionLogger = null;
            if (context instanceof TopNavigationActivity) {
                BaseActivityFragment baseActivityFragmentMo15792Y0 = ((TopNavigationActivity) context).mo15792Y0();
                if (baseActivityFragmentMo15792Y0 != null && !(baseActivityFragmentMo15792Y0 instanceof LibraryDetailsFragment) && !(baseActivityFragmentMo15792Y0 instanceof LibraryTabbedContentFragment) && !(baseActivityFragmentMo15792Y0 instanceof LibraryShowsDetailBaseFragment)) {
                    metricImpressionLogger = baseActivityFragmentMo15792Y0.getMetricImpressionLogger();
                }
            } else if (context instanceof InterfaceC3945q) {
                metricImpressionLogger = ((InterfaceC3945q) context).getMetricImpressionLogger();
            }
            if (metricImpressionLogger != null) {
                this.f28612m = metricImpressionLogger;
            }
            this.f28614o = context.getClass().getSimpleName();
            this.f28615p = new RecyclerView.C9419t();
        }
        this.f28616q = c12144l0;
    }

    /* JADX INFO: renamed from: A */
    public void mo10766A(InterfaceC8239f interfaceC8239f) {
        InterfaceC8239f interfaceC8239f2 = this.f28603d;
        if (interfaceC8239f2 != null) {
            interfaceC8239f2.removeObserver(this);
        }
        if (interfaceC8239f != null) {
            interfaceC8239f.addObserver(this);
        }
        this.f28603d = interfaceC8239f;
    }

    /* JADX INFO: renamed from: B */
    public void mo10767B(boolean z10) {
        this.f28606g = z10;
        C18088c.m24077d("BRVAdapter1", "notifyDataSetChanged:", true);
        m13533g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: d */
    public final int mo8627d() {
        InterfaceC8239f interfaceC8239f = this.f28603d;
        if (interfaceC8239f == null) {
            return 0;
        }
        return interfaceC8239f.getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: f */
    public final int mo10768f(int i10) {
        return this.f28604e.mo5658d(i10, this.f28603d.getItemAtIndex(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: k */
    public void mo195k(RecyclerView recyclerView) {
        C3932d c3932d = this.f28612m;
        if (c3932d != null) {
            c3932d.m6028a(recyclerView);
            recyclerView.addOnAttachStateChangeListener(this.f28617r);
        }
        InterfaceC8239f interfaceC8239f = this.f28603d;
        if (interfaceC8239f != null) {
            interfaceC8239f.addObserver(this);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: n */
    public final RecyclerView.AbstractC9399D mo197n(ViewGroup viewGroup, int i10) {
        ViewDataBinding viewDataBindingM11715d = C8878g.m11715d(LayoutInflater.from(viewGroup.getContext()), this.f28604e.mo5657b(i10), viewGroup, false, this.f28611l);
        b bVar = new b(viewDataBindingM11715d.f31017d);
        bVar.f28622w = "";
        bVar.f28620u = viewDataBindingM11715d;
        bVar.f28621v = new ArrayList();
        bVar.f28622w = this.f28614o;
        bVar.f28623x = this.f28615p;
        C12144l0 c12144l0 = this.f28616q;
        bVar.f28624y = c12144l0;
        RecyclerView recyclerViewM10772t = b.m10772t(viewDataBindingM11715d.f31017d);
        bVar.f28625z = recyclerViewM10772t;
        if (recyclerViewM10772t != null && c12144l0 != null) {
            recyclerViewM10772t.m13478j(new C12142k0(c12144l0, bVar));
        }
        return bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: o */
    public final void mo198o(RecyclerView recyclerView) {
        C3932d c3932d = this.f28612m;
        if (c3932d != null) {
            c3932d.m6040m(recyclerView);
            recyclerView.removeOnAttachStateChangeListener(this.f28617r);
        }
        InterfaceC8239f interfaceC8239f = this.f28603d;
        if (interfaceC8239f != null) {
            interfaceC8239f.removeObserver(this);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: s */
    public final void mo201s(RecyclerView.AbstractC9399D abstractC9399D) {
        C12144l0 c12144l0;
        b bVar = (b) abstractC9399D;
        RecyclerView recyclerView = bVar.f28625z;
        if (recyclerView != null && (c12144l0 = bVar.f28624y) != null) {
            c12144l0.m16196a(recyclerView, bVar);
        }
        bVar.f28619A = null;
    }

    /* JADX INFO: renamed from: w */
    public final InterfaceC11571R0 m10769w(Context context) {
        if (this.f28610k == null) {
            InterfaceC22696w0 interfaceC22696w0 = this.f28611l;
            if (interfaceC22696w0 != null) {
                this.f28610k = interfaceC22696w0.mo15248f(context, this.f28603d);
            }
            if (this.f28610k == null) {
                this.f28610k = new C11931r(context, this.f28603d);
            }
        }
        return this.f28610k;
    }

    /* JADX INFO: renamed from: x */
    public final void m10770x(int i10, CollectionItemView collectionItemView) {
        String title;
        String strM6024a;
        if (this.f28612m == null || collectionItemView == null || !collectionItemView.isImpressionEnabled()) {
            return;
        }
        if (collectionItemView.isGroupedCollection()) {
            if (collectionItemView instanceof PageModule) {
                PageModule pageModule = (PageModule) collectionItemView;
                if (pageModule.getContentItems() != null) {
                    for (CollectionItemView collectionItemView2 : pageModule.getContentItems()) {
                        this.f28612m.m6034g(i10, 0, collectionItemView2.getContentType(), collectionItemView2.getId(), null);
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (this.f28612m == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(1);
        String id2 = collectionItemView.getId();
        String strValueOf = String.valueOf(0);
        int contentType = collectionItemView.getContentType();
        C3931c.Companion.getClass();
        String strM6024a2 = C3931c.c.m6024a(contentType);
        if ((collectionItemView instanceof Playlist) || (collectionItemView instanceof Album)) {
            title = collectionItemView.getTitle();
            strM6024a = C3931c.c.m6024a(collectionItemView.getContentType());
        } else {
            strM6024a = null;
            title = null;
        }
        C3932d c3932d = this.f28612m;
        C3931c c3931c = new C3931c();
        new ArrayList();
        c3931c.f13379a = id2;
        c3931c.f13380b = 0;
        c3931c.f13381c = strValueOf;
        c3931c.f13382d = strM6024a2;
        c3931c.f13383e = i10;
        c3931c.f13384f = arrayList;
        c3931c.f13385g = null;
        c3931c.f13387i = null;
        c3931c.f13388j = null;
        c3931c.f13392n = title;
        c3931c.f13393o = strM6024a;
        c3931c.f13389k = arrayList2;
        c3931c.f13394p = null;
        c3931c.f13395q = null;
        c3931c.f13396r = false;
        c3931c.f13397s = false;
        c3931c.f13390l = null;
        c3931c.f13391m = null;
        c3931c.f13386h = null;
        c3931c.f13398t = null;
        c3932d.m6035h(c3931c, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo196l(b bVar, int i10) {
        Context context = bVar.f28620u.f31017d.getContext();
        Boolean boolValueOf = Boolean.valueOf(this.f28607h);
        ViewDataBinding viewDataBinding = bVar.f28620u;
        viewDataBinding.mo11688j0(13, boolValueOf);
        viewDataBinding.mo11688j0(219, Boolean.valueOf(this.f28606g));
        viewDataBinding.mo11688j0(C13449BR.isShowOffYourPlaylistMode, Boolean.FALSE);
        viewDataBinding.mo11688j0(C13449BR.isMadeForYou, Boolean.valueOf(this.f28608i));
        viewDataBinding.mo11688j0(C13449BR.hideSeparatorItemAtPosition, Integer.valueOf(this.f28609j));
        if (this.f28611l.mo28834n(this.f28603d)) {
            List<CollectionItemView> groupedCollectionItemAtIndex = this.f28603d.getGroupedCollectionItemAtIndex(i10);
            Iterator<CollectionItemView> it = groupedCollectionItemAtIndex.iterator();
            while (it.hasNext()) {
                m10770x(i10, it.next());
            }
            InterfaceC11571R0 interfaceC11571R0M10769w = m10769w(context);
            InterfaceC22696w0 interfaceC22696w0 = this.f28611l;
            InterfaceC18421g interfaceC18421g = this.f28605f;
            viewDataBinding.mo11688j0(85, groupedCollectionItemAtIndex);
            viewDataBinding.mo11688j0(95, interfaceC11571R0M10769w);
            viewDataBinding.mo11688j0(336, Integer.valueOf(bVar.m13514c()));
            viewDataBinding.mo11688j0(45, interfaceC22696w0);
            viewDataBinding.mo11688j0(C13449BR.moduleFcKind, 0);
            viewDataBinding.mo11688j0(C13449BR.structureController, interfaceC18421g);
            viewDataBinding.m11694n();
            bVar.m10776w(groupedCollectionItemAtIndex);
            return;
        }
        CollectionItemView itemAtIndex = this.f28603d.getItemAtIndex(i10);
        if (itemAtIndex instanceof Playlist) {
            viewDataBinding.mo11688j0(C13449BR.isCollaborative, Boolean.valueOf(((Playlist) itemAtIndex).isCollaborative()));
        }
        InterfaceC20132b interfaceC20132b = this.f28613n;
        if (interfaceC20132b != null && itemAtIndex != null && (this.f28606g || this.f28607h)) {
            viewDataBinding.mo11688j0(C13449BR.isAvailable, Boolean.valueOf(interfaceC20132b.mo16080d(i10)));
            viewDataBinding.mo11688j0(C13449BR.isItemSelected, Boolean.valueOf(this.f28613n.mo2730m(i10)));
        }
        if (itemAtIndex != null) {
            bVar.m10774s(itemAtIndex, m10769w(context), this.f28611l, this.f28605f);
            m10770x(i10, itemAtIndex);
        }
        if (itemAtIndex != null) {
            View view = bVar.f33718a;
            if (view.getLayoutParams() instanceof StaggeredGridLayoutManager.C9428c) {
                StaggeredGridLayoutManager.C9428c c9428c = (StaggeredGridLayoutManager.C9428c) view.getLayoutParams();
                if (!(itemAtIndex instanceof ConnectPost)) {
                    c9428c.f33855f = true;
                }
            }
        }
        bVar.m10776w(itemAtIndex);
    }

    /* JADX INFO: renamed from: z */
    public final void m10771z(InterfaceC11571R0 interfaceC11571R0) {
        this.f28610k = interfaceC11571R0;
        if (interfaceC11571R0 instanceof InterfaceC20132b) {
            this.f28613n = (InterfaceC20132b) interfaceC11571R0;
        }
    }
}
