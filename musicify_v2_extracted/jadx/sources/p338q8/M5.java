package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class M5 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f70515X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f70516Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f70517Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f70518a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomImageView f70519b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public CollectionItemView f70520c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public R0 f70521d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f70522e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f70523f0;

    public M5(f fVar, View view, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3, CustomTextView customTextView4, CustomImageView customImageView) {
        super(fVar, view, 1);
        this.f70515X = customTextView;
        this.f70516Y = customTextView2;
        this.f70517Z = customTextView3;
        this.f70518a0 = customTextView4;
        this.f70519b0 = customImageView;
    }

    public abstract void o0(CollectionItemView collectionItemView);

    public abstract void p0(R0 r10);

    public abstract void setPosition(int i10);
}
