package p212k;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C;
import java.util.WeakHashMap;
import p330q.d0;
import p468x2.E;
import p468x2.InterfaceC6773q;
import p468x2.Q;
import p468x2.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements InterfaceC6773q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f61654a;

    @Override // p468x2.InterfaceC6773q
    public V f(View view, V v9) {
        boolean z10;
        boolean z11;
        int iD = v9.d();
        h hVar = (h) this.f61654a;
        hVar.getClass();
        int iD2 = v9.d();
        ActionBarContextView actionBarContextView = hVar.f61587X;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z10 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) hVar.f61587X.getLayoutParams();
            boolean z12 = true;
            if (hVar.f61587X.isShown()) {
                if (hVar.f61574F0 == null) {
                    hVar.f61574F0 = new Rect();
                    hVar.f61575G0 = new Rect();
                }
                Rect rect = hVar.f61574F0;
                Rect rect2 = hVar.f61575G0;
                rect.set(v9.b(), v9.d(), v9.c(), v9.a());
                d0.a(hVar.f61593d0, rect, rect2);
                int i10 = rect.top;
                int i11 = rect.left;
                int i12 = rect.right;
                ViewGroup viewGroup = hVar.f61593d0;
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                V vA = E.e.a(viewGroup);
                int iB = vA == null ? 0 : vA.b();
                int iC = vA == null ? 0 : vA.c();
                if (marginLayoutParams.topMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12) {
                    z11 = false;
                } else {
                    marginLayoutParams.topMargin = i10;
                    marginLayoutParams.leftMargin = i11;
                    marginLayoutParams.rightMargin = i12;
                    z11 = true;
                }
                Context context = hVar.l;
                if (i10 <= 0 || hVar.f61595f0 != null) {
                    View view2 = hVar.f61595f0;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i13 = marginLayoutParams2.height;
                        int i14 = marginLayoutParams.topMargin;
                        if (i13 != i14 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                            marginLayoutParams2.height = i14;
                            marginLayoutParams2.leftMargin = iB;
                            marginLayoutParams2.rightMargin = iC;
                            hVar.f61595f0.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    hVar.f61595f0 = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iB;
                    layoutParams.rightMargin = iC;
                    hVar.f61593d0.addView(hVar.f61595f0, -1, layoutParams);
                }
                View view4 = hVar.f61595f0;
                z12 = view4 != null;
                if (z12 && view4.getVisibility() != 0) {
                    View view5 = hVar.f61595f0;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & C.ROLE_FLAG_EASY_TO_READ) != 0 ? context.getColor(R.color.abc_decor_view_status_guard_light) : context.getColor(R.color.abc_decor_view_status_guard));
                }
                if (!hVar.f61601k0 && z12) {
                    iD2 = 0;
                }
                boolean z13 = z12;
                z12 = z11;
                z10 = z13;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z10 = false;
            } else {
                z10 = false;
                z12 = false;
            }
            if (z12) {
                hVar.f61587X.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = hVar.f61595f0;
        if (view6 != null) {
            view6.setVisibility(z10 ? 0 : 8);
        }
        return E.g(view, iD != iD2 ? v9.f(v9.b(), iD2, v9.c(), v9.a()) : v9);
    }
}
