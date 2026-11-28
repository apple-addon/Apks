package p829q8;

import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.zc */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22759zc extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ImageView f75792X;

    /* JADX INFO: renamed from: Y */
    public final CustomTextView f75793Y;

    /* JADX INFO: renamed from: Z */
    public final CardView f75794Z;

    /* JADX INFO: renamed from: a0 */
    public final ImageView f75795a0;

    /* JADX INFO: renamed from: b0 */
    public String f75796b0;

    public AbstractC22759zc(InterfaceC8877f interfaceC8877f, View view, ImageView imageView, CustomTextView customTextView, CardView cardView, ImageView imageView2) {
        super(interfaceC8877f, view, 0);
        this.f75792X = imageView;
        this.f75793Y = customTextView;
        this.f75794Z = cardView;
        this.f75795a0 = imageView2;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28565o0(String str);
}
