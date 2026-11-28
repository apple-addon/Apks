package p338q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.ExpandCollapseTextView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Ra extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ExpandCollapseTextView f71017X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ConstraintLayout f71018Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public String f71019Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f71020a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Boolean f71021b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public View.OnClickListener f71022c0;

    public Ra(f fVar, View view, ExpandCollapseTextView expandCollapseTextView, ConstraintLayout constraintLayout) {
        super(fVar, view, 0);
        this.f71017X = expandCollapseTextView;
        this.f71018Y = constraintLayout;
    }

    public abstract void o0(View.OnClickListener onClickListener);

    public abstract void p0(boolean z10);

    public abstract void q0(Boolean bool);

    public abstract void setText(String str);
}
