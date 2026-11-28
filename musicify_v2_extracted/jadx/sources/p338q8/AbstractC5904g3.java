package p338q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.g3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5904g3 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ImageView f72409X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f72410Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f72411Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Drawable f72412a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public String f72413b0;

    public AbstractC5904g3(f fVar, View view, ImageView imageView, CustomTextView customTextView, CustomTextView customTextView2) {
        super(fVar, view, 0);
        this.f72409X = imageView;
        this.f72410Y = customTextView;
        this.f72411Z = customTextView2;
    }

    public abstract void o0(String str);

    public abstract void p0(Drawable drawable);
}
