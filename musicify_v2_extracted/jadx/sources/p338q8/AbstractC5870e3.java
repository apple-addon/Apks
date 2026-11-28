package p338q8;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.e3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5870e3 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f72220X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f72221Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f72222Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ImageView f72223a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public String f72224b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public String f72225c0;

    public AbstractC5870e3(View view, ImageView imageView, f fVar, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3) {
        super(fVar, view, 0);
        this.f72220X = customTextView;
        this.f72221Y = customTextView2;
        this.f72222Z = customTextView3;
        this.f72223a0 = imageView;
    }

    public abstract void o0(String str);

    public abstract void p0(String str);
}
