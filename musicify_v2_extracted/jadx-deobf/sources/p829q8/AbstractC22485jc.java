package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.jc */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22485jc extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final FrameLayout f74436X;

    /* JADX INFO: renamed from: Y */
    public final CustomImageView f74437Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextView f74438Z;

    /* JADX INFO: renamed from: a0 */
    public String f74439a0;

    /* JADX INFO: renamed from: b0 */
    public String f74440b0;

    /* JADX INFO: renamed from: c0 */
    public String f74441c0;

    /* JADX INFO: renamed from: d0 */
    public String f74442d0;

    /* JADX INFO: renamed from: e0 */
    public int f74443e0;

    /* JADX INFO: renamed from: f0 */
    public int f74444f0;

    public AbstractC22485jc(InterfaceC8877f interfaceC8877f, View view, FrameLayout frameLayout, CustomImageView customImageView, CustomTextView customTextView) {
        super(interfaceC8877f, view, 0);
        this.f74436X = frameLayout;
        this.f74437Y = customImageView;
        this.f74438Z = customTextView;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28950o0(String str);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28951p0(String str);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28952q0(String str);

    /* JADX INFO: renamed from: r0 */
    public abstract void mo28953r0(String str);

    /* JADX INFO: renamed from: s0 */
    public abstract void mo28954s0(int i10);

    public abstract void setPosition(int i10);
}
