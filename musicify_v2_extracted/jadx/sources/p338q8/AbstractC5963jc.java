package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.jc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5963jc extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final FrameLayout f72728X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomImageView f72729Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f72730Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public String f72731a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public String f72732b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public String f72733c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public String f72734d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f72735e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f72736f0;

    public AbstractC5963jc(f fVar, View view, FrameLayout frameLayout, CustomImageView customImageView, CustomTextView customTextView) {
        super(fVar, view, 0);
        this.f72728X = frameLayout;
        this.f72729Y = customImageView;
        this.f72730Z = customTextView;
    }

    public abstract void o0(String str);

    public abstract void p0(String str);

    public abstract void q0(String str);

    public abstract void r0(String str);

    public abstract void s0(int i10);

    public abstract void setPosition(int i10);
}
