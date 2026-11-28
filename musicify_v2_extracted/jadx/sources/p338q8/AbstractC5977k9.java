package p338q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.k9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5977k9 extends ViewDataBinding {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final /* synthetic */ int f72796f0 = 0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f72797X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f72798Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f72799Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ConstraintLayout f72800a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Boolean f72801b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Boolean f72802c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Float f72803d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Float f72804e0;

    public AbstractC5977k9(f fVar, View view, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3, ConstraintLayout constraintLayout) {
        super(fVar, view, 0);
        this.f72797X = customTextView;
        this.f72798Y = customTextView2;
        this.f72799Z = customTextView3;
        this.f72800a0 = constraintLayout;
    }

    public abstract void o0(Float f10);

    public abstract void p0(Boolean bool);

    public abstract void q0(Float f10);

    public abstract void r0(Boolean bool);
}
