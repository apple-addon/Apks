package p829q8;

import android.view.View;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;
import java.io.Serializable;

/* JADX INFO: renamed from: q8.Pa */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22135Pa extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomTextView f72544X;

    /* JADX INFO: renamed from: Y */
    public boolean f72545Y;

    /* JADX INFO: renamed from: Z */
    public Serializable f72546Z;

    /* JADX INFO: renamed from: a0 */
    public Object f72547a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC22135Pa(InterfaceC8877f interfaceC8877f, View view, CustomTextView customTextView, int i10) {
        super(interfaceC8877f, view, 0);
        switch (i10) {
            case 1:
                super(interfaceC8877f, view, 1);
                this.f72544X = customTextView;
                break;
            default:
                this.f72544X = customTextView;
                break;
        }
    }
}
