package p829q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.Monogram;

/* JADX INFO: renamed from: q8.S8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22183S8 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ConstraintLayout f72796X;

    /* JADX INFO: renamed from: Y */
    public final AutosizeTextView f72797Y;

    /* JADX INFO: renamed from: Z */
    public final View f72798Z;

    /* JADX INFO: renamed from: a0 */
    public final CustomImageView f72799a0;

    /* JADX INFO: renamed from: b0 */
    public final Monogram f72800b0;

    /* JADX INFO: renamed from: c0 */
    public String f72801c0;

    /* JADX INFO: renamed from: d0 */
    public String f72802d0;

    /* JADX INFO: renamed from: e0 */
    public String f72803e0;

    /* JADX INFO: renamed from: f0 */
    public String f72804f0;

    /* JADX INFO: renamed from: g0 */
    public Float f72805g0;

    public AbstractC22183S8(InterfaceC8877f interfaceC8877f, View view, ConstraintLayout constraintLayout, AutosizeTextView autosizeTextView, View view2, CustomImageView customImageView, Monogram monogram) {
        super(interfaceC8877f, view, 0);
        this.f72796X = constraintLayout;
        this.f72797Y = autosizeTextView;
        this.f72798Z = view2;
        this.f72799a0 = customImageView;
        this.f72800b0 = monogram;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28748o0(Float f10);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28749p0(String str);
}
