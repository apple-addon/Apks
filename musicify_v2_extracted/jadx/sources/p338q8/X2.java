package p338q8;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class X2 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ImageView f71486X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f71487Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f71488Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f71489a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f71490b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f71491c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public String f71492d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public String f71493e0;

    public X2(View view, ImageView imageView, f fVar, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3) {
        super(fVar, view, 0);
        this.f71486X = imageView;
        this.f71487Y = customTextView;
        this.f71488Z = customTextView2;
        this.f71489a0 = customTextView3;
    }

    public abstract void o0(int i10);

    public abstract void p0(String str);

    public abstract void q0(String str);

    public abstract void r0(int i10);
}
