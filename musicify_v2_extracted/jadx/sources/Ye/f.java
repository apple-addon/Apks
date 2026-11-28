package Ye;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class f<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f26968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26969b;

    public f() {
        this.f26969b = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean m(CoordinatorLayout coordinatorLayout, V v9, int i10) {
        z(coordinatorLayout, v9, i10);
        if (this.f26968a == null) {
            this.f26968a = new g(v9);
        }
        g gVar = this.f26968a;
        View view = gVar.f26970a;
        gVar.f26971b = view.getTop();
        gVar.f26972c = view.getLeft();
        this.f26968a.a();
        int i11 = this.f26969b;
        if (i11 == 0) {
            return true;
        }
        this.f26968a.b(i11);
        this.f26969b = 0;
        return true;
    }

    public final int x() {
        g gVar = this.f26968a;
        if (gVar != null) {
            return gVar.f26973d;
        }
        return 0;
    }

    public int y() {
        return x();
    }

    public void z(CoordinatorLayout coordinatorLayout, V v9, int i10) {
        coordinatorLayout.q(v9, i10);
    }

    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26969b = 0;
    }
}
