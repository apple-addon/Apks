package p338q8;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class R9 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ImageView f71006X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final TrackActionButton f71007Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f71008Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public CollectionItemView f71009a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public R0 f71010b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f71011c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f71012d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f71013e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public InterfaceC6171w0 f71014f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f71015g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public float f71016h0;

    public R9(f fVar, View view, ImageView imageView, TrackActionButton trackActionButton, CustomTextView customTextView) {
        super(fVar, view, 1);
        this.f71006X = imageView;
        this.f71007Y = trackActionButton;
        this.f71008Z = customTextView;
    }

    public abstract void o0(boolean z10);

    public abstract void p0(InterfaceC6171w0 interfaceC6171w0);

    public abstract void q0(CollectionItemView collectionItemView);

    public abstract void r0(R0 r10);

    public abstract void s0(boolean z10);

    public abstract void setPosition(int i10);

    public abstract void t0(boolean z10);

    public abstract void u0(float f10);
}
