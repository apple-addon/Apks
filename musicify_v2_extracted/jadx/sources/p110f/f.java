package p110f;

import D1.v;
import H0.h;
import Jc.a;
import W.K;
import android.R;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.tooling.PreviewActivity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ViewGroup.LayoutParams f57457a = new ViewGroup.LayoutParams(-2, -2);

    public static void a(PreviewActivity previewActivity, h hVar) {
        View childAt = ((ViewGroup) previewActivity.getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        ComposeView composeView = childAt instanceof ComposeView ? (ComposeView) childAt : null;
        if (composeView != null) {
            composeView.setParentCompositionContext(null);
            composeView.setContent(hVar);
            return;
        }
        ComposeView composeView2 = new ComposeView(previewActivity, null, 6, 0);
        composeView2.setParentCompositionContext(null);
        composeView2.setContent(hVar);
        View decorView = previewActivity.getWindow().getDecorView();
        if (a.b(decorView) == null) {
            a.e(decorView, previewActivity);
        }
        if (v.d(decorView) == null) {
            v.k(decorView, previewActivity);
        }
        if (K.d(decorView) == null) {
            K.h(decorView, previewActivity);
        }
        previewActivity.setContentView(composeView2, f57457a);
    }
}
