package p829q8;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.m6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22532m6 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomTextView f74655X;

    /* JADX INFO: renamed from: Y */
    public final ImageView f74656Y;

    /* JADX INFO: renamed from: Z */
    public final RelativeLayout f74657Z;

    /* JADX INFO: renamed from: a0 */
    public final AutosizeTextView f74658a0;

    /* JADX INFO: renamed from: b0 */
    public CollectionItemView f74659b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f74660c0;

    /* JADX INFO: renamed from: d0 */
    public C11931r f74661d0;

    /* JADX INFO: renamed from: e0 */
    public boolean f74662e0;

    public AbstractC22532m6(InterfaceC8877f interfaceC8877f, View view, CustomTextView customTextView, ImageView imageView, RelativeLayout relativeLayout, AutosizeTextView autosizeTextView) {
        super(interfaceC8877f, view, 1);
        this.f74655X = customTextView;
        this.f74656Y = imageView;
        this.f74657Z = relativeLayout;
        this.f74658a0 = autosizeTextView;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28982o0(CollectionItemView collectionItemView);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28983p0(C11931r c11931r);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28984q0(boolean z10);

    /* JADX INFO: renamed from: r0 */
    public abstract void mo28985r0(boolean z10);
}
