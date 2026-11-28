package p829q8;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.e3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22386e3 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomTextView f73928X;

    /* JADX INFO: renamed from: Y */
    public final CustomTextView f73929Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextView f73930Z;

    /* JADX INFO: renamed from: a0 */
    public final ImageView f73931a0;

    /* JADX INFO: renamed from: b0 */
    public String f73932b0;

    /* JADX INFO: renamed from: c0 */
    public String f73933c0;

    public AbstractC22386e3(View view, ImageView imageView, InterfaceC8877f interfaceC8877f, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3) {
        super(interfaceC8877f, view, 0);
        this.f73928X = customTextView;
        this.f73929Y = customTextView2;
        this.f73930Z = customTextView3;
        this.f73931a0 = imageView;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28887o0(String str);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28888p0(String str);
}
