package p829q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.NowPlayingContentView;

/* JADX INFO: renamed from: q8.g9 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22428g9 extends ViewDataBinding {

    /* JADX INFO: renamed from: c0 */
    public static final /* synthetic */ int f74137c0 = 0;

    /* JADX INFO: renamed from: X */
    public final CustomTextView f74138X;

    /* JADX INFO: renamed from: Y */
    public final ConstraintLayout f74139Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextView f74140Z;

    /* JADX INFO: renamed from: a0 */
    public final NowPlayingContentView f74141a0;

    /* JADX INFO: renamed from: b0 */
    public CollectionItemView f74142b0;

    public AbstractC22428g9(InterfaceC8877f interfaceC8877f, View view, CustomTextView customTextView, ConstraintLayout constraintLayout, CustomTextView customTextView2, NowPlayingContentView nowPlayingContentView) {
        super(interfaceC8877f, view, 1);
        this.f74138X = customTextView;
        this.f74139Y = constraintLayout;
        this.f74140Z = customTextView2;
        this.f74141a0 = nowPlayingContentView;
    }
}
