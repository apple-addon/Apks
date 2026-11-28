package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.databinding.p;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.xd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6201xd extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f73870X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final FrameLayout f73871Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomImageView f73872Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final p f73873a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public CollectionItemView f73874b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public R0 f73875c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f73876d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f73877e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f73878f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f73879g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public InterfaceC6171w0 f73880h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f73881i0;

    public AbstractC6201xd(f fVar, View view, CustomTextView customTextView, FrameLayout frameLayout, CustomImageView customImageView, p pVar) {
        super(fVar, view, 1);
        this.f73870X = customTextView;
        this.f73871Y = frameLayout;
        this.f73872Z = customImageView;
        this.f73873a0 = pVar;
    }

    public abstract void o0(boolean z10);

    public abstract void p0(InterfaceC6171w0 interfaceC6171w0);

    public abstract void q0(CollectionItemView collectionItemView);

    public abstract void r0(R0 r10);

    public abstract void s0(boolean z10);

    public abstract void setPosition(int i10);

    public abstract void t0(boolean z10);

    public abstract void u0(boolean z10);
}
