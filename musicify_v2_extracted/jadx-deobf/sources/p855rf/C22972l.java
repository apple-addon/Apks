package p855rf;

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
import androidx.appcompat.view.menu.C8606f;
import androidx.appcompat.view.menu.C8608h;
import androidx.appcompat.view.menu.InterfaceC8610j;
import androidx.appcompat.view.menu.SubMenuC8613m;
import androidx.recyclerview.widget.C9382D;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.google.android.material.internal.NavigationMenuItemView;
import com.google.android.material.internal.NavigationMenuView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p943x2.C24861E;
import p943x2.C24873Q;
import p965y2.C25281j;

/* JADX INFO: renamed from: rf.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22972l implements InterfaceC8610j {

    /* JADX INFO: renamed from: H */
    public RippleDrawable f76777H;

    /* JADX INFO: renamed from: L */
    public int f76778L;

    /* JADX INFO: renamed from: M */
    public int f76779M;

    /* JADX INFO: renamed from: Q */
    public int f76780Q;

    /* JADX INFO: renamed from: T */
    public int f76781T;

    /* JADX INFO: renamed from: U */
    public int f76782U;

    /* JADX INFO: renamed from: V */
    public int f76783V;

    /* JADX INFO: renamed from: W */
    public int f76784W;

    /* JADX INFO: renamed from: X */
    public int f76785X;

    /* JADX INFO: renamed from: Y */
    public boolean f76786Y;

    /* JADX INFO: renamed from: a */
    public NavigationMenuView f76788a;

    /* JADX INFO: renamed from: a0 */
    public int f76789a0;

    /* JADX INFO: renamed from: b */
    public LinearLayout f76790b;

    /* JADX INFO: renamed from: b0 */
    public int f76791b0;

    /* JADX INFO: renamed from: c */
    public C8606f f76792c;

    /* JADX INFO: renamed from: c0 */
    public int f76793c0;

    /* JADX INFO: renamed from: d */
    public int f76794d;

    /* JADX INFO: renamed from: e */
    public c f76796e;

    /* JADX INFO: renamed from: f */
    public LayoutInflater f76798f;

    /* JADX INFO: renamed from: h */
    public ColorStateList f76800h;

    /* JADX INFO: renamed from: l */
    public ColorStateList f76803l;

    /* JADX INFO: renamed from: x */
    public ColorStateList f76804x;

    /* JADX INFO: renamed from: y */
    public Drawable f76805y;

    /* JADX INFO: renamed from: g */
    public int f76799g = 0;

    /* JADX INFO: renamed from: j */
    public int f76801j = 0;

    /* JADX INFO: renamed from: k */
    public boolean f76802k = true;

    /* JADX INFO: renamed from: Z */
    public boolean f76787Z = true;

    /* JADX INFO: renamed from: d0 */
    public int f76795d0 = -1;

    /* JADX INFO: renamed from: e0 */
    public final a f76797e0 = new a();

    /* JADX INFO: renamed from: rf.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) view;
            C22972l c22972l = C22972l.this;
            c cVar = c22972l.f76796e;
            boolean z10 = true;
            if (cVar != null) {
                cVar.f76809f = true;
            }
            C8608h itemData = navigationMenuItemView.getItemData();
            boolean zM11249q = c22972l.f76792c.m11249q(itemData, c22972l, 0);
            if (itemData != null && itemData.isCheckable() && zM11249q) {
                c22972l.f76796e.m29309x(itemData);
            } else {
                z10 = false;
            }
            c cVar2 = c22972l.f76796e;
            if (cVar2 != null) {
                cVar2.f76809f = false;
            }
            if (z10) {
                c22972l.mo11214j(false);
            }
        }
    }

    /* JADX INFO: renamed from: rf.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends l {
    }

    /* JADX INFO: renamed from: rf.l$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends RecyclerView.AbstractC9405f<l> {

        /* JADX INFO: renamed from: d */
        public final ArrayList<e> f76807d = new ArrayList<>();

        /* JADX INFO: renamed from: e */
        public C8608h f76808e;

        /* JADX INFO: renamed from: f */
        public boolean f76809f;

        public c() {
            m29308w();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
        /* JADX INFO: renamed from: d */
        public final int mo8627d() {
            return this.f76807d.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
        /* JADX INFO: renamed from: e */
        public final long mo194e(int i10) {
            return i10;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
        /* JADX INFO: renamed from: f */
        public final int mo10768f(int i10) {
            e eVar = this.f76807d.get(i10);
            if (eVar instanceof f) {
                return 2;
            }
            if (eVar instanceof d) {
                return 3;
            }
            if (eVar instanceof g) {
                return ((g) eVar).f76813a.hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
        /* JADX INFO: renamed from: l */
        public final void mo196l(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
            int iMo10768f = mo10768f(i10);
            ArrayList<e> arrayList = this.f76807d;
            C22972l c22972l = C22972l.this;
            View view = ((l) abstractC9399D).f33718a;
            if (iMo10768f != 0) {
                if (iMo10768f != 1) {
                    if (iMo10768f != 2) {
                        return;
                    }
                    f fVar = (f) arrayList.get(i10);
                    view.setPadding(c22972l.f76782U, fVar.f76811a, c22972l.f76783V, fVar.f76812b);
                    return;
                }
                TextView textView = (TextView) view;
                textView.setText(((g) arrayList.get(i10)).f76813a.f29886e);
                textView.setTextAppearance(c22972l.f76799g);
                textView.setPadding(c22972l.f76784W, textView.getPaddingTop(), c22972l.f76785X, textView.getPaddingBottom());
                ColorStateList colorStateList = c22972l.f76800h;
                if (colorStateList != null) {
                    textView.setTextColor(colorStateList);
                }
                C24861E.m30926k(textView, new C22973m(this, i10, true));
                return;
            }
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) view;
            navigationMenuItemView.setIconTintList(c22972l.f76804x);
            navigationMenuItemView.setTextAppearance(c22972l.f76801j);
            ColorStateList colorStateList2 = c22972l.f76803l;
            if (colorStateList2 != null) {
                navigationMenuItemView.setTextColor(colorStateList2);
            }
            Drawable drawable = c22972l.f76805y;
            Drawable drawableNewDrawable = drawable != null ? drawable.getConstantState().newDrawable() : null;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            navigationMenuItemView.setBackground(drawableNewDrawable);
            RippleDrawable rippleDrawable = c22972l.f76777H;
            if (rippleDrawable != null) {
                navigationMenuItemView.setForeground(rippleDrawable.getConstantState().newDrawable());
            }
            g gVar = (g) arrayList.get(i10);
            navigationMenuItemView.setNeedsEmptyIcon(gVar.f76814b);
            int i11 = c22972l.f76778L;
            int i12 = c22972l.f76779M;
            navigationMenuItemView.setPadding(i11, i12, i11, i12);
            navigationMenuItemView.setIconPadding(c22972l.f76780Q);
            if (c22972l.f76786Y) {
                navigationMenuItemView.setIconSize(c22972l.f76781T);
            }
            navigationMenuItemView.setMaxLines(c22972l.f76789a0);
            navigationMenuItemView.f56359d0 = c22972l.f76802k;
            navigationMenuItemView.mo11198c(gVar.f76813a);
            C24861E.m30926k(navigationMenuItemView, new C22973m(this, i10, false));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
        /* JADX INFO: renamed from: n */
        public final RecyclerView.AbstractC9399D mo197n(ViewGroup viewGroup, int i10) {
            C22972l c22972l = C22972l.this;
            if (i10 == 0) {
                LayoutInflater layoutInflater = c22972l.f76798f;
                a aVar = c22972l.f76797e0;
                View viewInflate = layoutInflater.inflate(R.layout.design_navigation_item, viewGroup, false);
                i iVar = new i(viewInflate);
                viewInflate.setOnClickListener(aVar);
                return iVar;
            }
            if (i10 == 1) {
                return new k(c22972l.f76798f.inflate(R.layout.design_navigation_item_subheader, viewGroup, false));
            }
            if (i10 == 2) {
                return new j(c22972l.f76798f.inflate(R.layout.design_navigation_item_separator, viewGroup, false));
            }
            if (i10 != 3) {
                return null;
            }
            return new b(c22972l.f76790b);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
        /* JADX INFO: renamed from: s */
        public final void mo201s(RecyclerView.AbstractC9399D abstractC9399D) {
            l lVar = (l) abstractC9399D;
            if (lVar instanceof i) {
                NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) lVar.f33718a;
                FrameLayout frameLayout = navigationMenuItemView.f56361f0;
                if (frameLayout != null) {
                    frameLayout.removeAllViews();
                }
                navigationMenuItemView.f56360e0.setCompoundDrawables(null, null, null, null);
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
        /* JADX INFO: renamed from: w */
        public final void m29308w() {
            boolean z10;
            if (this.f76809f) {
                return;
            }
            this.f76809f = true;
            ArrayList<e> arrayList = this.f76807d;
            arrayList.clear();
            arrayList.add(new d());
            C22972l c22972l = C22972l.this;
            int size = c22972l.f76792c.m11244l().size();
            boolean z11 = false;
            int i10 = -1;
            int i11 = 0;
            boolean z12 = false;
            int size2 = 0;
            while (i11 < size) {
                C8608h c8608h = c22972l.f76792c.m11244l().get(i11);
                if (c8608h.isChecked()) {
                    m29309x(c8608h);
                }
                if (c8608h.isCheckable()) {
                    c8608h.m11265d(z11);
                }
                if (c8608h.hasSubMenu()) {
                    SubMenuC8613m subMenuC8613m = c8608h.f29896o;
                    if (subMenuC8613m.hasVisibleItems()) {
                        if (i11 != 0) {
                            arrayList.add(new f(c22972l.f76793c0, z11 ? 1 : 0));
                        }
                        arrayList.add(new g(c8608h));
                        int size3 = subMenuC8613m.f29857f.size();
                        int i12 = z11 ? 1 : 0;
                        int i13 = i12;
                        while (i12 < size3) {
                            C8608h c8608h2 = (C8608h) subMenuC8613m.getItem(i12);
                            if (c8608h2.isVisible()) {
                                if (i13 == 0 && c8608h2.getIcon() != null) {
                                    i13 = 1;
                                }
                                if (c8608h2.isCheckable()) {
                                    c8608h2.m11265d(z11);
                                }
                                if (c8608h.isChecked()) {
                                    m29309x(c8608h);
                                }
                                arrayList.add(new g(c8608h2));
                            }
                            i12++;
                            z11 = false;
                        }
                        if (i13 != 0) {
                            int size4 = arrayList.size();
                            for (int size5 = arrayList.size(); size5 < size4; size5++) {
                                ((g) arrayList.get(size5)).f76814b = true;
                            }
                        }
                    }
                    z10 = true;
                } else {
                    int i14 = c8608h.f29883b;
                    if (i14 != i10) {
                        size2 = arrayList.size();
                        z12 = c8608h.getIcon() != null;
                        if (i11 != 0) {
                            size2++;
                            int i15 = c22972l.f76793c0;
                            arrayList.add(new f(i15, i15));
                        }
                    } else {
                        if (!z12 && c8608h.getIcon() != null) {
                            int size6 = arrayList.size();
                            for (int i16 = size2; i16 < size6; i16++) {
                                ((g) arrayList.get(i16)).f76814b = true;
                            }
                            z10 = true;
                            z12 = true;
                        }
                        g gVar = new g(c8608h);
                        gVar.f76814b = z12;
                        arrayList.add(gVar);
                        i10 = i14;
                    }
                    z10 = true;
                    g gVar2 = new g(c8608h);
                    gVar2.f76814b = z12;
                    arrayList.add(gVar2);
                    i10 = i14;
                }
                i11++;
                z11 = false;
            }
            this.f76809f = z11 ? 1 : 0;
        }

        /* JADX INFO: renamed from: x */
        public final void m29309x(C8608h c8608h) {
            if (this.f76808e == c8608h || !c8608h.isCheckable()) {
                return;
            }
            C8608h c8608h2 = this.f76808e;
            if (c8608h2 != null) {
                c8608h2.setChecked(false);
            }
            this.f76808e = c8608h;
            c8608h.setChecked(true);
        }
    }

    /* JADX INFO: renamed from: rf.l$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d implements e {
    }

    /* JADX INFO: renamed from: rf.l$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e {
    }

    /* JADX INFO: renamed from: rf.l$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f implements e {

        /* JADX INFO: renamed from: a */
        public final int f76811a;

        /* JADX INFO: renamed from: b */
        public final int f76812b;

        public f(int i10, int i11) {
            this.f76811a = i10;
            this.f76812b = i11;
        }
    }

    /* JADX INFO: renamed from: rf.l$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class g implements e {

        /* JADX INFO: renamed from: a */
        public final C8608h f76813a;

        /* JADX INFO: renamed from: b */
        public boolean f76814b;

        public g(C8608h c8608h) {
            this.f76813a = c8608h;
        }
    }

    /* JADX INFO: renamed from: rf.l$h */
    /* JADX INFO: compiled from: MusicApp */
    public class h extends C9382D {
        public h(NavigationMenuView navigationMenuView) {
            super(navigationMenuView);
        }

        @Override // androidx.recyclerview.widget.C9382D, p943x2.C24879a
        /* JADX INFO: renamed from: d */
        public final void mo1513d(View view, C25281j c25281j) {
            super.mo1513d(view, c25281j);
            c cVar = C22972l.this.f76796e;
            int i10 = 0;
            int i11 = 0;
            while (true) {
                C22972l c22972l = C22972l.this;
                if (i10 >= c22972l.f76796e.f76807d.size()) {
                    c25281j.f86683a.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(i11, 1, false));
                    return;
                } else {
                    int iMo10768f = c22972l.f76796e.mo10768f(i10);
                    if (iMo10768f == 0 || iMo10768f == 1) {
                        i11++;
                    }
                    i10++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: rf.l$i */
    /* JADX INFO: compiled from: MusicApp */
    public static class i extends l {
    }

    /* JADX INFO: renamed from: rf.l$j */
    /* JADX INFO: compiled from: MusicApp */
    public static class j extends l {
    }

    /* JADX INFO: renamed from: rf.l$k */
    /* JADX INFO: compiled from: MusicApp */
    public static class k extends l {
    }

    /* JADX INFO: renamed from: rf.l$l */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class l extends RecyclerView.AbstractC9399D {
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: e */
    public final boolean mo11205e(C8608h c8608h) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: f */
    public final void mo11211f(Parcelable parcelable) {
        C8608h c8608h;
        View actionView;
        C22975o c22975o;
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f76788a.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                c cVar = this.f76796e;
                cVar.getClass();
                int i10 = bundle2.getInt("android:menu:checked", 0);
                ArrayList<e> arrayList = cVar.f76807d;
                if (i10 != 0) {
                    cVar.f76809f = true;
                    int size = arrayList.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        e eVar = arrayList.get(i11);
                        if (eVar instanceof g) {
                            C8608h c8608h2 = ((g) eVar).f76813a;
                            if (c8608h2.f29882a == i10) {
                                cVar.m29309x(c8608h2);
                                break;
                            }
                        }
                    }
                    cVar.f76809f = false;
                    cVar.m29308w();
                }
                SparseArray sparseParcelableArray2 = bundle2.getSparseParcelableArray("android:menu:action_views");
                if (sparseParcelableArray2 != null) {
                    int size2 = arrayList.size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        e eVar2 = arrayList.get(i12);
                        if ((eVar2 instanceof g) && (actionView = (c8608h = ((g) eVar2).f76813a).getActionView()) != null && (c22975o = (C22975o) sparseParcelableArray2.get(c8608h.f29882a)) != null) {
                            actionView.restoreHierarchyState(c22975o);
                        }
                    }
                }
            }
            SparseArray<Parcelable> sparseParcelableArray3 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray3 != null) {
                this.f76790b.restoreHierarchyState(sparseParcelableArray3);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: g */
    public final boolean mo11212g(SubMenuC8613m subMenuC8613m) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    public final int getId() {
        return this.f76794d;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: h */
    public final Parcelable mo11213h() {
        Bundle bundle = new Bundle();
        if (this.f76788a != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f76788a.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        c cVar = this.f76796e;
        if (cVar != null) {
            cVar.getClass();
            Bundle bundle2 = new Bundle();
            C8608h c8608h = cVar.f76808e;
            if (c8608h != null) {
                bundle2.putInt("android:menu:checked", c8608h.f29882a);
            }
            SparseArray<? extends Parcelable> sparseArray2 = new SparseArray<>();
            ArrayList<e> arrayList = cVar.f76807d;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                e eVar = arrayList.get(i10);
                if (eVar instanceof g) {
                    C8608h c8608h2 = ((g) eVar).f76813a;
                    View actionView = c8608h2 != null ? c8608h2.getActionView() : null;
                    if (actionView != null) {
                        C22975o c22975o = new C22975o();
                        actionView.saveHierarchyState(c22975o);
                        sparseArray2.put(c8608h2.f29882a, c22975o);
                    }
                }
            }
            bundle2.putSparseParcelableArray("android:menu:action_views", sparseArray2);
            bundle.putBundle("android:menu:adapter", bundle2);
        }
        if (this.f76790b != null) {
            SparseArray<Parcelable> sparseArray3 = new SparseArray<>();
            this.f76790b.saveHierarchyState(sparseArray3);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray3);
        }
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: i */
    public final boolean mo11206i(C8608h c8608h) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: j */
    public final void mo11214j(boolean z10) {
        c cVar = this.f76796e;
        if (cVar != null) {
            cVar.m29308w();
            cVar.m13533g();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: k */
    public final boolean mo11215k() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: l */
    public final void mo11228l(Context context, C8606f c8606f) {
        this.f76798f = LayoutInflater.from(context);
        this.f76792c = c8606f;
        this.f76793c0 = context.getResources().getDimensionPixelOffset(R.dimen.design_navigation_separator_vertical_padding);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: c */
    public final void mo11209c(C8606f c8606f, boolean z10) {
    }
}
