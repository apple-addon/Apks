package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.AbstractC8601a;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.C8606f;
import androidx.appcompat.view.menu.C8608h;
import androidx.appcompat.view.menu.C8609i;
import androidx.appcompat.view.menu.InterfaceC8610j;
import androidx.appcompat.view.menu.InterfaceC8611k;
import androidx.appcompat.view.menu.SubMenuC8613m;
import com.apple.android.music.R;
import java.util.ArrayList;
import p784o.C20922a;
import p806p.AbstractC21291d;
import p806p.InterfaceC21293f;
import p821q.AbstractViewOnTouchListenerC21681I;
import p821q.C21701b0;
import p821q.C21717o;
import p943x2.AbstractC24880b;

/* JADX INFO: renamed from: androidx.appcompat.widget.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8657a extends AbstractC8601a implements AbstractC24880b.a {

    /* JADX INFO: renamed from: H */
    public boolean f30223H;

    /* JADX INFO: renamed from: L */
    public int f30224L;

    /* JADX INFO: renamed from: M */
    public int f30225M;

    /* JADX INFO: renamed from: Q */
    public int f30226Q;

    /* JADX INFO: renamed from: T */
    public boolean f30227T;

    /* JADX INFO: renamed from: U */
    public final SparseBooleanArray f30228U;

    /* JADX INFO: renamed from: V */
    public e f30229V;

    /* JADX INFO: renamed from: W */
    public a f30230W;

    /* JADX INFO: renamed from: X */
    public c f30231X;

    /* JADX INFO: renamed from: Y */
    public b f30232Y;

    /* JADX INFO: renamed from: Z */
    public final f f30233Z;

    /* JADX INFO: renamed from: a0 */
    public int f30234a0;

    /* JADX INFO: renamed from: k */
    public d f30235k;

    /* JADX INFO: renamed from: l */
    public Drawable f30236l;

    /* JADX INFO: renamed from: x */
    public boolean f30237x;

    /* JADX INFO: renamed from: y */
    public boolean f30238y;

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C8609i {
        public a(Context context, SubMenuC8613m subMenuC8613m, View view) {
            super(R.attr.actionOverflowMenuStyle, context, view, subMenuC8613m, false);
            if ((subMenuC8613m.f29942A.f29905x & 32) != 32) {
                View view2 = C8657a.this.f30235k;
                this.f29913e = view2 == null ? (View) C8657a.this.f29800h : view2;
            }
            f fVar = C8657a.this.f30233Z;
            this.f29916h = fVar;
            AbstractC21291d abstractC21291d = this.f29917i;
            if (abstractC21291d != null) {
                abstractC21291d.mo11210d(fVar);
            }
        }

        @Override // androidx.appcompat.view.menu.C8609i
        /* JADX INFO: renamed from: c */
        public final void mo11271c() {
            C8657a c8657a = C8657a.this;
            c8657a.f30230W = null;
            c8657a.f30234a0 = 0;
            super.mo11271c();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends ActionMenuItemView.AbstractC8600b {
        public b() {
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final e f30241a;

        public c(e eVar) {
            this.f30241a = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C8606f.a aVar;
            C8657a c8657a = C8657a.this;
            C8606f c8606f = c8657a.f29795c;
            if (c8606f != null && (aVar = c8606f.f29856e) != null) {
                aVar.mo11259b(c8606f);
            }
            View view = (View) c8657a.f29800h;
            if (view != null && view.getWindowToken() != null) {
                e eVar = this.f30241a;
                if (eVar.m11270b()) {
                    c8657a.f30229V = eVar;
                } else if (eVar.f29913e != null) {
                    eVar.m11272d(0, 0, false, false);
                    c8657a.f30229V = eVar;
                }
            }
            c8657a.f30231X = null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d extends C21717o implements ActionMenuView.InterfaceC8621a {

        /* JADX INFO: renamed from: androidx.appcompat.widget.a$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AbstractViewOnTouchListenerC21681I {
            public a(d dVar) {
                super(dVar);
            }

            @Override // p821q.AbstractViewOnTouchListenerC21681I
            /* JADX INFO: renamed from: b */
            public final InterfaceC21293f mo11201b() {
                e eVar = C8657a.this.f30229V;
                if (eVar == null) {
                    return null;
                }
                return eVar.m11269a();
            }

            @Override // p821q.AbstractViewOnTouchListenerC21681I
            /* JADX INFO: renamed from: c */
            public final boolean mo11202c() {
                C8657a.this.m11354n();
                return true;
            }

            @Override // p821q.AbstractViewOnTouchListenerC21681I
            /* JADX INFO: renamed from: d */
            public final boolean mo11355d() {
                C8657a c8657a = C8657a.this;
                if (c8657a.f30231X != null) {
                    return false;
                }
                c8657a.m11352b();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, R.attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            C21701b0.m28391a(this, getContentDescription());
            setOnTouchListener(new a(this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC8621a
        /* JADX INFO: renamed from: a */
        public final boolean mo11196a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC8621a
        /* JADX INFO: renamed from: b */
        public final boolean mo11197b() {
            return false;
        }

        @Override // android.view.View
        public final boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            C8657a.this.m11354n();
            return true;
        }

        @Override // android.widget.ImageView
        public final boolean setFrame(int i10, int i11, int i12, int i13) {
            boolean frame = super.setFrame(i10, i11, i12, i13);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                background.setHotspotBounds(paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e extends C8609i {
        public e(Context context, C8606f c8606f, View view) {
            super(R.attr.actionOverflowMenuStyle, context, view, c8606f, true);
            this.f29914f = 8388613;
            f fVar = C8657a.this.f30233Z;
            this.f29916h = fVar;
            AbstractC21291d abstractC21291d = this.f29917i;
            if (abstractC21291d != null) {
                abstractC21291d.mo11210d(fVar);
            }
        }

        @Override // androidx.appcompat.view.menu.C8609i
        /* JADX INFO: renamed from: c */
        public final void mo11271c() {
            C8657a c8657a = C8657a.this;
            C8606f c8606f = c8657a.f29795c;
            if (c8606f != null) {
                c8606f.m11235c(true);
            }
            c8657a.f30229V = null;
            super.mo11271c();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$f */
    /* JADX INFO: compiled from: MusicApp */
    public class f implements InterfaceC8610j.a {
        public f() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC8610j.a
        /* JADX INFO: renamed from: c */
        public final void mo11260c(C8606f c8606f, boolean z10) {
            if (c8606f instanceof SubMenuC8613m) {
                ((SubMenuC8613m) c8606f).f29943z.mo11243k().m11235c(false);
            }
            InterfaceC8610j.a aVar = C8657a.this.f29797e;
            if (aVar != null) {
                aVar.mo11260c(c8606f, z10);
            }
        }

        @Override // androidx.appcompat.view.menu.InterfaceC8610j.a
        /* JADX INFO: renamed from: d */
        public final boolean mo11261d(C8606f c8606f) {
            C8657a c8657a = C8657a.this;
            if (c8606f == c8657a.f29795c) {
                return false;
            }
            c8657a.f30234a0 = ((SubMenuC8613m) c8606f).f29942A.f29882a;
            InterfaceC8610j.a aVar = c8657a.f29797e;
            if (aVar != null) {
                return aVar.mo11261d(c8606f);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$g */
    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"BanParcelableUsage"})
    public static class g implements Parcelable {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public int f30247a;

        /* JADX INFO: renamed from: androidx.appcompat.widget.a$g$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<g> {
            @Override // android.os.Parcelable.Creator
            public final g createFromParcel(Parcel parcel) {
                g gVar = new g();
                gVar.f30247a = parcel.readInt();
                return gVar;
            }

            @Override // android.os.Parcelable.Creator
            public final g[] newArray(int i10) {
                return new g[i10];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f30247a);
        }
    }

    public C8657a(Context context) {
        this.f29793a = context;
        this.f29796d = LayoutInflater.from(context);
        this.f29798f = R.layout.abc_action_menu_layout;
        this.f29799g = R.layout.abc_action_menu_item_layout;
        this.f30228U = new SparseBooleanArray();
        this.f30233Z = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final View m11351a(C8608h c8608h, View view, ViewGroup viewGroup) {
        InterfaceC8611k.a aVar;
        View actionView = c8608h.getActionView();
        if (actionView == null || c8608h.m11264c()) {
            if (view instanceof InterfaceC8611k.a) {
                aVar = (InterfaceC8611k.a) view;
            } else {
                aVar = (InterfaceC8611k.a) this.f29796d.inflate(this.f29799g, viewGroup, false);
            }
            aVar.mo11198c(c8608h);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.f29800h);
            if (this.f30232Y == null) {
                this.f30232Y = new b();
            }
            actionMenuItemView.setPopupCallback(this.f30232Y);
            actionView = (View) aVar;
        }
        actionView.setVisibility(c8608h.f29881C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof ActionMenuView.C8623c)) {
            actionView.setLayoutParams(ActionMenuView.m11291m(layoutParams));
        }
        return actionView;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m11352b() {
        Object obj;
        c cVar = this.f30231X;
        if (cVar != null && (obj = this.f29800h) != null) {
            ((View) obj).removeCallbacks(cVar);
            this.f30231X = null;
            return true;
        }
        e eVar = this.f30229V;
        if (eVar == null) {
            return false;
        }
        if (eVar.m11270b()) {
            eVar.f29917i.dismiss();
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: c */
    public final void mo11209c(C8606f c8606f, boolean z10) {
        m11352b();
        a aVar = this.f30230W;
        if (aVar != null && aVar.m11270b()) {
            aVar.f29917i.dismiss();
        }
        InterfaceC8610j.a aVar2 = this.f29797e;
        if (aVar2 != null) {
            aVar2.mo11260c(c8606f, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: f */
    public final void mo11211f(Parcelable parcelable) {
        int i10;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof g) && (i10 = ((g) parcelable).f30247a) > 0 && (menuItemFindItem = this.f29795c.findItem(i10)) != null) {
            mo11212g((SubMenuC8613m) menuItemFindItem.getSubMenu());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: g */
    public final boolean mo11212g(SubMenuC8613m subMenuC8613m) {
        boolean z10;
        if (subMenuC8613m.hasVisibleItems()) {
            SubMenuC8613m subMenuC8613m2 = subMenuC8613m;
            while (true) {
                C8606f c8606f = subMenuC8613m2.f29943z;
                if (c8606f == this.f29795c) {
                    break;
                }
                subMenuC8613m2 = (SubMenuC8613m) c8606f;
            }
            ViewGroup viewGroup = (ViewGroup) this.f29800h;
            View view = null;
            view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = viewGroup.getChildAt(i10);
                    if ((childAt instanceof InterfaceC8611k.a) && ((InterfaceC8611k.a) childAt).getItemData() == subMenuC8613m2.f29942A) {
                        view = childAt;
                        break;
                    }
                }
            }
            if (view != null) {
                this.f30234a0 = subMenuC8613m.f29942A.f29882a;
                int size = subMenuC8613m.f29857f.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        z10 = false;
                        break;
                    }
                    MenuItem item = subMenuC8613m.getItem(i11);
                    if (item.isVisible() && item.getIcon() != null) {
                        z10 = true;
                        break;
                    }
                    i11++;
                }
                a aVar = new a(this.f29794b, subMenuC8613m, view);
                this.f30230W = aVar;
                aVar.f29915g = z10;
                AbstractC21291d abstractC21291d = aVar.f29917i;
                if (abstractC21291d != null) {
                    abstractC21291d.mo11219q(z10);
                }
                a aVar2 = this.f30230W;
                if (!aVar2.m11270b()) {
                    if (aVar2.f29913e == null) {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                    aVar2.m11272d(0, 0, false, false);
                }
                InterfaceC8610j.a aVar3 = this.f29797e;
                if (aVar3 != null) {
                    aVar3.mo11261d(subMenuC8613m);
                }
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: h */
    public final Parcelable mo11213h() {
        g gVar = new g();
        gVar.f30247a = this.f30234a0;
        return gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: j */
    public final void mo11214j(boolean z10) {
        int i10;
        ViewGroup viewGroup = (ViewGroup) this.f29800h;
        ArrayList<C8608h> arrayList = null;
        boolean z11 = false;
        if (viewGroup != null) {
            C8606f c8606f = this.f29795c;
            if (c8606f != null) {
                c8606f.m11241i();
                ArrayList<C8608h> arrayListM11244l = this.f29795c.m11244l();
                int size = arrayListM11244l.size();
                i10 = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    C8608h c8608h = arrayListM11244l.get(i11);
                    if ((c8608h.f29905x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i10);
                        C8608h itemData = childAt instanceof InterfaceC8611k.a ? ((InterfaceC8611k.a) childAt).getItemData() : null;
                        View viewM11351a = m11351a(c8608h, childAt, viewGroup);
                        if (c8608h != itemData) {
                            viewM11351a.setPressed(false);
                            viewM11351a.jumpDrawablesToCurrentState();
                        }
                        if (viewM11351a != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewM11351a.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewM11351a);
                            }
                            ((ViewGroup) this.f29800h).addView(viewM11351a, i10);
                        }
                        i10++;
                    }
                }
            } else {
                i10 = 0;
            }
            while (i10 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i10) == this.f30235k) {
                    i10++;
                } else {
                    viewGroup.removeViewAt(i10);
                }
            }
        }
        ((View) this.f29800h).requestLayout();
        C8606f c8606f2 = this.f29795c;
        if (c8606f2 != null) {
            c8606f2.m11241i();
            ArrayList<C8608h> arrayList2 = c8606f2.f29860i;
            int size2 = arrayList2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                AbstractC24880b abstractC24880b = arrayList2.get(i12).f29879A;
                if (abstractC24880b != null) {
                    abstractC24880b.setSubUiVisibilityListener(this);
                }
            }
        }
        C8606f c8606f3 = this.f29795c;
        if (c8606f3 != null) {
            c8606f3.m11241i();
            arrayList = c8606f3.f29861j;
        }
        if (this.f30238y && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z11 = !arrayList.get(0).f29881C;
            } else if (size3 > 0) {
                z11 = true;
            }
        }
        if (z11) {
            if (this.f30235k == null) {
                this.f30235k = new d(this.f29793a);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f30235k.getParent();
            if (viewGroup3 != this.f29800h) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f30235k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f29800h;
                d dVar = this.f30235k;
                actionMenuView.getClass();
                ActionMenuView.C8623c c8623cM11290l = ActionMenuView.m11290l();
                c8623cM11290l.f30013a = true;
                actionMenuView.addView(dVar, c8623cM11290l);
            }
        } else {
            d dVar2 = this.f30235k;
            if (dVar2 != null) {
                Object parent = dVar2.getParent();
                Object obj = this.f29800h;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f30235k);
                }
            }
        }
        ((ActionMenuView) this.f29800h).setOverflowReserved(this.f30238y);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: k */
    public final boolean mo11215k() {
        int size;
        ArrayList<C8608h> arrayListM11244l;
        int i10;
        boolean z10;
        C8657a c8657a = this;
        C8606f c8606f = c8657a.f29795c;
        if (c8606f != null) {
            arrayListM11244l = c8606f.m11244l();
            size = arrayListM11244l.size();
        } else {
            size = 0;
            arrayListM11244l = null;
        }
        int i11 = c8657a.f30226Q;
        int i12 = c8657a.f30225M;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) c8657a.f29800h;
        int i13 = 0;
        boolean z11 = false;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            i10 = 2;
            z10 = true;
            if (i13 >= size) {
                break;
            }
            C8608h c8608h = arrayListM11244l.get(i13);
            int i16 = c8608h.f29906y;
            if ((i16 & 2) == 2) {
                i14++;
            } else if ((i16 & 1) == 1) {
                i15++;
            } else {
                z11 = true;
            }
            if (c8657a.f30227T && c8608h.f29881C) {
                i11 = 0;
            }
            i13++;
        }
        if (c8657a.f30238y && (z11 || i15 + i14 > i11)) {
            i11--;
        }
        int i17 = i11 - i14;
        SparseBooleanArray sparseBooleanArray = c8657a.f30228U;
        sparseBooleanArray.clear();
        int i18 = 0;
        int i19 = 0;
        while (i18 < size) {
            C8608h c8608h2 = arrayListM11244l.get(i18);
            int i20 = c8608h2.f29906y;
            boolean z12 = (i20 & 2) == i10 ? z10 : false;
            int i21 = c8608h2.f29883b;
            if (z12) {
                View viewM11351a = c8657a.m11351a(c8608h2, null, viewGroup);
                viewM11351a.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewM11351a.getMeasuredWidth();
                i12 -= measuredWidth;
                if (i19 == 0) {
                    i19 = measuredWidth;
                }
                if (i21 != 0) {
                    sparseBooleanArray.put(i21, z10);
                }
                c8608h2.m11266e(z10);
            } else {
                if ((i20 & 1) == z10) {
                    boolean z13 = sparseBooleanArray.get(i21);
                    boolean z14 = ((i17 > 0 || z13) && i12 > 0) ? z10 : false;
                    if (z14) {
                        View viewM11351a2 = c8657a.m11351a(c8608h2, null, viewGroup);
                        viewM11351a2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewM11351a2.getMeasuredWidth();
                        i12 -= measuredWidth2;
                        if (i19 == 0) {
                            i19 = measuredWidth2;
                        }
                        z14 &= i12 + i19 > 0;
                    }
                    if (z14 && i21 != 0) {
                        sparseBooleanArray.put(i21, true);
                    } else if (z13) {
                        sparseBooleanArray.put(i21, false);
                        for (int i22 = 0; i22 < i18; i22++) {
                            C8608h c8608h3 = arrayListM11244l.get(i22);
                            if (c8608h3.f29883b == i21) {
                                if ((c8608h3.f29905x & 32) == 32) {
                                    i17++;
                                }
                                c8608h3.m11266e(false);
                            }
                        }
                    }
                    if (z14) {
                        i17--;
                    }
                    c8608h2.m11266e(z14);
                } else {
                    c8608h2.m11266e(false);
                }
                i18++;
                i10 = 2;
                c8657a = this;
                z10 = true;
            }
            i18++;
            i10 = 2;
            c8657a = this;
            z10 = true;
        }
        return z10;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: l */
    public final void mo11228l(Context context, C8606f c8606f) {
        this.f29794b = context;
        LayoutInflater.from(context);
        this.f29795c = c8606f;
        Resources resources = context.getResources();
        C20922a c20922aM27501a = C20922a.m27501a(context);
        if (!this.f30223H) {
            this.f30238y = true;
        }
        this.f30224L = c20922aM27501a.f67905a.getResources().getDisplayMetrics().widthPixels / 2;
        this.f30226Q = c20922aM27501a.m27502b();
        int measuredWidth = this.f30224L;
        if (this.f30238y) {
            if (this.f30235k == null) {
                d dVar = new d(this.f29793a);
                this.f30235k = dVar;
                if (this.f30237x) {
                    dVar.setImageDrawable(this.f30236l);
                    this.f30236l = null;
                    this.f30237x = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f30235k.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f30235k.getMeasuredWidth();
        } else {
            this.f30235k = null;
        }
        this.f30225M = measuredWidth;
        float f10 = resources.getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m11353m() {
        e eVar = this.f30229V;
        return eVar != null && eVar.m11270b();
    }

    /* JADX INFO: renamed from: n */
    public final boolean m11354n() {
        C8606f c8606f;
        if (!this.f30238y || m11353m() || (c8606f = this.f29795c) == null || this.f29800h == null || this.f30231X != null) {
            return false;
        }
        c8606f.m11241i();
        if (c8606f.f29861j.isEmpty()) {
            return false;
        }
        c cVar = new c(new e(this.f29794b, this.f29795c, this.f30235k));
        this.f30231X = cVar;
        ((View) this.f29800h).post(cVar);
        return true;
    }
}
