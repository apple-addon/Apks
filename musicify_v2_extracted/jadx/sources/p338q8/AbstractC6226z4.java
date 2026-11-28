package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import eightbitlab.com.blurview.BlurTarget;

/* JADX INFO: renamed from: q8.z4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6226z4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final BlurTarget f74024X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ComposeView f74025Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final FrameLayout f74026Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ScrollInterceptingEpoxyRecyclerView f74027a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Vf f74028b0;

    public AbstractC6226z4(f fVar, View view, BlurTarget blurTarget, ComposeView composeView, FrameLayout frameLayout, ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView, Vf vf2) {
        super(fVar, view, 1);
        this.f74024X = blurTarget;
        this.f74025Y = composeView;
        this.f74026Z = frameLayout;
        this.f74027a0 = scrollInterceptingEpoxyRecyclerView;
        this.f74028b0 = vf2;
    }
}
