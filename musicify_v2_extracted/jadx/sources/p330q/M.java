package p330q;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.transition.Transition;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.ListMenuItemView;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M extends K implements L {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public androidx.appcompat.view.menu.b.c f68734c0;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static void a(PopupWindow popupWindow, Transition transition) {
            popupWindow.setEnterTransition(transition);
        }

        public static void b(PopupWindow popupWindow, Transition transition) {
            popupWindow.setExitTransition(transition);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public static void a(PopupWindow popupWindow, boolean z10) {
            popupWindow.setTouchModal(z10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends G {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public final int f68735H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public L f68736L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public h f68737M;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final int f68738y;

        public c(Context context, boolean z10) {
            super(context, z10);
            if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
                this.f68738y = 21;
                this.f68735H = 22;
            } else {
                this.f68738y = 22;
                this.f68735H = 21;
            }
        }

        @Override // p330q.G, android.view.View
        public final boolean onHoverEvent(MotionEvent motionEvent) {
            e eVar;
            int headersCount;
            int iPointToPosition;
            int i10;
            if (this.f68736L != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    eVar = (e) headerViewListAdapter.getWrappedAdapter();
                } else {
                    eVar = (e) adapter;
                    headersCount = 0;
                }
                h item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i10 = iPointToPosition - headersCount) < 0 || i10 >= eVar.getCount()) ? null : eVar.getItem(i10);
                h hVar = this.f68737M;
                if (hVar != item) {
                    f fVar = eVar.f29422a;
                    if (hVar != null) {
                        this.f68736L.m(fVar, hVar);
                    }
                    this.f68737M = item;
                    if (item != null) {
                        this.f68736L.d(fVar, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i10 == this.f68738y) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i10 != this.f68735H) {
                return super.onKeyDown(i10, keyEvent);
            }
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            (adapter instanceof HeaderViewListAdapter ? (e) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (e) adapter).f29422a.c(false);
            return true;
        }

        public void setHoverListener(L l) {
            this.f68736L = l;
        }

        @Override // p330q.G, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    @Override // p330q.L
    public final void d(f fVar, h hVar) {
        androidx.appcompat.view.menu.b.c cVar = this.f68734c0;
        if (cVar != null) {
            cVar.d(fVar, hVar);
        }
    }

    @Override // p330q.L
    public final void m(f fVar, h hVar) {
        androidx.appcompat.view.menu.b.c cVar = this.f68734c0;
        if (cVar != null) {
            cVar.m(fVar, hVar);
        }
    }

    @Override // p330q.K
    public final G q(Context context, boolean z10) {
        c cVar = new c(context, z10);
        cVar.setHoverListener(this);
        return cVar;
    }
}
