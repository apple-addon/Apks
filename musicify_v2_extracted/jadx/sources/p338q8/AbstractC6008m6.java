package p338q8;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.r;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.m6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6008m6 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f72947X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ImageView f72948Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final RelativeLayout f72949Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final AutosizeTextView f72950a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public CollectionItemView f72951b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f72952c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public r f72953d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f72954e0;

    public AbstractC6008m6(f fVar, View view, CustomTextView customTextView, ImageView imageView, RelativeLayout relativeLayout, AutosizeTextView autosizeTextView) {
        super(fVar, view, 1);
        this.f72947X = customTextView;
        this.f72948Y = imageView;
        this.f72949Z = relativeLayout;
        this.f72950a0 = autosizeTextView;
    }

    public abstract void o0(CollectionItemView collectionItemView);

    public abstract void p0(r rVar);

    public abstract void q0(boolean z10);

    public abstract void r0(boolean z10);
}
