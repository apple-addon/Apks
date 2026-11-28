package p338q8;

import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.library.model.LibrarySections;

/* JADX INFO: renamed from: q8.z7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6229z7 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final View f74035X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ImageView f74036Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final ImageView f74037Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f74038a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomCheckBox f74039b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final ConstraintLayout f74040c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public LibrarySections f74041d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f74042e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f74043f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f74044g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Float f74045h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public View.OnClickListener f74046i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f74047j0;

    public AbstractC6229z7(f fVar, View view, View view2, ImageView imageView, ImageView imageView2, CustomTextView customTextView, CustomCheckBox customCheckBox, ConstraintLayout constraintLayout) {
        super(fVar, view, 0);
        this.f74035X = view2;
        this.f74036Y = imageView;
        this.f74037Z = imageView2;
        this.f74038a0 = customTextView;
        this.f74039b0 = customCheckBox;
        this.f74040c0 = constraintLayout;
    }
}
