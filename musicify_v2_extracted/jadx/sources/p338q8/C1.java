package p338q8;

import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.H;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class C1 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ImageView f69685X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f69686Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f69687Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextButton f69688a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final ImageView f69689b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final ImageView f69690c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final ImageView f69691d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final CustomTextView f69692e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final SeekBar f69693f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public H<Integer> f69694g0;

    public C1(f fVar, View view, ImageView imageView, CustomTextView customTextView, CustomTextView customTextView2, CustomTextButton customTextButton, ImageView imageView2, ImageView imageView3, ImageView imageView4, CustomTextView customTextView3, SeekBar seekBar) {
        super(fVar, view, 1);
        this.f69685X = imageView;
        this.f69686Y = customTextView;
        this.f69687Z = customTextView2;
        this.f69688a0 = customTextButton;
        this.f69689b0 = imageView2;
        this.f69690c0 = imageView3;
        this.f69691d0 = imageView4;
        this.f69692e0 = customTextView3;
        this.f69693f0 = seekBar;
    }

    public abstract void o0(H<Integer> h3);
}
