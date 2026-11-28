package p829q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.dd */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22378dd extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomTextView f73876X;

    /* JADX INFO: renamed from: Y */
    public final ConstraintLayout f73877Y;

    /* JADX INFO: renamed from: Z */
    public final CustomImageView f73878Z;

    /* JADX INFO: renamed from: a0 */
    public final CustomTextView f73879a0;

    /* JADX INFO: renamed from: b0 */
    public CollectionItemView f73880b0;

    public AbstractC22378dd(View view, ConstraintLayout constraintLayout, InterfaceC8877f interfaceC8877f, CustomImageView customImageView, CustomTextView customTextView, CustomTextView customTextView2) {
        super(interfaceC8877f, view, 1);
        this.f73876X = customTextView;
        this.f73877Y = constraintLayout;
        this.f73878Z = customImageView;
        this.f73879a0 = customTextView2;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28878o0(CollectionItemView collectionItemView);
}
