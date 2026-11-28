package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.H;

/* JADX INFO: renamed from: q8.qc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6082qc extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final S8 f73300X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final AbstractC5997lc f73301Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public H<Integer> f73302Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f73303a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f73304b0;

    public AbstractC6082qc(f fVar, View view, S8 s10, AbstractC5997lc abstractC5997lc) {
        super(fVar, view, 3);
        this.f73300X = s10;
        this.f73301Y = abstractC5997lc;
    }

    public abstract void o0(float f10);

    public abstract void p0(boolean z10);

    public abstract void q0(H<Integer> h3);
}
