package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;

/* JADX INFO: renamed from: q8.t4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6124t4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final FrameLayout f73538X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final Vf f73539Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final ExclusiveViewPoolEpoxyRecyclerView f73540Z;

    public AbstractC6124t4(f fVar, View view, FrameLayout frameLayout, Vf vf2, ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView) {
        super(fVar, view, 1);
        this.f73538X = frameLayout;
        this.f73539Y = vf2;
        this.f73540Z = exclusiveViewPoolEpoxyRecyclerView;
    }
}
