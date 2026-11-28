package p628f;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.compose.p555ui.tooling.PreviewActivity;
import p067D1.C0767v;
import p151H0.C1852h;
import p204Jc.C2859a;
import p457W.C7296K;

/* JADX INFO: renamed from: f.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18347f {

    /* JADX INFO: renamed from: a */
    public static final ViewGroup.LayoutParams f58978a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX INFO: renamed from: a */
    public static void m24459a(PreviewActivity previewActivity, C1852h c1852h) {
        View childAt = ((ViewGroup) previewActivity.getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        ComposeView composeView = childAt instanceof ComposeView ? (ComposeView) childAt : null;
        if (composeView != null) {
            composeView.setParentCompositionContext(null);
            composeView.setContent(c1852h);
            return;
        }
        ComposeView composeView2 = new ComposeView(previewActivity, null, 6, 0);
        composeView2.setParentCompositionContext(null);
        composeView2.setContent(c1852h);
        View decorView = previewActivity.getWindow().getDecorView();
        if (C2859a.m4704b(decorView) == null) {
            C2859a.m4707e(decorView, previewActivity);
        }
        if (C0767v.m1393d(decorView) == null) {
            C0767v.m1399k(decorView, previewActivity);
        }
        if (C7296K.m9761d(decorView) == null) {
            C7296K.m9765h(decorView, previewActivity);
        }
        previewActivity.setContentView(composeView2, f58978a);
    }
}
