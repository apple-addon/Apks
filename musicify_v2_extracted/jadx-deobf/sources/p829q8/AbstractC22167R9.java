package p829q8;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.R9 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22167R9 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ImageView f72714X;

    /* JADX INFO: renamed from: Y */
    public final TrackActionButton f72715Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextView f72716Z;

    /* JADX INFO: renamed from: a0 */
    public CollectionItemView f72717a0;

    /* JADX INFO: renamed from: b0 */
    public InterfaceC11571R0 f72718b0;

    /* JADX INFO: renamed from: c0 */
    public int f72719c0;

    /* JADX INFO: renamed from: d0 */
    public boolean f72720d0;

    /* JADX INFO: renamed from: e0 */
    public boolean f72721e0;

    /* JADX INFO: renamed from: f0 */
    public InterfaceC22696w0 f72722f0;

    /* JADX INFO: renamed from: g0 */
    public boolean f72723g0;

    /* JADX INFO: renamed from: h0 */
    public float f72724h0;

    public AbstractC22167R9(InterfaceC8877f interfaceC8877f, View view, ImageView imageView, TrackActionButton trackActionButton, CustomTextView customTextView) {
        super(interfaceC8877f, view, 1);
        this.f72714X = imageView;
        this.f72715Y = trackActionButton;
        this.f72716Z = customTextView;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28724o0(boolean z10);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28725p0(InterfaceC22696w0 interfaceC22696w0);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28726q0(CollectionItemView collectionItemView);

    /* JADX INFO: renamed from: r0 */
    public abstract void mo28727r0(InterfaceC11571R0 interfaceC11571R0);

    /* JADX INFO: renamed from: s0 */
    public abstract void mo28728s0(boolean z10);

    public abstract void setPosition(int i10);

    /* JADX INFO: renamed from: t0 */
    public abstract void mo28729t0(boolean z10);

    /* JADX INFO: renamed from: u0 */
    public abstract void mo28730u0(float f10);
}
