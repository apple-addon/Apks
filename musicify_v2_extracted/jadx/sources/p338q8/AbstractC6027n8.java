package p338q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.n8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6027n8 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final LinearLayout f73047X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f73048Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public Drawable f73049Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public String f73050a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Boolean f73051b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public String f73052c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f73053d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public R0 f73054e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f73055f0;

    public AbstractC6027n8(f fVar, View view, LinearLayout linearLayout, CustomTextView customTextView) {
        super(fVar, view, 0);
        this.f73047X = linearLayout;
        this.f73048Y = customTextView;
    }

    public abstract void o0(Drawable drawable);

    public abstract void p0(String str);

    public abstract void q0(boolean z10);

    public abstract void r0(boolean z10);

    public abstract void s0(Boolean bool);
}
