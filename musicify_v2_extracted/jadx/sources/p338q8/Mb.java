package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.ExpandCollapseTextView;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Mb extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final MaterialCardView f70565X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f70566Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f70567Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ExpandCollapseTextView f70568a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomTextView f70569b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public String f70570c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public String f70571d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public String f70572e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public CharSequence f70573f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public Float f70574g0;

    public Mb(f fVar, View view, MaterialCardView materialCardView, CustomTextView customTextView, CustomTextView customTextView2, ExpandCollapseTextView expandCollapseTextView, CustomTextView customTextView3) {
        super(fVar, view, 0);
        this.f70565X = materialCardView;
        this.f70566Y = customTextView;
        this.f70567Z = customTextView2;
        this.f70568a0 = expandCollapseTextView;
        this.f70569b0 = customTextView3;
    }

    public abstract void o0(Float f10);

    public abstract void p0(CharSequence charSequence);

    public abstract void q0(String str);

    public abstract void r0(String str);

    public abstract void s0(String str);
}
