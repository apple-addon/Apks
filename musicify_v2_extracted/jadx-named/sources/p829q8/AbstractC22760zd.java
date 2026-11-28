package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.C8889p;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.ContentArtDancingBarView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.zd */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22760zd extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomTextView f75797X;

    /* JADX INFO: renamed from: Y */
    public final CustomTextView f75798Y;

    /* JADX INFO: renamed from: Z */
    public final FrameLayout f75799Z;

    /* JADX INFO: renamed from: a0 */
    public final CustomImageView f75800a0;

    /* JADX INFO: renamed from: b0 */
    public final C8889p f75801b0;

    /* JADX INFO: renamed from: c0 */
    public final ContentArtDancingBarView f75802c0;

    /* JADX INFO: renamed from: d0 */
    public final CustomTextView f75803d0;

    /* JADX INFO: renamed from: e0 */
    public CollectionItemView f75804e0;

    /* JADX INFO: renamed from: f0 */
    public InterfaceC11571R0 f75805f0;

    /* JADX INFO: renamed from: g0 */
    public int f75806g0;

    /* JADX INFO: renamed from: h0 */
    public boolean f75807h0;

    /* JADX INFO: renamed from: i0 */
    public boolean f75808i0;

    /* JADX INFO: renamed from: j0 */
    public boolean f75809j0;

    /* JADX INFO: renamed from: k0 */
    public InterfaceC22696w0 f75810k0;

    public AbstractC22760zd(InterfaceC8877f interfaceC8877f, View view, CustomTextView customTextView, CustomTextView customTextView2, FrameLayout frameLayout, CustomImageView customImageView, C8889p c8889p, ContentArtDancingBarView contentArtDancingBarView, CustomTextView customTextView3) {
        super(interfaceC8877f, view, 1);
        this.f75797X = customTextView;
        this.f75798Y = customTextView2;
        this.f75799Z = frameLayout;
        this.f75800a0 = customImageView;
        this.f75801b0 = c8889p;
        this.f75802c0 = contentArtDancingBarView;
        this.f75803d0 = customTextView3;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28566o0(boolean z10);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28567p0(InterfaceC22696w0 interfaceC22696w0);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28568q0(CollectionItemView collectionItemView);

    /* JADX INFO: renamed from: r0 */
    public abstract void mo28569r0(InterfaceC11571R0 interfaceC11571R0);

    /* JADX INFO: renamed from: s0 */
    public abstract void mo28570s0(boolean z10);

    public abstract void setPosition(int i10);

    /* JADX INFO: renamed from: t0 */
    public abstract void mo28571t0(boolean z10);
}
