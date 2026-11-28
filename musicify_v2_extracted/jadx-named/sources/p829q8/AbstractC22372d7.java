package p829q8;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.d7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22372d7 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final LinearLayout f73848X;

    /* JADX INFO: renamed from: Y */
    public final ImageView f73849Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextView f73850Z;

    /* JADX INFO: renamed from: a0 */
    public int f73851a0;

    /* JADX INFO: renamed from: b0 */
    public String f73852b0;

    /* JADX INFO: renamed from: c0 */
    public Boolean f73853c0;

    /* JADX INFO: renamed from: d0 */
    public String f73854d0;

    public AbstractC22372d7(InterfaceC8877f interfaceC8877f, View view, LinearLayout linearLayout, ImageView imageView, CustomTextView customTextView) {
        super(interfaceC8877f, view, 0);
        this.f73848X = linearLayout;
        this.f73849Y = imageView;
        this.f73850Z = customTextView;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28871o0(String str);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28872p0(int i10);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28873q0(String str);

    /* JADX INFO: renamed from: r0 */
    public abstract void mo28874r0(Boolean bool);
}
