package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.databinding.p;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.ContentArtDancingBarView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.zd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6235zd extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f74089X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f74090Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final FrameLayout f74091Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomImageView f74092a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final p f74093b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final ContentArtDancingBarView f74094c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final CustomTextView f74095d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public CollectionItemView f74096e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public R0 f74097f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f74098g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f74099h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f74100i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f74101j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public InterfaceC6171w0 f74102k0;

    public AbstractC6235zd(f fVar, View view, CustomTextView customTextView, CustomTextView customTextView2, FrameLayout frameLayout, CustomImageView customImageView, p pVar, ContentArtDancingBarView contentArtDancingBarView, CustomTextView customTextView3) {
        super(fVar, view, 1);
        this.f74089X = customTextView;
        this.f74090Y = customTextView2;
        this.f74091Z = frameLayout;
        this.f74092a0 = customImageView;
        this.f74093b0 = pVar;
        this.f74094c0 = contentArtDancingBarView;
        this.f74095d0 = customTextView3;
    }

    public abstract void o0(boolean z10);

    public abstract void p0(InterfaceC6171w0 interfaceC6171w0);

    public abstract void q0(CollectionItemView collectionItemView);

    public abstract void r0(R0 r10);

    public abstract void s0(boolean z10);

    public abstract void setPosition(int i10);

    public abstract void t0(boolean z10);
}
