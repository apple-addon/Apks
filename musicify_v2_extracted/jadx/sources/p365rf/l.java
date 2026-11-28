package p365rf;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.menu.m;
import androidx.recyclerview.widget.D;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.google.android.material.internal.NavigationMenuItemView;
import com.google.android.material.internal.NavigationMenuView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements androidx.appcompat.view.menu.j {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public RippleDrawable f75053H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f75054L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f75055M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f75056Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f75057T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f75058U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f75059V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f75060W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f75061X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f75062Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public NavigationMenuView f75064a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f75065a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinearLayout f75066b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f75067b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.appcompat.view.menu.f f75068c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f75069c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f75070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f75072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LayoutInflater f75074f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f75076h;
    public ColorStateList l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ColorStateList f75079x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Drawable f75080y;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f75075g = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f75077j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f75078k = true;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f75063Z = true;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f75071d0 = -1;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final a f75073e0 = new a();

    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) view;
            l lVar = l.this;
            c cVar = lVar.f75072e;
            boolean z10 = true;
            if (cVar != null) {
                cVar.f75084f = true;
            }
            androidx.appcompat.view.menu.h itemData = navigationMenuItemView.getItemData();
            boolean zQ = lVar.f75068c.q(itemData, lVar, 0);
            if (itemData != null && itemData.isCheckable() && zQ) {
                lVar.f75072e.x(itemData);
            } else {
                z10 = false;
            }
            c cVar2 = lVar.f75072e;
            if (cVar2 != null) {
                cVar2.f75084f = false;
            }
            if (z10) {
                lVar.j(false);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AbstractC0820l {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends RecyclerView.f<AbstractC0820l> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ArrayList<e> f75082d = new ArrayList<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public androidx.appcompat.view.menu.h f75083e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f75084f;

        public c() {
            w();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final int d() {
            return this.f75082d.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final long e(int i10) {
            return i10;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final int f(int i10) {
            e eVar = this.f75082d.get(i10);
            if (eVar instanceof f) {
                return 2;
            }
            if (eVar instanceof d) {
                return 3;
            }
            if (eVar instanceof g) {
                return ((g) eVar).f75088a.hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final void l(RecyclerView.D d10, int i10) {
            int iF = f(i10);
            ArrayList<e> arrayList = this.f75082d;
            l lVar = l.this;
            View view = ((AbstractC0820l) d10).f33215a;
            if (iF != 0) {
                if (iF != 1) {
                    if (iF != 2) {
                        return;
                    }
                    f fVar = (f) arrayList.get(i10);
                    view.setPadding(lVar.f75058U, fVar.f75086a, lVar.f75059V, fVar.f75087b);
                    return;
                }
                TextView textView = (TextView) view;
                textView.setText(((g) arrayList.get(i10)).f75088a.f29461e);
                textView.setTextAppearance(lVar.f75075g);
                textView.setPadding(lVar.f75060W, textView.getPaddingTop(), lVar.f75061X, textView.getPaddingBottom());
                ColorStateList colorStateList = lVar.f75076h;
                if (colorStateList != null) {
                    textView.setTextColor(colorStateList);
                }
                E.k(textView, new m(this, i10, true));
                return;
            }
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) view;
            navigationMenuItemView.setIconTintList(lVar.f75079x);
            navigationMenuItemView.setTextAppearance(lVar.f75077j);
            ColorStateList colorStateList2 = lVar.l;
            if (colorStateList2 != null) {
                navigationMenuItemView.setTextColor(colorStateList2);
            }
            Drawable drawable = lVar.f75080y;
            Drawable drawableNewDrawable = drawable != null ? drawable.getConstantState().newDrawable() : null;
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            navigationMenuItemView.setBackground(drawableNewDrawable);
            RippleDrawable rippleDrawable = lVar.f75053H;
            if (rippleDrawable != null) {
                navigationMenuItemView.setForeground(rippleDrawable.getConstantState().newDrawable());
            }
            g gVar = (g) arrayList.get(i10);
            navigationMenuItemView.setNeedsEmptyIcon(gVar.f75089b);
            int i11 = lVar.f75054L;
            int i12 = lVar.f75055M;
            navigationMenuItemView.setPadding(i11, i12, i11, i12);
            navigationMenuItemView.setIconPadding(lVar.f75056Q);
            if (lVar.f75062Y) {
                navigationMenuItemView.setIconSize(lVar.f75057T);
            }
            navigationMenuItemView.setMaxLines(lVar.f75065a0);
            navigationMenuItemView.f54898d0 = lVar.f75078k;
            navigationMenuItemView.c(gVar.f75088a);
            E.k(navigationMenuItemView, new m(this, i10, false));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final RecyclerView.D n(ViewGroup viewGroup, int i10) {
            l lVar = l.this;
            if (i10 == 0) {
                LayoutInflater layoutInflater = lVar.f75074f;
                a aVar = lVar.f75073e0;
                View viewInflate = layoutInflater.inflate(R.layout.design_navigation_item, viewGroup, false);
                i iVar = new i(viewInflate);
                viewInflate.setOnClickListener(aVar);
                return iVar;
            }
            if (i10 == 1) {
                return new k(lVar.f75074f.inflate(R.layout.design_navigation_item_subheader, viewGroup, false));
            }
            if (i10 == 2) {
                return new j(lVar.f75074f.inflate(R.layout.design_navigation_item_separator, viewGroup, false));
            }
            if (i10 != 3) {
                return null;
            }
            return new b(lVar.f75066b);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final void s(RecyclerView.D d10) {
            AbstractC0820l abstractC0820l = (AbstractC0820l) d10;
            if (abstractC0820l instanceof i) {
                NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) abstractC0820l.f33215a;
                FrameLayout frameLayout = navigationMenuItemView.f54900f0;
                if (frameLayout != null) {
                    frameLayout.removeAllViews();
                }
                navigationMenuItemView.f54899e0.setCompoundDrawables(null, null, null, null);
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final void w() {
            boolean z10;
            if (this.f75084f) {
                return;
            }
            this.f75084f = true;
            ArrayList<e> arrayList = this.f75082d;
            arrayList.clear();
            arrayList.add(new d());
            l lVar = l.this;
            int size = lVar.f75068c.l().size();
            boolean z11 = false;
            int i10 = -1;
            int i11 = 0;
            boolean z12 = false;
            int size2 = 0;
            while (i11 < size) {
                androidx.appcompat.view.menu.h hVar = lVar.f75068c.l().get(i11);
                if (hVar.isChecked()) {
                    x(hVar);
                }
                if (hVar.isCheckable()) {
                    hVar.d(z11);
                }
                if (hVar.hasSubMenu()) {
                    m mVar = hVar.f29470o;
                    if (mVar.hasVisibleItems()) {
                        if (i11 != 0) {
                            arrayList.add(new f(lVar.f75069c0, z11 ? 1 : 0));
                        }
                        arrayList.add(new g(hVar));
                        int size3 = mVar.f29434f.size();
                        int i12 = z11 ? 1 : 0;
                        int i13 = i12;
                        while (i12 < size3) {
                            androidx.appcompat.view.menu.h hVar2 = (androidx.appcompat.view.menu.h) mVar.getItem(i12);
                            if (hVar2.isVisible()) {
                                if (i13 == 0 && hVar2.getIcon() != null) {
                                    i13 = 1;
                                }
                                if (hVar2.isCheckable()) {
                                    hVar2.d(z11);
                                }
                                if (hVar.isChecked()) {
                                    x(hVar);
                                }
                                arrayList.add(new g(hVar2));
                            }
                            i12++;
                            z11 = false;
                        }
                        if (i13 != 0) {
                            int size4 = arrayList.size();
                            for (int size5 = arrayList.size(); size5 < size4; size5++) {
                                ((g) arrayList.get(size5)).f75089b = true;
                            }
                        }
                    }
                    z10 = true;
                } else {
                    int i14 = hVar.f29458b;
                    if (i14 != i10) {
                        size2 = arrayList.size();
                        z12 = hVar.getIcon() != null;
                        if (i11 != 0) {
                            size2++;
                            int i15 = lVar.f75069c0;
                            arrayList.add(new f(i15, i15));
                        }
                    } else {
                        if (!z12 && hVar.getIcon() != null) {
                            int size6 = arrayList.size();
                            for (int i16 = size2; i16 < size6; i16++) {
                                ((g) arrayList.get(i16)).f75089b = true;
                            }
                            z10 = true;
                            z12 = true;
                        }
                        g gVar = new g(hVar);
                        gVar.f75089b = z12;
                        arrayList.add(gVar);
                        i10 = i14;
                    }
                    z10 = true;
                    g gVar2 = new g(hVar);
                    gVar2.f75089b = z12;
                    arrayList.add(gVar2);
                    i10 = i14;
                }
                i11++;
                z11 = false;
            }
            this.f75084f = z11 ? 1 : 0;
        }

        public final void x(androidx.appcompat.view.menu.h hVar) {
            if (this.f75083e == hVar || !hVar.isCheckable()) {
                return;
            }
            androidx.appcompat.view.menu.h hVar2 = this.f75083e;
            if (hVar2 != null) {
                hVar2.setChecked(false);
            }
            this.f75083e = hVar;
            hVar.setChecked(true);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d implements e {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f75086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f75087b;

        public f(int i10, int i11) {
            this.f75086a = i10;
            this.f75087b = i11;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.appcompat.view.menu.h f75088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f75089b;

        public g(androidx.appcompat.view.menu.h hVar) {
            this.f75088a = hVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class h extends D {
        public h(NavigationMenuView navigationMenuView) {
            super(navigationMenuView);
        }

        @Override // androidx.recyclerview.widget.D, p468x2.C6757a
        public final void d(View view, p488y2.j jVar) {
            super.d(view, jVar);
            c cVar = l.this.f75072e;
            int i10 = 0;
            int i11 = 0;
            while (true) {
                l lVar = l.this;
                if (i10 >= lVar.f75072e.f75082d.size()) {
                    jVar.f84798a.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(i11, 1, false));
                    return;
                } else {
                    int iF = lVar.f75072e.f(i10);
                    if (iF == 0 || iF == 1) {
                        i11++;
                    }
                    i10++;
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class i extends AbstractC0820l {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class j extends AbstractC0820l {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class k extends AbstractC0820l {
    }

    /* JADX INFO: renamed from: rf.l$l, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC0820l extends RecyclerView.D {
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean e(androidx.appcompat.view.menu.h hVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void f(Parcelable parcelable) {
        androidx.appcompat.view.menu.h hVar;
        View actionView;
        o oVar;
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f75064a.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                c cVar = this.f75072e;
                cVar.getClass();
                int i10 = bundle2.getInt("android:menu:checked", 0);
                ArrayList<e> arrayList = cVar.f75082d;
                if (i10 != 0) {
                    cVar.f75084f = true;
                    int size = arrayList.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        e eVar = arrayList.get(i11);
                        if (eVar instanceof g) {
                            androidx.appcompat.view.menu.h hVar2 = ((g) eVar).f75088a;
                            if (hVar2.f29457a == i10) {
                                cVar.x(hVar2);
                                break;
                            }
                        }
                    }
                    cVar.f75084f = false;
                    cVar.w();
                }
                SparseArray sparseParcelableArray2 = bundle2.getSparseParcelableArray("android:menu:action_views");
                if (sparseParcelableArray2 != null) {
                    int size2 = arrayList.size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        e eVar2 = arrayList.get(i12);
                        if ((eVar2 instanceof g) && (actionView = (hVar = ((g) eVar2).f75088a).getActionView()) != null && (oVar = (o) sparseParcelableArray2.get(hVar.f29457a)) != null) {
                            actionView.restoreHierarchyState(oVar);
                        }
                    }
                }
            }
            SparseArray<Parcelable> sparseParcelableArray3 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray3 != null) {
                this.f75066b.restoreHierarchyState(sparseParcelableArray3);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean g(m mVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final int getId() {
        return this.f75070d;
    }

    @Override // androidx.appcompat.view.menu.j
    public final Parcelable h() {
        Bundle bundle = new Bundle();
        if (this.f75064a != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f75064a.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        c cVar = this.f75072e;
        if (cVar != null) {
            cVar.getClass();
            Bundle bundle2 = new Bundle();
            androidx.appcompat.view.menu.h hVar = cVar.f75083e;
            if (hVar != null) {
                bundle2.putInt("android:menu:checked", hVar.f29457a);
            }
            SparseArray<? extends Parcelable> sparseArray2 = new SparseArray<>();
            ArrayList<e> arrayList = cVar.f75082d;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                e eVar = arrayList.get(i10);
                if (eVar instanceof g) {
                    androidx.appcompat.view.menu.h hVar2 = ((g) eVar).f75088a;
                    View actionView = hVar2 != null ? hVar2.getActionView() : null;
                    if (actionView != null) {
                        o oVar = new o();
                        actionView.saveHierarchyState(oVar);
                        sparseArray2.put(hVar2.f29457a, oVar);
                    }
                }
            }
            bundle2.putSparseParcelableArray("android:menu:action_views", sparseArray2);
            bundle.putBundle("android:menu:adapter", bundle2);
        }
        if (this.f75066b != null) {
            SparseArray<Parcelable> sparseArray3 = new SparseArray<>();
            this.f75066b.saveHierarchyState(sparseArray3);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray3);
        }
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean i(androidx.appcompat.view.menu.h hVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void j(boolean z10) {
        c cVar = this.f75072e;
        if (cVar != null) {
            cVar.w();
            cVar.g();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean k() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void l(Context context, androidx.appcompat.view.menu.f fVar) {
        this.f75074f = LayoutInflater.from(context);
        this.f75068c = fVar;
        this.f75069c0 = context.getResources().getDimensionPixelOffset(R.dimen.design_navigation_separator_vertical_padding);
    }

    @Override // androidx.appcompat.view.menu.j
    public final void c(androidx.appcompat.view.menu.f fVar, boolean z10) {
    }
}
