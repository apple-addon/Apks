package p829q8;

import ai.C8544u;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.Monogram;
import java.util.List;

/* JADX INFO: renamed from: q8.Rd */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22171Rd extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomImageView f72735X;

    /* JADX INFO: renamed from: Y */
    public final CustomImageView f72736Y;

    /* JADX INFO: renamed from: Z */
    public final CustomImageView f72737Z;

    /* JADX INFO: renamed from: a0 */
    public final Monogram f72738a0;

    /* JADX INFO: renamed from: b0 */
    public final Monogram f72739b0;

    /* JADX INFO: renamed from: c0 */
    public final Monogram f72740c0;

    /* JADX INFO: renamed from: d0 */
    public final ConstraintLayout f72741d0;

    /* JADX INFO: renamed from: e0 */
    public List<C8544u<String, String, String>> f72742e0;

    /* JADX INFO: renamed from: f0 */
    public Integer f72743f0;

    /* JADX INFO: renamed from: g0 */
    public Integer f72744g0;

    public AbstractC22171Rd(InterfaceC8877f interfaceC8877f, View view, CustomImageView customImageView, CustomImageView customImageView2, CustomImageView customImageView3, Monogram monogram, Monogram monogram2, Monogram monogram3, ConstraintLayout constraintLayout) {
        super(interfaceC8877f, view, 0);
        this.f72735X = customImageView;
        this.f72736Y = customImageView2;
        this.f72737Z = customImageView3;
        this.f72738a0 = monogram;
        this.f72739b0 = monogram2;
        this.f72740c0 = monogram3;
        this.f72741d0 = constraintLayout;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28734o0(Integer num);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28735p0(Integer num);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28736q0(List<C8544u<String, String, String>> list);
}
