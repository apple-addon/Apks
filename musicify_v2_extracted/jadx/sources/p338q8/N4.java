package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.Loader;
import eightbitlab.com.blurview.BlurTarget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class N4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final BlurTarget f70623X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ImageView f70624Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final View f70625Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ComposeView f70626a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Loader f70627b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final AutosizeTextView f70628c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final FrameLayout f70629d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final ExclusiveViewPoolEpoxyRecyclerView f70630e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public String f70631f0;

    public N4(f fVar, View view, BlurTarget blurTarget, ImageView imageView, View view2, ComposeView composeView, Loader loader, AutosizeTextView autosizeTextView, FrameLayout frameLayout, ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView) {
        super(fVar, view, 0);
        this.f70623X = blurTarget;
        this.f70624Y = imageView;
        this.f70625Z = view2;
        this.f70626a0 = composeView;
        this.f70627b0 = loader;
        this.f70628c0 = autosizeTextView;
        this.f70629d0 = frameLayout;
        this.f70630e0 = exclusiveViewPoolEpoxyRecyclerView;
    }

    public abstract void o0(String str);
}
