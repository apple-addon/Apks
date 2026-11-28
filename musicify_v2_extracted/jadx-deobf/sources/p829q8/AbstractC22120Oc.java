package p829q8;

import android.view.View;
import android.widget.ProgressBar;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.BaseShow;

/* JADX INFO: renamed from: q8.Oc */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22120Oc extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ProgressBar f72465X;

    /* JADX INFO: renamed from: Y */
    public BaseShow f72466Y;

    /* JADX INFO: renamed from: Z */
    public InterfaceC11571R0 f72467Z;

    public AbstractC22120Oc(InterfaceC8877f interfaceC8877f, View view, ProgressBar progressBar) {
        super(interfaceC8877f, view, 1);
        this.f72465X = progressBar;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28707o0(BaseShow baseShow);
}
