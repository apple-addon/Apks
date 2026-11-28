package p338q8;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.d7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5857d7 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final LinearLayout f72140X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ImageView f72141Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f72142Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f72143a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public String f72144b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Boolean f72145c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public String f72146d0;

    public AbstractC5857d7(f fVar, View view, LinearLayout linearLayout, ImageView imageView, CustomTextView customTextView) {
        super(fVar, view, 0);
        this.f72140X = linearLayout;
        this.f72141Y = imageView;
        this.f72142Z = customTextView;
    }

    public abstract void o0(String str);

    public abstract void p0(int i10);

    public abstract void q0(String str);

    public abstract void r0(Boolean bool);
}
