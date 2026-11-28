package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.l7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5992l7 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f72862X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomImageView f72863Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final View f72864Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f72865a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomTextView f72866b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomTextView f72867c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public CollectionItemView f72868d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public CharSequence f72869e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f72870f0;

    public AbstractC5992l7(View view, View view2, f fVar, CustomImageView customImageView, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3, CustomTextView customTextView4) {
        super(fVar, view, 1);
        this.f72862X = customTextView;
        this.f72863Y = customImageView;
        this.f72864Z = view2;
        this.f72865a0 = customTextView2;
        this.f72866b0 = customTextView3;
        this.f72867c0 = customTextView4;
    }

    public abstract void o0(CharSequence charSequence);

    public abstract void p0(boolean z10);
}
