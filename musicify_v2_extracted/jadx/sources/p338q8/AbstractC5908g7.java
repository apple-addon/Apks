package p338q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.model.BaseCollectionItemView;

/* JADX INFO: renamed from: q8.g7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5908g7 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final LinearLayout f72423X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final AutosizeTextView f72424Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public R0 f72425Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public BaseCollectionItemView f72426a0;

    public AbstractC5908g7(f fVar, View view, LinearLayout linearLayout, AutosizeTextView autosizeTextView) {
        super(fVar, view, 1);
        this.f72423X = linearLayout;
        this.f72424Y = autosizeTextView;
    }
}
