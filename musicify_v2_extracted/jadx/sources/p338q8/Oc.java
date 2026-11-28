package p338q8;

import android.view.View;
import android.widget.ProgressBar;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.BaseShow;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Oc extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ProgressBar f70757X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public BaseShow f70758Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public R0 f70759Z;

    public Oc(f fVar, View view, ProgressBar progressBar) {
        super(fVar, view, 1);
        this.f70757X = progressBar;
    }

    public abstract void o0(BaseShow baseShow);
}
