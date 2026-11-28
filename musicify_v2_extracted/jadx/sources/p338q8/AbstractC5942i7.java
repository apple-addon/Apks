package p338q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;

/* JADX INFO: renamed from: q8.i7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5942i7 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f72591X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomImageView f72592Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final LinearLayout f72593Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final Monogram f72594a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomTextView f72595b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final LinearLayout f72596c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final CustomEditText f72597d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Boolean f72598e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public String f72599f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public String f72600g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public String f72601h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public Boolean f72602i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public Integer f72603j0;

    public AbstractC5942i7(f fVar, View view, CustomTextView customTextView, CustomImageView customImageView, LinearLayout linearLayout, Monogram monogram, CustomTextView customTextView2, LinearLayout linearLayout2, CustomEditText customEditText) {
        super(fVar, view, 0);
        this.f72591X = customTextView;
        this.f72592Y = customImageView;
        this.f72593Z = linearLayout;
        this.f72594a0 = monogram;
        this.f72595b0 = customTextView2;
        this.f72596c0 = linearLayout2;
        this.f72597d0 = customEditText;
    }

    public abstract void o0(String str);

    public abstract void p0(String str);

    public abstract void setTitle(String str);
}
