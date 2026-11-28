package p821q;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.transition.Transition;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.C8605e;
import androidx.appcompat.view.menu.C8606f;
import androidx.appcompat.view.menu.C8608h;
import androidx.appcompat.view.menu.ListMenuItemView;
import androidx.appcompat.view.menu.ViewOnKeyListenerC8602b;

/* JADX INFO: renamed from: q.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21685M extends C21683K implements InterfaceC21684L {

    /* JADX INFO: renamed from: c0 */
    public ViewOnKeyListenerC8602b.c f70428c0;

    /* JADX INFO: renamed from: q.M$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m28358a(PopupWindow popupWindow, Transition transition) {
            popupWindow.setEnterTransition(transition);
        }

        /* JADX INFO: renamed from: b */
        public static void m28359b(PopupWindow popupWindow, Transition transition) {
            popupWindow.setExitTransition(transition);
        }
    }

    /* JADX INFO: renamed from: q.M$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static void m28360a(PopupWindow popupWindow, boolean z10) {
            popupWindow.setTouchModal(z10);
        }
    }

    /* JADX INFO: renamed from: q.M$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends C21679G {

        /* JADX INFO: renamed from: H */
        public final int f70429H;

        /* JADX INFO: renamed from: L */
        public InterfaceC21684L f70430L;

        /* JADX INFO: renamed from: M */
        public C8608h f70431M;

        /* JADX INFO: renamed from: y */
        public final int f70432y;

        public c(Context context, boolean z10) {
            super(context, z10);
            if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
                this.f70432y = 21;
                this.f70429H = 22;
            } else {
                this.f70432y = 22;
                this.f70429H = 21;
            }
        }

        @Override // p821q.C21679G, android.view.View
        public final boolean onHoverEvent(MotionEvent motionEvent) {
            C8605e c8605e;
            int headersCount;
            int iPointToPosition;
            int i10;
            if (this.f70430L != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    c8605e = (C8605e) headerViewListAdapter.getWrappedAdapter();
                } else {
                    c8605e = (C8605e) adapter;
                    headersCount = 0;
                }
                C8608h item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i10 = iPointToPosition - headersCount) < 0 || i10 >= c8605e.getCount()) ? null : c8605e.getItem(i10);
                C8608h c8608h = this.f70431M;
                if (c8608h != item) {
                    C8606f c8606f = c8605e.f29845a;
                    if (c8608h != null) {
                        this.f70430L.mo11227m(c8606f, c8608h);
                    }
                    this.f70431M = item;
                    if (item != null) {
                        this.f70430L.mo11226d(c8606f, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i10 == this.f70432y) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i10 != this.f70429H) {
                return super.onKeyDown(i10, keyEvent);
            }
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            (adapter instanceof HeaderViewListAdapter ? (C8605e) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (C8605e) adapter).f29845a.m11235c(false);
            return true;
        }

        public void setHoverListener(InterfaceC21684L interfaceC21684L) {
            this.f70430L = interfaceC21684L;
        }

        @Override // p821q.C21679G, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    @Override // p821q.InterfaceC21684L
    /* JADX INFO: renamed from: d */
    public final void mo11226d(C8606f c8606f, C8608h c8608h) {
        ViewOnKeyListenerC8602b.c cVar = this.f70428c0;
        if (cVar != null) {
            cVar.mo11226d(c8606f, c8608h);
        }
    }

    @Override // p821q.InterfaceC21684L
    /* JADX INFO: renamed from: m */
    public final void mo11227m(C8606f c8606f, C8608h c8608h) {
        ViewOnKeyListenerC8602b.c cVar = this.f70428c0;
        if (cVar != null) {
            cVar.mo11227m(c8606f, c8608h);
        }
    }

    @Override // p821q.C21683K
    /* JADX INFO: renamed from: q */
    public final C21679G mo28353q(Context context, boolean z10) {
        c cVar = new c(context, z10);
        cVar.setHoverListener(this);
        return cVar;
    }
}
