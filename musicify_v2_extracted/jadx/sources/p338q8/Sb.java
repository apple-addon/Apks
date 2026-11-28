package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Sb extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final FrameLayout f71112X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public H<String> f71113Y;

    public Sb(f fVar, View view, FrameLayout frameLayout) {
        super(fVar, view, 1);
        this.f71112X = frameLayout;
    }

    public abstract void o0(H<String> h3);
}
