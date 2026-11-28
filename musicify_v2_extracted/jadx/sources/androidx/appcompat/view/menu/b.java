package androidx.appcompat.view.menu;

import J3.C1330c;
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
import p330q.G;
import p330q.L;
import p330q.M;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends p310p.d implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public View f29380H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public View f29381L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f29382M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f29383Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f29384T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f29385U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f29386V;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f29388X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public j.a f29389Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public ViewTreeObserver f29390Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public i.a f29391a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f29392b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f29393b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f29396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f29397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f29398g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f29399h = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f29400j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ViewOnAttachStateChangeListenerC0342b f29401k = new ViewOnAttachStateChangeListenerC0342b();
    public final c l = new c();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f29402x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f29403y = 0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f29387W = false;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            b bVar = b.this;
            if (bVar.b()) {
                ArrayList arrayList = bVar.f29399h;
                if (arrayList.size() <= 0 || ((d) arrayList.get(0)).f29407a.f68716a0) {
                    return;
                }
                View view = bVar.f29381L;
                if (view == null || !view.isShown()) {
                    bVar.dismiss();
                    return;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).f29407a.a();
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements L {
        public c() {
        }

        @Override // p330q.L
        public final void d(f fVar, h hVar) {
            b bVar = b.this;
            bVar.f29397f.removeCallbacksAndMessages(null);
            ArrayList arrayList = bVar.f29399h;
            int size = arrayList.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    i10 = -1;
                    break;
                } else if (fVar == ((d) arrayList.get(i10)).f29408b) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 == -1) {
                return;
            }
            int i11 = i10 + 1;
            bVar.f29397f.postAtTime(new androidx.appcompat.view.menu.c(this, i11 < arrayList.size() ? (d) arrayList.get(i11) : null, hVar, fVar), fVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // p330q.L
        public final void m(f fVar, h hVar) {
            b.this.f29397f.removeCallbacksAndMessages(fVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final M f29407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final f f29408b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f29409c;

        public d(M m10, f fVar, int i10) {
            this.f29407a = m10;
            this.f29408b = fVar;
            this.f29409c = i10;
        }
    }

    public b(Context context, View view, int i10, boolean z10) {
        this.f29392b = context;
        this.f29380H = view;
        this.f29395d = i10;
        this.f29396e = z10;
        this.f29382M = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f29394c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f29397f = new Handler();
    }

    @Override // p310p.f
    public final void a() {
        if (b()) {
            return;
        }
        ArrayList arrayList = this.f29398g;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            x((f) it.next());
        }
        arrayList.clear();
        View view = this.f29380H;
        this.f29381L = view;
        if (view != null) {
            boolean z10 = this.f29390Z == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f29390Z = viewTreeObserver;
            if (z10) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f29400j);
            }
            this.f29381L.addOnAttachStateChangeListener(this.f29401k);
        }
    }

    @Override // p310p.f
    public final boolean b() {
        ArrayList arrayList = this.f29399h;
        return arrayList.size() > 0 && ((d) arrayList.get(0)).f29407a.f68718b0.isShowing();
    }

    @Override // androidx.appcompat.view.menu.j
    public final void c(f fVar, boolean z10) {
        ArrayList arrayList = this.f29399h;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            } else if (fVar == ((d) arrayList.get(i10)).f29408b) {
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
            ((d) arrayList.get(i11)).f29408b.c(false);
        }
        d dVar = (d) arrayList.remove(i10);
        dVar.f29408b.r(this);
        boolean z11 = this.f29393b0;
        M m10 = dVar.f29407a;
        if (z11) {
            M.a.b(m10.f68718b0, null);
            m10.f68718b0.setAnimationStyle(0);
        }
        m10.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f29382M = ((d) arrayList.get(size2 - 1)).f29409c;
        } else {
            this.f29382M = this.f29380H.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z10) {
                ((d) arrayList.get(0)).f29408b.c(false);
                return;
            }
            return;
        }
        dismiss();
        j.a aVar = this.f29389Y;
        if (aVar != null) {
            aVar.c(fVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f29390Z;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f29390Z.removeGlobalOnLayoutListener(this.f29400j);
            }
            this.f29390Z = null;
        }
        this.f29381L.removeOnAttachStateChangeListener(this.f29401k);
        this.f29391a0.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.j
    public final void d(j.a aVar) {
        this.f29389Y = aVar;
    }

    @Override // p310p.f
    public final void dismiss() {
        ArrayList arrayList = this.f29399h;
        int size = arrayList.size();
        if (size > 0) {
            d[] dVarArr = (d[]) arrayList.toArray(new d[size]);
            for (int i10 = size - 1; i10 >= 0; i10--) {
                d dVar = dVarArr[i10];
                if (dVar.f29407a.f68718b0.isShowing()) {
                    dVar.f29407a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean g(m mVar) {
        for (d dVar : this.f29399h) {
            if (mVar == dVar.f29408b) {
                dVar.f29407a.f68719c.requestFocus();
                return true;
            }
        }
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        m(mVar);
        j.a aVar = this.f29389Y;
        if (aVar != null) {
            aVar.d(mVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public final Parcelable h() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void j(boolean z10) {
        Iterator it = this.f29399h.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((d) it.next()).f29407a.f68719c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((e) adapter).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean k() {
        return false;
    }

    @Override // p310p.d
    public final void m(f fVar) {
        fVar.b(this, this.f29392b);
        if (b()) {
            x(fVar);
        } else {
            this.f29398g.add(fVar);
        }
    }

    @Override // p310p.f
    public final G o() {
        ArrayList arrayList = this.f29399h;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((d) C1330c.b(1, arrayList)).f29407a.f68719c;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        d dVar;
        ArrayList arrayList = this.f29399h;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                dVar = null;
                break;
            }
            dVar = (d) arrayList.get(i10);
            if (!dVar.f29407a.f68718b0.isShowing()) {
                break;
            } else {
                i10++;
            }
        }
        if (dVar != null) {
            dVar.f29408b.c(false);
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

    @Override // p310p.d
    public final void p(View view) {
        if (this.f29380H != view) {
            this.f29380H = view;
            this.f29403y = Gravity.getAbsoluteGravity(this.f29402x, view.getLayoutDirection());
        }
    }

    @Override // p310p.d
    public final void q(boolean z10) {
        this.f29387W = z10;
    }

    @Override // p310p.d
    public final void r(int i10) {
        if (this.f29402x != i10) {
            this.f29402x = i10;
            this.f29403y = Gravity.getAbsoluteGravity(i10, this.f29380H.getLayoutDirection());
        }
    }

    @Override // p310p.d
    public final void s(int i10) {
        this.f29383Q = true;
        this.f29385U = i10;
    }

    @Override // p310p.d
    public final void t(PopupWindow.OnDismissListener onDismissListener) {
        this.f29391a0 = (i.a) onDismissListener;
    }

    @Override // p310p.d
    public final void u(boolean z10) {
        this.f29388X = z10;
    }

    @Override // p310p.d
    public final void v(int i10) {
        this.f29384T = true;
        this.f29386V = i10;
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
    public final void x(f fVar) {
        int i10;
        d dVar;
        View childAt;
        Rect rect;
        Rect rect2;
        G g10;
        int[] iArr;
        Rect rect3;
        int i11;
        int i12;
        boolean z10;
        MenuItem item;
        e eVar;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.f29392b;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        e eVar2 = new e(fVar, layoutInflaterFrom, this.f29396e, R.layout.abc_cascading_menu_item_layout);
        if (!b() && this.f29387W) {
            eVar2.f29424c = true;
        } else if (b()) {
            eVar2.f29424c = p310p.d.w(fVar);
        }
        int iN = p310p.d.n(eVar2, context, this.f29394c);
        M m10 = new M(context, null, this.f29395d);
        m10.f68734c0 = this.l;
        m10.f68706M = this;
        m10.f68718b0.setOnDismissListener(this);
        m10.f68705L = this.f29380H;
        m10.f68727x = this.f29403y;
        m10.f68716a0 = true;
        m10.f68718b0.setFocusable(true);
        m10.f68718b0.setInputMethodMode(2);
        m10.n(eVar2);
        m10.r(iN);
        m10.f68727x = this.f29403y;
        ArrayList arrayList = this.f29399h;
        if (arrayList.size() > 0) {
            dVar = (d) C1330c.b(1, arrayList);
            f fVar2 = dVar.f29408b;
            int size = fVar2.f29434f.size();
            int i13 = 0;
            while (true) {
                if (i13 >= size) {
                    item = null;
                    break;
                }
                item = fVar2.getItem(i13);
                if (item.hasSubMenu() && fVar == item.getSubMenu()) {
                    break;
                } else {
                    i13++;
                }
            }
            if (item == null) {
                i10 = 1;
                childAt = null;
            } else {
                G g11 = dVar.f29407a.f68719c;
                ListAdapter adapter = g11.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    eVar = (e) headerViewListAdapter.getWrappedAdapter();
                } else {
                    eVar = (e) adapter;
                    headersCount = 0;
                }
                int count = eVar.getCount();
                i10 = 1;
                int i14 = 0;
                while (true) {
                    if (i14 >= count) {
                        i14 = -1;
                        break;
                    } else if (item == eVar.getItem(i14)) {
                        break;
                    } else {
                        i14++;
                    }
                }
                if (i14 != -1 && (firstVisiblePosition = (i14 + headersCount) - g11.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < g11.getChildCount()) {
                    childAt = g11.getChildAt(firstVisiblePosition);
                }
            }
            if (childAt != null) {
                M.b.a(m10.f68718b0, false);
                M.a.a(m10.f68718b0, null);
                g10 = ((d) arrayList.get(arrayList.size() - 1)).f29407a.f68719c;
                iArr = new int[2];
                g10.getLocationOnScreen(iArr);
                rect3 = new Rect();
                this.f29381L.getWindowVisibleDisplayFrame(rect3);
                if (this.f29382M == i10) {
                    if (g10.getWidth() + iArr[0] + iN > rect3.right) {
                        i12 = 0;
                        i11 = 1;
                    } else {
                        i11 = 1;
                        i12 = 1;
                    }
                } else if (iArr[0] - iN < 0) {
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
                this.f29382M = i12;
                m10.f68705L = childAt;
                if ((this.f29403y & 5) == 5) {
                    if (!z10) {
                        iN = 0 - childAt.getWidth();
                    }
                } else if (z10) {
                    iN = childAt.getWidth();
                } else {
                    iN = 0 - iN;
                }
                m10.f68722f = iN;
                m10.l = true;
                m10.f68726k = true;
                m10.i(0);
            } else {
                if (this.f29383Q) {
                    m10.f68722f = this.f29385U;
                }
                if (this.f29384T) {
                    m10.i(this.f29386V);
                }
                rect = this.f67486a;
                if (rect != null) {
                    rect2 = new Rect(rect);
                } else {
                    rect2 = null;
                }
                m10.f68714Z = rect2;
            }
            arrayList.add(new d(m10, fVar, this.f29382M));
            m10.a();
            G g12 = m10.f68719c;
            g12.setOnKeyListener(this);
            if (dVar == null || !this.f29388X || fVar.f29440m == null) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) g12, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(fVar.f29440m);
            g12.addHeaderView(frameLayout, null, false);
            m10.a();
            return;
        }
        i10 = 1;
        dVar = null;
        childAt = null;
        if (childAt != null) {
            M.b.a(m10.f68718b0, false);
            M.a.a(m10.f68718b0, null);
            g10 = ((d) arrayList.get(arrayList.size() - 1)).f29407a.f68719c;
            iArr = new int[2];
            g10.getLocationOnScreen(iArr);
            rect3 = new Rect();
            this.f29381L.getWindowVisibleDisplayFrame(rect3);
            if (this.f29382M == i10) {
                if (g10.getWidth() + iArr[0] + iN > rect3.right) {
                    i12 = 0;
                    i11 = 1;
                } else {
                    i11 = 1;
                    i12 = 1;
                }
            } else if (iArr[0] - iN < 0) {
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
            this.f29382M = i12;
            m10.f68705L = childAt;
            if ((this.f29403y & 5) == 5) {
                if (!z10) {
                    iN = 0 - childAt.getWidth();
                }
            } else if (z10) {
                iN = childAt.getWidth();
            } else {
                iN = 0 - iN;
            }
            m10.f68722f = iN;
            m10.l = true;
            m10.f68726k = true;
            m10.i(0);
        } else {
            if (this.f29383Q) {
                m10.f68722f = this.f29385U;
            }
            if (this.f29384T) {
                m10.i(this.f29386V);
            }
            rect = this.f67486a;
            if (rect != null) {
                rect2 = new Rect(rect);
            } else {
                rect2 = null;
            }
            m10.f68714Z = rect2;
        }
        arrayList.add(new d(m10, fVar, this.f29382M));
        m10.a();
        G g13 = m10.f68719c;
        g13.setOnKeyListener(this);
        if (dVar == null) {
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnAttachStateChangeListenerC0342b implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC0342b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            b bVar = b.this;
            ViewTreeObserver viewTreeObserver = bVar.f29390Z;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    bVar.f29390Z = view.getViewTreeObserver();
                }
                bVar.f29390Z.removeGlobalOnLayoutListener(bVar.f29400j);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void f(Parcelable parcelable) {
    }
}
