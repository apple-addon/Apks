package p829q8;

import android.view.View;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.Wc */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22255Wc extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomTextView f73160X;

    /* JADX INFO: renamed from: Y */
    public String f73161Y;

    public AbstractC22255Wc(InterfaceC8877f interfaceC8877f, View view, CustomTextView customTextView) {
        super(interfaceC8877f, view, 0);
        this.f73160X = customTextView;
    }

    public abstract void setTitle(String str);
}
