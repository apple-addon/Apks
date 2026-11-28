package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.progressindicator.LinearProgressIndicator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Ia extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final MaterialCardView f70161X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f70162Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f70163Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final LinearProgressIndicator f70164a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f70165b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public String f70166c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public String f70167d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f70168e0;

    public Ia(f fVar, View view, MaterialCardView materialCardView, CustomTextView customTextView, CustomTextView customTextView2, LinearProgressIndicator linearProgressIndicator) {
        super(fVar, view, 0);
        this.f70161X = materialCardView;
        this.f70162Y = customTextView;
        this.f70163Z = customTextView2;
        this.f70164a0 = linearProgressIndicator;
    }

    public abstract void o0(float f10);

    public abstract void p0(int i10);

    public abstract void q0(String str);

    public abstract void setTitle(String str);
}
