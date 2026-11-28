package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.eb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5878eb extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f72243X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f72244Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public CollectionItemView f72245Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public R0 f72246a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f72247b0;

    public AbstractC5878eb(f fVar, View view, CustomTextView customTextView, CustomTextView customTextView2) {
        super(fVar, view, 1);
        this.f72243X = customTextView;
        this.f72244Y = customTextView2;
    }

    public abstract void o0(CollectionItemView collectionItemView);

    public abstract void p0(float f10);
}
