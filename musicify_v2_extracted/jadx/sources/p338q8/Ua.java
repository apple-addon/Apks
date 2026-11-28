package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.ExpandCollapseTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Ua extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ExpandCollapseTextView f71253X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public CollectionItemView f71254Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public R0 f71255Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f71256a0;

    public Ua(f fVar, View view, ExpandCollapseTextView expandCollapseTextView) {
        super(fVar, view, 1);
        this.f71253X = expandCollapseTextView;
    }

    public abstract void o0(CollectionItemView collectionItemView);

    public abstract void p0(R0 r10);

    public abstract void q0(boolean z10);
}
