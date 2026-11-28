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
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.view.menu.m;
import com.apple.android.music.R;
import java.util.ArrayList;
import p330q.C5736o;
import p330q.I;
import p330q.b0;
import p468x2.AbstractC6758b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends androidx.appcompat.view.menu.a implements AbstractC6758b.a {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f29790H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f29791L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f29792M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f29793Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f29794T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final SparseBooleanArray f29795U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public e f29796V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public C0343a f29797W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public c f29798X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public b f29799Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final f f29800Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f29801a0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d f29802k;
    public Drawable l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f29803x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f29804y;

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0343a extends i {
        public C0343a(Context context, m mVar, View view) {
            super(R.attr.actionOverflowMenuStyle, context, view, mVar, false);
            if ((mVar.f29514A.f29478x & 32) != 32) {
                View view2 = a.this.f29802k;
                this.f29486e = view2 == null ? (View) a.this.f29378h : view2;
            }
            f fVar = a.this.f29800Z;
            this.f29489h = fVar;
            p310p.d dVar = this.f29490i;
            if (dVar != null) {
                dVar.d(fVar);
            }
        }

        @Override // androidx.appcompat.view.menu.i
        public final void c() {
            a aVar = a.this;
            aVar.f29797W = null;
            aVar.f29801a0 = 0;
            super.c();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends ActionMenuItemView.b {
        public b() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f29806a;

        public c(e eVar) {
            this.f29806a = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            androidx.appcompat.view.menu.f.a aVar;
            a aVar2 = a.this;
            androidx.appcompat.view.menu.f fVar = aVar2.f29373c;
            if (fVar != null && (aVar = fVar.f29433e) != null) {
                aVar.b(fVar);
            }
            View view = (View) aVar2.f29378h;
            if (view != null && view.getWindowToken() != null) {
                e eVar = this.f29806a;
                if (eVar.b()) {
                    aVar2.f29796V = eVar;
                } else if (eVar.f29486e != null) {
                    eVar.d(0, 0, false, false);
                    aVar2.f29796V = eVar;
                }
            }
            aVar2.f29798X = null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends C5736o implements ActionMenuView.a {

        /* JADX INFO: renamed from: androidx.appcompat.widget.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0344a extends I {
            public C0344a(d dVar) {
                super(dVar);
            }

            @Override // p330q.I
            public final p310p.f b() {
                e eVar = a.this.f29796V;
                if (eVar == null) {
                    return null;
                }
                return eVar.a();
            }

            @Override // p330q.I
            public final boolean c() {
                a.this.n();
                return true;
            }

            @Override // p330q.I
            public final boolean d() {
                a aVar = a.this;
                if (aVar.f29798X != null) {
                    return false;
                }
                aVar.b();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, R.attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            b0.a(this, getContentDescription());
            setOnTouchListener(new C0344a(this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public final boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public final boolean b() {
            return false;
        }

        @Override // android.view.View
        public final boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            a.this.n();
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

    /* JADX INFO: compiled from: MusicApp */
    public class e extends i {
        public e(Context context, androidx.appcompat.view.menu.f fVar, View view) {
            super(R.attr.actionOverflowMenuStyle, context, view, fVar, true);
            this.f29487f = 8388613;
            f fVar2 = a.this.f29800Z;
            this.f29489h = fVar2;
            p310p.d dVar = this.f29490i;
            if (dVar != null) {
                dVar.d(fVar2);
            }
        }

        @Override // androidx.appcompat.view.menu.i
        public final void c() {
            a aVar = a.this;
            androidx.appcompat.view.menu.f fVar = aVar.f29373c;
            if (fVar != null) {
                fVar.c(true);
            }
            aVar.f29796V = null;
            super.c();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f implements j.a {
        public f() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void c(androidx.appcompat.view.menu.f fVar, boolean z10) {
            if (fVar instanceof m) {
                ((m) fVar).f29515z.k().c(false);
            }
            j.a aVar = a.this.f29375e;
            if (aVar != null) {
                aVar.c(fVar, z10);
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean d(androidx.appcompat.view.menu.f fVar) {
            a aVar = a.this;
            if (fVar == aVar.f29373c) {
                return false;
            }
            aVar.f29801a0 = ((m) fVar).f29514A.f29457a;
            j.a aVar2 = aVar.f29375e;
            if (aVar2 != null) {
                return aVar2.d(fVar);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"BanParcelableUsage"})
    public static class g implements Parcelable {
        public static final Parcelable.Creator<g> CREATOR = new C0345a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f29811a;

        /* JADX INFO: renamed from: androidx.appcompat.widget.a$g$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0345a implements Parcelable.Creator<g> {
            @Override // android.os.Parcelable.Creator
            public final g createFromParcel(Parcel parcel) {
                g gVar = new g();
                gVar.f29811a = parcel.readInt();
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
            parcel.writeInt(this.f29811a);
        }
    }

    public a(Context context) {
        this.f29371a = context;
        this.f29374d = LayoutInflater.from(context);
        this.f29376f = R.layout.abc_action_menu_layout;
        this.f29377g = R.layout.abc_action_menu_item_layout;
        this.f29795U = new SparseBooleanArray();
        this.f29800Z = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View a(h hVar, View view, ViewGroup viewGroup) {
        k.a aVar;
        View actionView = hVar.getActionView();
        if (actionView == null || hVar.c()) {
            if (view instanceof k.a) {
                aVar = (k.a) view;
            } else {
                aVar = (k.a) this.f29374d.inflate(this.f29377g, viewGroup, false);
            }
            aVar.c(hVar);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.f29378h);
            if (this.f29799Y == null) {
                this.f29799Y = new b();
            }
            actionMenuItemView.setPopupCallback(this.f29799Y);
            actionView = (View) aVar;
        }
        actionView.setVisibility(hVar.f29456C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof ActionMenuView.c)) {
            actionView.setLayoutParams(ActionMenuView.m(layoutParams));
        }
        return actionView;
    }

    public final boolean b() {
        Object obj;
        c cVar = this.f29798X;
        if (cVar != null && (obj = this.f29378h) != null) {
            ((View) obj).removeCallbacks(cVar);
            this.f29798X = null;
            return true;
        }
        e eVar = this.f29796V;
        if (eVar == null) {
            return false;
        }
        if (eVar.b()) {
            eVar.f29490i.dismiss();
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void c(androidx.appcompat.view.menu.f fVar, boolean z10) {
        b();
        C0343a c0343a = this.f29797W;
        if (c0343a != null && c0343a.b()) {
            c0343a.f29490i.dismiss();
        }
        j.a aVar = this.f29375e;
        if (aVar != null) {
            aVar.c(fVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void f(Parcelable parcelable) {
        int i10;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof g) && (i10 = ((g) parcelable).f29811a) > 0 && (menuItemFindItem = this.f29373c.findItem(i10)) != null) {
            g((m) menuItemFindItem.getSubMenu());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.j
    public final boolean g(m mVar) {
        boolean z10;
        if (mVar.hasVisibleItems()) {
            m mVar2 = mVar;
            while (true) {
                androidx.appcompat.view.menu.f fVar = mVar2.f29515z;
                if (fVar == this.f29373c) {
                    break;
                }
                mVar2 = (m) fVar;
            }
            ViewGroup viewGroup = (ViewGroup) this.f29378h;
            View view = null;
            view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = viewGroup.getChildAt(i10);
                    if ((childAt instanceof k.a) && ((k.a) childAt).getItemData() == mVar2.f29514A) {
                        view = childAt;
                        break;
                    }
                }
            }
            if (view != null) {
                this.f29801a0 = mVar.f29514A.f29457a;
                int size = mVar.f29434f.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        z10 = false;
                        break;
                    }
                    MenuItem item = mVar.getItem(i11);
                    if (item.isVisible() && item.getIcon() != null) {
                        z10 = true;
                        break;
                    }
                    i11++;
                }
                C0343a c0343a = new C0343a(this.f29372b, mVar, view);
                this.f29797W = c0343a;
                c0343a.f29488g = z10;
                p310p.d dVar = c0343a.f29490i;
                if (dVar != null) {
                    dVar.q(z10);
                }
                C0343a c0343a2 = this.f29797W;
                if (!c0343a2.b()) {
                    if (c0343a2.f29486e == null) {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                    c0343a2.d(0, 0, false, false);
                }
                j.a aVar = this.f29375e;
                if (aVar != null) {
                    aVar.d(mVar);
                }
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final Parcelable h() {
        g gVar = new g();
        gVar.f29811a = this.f29801a0;
        return gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.j
    public final void j(boolean z10) {
        int i10;
        ViewGroup viewGroup = (ViewGroup) this.f29378h;
        ArrayList<h> arrayList = null;
        boolean z11 = false;
        if (viewGroup != null) {
            androidx.appcompat.view.menu.f fVar = this.f29373c;
            if (fVar != null) {
                fVar.i();
                ArrayList<h> arrayListL = this.f29373c.l();
                int size = arrayListL.size();
                i10 = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    h hVar = arrayListL.get(i11);
                    if ((hVar.f29478x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i10);
                        h itemData = childAt instanceof k.a ? ((k.a) childAt).getItemData() : null;
                        View viewA = a(hVar, childAt, viewGroup);
                        if (hVar != itemData) {
                            viewA.setPressed(false);
                            viewA.jumpDrawablesToCurrentState();
                        }
                        if (viewA != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewA.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewA);
                            }
                            ((ViewGroup) this.f29378h).addView(viewA, i10);
                        }
                        i10++;
                    }
                }
            } else {
                i10 = 0;
            }
            while (i10 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i10) == this.f29802k) {
                    i10++;
                } else {
                    viewGroup.removeViewAt(i10);
                }
            }
        }
        ((View) this.f29378h).requestLayout();
        androidx.appcompat.view.menu.f fVar2 = this.f29373c;
        if (fVar2 != null) {
            fVar2.i();
            ArrayList<h> arrayList2 = fVar2.f29437i;
            int size2 = arrayList2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                AbstractC6758b abstractC6758b = arrayList2.get(i12).f29454A;
                if (abstractC6758b != null) {
                    abstractC6758b.setSubUiVisibilityListener(this);
                }
            }
        }
        androidx.appcompat.view.menu.f fVar3 = this.f29373c;
        if (fVar3 != null) {
            fVar3.i();
            arrayList = fVar3.f29438j;
        }
        if (this.f29804y && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z11 = !arrayList.get(0).f29456C;
            } else if (size3 > 0) {
                z11 = true;
            }
        }
        if (z11) {
            if (this.f29802k == null) {
                this.f29802k = new d(this.f29371a);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f29802k.getParent();
            if (viewGroup3 != this.f29378h) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f29802k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f29378h;
                d dVar = this.f29802k;
                actionMenuView.getClass();
                ActionMenuView.c cVarL = ActionMenuView.l();
                cVarL.f29583a = true;
                actionMenuView.addView(dVar, cVarL);
            }
        } else {
            d dVar2 = this.f29802k;
            if (dVar2 != null) {
                Object parent = dVar2.getParent();
                Object obj = this.f29378h;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f29802k);
                }
            }
        }
        ((ActionMenuView) this.f29378h).setOverflowReserved(this.f29804y);
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean k() {
        int size;
        ArrayList<h> arrayListL;
        int i10;
        boolean z10;
        a aVar = this;
        androidx.appcompat.view.menu.f fVar = aVar.f29373c;
        if (fVar != null) {
            arrayListL = fVar.l();
            size = arrayListL.size();
        } else {
            size = 0;
            arrayListL = null;
        }
        int i11 = aVar.f29793Q;
        int i12 = aVar.f29792M;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) aVar.f29378h;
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
            h hVar = arrayListL.get(i13);
            int i16 = hVar.f29479y;
            if ((i16 & 2) == 2) {
                i14++;
            } else if ((i16 & 1) == 1) {
                i15++;
            } else {
                z11 = true;
            }
            if (aVar.f29794T && hVar.f29456C) {
                i11 = 0;
            }
            i13++;
        }
        if (aVar.f29804y && (z11 || i15 + i14 > i11)) {
            i11--;
        }
        int i17 = i11 - i14;
        SparseBooleanArray sparseBooleanArray = aVar.f29795U;
        sparseBooleanArray.clear();
        int i18 = 0;
        int i19 = 0;
        while (i18 < size) {
            h hVar2 = arrayListL.get(i18);
            int i20 = hVar2.f29479y;
            boolean z12 = (i20 & 2) == i10 ? z10 : false;
            int i21 = hVar2.f29458b;
            if (z12) {
                View viewA = aVar.a(hVar2, null, viewGroup);
                viewA.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewA.getMeasuredWidth();
                i12 -= measuredWidth;
                if (i19 == 0) {
                    i19 = measuredWidth;
                }
                if (i21 != 0) {
                    sparseBooleanArray.put(i21, z10);
                }
                hVar2.e(z10);
            } else {
                if ((i20 & 1) == z10) {
                    boolean z13 = sparseBooleanArray.get(i21);
                    boolean z14 = ((i17 > 0 || z13) && i12 > 0) ? z10 : false;
                    if (z14) {
                        View viewA2 = aVar.a(hVar2, null, viewGroup);
                        viewA2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewA2.getMeasuredWidth();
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
                            h hVar3 = arrayListL.get(i22);
                            if (hVar3.f29458b == i21) {
                                if ((hVar3.f29478x & 32) == 32) {
                                    i17++;
                                }
                                hVar3.e(false);
                            }
                        }
                    }
                    if (z14) {
                        i17--;
                    }
                    hVar2.e(z14);
                } else {
                    hVar2.e(false);
                }
                i18++;
                i10 = 2;
                aVar = this;
                z10 = true;
            }
            i18++;
            i10 = 2;
            aVar = this;
            z10 = true;
        }
        return z10;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void l(Context context, androidx.appcompat.view.menu.f fVar) {
        this.f29372b = context;
        LayoutInflater.from(context);
        this.f29373c = fVar;
        Resources resources = context.getResources();
        p289o.a aVarA = p289o.a.a(context);
        if (!this.f29790H) {
            this.f29804y = true;
        }
        this.f29791L = aVarA.f66242a.getResources().getDisplayMetrics().widthPixels / 2;
        this.f29793Q = aVarA.b();
        int measuredWidth = this.f29791L;
        if (this.f29804y) {
            if (this.f29802k == null) {
                d dVar = new d(this.f29371a);
                this.f29802k = dVar;
                if (this.f29803x) {
                    dVar.setImageDrawable(this.l);
                    this.l = null;
                    this.f29803x = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f29802k.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f29802k.getMeasuredWidth();
        } else {
            this.f29802k = null;
        }
        this.f29792M = measuredWidth;
        float f10 = resources.getDisplayMetrics().density;
    }

    public final boolean m() {
        e eVar = this.f29796V;
        return eVar != null && eVar.b();
    }

    public final boolean n() {
        androidx.appcompat.view.menu.f fVar;
        if (!this.f29804y || m() || (fVar = this.f29373c) == null || this.f29378h == null || this.f29798X != null) {
            return false;
        }
        fVar.i();
        if (fVar.f29438j.isEmpty()) {
            return false;
        }
        c cVar = new c(new e(this.f29372b, this.f29373c, this.f29802k));
        this.f29798X = cVar;
        ((View) this.f29378h).post(cVar);
        return true;
    }
}
