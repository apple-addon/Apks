package p338q8;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class J6 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final View f70254X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f70255Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f70256Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final RelativeLayout f70257a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomTextView f70258b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final LinearLayout f70259c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public CollectionItemView f70260d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f70261e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f70262f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public R0 f70263g0;

    public J6(f fVar, View view, View view2, CustomTextView customTextView, CustomTextView customTextView2, RelativeLayout relativeLayout, CustomTextView customTextView3, LinearLayout linearLayout) {
        super(fVar, view, 1);
        this.f70254X = view2;
        this.f70255Y = customTextView;
        this.f70256Z = customTextView2;
        this.f70257a0 = relativeLayout;
        this.f70258b0 = customTextView3;
        this.f70259c0 = linearLayout;
    }

    public abstract void o0(CollectionItemView collectionItemView);

    public abstract void p0(R0 r10);

    public abstract void setPosition(int i10);
}
