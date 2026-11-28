package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;

/* JADX INFO: renamed from: q8.i7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22462i7 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomTextView f74299X;

    /* JADX INFO: renamed from: Y */
    public final CustomImageView f74300Y;

    /* JADX INFO: renamed from: Z */
    public final LinearLayout f74301Z;

    /* JADX INFO: renamed from: a0 */
    public final Monogram f74302a0;

    /* JADX INFO: renamed from: b0 */
    public final CustomTextView f74303b0;

    /* JADX INFO: renamed from: c0 */
    public final LinearLayout f74304c0;

    /* JADX INFO: renamed from: d0 */
    public final CustomEditText f74305d0;

    /* JADX INFO: renamed from: e0 */
    public Boolean f74306e0;

    /* JADX INFO: renamed from: f0 */
    public String f74307f0;

    /* JADX INFO: renamed from: g0 */
    public String f74308g0;

    /* JADX INFO: renamed from: h0 */
    public String f74309h0;

    /* JADX INFO: renamed from: i0 */
    public Boolean f74310i0;

    /* JADX INFO: renamed from: j0 */
    public Integer f74311j0;

    public AbstractC22462i7(InterfaceC8877f interfaceC8877f, View view, CustomTextView customTextView, CustomImageView customImageView, LinearLayout linearLayout, Monogram monogram, CustomTextView customTextView2, LinearLayout linearLayout2, CustomEditText customEditText) {
        super(interfaceC8877f, view, 0);
        this.f74299X = customTextView;
        this.f74300Y = customImageView;
        this.f74301Z = linearLayout;
        this.f74302a0 = monogram;
        this.f74303b0 = customTextView2;
        this.f74304c0 = linearLayout2;
        this.f74305d0 = customEditText;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28930o0(String str);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28931p0(String str);

    public abstract void setTitle(String str);
}
