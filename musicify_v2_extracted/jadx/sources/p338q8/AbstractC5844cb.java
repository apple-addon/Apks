package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.ExpandCollapseTextView;
import java.io.Serializable;

/* JADX INFO: renamed from: q8.cb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5844cb extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final View f72012X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ExpandCollapseTextView f72013Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f72014Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f72015a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final View f72016b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Object f72017c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Serializable f72018d0;

    public AbstractC5844cb(f fVar, View view, View view2, ExpandCollapseTextView expandCollapseTextView, ExpandCollapseTextView expandCollapseTextView2) {
        super(fVar, view, 0);
        this.f72012X = view2;
        this.f72013Y = expandCollapseTextView;
        this.f72016b0 = expandCollapseTextView2;
    }

    public AbstractC5844cb(f fVar, View view, View view2, FrameLayout frameLayout, ExpandCollapseTextView expandCollapseTextView) {
        super(fVar, view, 1);
        this.f72012X = view2;
        this.f72016b0 = frameLayout;
        this.f72013Y = expandCollapseTextView;
    }
}
