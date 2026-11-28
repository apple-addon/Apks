package p338q8;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import p010a8.a;
import p010a8.d;

/* JADX INFO: renamed from: q8.x7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6195x7 extends ViewDataBinding {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final /* synthetic */ int f73840e0 = 0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ImageView f73841X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomImageView f73842Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f73843Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f73844a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomTextView f73845b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public a f73846c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public d.a f73847d0;

    public AbstractC6195x7(View view, ImageView imageView, f fVar, CustomImageView customImageView, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3) {
        super(fVar, view, 0);
        this.f73841X = imageView;
        this.f73842Y = customImageView;
        this.f73843Z = customTextView;
        this.f73844a0 = customTextView2;
        this.f73845b0 = customTextView3;
    }

    public abstract void o0(a aVar);
}
