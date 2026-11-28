package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.views.AlphaGradientFrameLayout;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.e1;

/* JADX INFO: renamed from: q8.oa, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6046oa extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ConstraintLayout f73134X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final FrameLayout f73135Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final AbstractC5858d8 f73136Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final AbstractC5926h8 f73137a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final AbstractC6122t2 f73138b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final RecyclerView f73139c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final AlphaGradientFrameLayout f73140d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final FrameLayout f73141e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final FrameLayout f73142f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public e1 f73143g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public PlaybackItem f73144h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public CollectionItemView f73145i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public Y0 f73146j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public String f73147k0;

    public AbstractC6046oa(f fVar, View view, ConstraintLayout constraintLayout, FrameLayout frameLayout, AbstractC5858d8 abstractC5858d8, AbstractC5926h8 abstractC5926h8, AbstractC6122t2 abstractC6122t2, RecyclerView recyclerView, AlphaGradientFrameLayout alphaGradientFrameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3) {
        super(fVar, view, 6);
        this.f73134X = constraintLayout;
        this.f73135Y = frameLayout;
        this.f73136Z = abstractC5858d8;
        this.f73137a0 = abstractC5926h8;
        this.f73138b0 = abstractC6122t2;
        this.f73139c0 = recyclerView;
        this.f73140d0 = alphaGradientFrameLayout;
        this.f73141e0 = frameLayout2;
        this.f73142f0 = frameLayout3;
    }

    public abstract void o0(CollectionItemView collectionItemView);

    public abstract void p0(PlaybackItem playbackItem);

    public abstract void q0(e1 e1Var);

    public abstract void r0(Y0 y10);

    public abstract void setArtistId(String str);
}
