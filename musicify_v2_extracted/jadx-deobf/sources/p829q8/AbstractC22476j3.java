package p829q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.common.views.CustomTextView;
import kotlin.Unit;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: q8.j3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22476j3 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final Toolbar f74400X;

    /* JADX INFO: renamed from: Y */
    public final ConstraintLayout f74401Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextView f74402Z;

    /* JADX INFO: renamed from: a0 */
    public AbstractC9138H<Integer> f74403a0;

    /* JADX INFO: renamed from: b0 */
    public Drawable f74404b0;

    /* JADX INFO: renamed from: c0 */
    public InterfaceC21233l<View, Unit> f74405c0;

    /* JADX INFO: renamed from: d0 */
    public String f74406d0;

    /* JADX INFO: renamed from: e0 */
    public boolean f74407e0;

    public AbstractC22476j3(InterfaceC8877f interfaceC8877f, View view, Toolbar toolbar, ConstraintLayout constraintLayout, CustomTextView customTextView) {
        super(interfaceC8877f, view, 1);
        this.f74400X = toolbar;
        this.f74401Y = constraintLayout;
        this.f74402Z = customTextView;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28943o0(boolean z10);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28944p0(InterfaceC21233l<View, Unit> interfaceC21233l);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28945q0(Drawable drawable);

    /* JADX INFO: renamed from: r0 */
    public abstract void mo28946r0(AbstractC9138H<Integer> abstractC9138H);

    public abstract void setTitle(String str);
}
