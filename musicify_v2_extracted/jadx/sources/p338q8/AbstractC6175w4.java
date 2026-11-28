package p338q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.H;

/* JADX INFO: renamed from: q8.w4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6175w4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final LinearLayout f73737X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final AbstractC5997lc f73738Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f73739Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public H<Integer> f73740a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Float f73741b0;

    public AbstractC6175w4(f fVar, View view, LinearLayout linearLayout, AbstractC5997lc abstractC5997lc) {
        super(fVar, view, 2);
        this.f73737X = linearLayout;
        this.f73738Y = abstractC5997lc;
    }

    public abstract void o0(Float f10);

    public abstract void p0(boolean z10);

    public abstract void q0(H<Integer> h3);
}
