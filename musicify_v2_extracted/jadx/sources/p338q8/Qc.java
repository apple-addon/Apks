package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.BaseShow;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Qc extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f70942X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f70943Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f70944Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f70945a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomTextView f70946b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public BaseShow f70947c0;

    public Qc(f fVar, View view, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3, CustomTextView customTextView4, CustomTextView customTextView5) {
        super(fVar, view, 1);
        this.f70942X = customTextView;
        this.f70943Y = customTextView2;
        this.f70944Z = customTextView3;
        this.f70945a0 = customTextView4;
        this.f70946b0 = customTextView5;
    }

    public abstract void o0(BaseShow baseShow);
}
