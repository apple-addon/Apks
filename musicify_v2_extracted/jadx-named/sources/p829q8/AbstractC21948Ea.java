package p829q8;

import android.text.SpannableString;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.Ea */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21948Ea extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomTextView f71578X;

    /* JADX INFO: renamed from: Y */
    public final CustomTextView f71579Y;

    /* JADX INFO: renamed from: Z */
    public final ConstraintLayout f71580Z;

    /* JADX INFO: renamed from: a0 */
    public boolean f71581a0;

    /* JADX INFO: renamed from: b0 */
    public SpannableString f71582b0;

    /* JADX INFO: renamed from: c0 */
    public String f71583c0;

    public AbstractC21948Ea(View view, ConstraintLayout constraintLayout, InterfaceC8877f interfaceC8877f, CustomTextView customTextView, CustomTextView customTextView2) {
        super(interfaceC8877f, view, 0);
        this.f71578X = customTextView;
        this.f71579Y = customTextView2;
        this.f71580Z = constraintLayout;
    }
}
