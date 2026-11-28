package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import java.io.Serializable;

/* JADX INFO: renamed from: q8.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22593q extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final View f74934X;

    /* JADX INFO: renamed from: Y */
    public Serializable f74935Y;

    /* JADX INFO: renamed from: Z */
    public Object f74936Z;

    /* JADX INFO: renamed from: a0 */
    public final View f74937a0;

    /* JADX INFO: renamed from: b0 */
    public final View f74938b0;

    /* JADX INFO: renamed from: c0 */
    public final View f74939c0;

    /* JADX INFO: renamed from: d0 */
    public Object f74940d0;

    public AbstractC22593q(InterfaceC8877f interfaceC8877f, View view, Monogram monogram, CustomImageView customImageView, AutosizeTextView autosizeTextView, AutosizeTextView autosizeTextView2) {
        super(interfaceC8877f, view, 0);
        this.f74937a0 = monogram;
        this.f74938b0 = customImageView;
        this.f74934X = autosizeTextView;
        this.f74939c0 = autosizeTextView2;
    }

    public AbstractC22593q(InterfaceC8877f interfaceC8877f, View view, LinearLayout linearLayout, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3) {
        super(interfaceC8877f, view, 1);
        this.f74934X = linearLayout;
        this.f74937a0 = customTextView;
        this.f74938b0 = customTextView2;
        this.f74939c0 = customTextView3;
    }

    public AbstractC22593q(InterfaceC8877f interfaceC8877f, View view, View view2, LinearLayout linearLayout, FrameLayout frameLayout, View view3, AbstractC22618r7 abstractC22618r7) {
        super(interfaceC8877f, view, 2);
        this.f74937a0 = view2;
        this.f74934X = linearLayout;
        this.f74939c0 = frameLayout;
        this.f74938b0 = view3;
        this.f74940d0 = abstractC22618r7;
    }
}
