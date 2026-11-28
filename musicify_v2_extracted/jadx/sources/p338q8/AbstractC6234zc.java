package p338q8;

import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.zc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6234zc extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ImageView f74084X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f74085Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CardView f74086Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ImageView f74087a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public String f74088b0;

    public AbstractC6234zc(f fVar, View view, ImageView imageView, CustomTextView customTextView, CardView cardView, ImageView imageView2) {
        super(fVar, view, 0);
        this.f74084X = imageView;
        this.f74085Y = customTextView;
        this.f74086Z = cardView;
        this.f74087a0 = imageView2;
    }

    public abstract void o0(String str);
}
