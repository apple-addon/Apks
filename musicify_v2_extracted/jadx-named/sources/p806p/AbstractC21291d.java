package p806p;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.C8605e;
import androidx.appcompat.view.menu.C8606f;
import androidx.appcompat.view.menu.C8608h;
import androidx.appcompat.view.menu.InterfaceC8610j;
import androidx.appcompat.view.menu.ViewOnKeyListenerC8602b;

/* JADX INFO: renamed from: p.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC21291d implements InterfaceC21293f, InterfaceC8610j, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public Rect f69166a;

    /* JADX INFO: renamed from: n */
    public static int m28053n(ListAdapter listAdapter, Context context, int i10) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        int i11 = 0;
        int i12 = 0;
        FrameLayout frameLayout = null;
        View view = null;
        for (int i13 = 0; i13 < count; i13++) {
            int itemViewType = listAdapter.getItemViewType(i13);
            if (itemViewType != i12) {
                view = null;
                i12 = itemViewType;
            }
            if (frameLayout == null) {
                frameLayout = new FrameLayout(context);
            }
            view = listAdapter.getView(i13, view, frameLayout);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i10) {
                return i10;
            }
            if (measuredWidth > i11) {
                i11 = measuredWidth;
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m28054w(C8606f c8606f) {
        int size = c8606f.f29857f.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = c8606f.getItem(i10);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: e */
    public final boolean mo11205e(C8608h c8608h) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    public final int getId() {
        return 0;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: i */
    public final boolean mo11206i(C8608h c8608h) {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public abstract void mo11216m(C8606f c8606f);

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        (listAdapter instanceof HeaderViewListAdapter ? (C8605e) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (C8605e) listAdapter).f29845a.m11249q((MenuItem) listAdapter.getItem(i10), this, !(this instanceof ViewOnKeyListenerC8602b) ? 0 : 4);
    }

    /* JADX INFO: renamed from: p */
    public abstract void mo11218p(View view);

    /* JADX INFO: renamed from: q */
    public abstract void mo11219q(boolean z10);

    /* JADX INFO: renamed from: r */
    public abstract void mo11220r(int i10);

    /* JADX INFO: renamed from: s */
    public abstract void mo11221s(int i10);

    /* JADX INFO: renamed from: t */
    public abstract void mo11222t(PopupWindow.OnDismissListener onDismissListener);

    /* JADX INFO: renamed from: u */
    public abstract void mo11223u(boolean z10);

    /* JADX INFO: renamed from: v */
    public abstract void mo11224v(int i10);

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: l */
    public final void mo11228l(Context context, C8606f c8606f) {
    }
}
