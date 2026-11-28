package p338q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.u9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6146u9 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ImageView f73632X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f73633Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f73634Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public CharSequence f73635a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public CharSequence f73636b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Drawable f73637c0;

    public AbstractC6146u9(f fVar, View view, ImageView imageView, CustomTextView customTextView, CustomTextView customTextView2) {
        super(fVar, view, 0);
        this.f73632X = imageView;
        this.f73633Y = customTextView;
        this.f73634Z = customTextView2;
    }

    public abstract void o0(CharSequence charSequence);

    public abstract void p0(CharSequence charSequence);

    public abstract void q0(Drawable drawable);
}
