package p338q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextToggleButton;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.l2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5987l2 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final View f72836X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public R0 f72837Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int f72838Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final View f72839a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final View f72840b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public CollectionItemView f72841c0;

    public /* synthetic */ AbstractC5987l2(f fVar, View view, View view2, View view3, View view4) {
        super(fVar, view, 1);
        this.f72836X = view2;
        this.f72839a0 = view3;
        this.f72840b0 = view4;
    }

    public AbstractC5987l2(f fVar, View view, View view2, LinearLayout linearLayout, CustomTextButton customTextButton) {
        super(fVar, view, 1);
        this.f72839a0 = view2;
        this.f72840b0 = linearLayout;
        this.f72836X = customTextButton;
    }

    public AbstractC5987l2(f fVar, View view, CustomTextButton customTextButton, CustomTextToggleButton customTextToggleButton, CustomTextButton customTextButton2) {
        super(fVar, view, 1);
        this.f72836X = customTextButton;
        this.f72840b0 = customTextToggleButton;
        this.f72839a0 = customTextButton2;
    }
}
