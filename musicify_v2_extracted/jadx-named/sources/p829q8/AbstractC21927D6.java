package p829q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.player.C13655e1;

/* JADX INFO: renamed from: q8.D6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21927D6 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomTextView f71471X;

    /* JADX INFO: renamed from: Y */
    public final ConstraintLayout f71472Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextView f71473Z;

    /* JADX INFO: renamed from: a0 */
    public C13655e1 f71474a0;

    public AbstractC21927D6(View view, ConstraintLayout constraintLayout, InterfaceC8877f interfaceC8877f, CustomTextView customTextView, CustomTextView customTextView2) {
        super(interfaceC8877f, view, 0);
        this.f71471X = customTextView;
        this.f71472Y = constraintLayout;
        this.f71473Z = customTextView2;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28586o0(C13655e1 c13655e1);
}
