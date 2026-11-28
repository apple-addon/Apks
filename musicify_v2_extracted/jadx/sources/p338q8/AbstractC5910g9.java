package p338q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.NowPlayingContentView;

/* JADX INFO: renamed from: q8.g9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5910g9 extends ViewDataBinding {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final /* synthetic */ int f72429c0 = 0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f72430X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ConstraintLayout f72431Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f72432Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final NowPlayingContentView f72433a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public CollectionItemView f72434b0;

    public AbstractC5910g9(f fVar, View view, CustomTextView customTextView, ConstraintLayout constraintLayout, CustomTextView customTextView2, NowPlayingContentView nowPlayingContentView) {
        super(fVar, view, 1);
        this.f72430X = customTextView;
        this.f72431Y = constraintLayout;
        this.f72432Z = customTextView2;
        this.f72433a0 = nowPlayingContentView;
    }
}
