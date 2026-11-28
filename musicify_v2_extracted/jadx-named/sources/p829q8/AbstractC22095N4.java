package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.Loader;
import eightbitlab.com.blurview.BlurTarget;

/* JADX INFO: renamed from: q8.N4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22095N4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final BlurTarget f72331X;

    /* JADX INFO: renamed from: Y */
    public final ImageView f72332Y;

    /* JADX INFO: renamed from: Z */
    public final View f72333Z;

    /* JADX INFO: renamed from: a0 */
    public final ComposeView f72334a0;

    /* JADX INFO: renamed from: b0 */
    public final Loader f72335b0;

    /* JADX INFO: renamed from: c0 */
    public final AutosizeTextView f72336c0;

    /* JADX INFO: renamed from: d0 */
    public final FrameLayout f72337d0;

    /* JADX INFO: renamed from: e0 */
    public final ExclusiveViewPoolEpoxyRecyclerView f72338e0;

    /* JADX INFO: renamed from: f0 */
    public String f72339f0;

    public AbstractC22095N4(InterfaceC8877f interfaceC8877f, View view, BlurTarget blurTarget, ImageView imageView, View view2, ComposeView composeView, Loader loader, AutosizeTextView autosizeTextView, FrameLayout frameLayout, ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView) {
        super(interfaceC8877f, view, 0);
        this.f72331X = blurTarget;
        this.f72332Y = imageView;
        this.f72333Z = view2;
        this.f72334a0 = composeView;
        this.f72335b0 = loader;
        this.f72336c0 = autosizeTextView;
        this.f72337d0 = frameLayout;
        this.f72338e0 = exclusiveViewPoolEpoxyRecyclerView;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28680o0(String str);
}
