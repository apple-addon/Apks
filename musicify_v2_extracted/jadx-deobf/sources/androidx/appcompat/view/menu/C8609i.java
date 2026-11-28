package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.apple.android.music.R;
import p806p.AbstractC21291d;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C8609i {

    /* JADX INFO: renamed from: a */
    public final Context f29909a;

    /* JADX INFO: renamed from: b */
    public final C8606f f29910b;

    /* JADX INFO: renamed from: c */
    public final boolean f29911c;

    /* JADX INFO: renamed from: d */
    public final int f29912d;

    /* JADX INFO: renamed from: e */
    public View f29913e;

    /* JADX INFO: renamed from: g */
    public boolean f29915g;

    /* JADX INFO: renamed from: h */
    public InterfaceC8610j.a f29916h;

    /* JADX INFO: renamed from: i */
    public AbstractC21291d f29917i;

    /* JADX INFO: renamed from: j */
    public a f29918j;

    /* JADX INFO: renamed from: f */
    public int f29914f = 8388611;

    /* JADX INFO: renamed from: k */
    public final a f29919k = new a();

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
            C8609i.this.mo11271c();
        }
    }

    public C8609i(int i10, Context context, View view, C8606f c8606f, boolean z10) {
        this.f29909a = context;
        this.f29910b = c8606f;
        this.f29913e = view;
        this.f29911c = z10;
        this.f29912d = i10;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC21291d m11269a() {
        AbstractC21291d viewOnKeyListenerC8612l;
        if (this.f29917i == null) {
            Context context = this.f29909a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                viewOnKeyListenerC8612l = new ViewOnKeyListenerC8602b(context, this.f29913e, this.f29912d, this.f29911c);
            } else {
                View view = this.f29913e;
                Context context2 = this.f29909a;
                boolean z10 = this.f29911c;
                viewOnKeyListenerC8612l = new ViewOnKeyListenerC8612l(this.f29912d, context2, view, this.f29910b, z10);
            }
            viewOnKeyListenerC8612l.mo11216m(this.f29910b);
            viewOnKeyListenerC8612l.mo11222t(this.f29919k);
            viewOnKeyListenerC8612l.mo11218p(this.f29913e);
            viewOnKeyListenerC8612l.mo11210d(this.f29916h);
            viewOnKeyListenerC8612l.mo11219q(this.f29915g);
            viewOnKeyListenerC8612l.mo11220r(this.f29914f);
            this.f29917i = viewOnKeyListenerC8612l;
        }
        return this.f29917i;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m11270b() {
        AbstractC21291d abstractC21291d = this.f29917i;
        return abstractC21291d != null && abstractC21291d.mo11208b();
    }

    /* JADX INFO: renamed from: c */
    public void mo11271c() {
        this.f29917i = null;
        a aVar = this.f29918j;
        if (aVar != null) {
            aVar.onDismiss();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m11272d(int i10, int i11, boolean z10, boolean z11) {
        AbstractC21291d abstractC21291dM11269a = m11269a();
        abstractC21291dM11269a.mo11223u(z11);
        if (z10) {
            if ((Gravity.getAbsoluteGravity(this.f29914f, this.f29913e.getLayoutDirection()) & 7) == 5) {
                i10 -= this.f29913e.getWidth();
            }
            abstractC21291dM11269a.mo11221s(i10);
            abstractC21291dM11269a.mo11224v(i11);
            int i12 = (int) ((this.f29909a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            abstractC21291dM11269a.f69166a = new Rect(i10 - i12, i11 - i12, i10 + i12, i11 + i12);
        }
        abstractC21291dM11269a.mo11207a();
    }
}
