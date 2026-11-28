package p338q8;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomSearchView;

/* JADX INFO: renamed from: q8.u8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6145u8 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ConstraintLayout f73628X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomSearchView f73629Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final RelativeLayout f73630Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Float f73631a0;

    public AbstractC6145u8(f fVar, View view, ConstraintLayout constraintLayout, CustomSearchView customSearchView, RelativeLayout relativeLayout) {
        super(fVar, view, 0);
        this.f73628X = constraintLayout;
        this.f73629Y = customSearchView;
        this.f73630Z = relativeLayout;
    }

    public abstract void o0(Float f10);
}
