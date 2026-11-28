package p338q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5885f1 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final LinearLayout f72290X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f72291Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public Drawable f72292Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public String f72293a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Boolean f72294b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public String f72295c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Boolean f72296d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public R0 f72297e0;

    public AbstractC5885f1(f fVar, View view, LinearLayout linearLayout, CustomTextView customTextView) {
        super(fVar, view, 0);
        this.f72290X = linearLayout;
        this.f72291Y = customTextView;
    }

    public abstract void o0(String str);

    public abstract void p0(Drawable drawable);

    public abstract void q0(String str);

    public abstract void r0(R0 r10);

    public abstract void s0(Boolean bool);

    public abstract void t0(Boolean bool);
}
