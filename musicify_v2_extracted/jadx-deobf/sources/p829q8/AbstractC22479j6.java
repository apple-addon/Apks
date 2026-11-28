package p829q8;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.j6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22479j6 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomTextView f74415X;

    /* JADX INFO: renamed from: Y */
    public final ImageView f74416Y;

    /* JADX INFO: renamed from: Z */
    public final RelativeLayout f74417Z;

    /* JADX INFO: renamed from: a0 */
    public final AutosizeTextView f74418a0;

    /* JADX INFO: renamed from: b0 */
    public boolean f74419b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f74420c0;

    /* JADX INFO: renamed from: d0 */
    public String f74421d0;

    /* JADX INFO: renamed from: e0 */
    public String f74422e0;

    public AbstractC22479j6(InterfaceC8877f interfaceC8877f, View view, CustomTextView customTextView, ImageView imageView, RelativeLayout relativeLayout, AutosizeTextView autosizeTextView) {
        super(interfaceC8877f, view, 0);
        this.f74415X = customTextView;
        this.f74416Y = imageView;
        this.f74417Z = relativeLayout;
        this.f74418a0 = autosizeTextView;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28948o0(boolean z10);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28949p0(boolean z10);

    public abstract void setDescription(String str);

    public abstract void setTitle(String str);
}
