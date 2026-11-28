package p829q8;

import android.view.View;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.Monogram;

/* JADX INFO: renamed from: q8.I1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22007I1 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final Monogram f71844X;

    /* JADX INFO: renamed from: Y */
    public final CustomImageView f71845Y;

    /* JADX INFO: renamed from: Z */
    public String f71846Z;

    /* JADX INFO: renamed from: a0 */
    public String f71847a0;

    public AbstractC22007I1(InterfaceC8877f interfaceC8877f, View view, Monogram monogram, CustomImageView customImageView) {
        super(interfaceC8877f, view, 0);
        this.f71844X = monogram;
        this.f71845Y = customImageView;
    }

    public abstract void setImageUrl(String str);

    public abstract void setTitle(String str);
}
