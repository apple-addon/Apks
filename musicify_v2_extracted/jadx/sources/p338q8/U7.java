package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class U7 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final View f71243X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomImageView f71244Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public CollectionItemView f71245Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public R0 f71246a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f71247b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f71248c0;

    public U7(View view, View view2, f fVar, CustomImageView customImageView) {
        super(fVar, view, 1);
        this.f71243X = view2;
        this.f71244Y = customImageView;
    }

    public abstract void o0(CollectionItemView collectionItemView);

    public abstract void p0(R0 r10);

    public abstract void q0(boolean z10);

    public abstract void setPosition(int i10);
}
