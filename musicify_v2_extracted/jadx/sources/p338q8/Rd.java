package p338q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.Monogram;
import java.util.List;
import p020ai.u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Rd extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomImageView f71027X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomImageView f71028Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomImageView f71029Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final Monogram f71030a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Monogram f71031b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final Monogram f71032c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final ConstraintLayout f71033d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public List<u<String, String, String>> f71034e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Integer f71035f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public Integer f71036g0;

    public Rd(f fVar, View view, CustomImageView customImageView, CustomImageView customImageView2, CustomImageView customImageView3, Monogram monogram, Monogram monogram2, Monogram monogram3, ConstraintLayout constraintLayout) {
        super(fVar, view, 0);
        this.f71027X = customImageView;
        this.f71028Y = customImageView2;
        this.f71029Z = customImageView3;
        this.f71030a0 = monogram;
        this.f71031b0 = monogram2;
        this.f71032c0 = monogram3;
        this.f71033d0 = constraintLayout;
    }

    public abstract void o0(Integer num);

    public abstract void p0(Integer num);

    public abstract void q0(List<u<String, String, String>> list);
}
