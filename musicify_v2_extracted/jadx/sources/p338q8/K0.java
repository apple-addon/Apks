package p338q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class K0 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ConstraintLayout f70310X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ConstraintLayout f70311Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final View f70312Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final View f70313a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CoordinatorLayout f70314b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f70315c0;

    public K0(f fVar, View view, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, View view2, View view3, CoordinatorLayout coordinatorLayout) {
        super(fVar, view, 1);
        this.f70310X = constraintLayout;
        this.f70311Y = constraintLayout2;
        this.f70312Z = view2;
        this.f70313a0 = view3;
        this.f70314b0 = coordinatorLayout;
    }

    public abstract void o0(boolean z10);
}
