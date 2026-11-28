package p829q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;
import kotlin.Unit;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: q8.T9 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22201T9 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomTextView f72893X;

    /* JADX INFO: renamed from: Y */
    public String f72894Y;

    /* JADX INFO: renamed from: Z */
    public Drawable f72895Z;

    /* JADX INFO: renamed from: a0 */
    public boolean f72896a0;

    /* JADX INFO: renamed from: b0 */
    public boolean f72897b0;

    /* JADX INFO: renamed from: c0 */
    public InterfaceC21233l<View, Unit> f72898c0;

    public AbstractC22201T9(InterfaceC8877f interfaceC8877f, View view, CustomTextView customTextView) {
        super(interfaceC8877f, view, 0);
        this.f72893X = customTextView;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28782o0(Drawable drawable);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28783p0(boolean z10);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28784q0(boolean z10);

    /* JADX INFO: renamed from: r0 */
    public abstract void mo28785r0(InterfaceC21233l<View, Unit> interfaceC21233l);

    public abstract void setTitle(String str);
}
