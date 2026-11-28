package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.aa */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22321aa extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final FrameLayout f73551X;

    /* JADX INFO: renamed from: Y */
    public final CustomTextView f73552Y;

    /* JADX INFO: renamed from: Z */
    public final Toolbar f73553Z;

    public AbstractC22321aa(InterfaceC8877f interfaceC8877f, View view, FrameLayout frameLayout, CustomTextView customTextView, Toolbar toolbar) {
        super(interfaceC8877f, view, 0);
        this.f73551X = frameLayout;
        this.f73552Y = customTextView;
        this.f73553Z = toolbar;
    }
}
