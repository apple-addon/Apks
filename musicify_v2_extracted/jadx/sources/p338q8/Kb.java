package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.progressindicator.LinearProgressIndicator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Kb extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final MaterialCardView f70350X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f70351Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final LinearProgressIndicator f70352Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f70353a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public String f70354b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Float f70355c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f70356d0;

    public Kb(f fVar, View view, MaterialCardView materialCardView, CustomTextView customTextView, LinearProgressIndicator linearProgressIndicator) {
        super(fVar, view, 0);
        this.f70350X = materialCardView;
        this.f70351Y = customTextView;
        this.f70352Z = linearProgressIndicator;
    }

    public abstract void o0(float f10);

    public abstract void p0(int i10);

    public abstract void q0(String str);

    public abstract void r0(Float f10);
}
