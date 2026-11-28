package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.Iterator;
import p195J3.C2491c;
import p806p.AbstractC21291d;
import p821q.C21679G;
import p821q.C21685M;
import p821q.InterfaceC21684L;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnKeyListenerC8602b extends AbstractC21291d implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: H */
    public View f29802H;

    /* JADX INFO: renamed from: L */
    public View f29803L;

    /* JADX INFO: renamed from: M */
    public int f29804M;

    /* JADX INFO: renamed from: Q */
    public boolean f29805Q;

    /* JADX INFO: renamed from: T */
    public boolean f29806T;

    /* JADX INFO: renamed from: U */
    public int f29807U;

    /* JADX INFO: renamed from: V */
    public int f29808V;

    /* JADX INFO: renamed from: X */
    public boolean f29810X;

    /* JADX INFO: renamed from: Y */
    public InterfaceC8610j.a f29811Y;

    /* JADX INFO: renamed from: Z */
    public ViewTreeObserver f29812Z;

    /* JADX INFO: renamed from: a0 */
    public C8609i.a f29813a0;

    /* JADX INFO: renamed from: b */
    public final Context f29814b;

    /* JADX INFO: renamed from: b0 */
    public boolean f29815b0;

    /* JADX INFO: renamed from: c */
    public final int f29816c;

    /* JADX INFO: renamed from: d */
    public final int f29817d;

    /* JADX INFO: renamed from: e */
    public final boolean f29818e;

    /* JADX INFO: renamed from: f */
    public final Handler f29819f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f29820g = new ArrayList();

    /* JADX INFO: renamed from: h */
    public final ArrayList f29821h = new ArrayList();

    /* JADX INFO: renamed from: j */
    public final a f29822j = new a();

    /* JADX INFO: renamed from: k */
    public final b f29823k = new b();

    /* JADX INFO: renamed from: l */
    public final c f29824l = new c();

    /* JADX INFO: renamed from: x */
    public int f29825x = 0;

    /* JADX INFO: renamed from: y */
    public int f29826y = 0;

    /* JADX INFO: renamed from: W */
    public boolean f29809W = false;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            ViewOnKeyListenerC8602b viewOnKeyListenerC8602b = ViewOnKeyListenerC8602b.this;
            if (viewOnKeyListenerC8602b.mo11208b()) {
                ArrayList arrayList = viewOnKeyListenerC8602b.f29821h;
                if (arrayList.size() <= 0 || ((d) arrayList.get(0)).f29830a.f70409a0) {
                    return;
                }
                View view = viewOnKeyListenerC8602b.f29803L;
                if (view == null || !view.isShown()) {
                    viewOnKeyListenerC8602b.dismiss();
                    return;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).f29830a.mo11207a();
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements InterfaceC21684L {
        public c() {
        }

        @Override // p821q.InterfaceC21684L
        /* JADX INFO: renamed from: d */
        public final void mo11226d(C8606f c8606f, C8608h c8608h) {
            ViewOnKeyListenerC8602b viewOnKeyListenerC8602b = ViewOnKeyListenerC8602b.this;
            viewOnKeyListenerC8602b.f29819f.removeCallbacksAndMessages(null);
            ArrayList arrayList = viewOnKeyListenerC8602b.f29821h;
            int size = arrayList.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    i10 = -1;
                    break;
                } else if (c8606f == ((d) arrayList.get(i10)).f29831b) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 == -1) {
                return;
            }
            int i11 = i10 + 1;
            viewOnKeyListenerC8602b.f29819f.postAtTime(new RunnableC8603c(this, i11 < arrayList.size() ? (d) arrayList.get(i11) : null, c8608h, c8606f), c8606f, SystemClock.uptimeMillis() + 200);
        }

        @Override // p821q.InterfaceC21684L
        /* JADX INFO: renamed from: m */
        public final void mo11227m(C8606f c8606f, C8608h c8608h) {
            ViewOnKeyListenerC8602b.this.f29819f.removeCallbacksAndMessages(c8606f);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a */
        public final C21685M f29830a;

        /* JADX INFO: renamed from: b */
        public final C8606f f29831b;

        /* JADX INFO: renamed from: c */
        public final int f29832c;

        public d(C21685M c21685m, C8606f c8606f, int i10) {
            this.f29830a = c21685m;
            this.f29831b = c8606f;
            this.f29832c = i10;
        }
    }

    public ViewOnKeyListenerC8602b(Context context, View view, int i10, boolean z10) {
        this.f29814b = context;
        this.f29802H = view;
        this.f29817d = i10;
        this.f29818e = z10;
        this.f29804M = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f29816c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f29819f = new Handler();
    }

    @Override // p806p.InterfaceC21293f
    /* JADX INFO: renamed from: a */
    public final void mo11207a() {
        if (mo11208b()) {
            return;
        }
        ArrayList arrayList = this.f29820g;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m11225x((C8606f) it.next());
        }
        arrayList.clear();
        View view = this.f29802H;
        this.f29803L = view;
        if (view != null) {
            boolean z10 = this.f29812Z == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f29812Z = viewTreeObserver;
            if (z10) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f29822j);
            }
            this.f29803L.addOnAttachStateChangeListener(this.f29823k);
        }
    }

    @Override // p806p.InterfaceC21293f
    /* JADX INFO: renamed from: b */
    public final boolean mo11208b() {
        ArrayList arrayList = this.f29821h;
        return arrayList.size() > 0 && ((d) arrayList.get(0)).f29830a.f70411b0.isShowing();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: c */
    public final void mo11209c(C8606f c8606f, boolean z10) {
        ArrayList arrayList = this.f29821h;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            } else if (c8606f == ((d) arrayList.get(i10)).f29831b) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 < 0) {
            return;
        }
        int i11 = i10 + 1;
        if (i11 < arrayList.size()) {
            ((d) arrayList.get(i11)).f29831b.m11235c(false);
        }
        d dVar = (d) arrayList.remove(i10);
        dVar.f29831b.m11250r(this);
        boolean z11 = this.f29815b0;
        C21685M c21685m = dVar.f29830a;
        if (z11) {
            C21685M.a.m28359b(c21685m.f70411b0, null);
            c21685m.f70411b0.setAnimationStyle(0);
        }
        c21685m.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f29804M = ((d) arrayList.get(size2 - 1)).f29832c;
        } else {
            this.f29804M = this.f29802H.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z10) {
                ((d) arrayList.get(0)).f29831b.m11235c(false);
                return;
            }
            return;
        }
        dismiss();
        InterfaceC8610j.a aVar = this.f29811Y;
        if (aVar != null) {
            aVar.mo11260c(c8606f, true);
        }
        ViewTreeObserver viewTreeObserver = this.f29812Z;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f29812Z.removeGlobalOnLayoutListener(this.f29822j);
            }
            this.f29812Z = null;
        }
        this.f29803L.removeOnAttachStateChangeListener(this.f29823k);
        this.f29813a0.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: d */
    public final void mo11210d(InterfaceC8610j.a aVar) {
        this.f29811Y = aVar;
    }

    @Override // p806p.InterfaceC21293f
    public final void dismiss() {
        ArrayList arrayList = this.f29821h;
        int size = arrayList.size();
        if (size > 0) {
            d[] dVarArr = (d[]) arrayList.toArray(new d[size]);
            for (int i10 = size - 1; i10 >= 0; i10--) {
                d dVar = dVarArr[i10];
                if (dVar.f29830a.f70411b0.isShowing()) {
                    dVar.f29830a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: g */
    public final boolean mo11212g(SubMenuC8613m subMenuC8613m) {
        for (d dVar : this.f29821h) {
            if (subMenuC8613m == dVar.f29831b) {
                dVar.f29830a.f70412c.requestFocus();
                return true;
            }
        }
        if (!subMenuC8613m.hasVisibleItems()) {
            return false;
        }
        mo11216m(subMenuC8613m);
        InterfaceC8610j.a aVar = this.f29811Y;
        if (aVar != null) {
            aVar.mo11261d(subMenuC8613m);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: h */
    public final Parcelable mo11213h() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: j */
    public final void mo11214j(boolean z10) {
        Iterator it = this.f29821h.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((d) it.next()).f29830a.f70412c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((C8605e) adapter).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: k */
    public final boolean mo11215k() {
        return false;
    }

    @Override // p806p.AbstractC21291d
    /* JADX INFO: renamed from: m */
    public final void mo11216m(C8606f c8606f) {
        c8606f.m11234b(this, this.f29814b);
        if (mo11208b()) {
            m11225x(c8606f);
        } else {
            this.f29820g.add(c8606f);
        }
    }

    @Override // p806p.InterfaceC21293f
    /* JADX INFO: renamed from: o */
    public final C21679G mo11217o() {
        ArrayList arrayList = this.f29821h;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((d) C2491c.m3973b(1, arrayList)).f29830a.f70412c;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        d dVar;
        ArrayList arrayList = this.f29821h;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                dVar = null;
                break;
            }
            dVar = (d) arrayList.get(i10);
            if (!dVar.f29830a.f70411b0.isShowing()) {
                break;
            } else {
                i10++;
            }
        }
        if (dVar != null) {
            dVar.f29831b.m11235c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // p806p.AbstractC21291d
    /* JADX INFO: renamed from: p */
    public final void mo11218p(View view) {
        if (this.f29802H != view) {
            this.f29802H = view;
            this.f29826y = Gravity.getAbsoluteGravity(this.f29825x, view.getLayoutDirection());
        }
    }

    @Override // p806p.AbstractC21291d
    /* JADX INFO: renamed from: q */
    public final void mo11219q(boolean z10) {
        this.f29809W = z10;
    }

    @Override // p806p.AbstractC21291d
    /* JADX INFO: renamed from: r */
    public final void mo11220r(int i10) {
        if (this.f29825x != i10) {
            this.f29825x = i10;
            this.f29826y = Gravity.getAbsoluteGravity(i10, this.f29802H.getLayoutDirection());
        }
    }

    @Override // p806p.AbstractC21291d
    /* JADX INFO: renamed from: s */
    public final void mo11221s(int i10) {
        this.f29805Q = true;
        this.f29807U = i10;
    }

    @Override // p806p.AbstractC21291d
    /* JADX INFO: renamed from: t */
    public final void mo11222t(PopupWindow.OnDismissListener onDismissListener) {
        this.f29813a0 = (C8609i.a) onDismissListener;
    }

    @Override // p806p.AbstractC21291d
    /* JADX INFO: renamed from: u */
    public final void mo11223u(boolean z10) {
        this.f29810X = z10;
    }

    @Override // p806p.AbstractC21291d
    /* JADX INFO: renamed from: v */
    public final void mo11224v(int i10) {
        this.f29806T = true;
        this.f29808V = i10;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:48:0x011b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0127  */
    /* JADX WARN: Code duplicated, block: B:51:0x012a  */
    /* JADX WARN: Code duplicated, block: B:52:0x012d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0135  */
    /* JADX WARN: Code duplicated, block: B:57:0x0137  */
    /* JADX WARN: Code duplicated, block: B:60:0x0142 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0145  */
    /* JADX WARN: Code duplicated, block: B:63:0x014c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x014e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0153  */
    /* JADX WARN: Code duplicated, block: B:67:0x0160  */
    /* JADX WARN: Code duplicated, block: B:69:0x0164  */
    /* JADX WARN: Code duplicated, block: B:72:0x016c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0175  */
    /* JADX WARN: Code duplicated, block: B:76:0x017b  */
    /* JADX INFO: renamed from: x */
    public final void m11225x(C8606f c8606f) {
        int i10;
        d dVar;
        View childAt;
        Rect rect;
        Rect rect2;
        C21679G c21679g;
        int[] iArr;
        Rect rect3;
        int i11;
        int i12;
        boolean z10;
        MenuItem item;
        C8605e c8605e;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.f29814b;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        C8605e c8605e2 = new C8605e(c8606f, layoutInflaterFrom, this.f29818e, R.layout.abc_cascading_menu_item_layout);
        if (!mo11208b() && this.f29809W) {
            c8605e2.f29847c = true;
        } else if (mo11208b()) {
            c8605e2.f29847c = AbstractC21291d.m28054w(c8606f);
        }
        int iM28053n = AbstractC21291d.m28053n(c8605e2, context, this.f29816c);
        C21685M c21685m = new C21685M(context, null, this.f29817d);
        c21685m.f70428c0 = this.f29824l;
        c21685m.f70399M = this;
        c21685m.f70411b0.setOnDismissListener(this);
        c21685m.f70398L = this.f29802H;
        c21685m.f70421x = this.f29826y;
        c21685m.f70409a0 = true;
        c21685m.f70411b0.setFocusable(true);
        c21685m.f70411b0.setInputMethodMode(2);
        c21685m.mo28351n(c8605e2);
        c21685m.m28354r(iM28053n);
        c21685m.f70421x = this.f29826y;
        ArrayList arrayList = this.f29821h;
        if (arrayList.size() > 0) {
            dVar = (d) C2491c.m3973b(1, arrayList);
            C8606f c8606f2 = dVar.f29831b;
            int size = c8606f2.f29857f.size();
            int i13 = 0;
            while (true) {
                if (i13 >= size) {
                    item = null;
                    break;
                }
                item = c8606f2.getItem(i13);
                if (item.hasSubMenu() && c8606f == item.getSubMenu()) {
                    break;
                } else {
                    i13++;
                }
            }
            if (item == null) {
                i10 = 1;
                childAt = null;
            } else {
                C21679G c21679g2 = dVar.f29830a.f70412c;
                ListAdapter adapter = c21679g2.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    c8605e = (C8605e) headerViewListAdapter.getWrappedAdapter();
                } else {
                    c8605e = (C8605e) adapter;
                    headersCount = 0;
                }
                int count = c8605e.getCount();
                i10 = 1;
                int i14 = 0;
                while (true) {
                    if (i14 >= count) {
                        i14 = -1;
                        break;
                    } else if (item == c8605e.getItem(i14)) {
                        break;
                    } else {
                        i14++;
                    }
                }
                if (i14 != -1 && (firstVisiblePosition = (i14 + headersCount) - c21679g2.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < c21679g2.getChildCount()) {
                    childAt = c21679g2.getChildAt(firstVisiblePosition);
                }
            }
            if (childAt != null) {
                C21685M.b.m28360a(c21685m.f70411b0, false);
                C21685M.a.m28358a(c21685m.f70411b0, null);
                c21679g = ((d) arrayList.get(arrayList.size() - 1)).f29830a.f70412c;
                iArr = new int[2];
                c21679g.getLocationOnScreen(iArr);
                rect3 = new Rect();
                this.f29803L.getWindowVisibleDisplayFrame(rect3);
                if (this.f29804M == i10) {
                    if (c21679g.getWidth() + iArr[0] + iM28053n > rect3.right) {
                        i12 = 0;
                        i11 = 1;
                    } else {
                        i11 = 1;
                        i12 = 1;
                    }
                } else if (iArr[0] - iM28053n < 0) {
                    i11 = 1;
                    i12 = 1;
                } else {
                    i12 = 0;
                    i11 = 1;
                }
                if (i12 == i11) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                this.f29804M = i12;
                c21685m.f70398L = childAt;
                if ((this.f29826y & 5) == 5) {
                    if (!z10) {
                        iM28053n = 0 - childAt.getWidth();
                    }
                } else if (z10) {
                    iM28053n = childAt.getWidth();
                } else {
                    iM28053n = 0 - iM28053n;
                }
                c21685m.f70415f = iM28053n;
                c21685m.f70420l = true;
                c21685m.f70419k = true;
                c21685m.m28349i(0);
            } else {
                if (this.f29805Q) {
                    c21685m.f70415f = this.f29807U;
                }
                if (this.f29806T) {
                    c21685m.m28349i(this.f29808V);
                }
                rect = this.f69166a;
                if (rect != null) {
                    rect2 = new Rect(rect);
                } else {
                    rect2 = null;
                }
                c21685m.f70407Z = rect2;
            }
            arrayList.add(new d(c21685m, c8606f, this.f29804M));
            c21685m.mo11207a();
            C21679G c21679g3 = c21685m.f70412c;
            c21679g3.setOnKeyListener(this);
            if (dVar == null || !this.f29810X || c8606f.f29864m == null) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c21679g3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(c8606f.f29864m);
            c21679g3.addHeaderView(frameLayout, null, false);
            c21685m.mo11207a();
            return;
        }
        i10 = 1;
        dVar = null;
        childAt = null;
        if (childAt != null) {
            C21685M.b.m28360a(c21685m.f70411b0, false);
            C21685M.a.m28358a(c21685m.f70411b0, null);
            c21679g = ((d) arrayList.get(arrayList.size() - 1)).f29830a.f70412c;
            iArr = new int[2];
            c21679g.getLocationOnScreen(iArr);
            rect3 = new Rect();
            this.f29803L.getWindowVisibleDisplayFrame(rect3);
            if (this.f29804M == i10) {
                if (c21679g.getWidth() + iArr[0] + iM28053n > rect3.right) {
                    i12 = 0;
                    i11 = 1;
                } else {
                    i11 = 1;
                    i12 = 1;
                }
            } else if (iArr[0] - iM28053n < 0) {
                i11 = 1;
                i12 = 1;
            } else {
                i12 = 0;
                i11 = 1;
            }
            if (i12 == i11) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f29804M = i12;
            c21685m.f70398L = childAt;
            if ((this.f29826y & 5) == 5) {
                if (!z10) {
                    iM28053n = 0 - childAt.getWidth();
                }
            } else if (z10) {
                iM28053n = childAt.getWidth();
            } else {
                iM28053n = 0 - iM28053n;
            }
            c21685m.f70415f = iM28053n;
            c21685m.f70420l = true;
            c21685m.f70419k = true;
            c21685m.m28349i(0);
        } else {
            if (this.f29805Q) {
                c21685m.f70415f = this.f29807U;
            }
            if (this.f29806T) {
                c21685m.m28349i(this.f29808V);
            }
            rect = this.f69166a;
            if (rect != null) {
                rect2 = new Rect(rect);
            } else {
                rect2 = null;
            }
            c21685m.f70407Z = rect2;
        }
        arrayList.add(new d(c21685m, c8606f, this.f29804M));
        c21685m.mo11207a();
        C21679G c21679g4 = c21685m.f70412c;
        c21679g4.setOnKeyListener(this);
        if (dVar == null) {
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            ViewOnKeyListenerC8602b viewOnKeyListenerC8602b = ViewOnKeyListenerC8602b.this;
            ViewTreeObserver viewTreeObserver = viewOnKeyListenerC8602b.f29812Z;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    viewOnKeyListenerC8602b.f29812Z = view.getViewTreeObserver();
                }
                viewOnKeyListenerC8602b.f29812Z.removeGlobalOnLayoutListener(viewOnKeyListenerC8602b.f29822j);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: f */
    public final void mo11211f(Parcelable parcelable) {
    }
}
