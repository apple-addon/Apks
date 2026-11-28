package p338q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Ld extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final LinearLayout f70448X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final TintableImageView f70449Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final AutosizeTextView f70450Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public CollectionItemView f70451a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public R0 f70452b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f70453c0;

    public Ld(f fVar, View view, LinearLayout linearLayout, TintableImageView tintableImageView, AutosizeTextView autosizeTextView) {
        super(fVar, view, 1);
        this.f70448X = linearLayout;
        this.f70449Y = tintableImageView;
        this.f70450Z = autosizeTextView;
    }

    public abstract void o0(CollectionItemView collectionItemView);

    public abstract void p0(R0 r10);

    public abstract void setPosition(int i10);
}
