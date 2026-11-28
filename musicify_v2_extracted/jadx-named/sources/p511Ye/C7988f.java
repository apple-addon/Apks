package p511Ye;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: renamed from: Ye.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C7988f<V extends View> extends CoordinatorLayout.AbstractC8844c<V> {

    /* JADX INFO: renamed from: a */
    public C7989g f27335a;

    /* JADX INFO: renamed from: b */
    public int f27336b;

    public C7988f() {
        this.f27336b = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: m */
    public boolean mo10441m(CoordinatorLayout coordinatorLayout, V v9, int i10) {
        mo10440z(coordinatorLayout, v9, i10);
        if (this.f27335a == null) {
            this.f27335a = new C7989g(v9);
        }
        C7989g c7989g = this.f27335a;
        View view = c7989g.f27337a;
        c7989g.f27338b = view.getTop();
        c7989g.f27339c = view.getLeft();
        this.f27335a.m10444a();
        int i11 = this.f27336b;
        if (i11 == 0) {
            return true;
        }
        this.f27335a.m10445b(i11);
        this.f27336b = 0;
        return true;
    }

    /* JADX INFO: renamed from: x */
    public final int m10442x() {
        C7989g c7989g = this.f27335a;
        if (c7989g != null) {
            return c7989g.f27340d;
        }
        return 0;
    }

    /* JADX INFO: renamed from: y */
    public int mo10443y() {
        return m10442x();
    }

    /* JADX INFO: renamed from: z */
    public void mo10440z(CoordinatorLayout coordinatorLayout, V v9, int i10) {
        coordinatorLayout.m11605q(v9, i10);
    }

    public C7988f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27336b = 0;
    }
}
