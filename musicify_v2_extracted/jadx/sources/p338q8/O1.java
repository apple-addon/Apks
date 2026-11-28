package p338q8;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class O1 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ImageView f70702X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f70703Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f70704Z;

    public O1(f fVar, View view, ImageView imageView, CustomTextView customTextView, CustomTextView customTextView2) {
        super(fVar, view, 0);
        this.f70702X = imageView;
        this.f70703Y = customTextView;
        this.f70704Z = customTextView2;
    }
}
