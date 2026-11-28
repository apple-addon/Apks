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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f29482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f29483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f29484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f29486e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f29488g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j.a f29489h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p310p.d f29490i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f29491j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f29487f = 8388611;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f29492k = new a();

    /* JADX INFO: compiled from: MusicApp */
    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
            i.this.c();
        }
    }

    public i(int i10, Context context, View view, f fVar, boolean z10) {
        this.f29482a = context;
        this.f29483b = fVar;
        this.f29486e = view;
        this.f29484c = z10;
        this.f29485d = i10;
    }

    public final p310p.d a() {
        p310p.d lVar;
        if (this.f29490i == null) {
            Context context = this.f29482a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                lVar = new b(context, this.f29486e, this.f29485d, this.f29484c);
            } else {
                View view = this.f29486e;
                Context context2 = this.f29482a;
                boolean z10 = this.f29484c;
                lVar = new l(this.f29485d, context2, view, this.f29483b, z10);
            }
            lVar.m(this.f29483b);
            lVar.t(this.f29492k);
            lVar.p(this.f29486e);
            lVar.d(this.f29489h);
            lVar.q(this.f29488g);
            lVar.r(this.f29487f);
            this.f29490i = lVar;
        }
        return this.f29490i;
    }

    public final boolean b() {
        p310p.d dVar = this.f29490i;
        return dVar != null && dVar.b();
    }

    public void c() {
        this.f29490i = null;
        a aVar = this.f29491j;
        if (aVar != null) {
            aVar.onDismiss();
        }
    }

    public final void d(int i10, int i11, boolean z10, boolean z11) {
        p310p.d dVarA = a();
        dVarA.u(z11);
        if (z10) {
            if ((Gravity.getAbsoluteGravity(this.f29487f, this.f29486e.getLayoutDirection()) & 7) == 5) {
                i10 -= this.f29486e.getWidth();
            }
            dVarA.s(i10);
            dVarA.v(i11);
            int i12 = (int) ((this.f29482a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            dVarA.f67486a = new Rect(i10 - i12, i11 - i12, i10 + i12, i11 + i12);
        }
        dVarA.a();
    }
}
