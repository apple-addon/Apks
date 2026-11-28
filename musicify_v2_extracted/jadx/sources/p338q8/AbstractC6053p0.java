package p338q8;

import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.library.FastScroller;

/* JADX INFO: renamed from: q8.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6053p0 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ConstraintLayout f73163X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final FastScroller f73164Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final ComposeView f73165Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final Vf f73166a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final T0 f73167b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final ExclusiveViewPoolEpoxyRecyclerView f73168c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f73169d0;

    public AbstractC6053p0(f fVar, View view, ConstraintLayout constraintLayout, FastScroller fastScroller, ComposeView composeView, Vf vf2, T0 t9, ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView) {
        super(fVar, view, 2);
        this.f73163X = constraintLayout;
        this.f73164Y = fastScroller;
        this.f73165Z = composeView;
        this.f73166a0 = vf2;
        this.f73167b0 = t9;
        this.f73168c0 = exclusiveViewPoolEpoxyRecyclerView;
    }
}
