package p338q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.dd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5863dd extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f72168X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ConstraintLayout f72169Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomImageView f72170Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f72171a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public CollectionItemView f72172b0;

    public AbstractC5863dd(View view, ConstraintLayout constraintLayout, f fVar, CustomImageView customImageView, CustomTextView customTextView, CustomTextView customTextView2) {
        super(fVar, view, 1);
        this.f72168X = customTextView;
        this.f72169Y = constraintLayout;
        this.f72170Z = customImageView;
        this.f72171a0 = customTextView2;
    }

    public abstract void o0(CollectionItemView collectionItemView);
}
