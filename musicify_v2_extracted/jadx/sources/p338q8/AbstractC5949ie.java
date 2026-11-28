package p338q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.ie, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5949ie extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ImageView f72652X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ImageView f72653Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final ImageView f72654Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f72655a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final ConstraintLayout f72656b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public String f72657c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f72658d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Drawable f72659e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Drawable f72660f0;

    public AbstractC5949ie(View view, ImageView imageView, ImageView imageView2, ImageView imageView3, ConstraintLayout constraintLayout, f fVar, CustomTextView customTextView) {
        super(fVar, view, 0);
        this.f72652X = imageView;
        this.f72653Y = imageView2;
        this.f72654Z = imageView3;
        this.f72655a0 = customTextView;
        this.f72656b0 = constraintLayout;
    }

    public abstract void o0(Drawable drawable);

    public abstract void p0(Drawable drawable);

    public abstract void q0(String str);

    public abstract void r0(int i10);
}
