package p338q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.Monogram;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class S8 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ConstraintLayout f71088X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final AutosizeTextView f71089Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final View f71090Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomImageView f71091a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Monogram f71092b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public String f71093c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public String f71094d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public String f71095e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public String f71096f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public Float f71097g0;

    public S8(f fVar, View view, ConstraintLayout constraintLayout, AutosizeTextView autosizeTextView, View view2, CustomImageView customImageView, Monogram monogram) {
        super(fVar, view, 0);
        this.f71088X = constraintLayout;
        this.f71089Y = autosizeTextView;
        this.f71090Z = view2;
        this.f71091a0 = customImageView;
        this.f71092b0 = monogram;
    }

    public abstract void o0(Float f10);

    public abstract void p0(String str);
}
