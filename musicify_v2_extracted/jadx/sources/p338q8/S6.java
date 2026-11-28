package p338q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class S6 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final AutosizeTextView f71076X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f71077Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final LinearLayout f71078Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public CollectionItemView f71079a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public R0 f71080b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f71081c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f71082d0;

    public S6(f fVar, View view, AutosizeTextView autosizeTextView, CustomTextView customTextView, LinearLayout linearLayout) {
        super(fVar, view, 1);
        this.f71076X = autosizeTextView;
        this.f71077Y = customTextView;
        this.f71078Z = linearLayout;
    }

    public abstract void o0(int i10);

    public abstract void p0(CollectionItemView collectionItemView);

    public abstract void q0(R0 r10);

    public abstract void r0(float f10);
}
