package p338q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class U6 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final View f71236X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f71237Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f71238Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final LinearLayout f71239a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public CollectionItemView f71240b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public R0 f71241c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f71242d0;

    public U6(f fVar, View view, View view2, CustomTextView customTextView, CustomTextView customTextView2, LinearLayout linearLayout) {
        super(fVar, view, 1);
        this.f71236X = view2;
        this.f71237Y = customTextView;
        this.f71238Z = customTextView2;
        this.f71239a0 = linearLayout;
    }

    public abstract void o0(CollectionItemView collectionItemView);

    public abstract void p0(R0 r10);
}
