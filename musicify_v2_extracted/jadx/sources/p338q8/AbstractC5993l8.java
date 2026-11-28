package p338q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.l8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5993l8 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f72871X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final LinearLayout f72872Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final AbstractC6027n8 f72873Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f72874a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f72875b0;

    public AbstractC5993l8(f fVar, View view, CustomTextView customTextView, LinearLayout linearLayout, AbstractC6027n8 abstractC6027n8) {
        super(fVar, view, 1);
        this.f72871X = customTextView;
        this.f72872Y = linearLayout;
        this.f72873Z = abstractC6027n8;
    }

    public abstract void o0(boolean z10);
}
