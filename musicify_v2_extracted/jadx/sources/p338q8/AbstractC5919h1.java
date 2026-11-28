package p338q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.KnockoutButton;

/* JADX INFO: renamed from: q8.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5919h1 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final KnockoutButton f72498X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f72499Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public Drawable f72500Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public String f72501a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Boolean f72502b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public String f72503c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Boolean f72504d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public R0 f72505e0;

    public AbstractC5919h1(f fVar, View view, KnockoutButton knockoutButton, CustomTextView customTextView) {
        super(fVar, view, 0);
        this.f72498X = knockoutButton;
        this.f72499Y = customTextView;
    }

    public abstract void o0(String str);

    public abstract void p0(Drawable drawable);

    public abstract void q0(String str);

    public abstract void r0(R0 r10);

    public abstract void s0(Boolean bool);

    public abstract void t0(Boolean bool);
}
