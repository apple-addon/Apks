package p722k;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C16311C;
import java.util.WeakHashMap;
import p821q.C21705d0;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24877V;
import p943x2.InterfaceC24895q;

/* JADX INFO: renamed from: k.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19614i implements InterfaceC24895q {

    /* JADX INFO: renamed from: a */
    public Object f63254a;

    @Override // p943x2.InterfaceC24895q
    /* JADX INFO: renamed from: f */
    public C24877V mo223f(View view, C24877V c24877v) {
        boolean z10;
        boolean z11;
        int iM30982d = c24877v.m30982d();
        LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h = (LayoutInflaterFactory2C19613h) this.f63254a;
        layoutInflaterFactory2C19613h.getClass();
        int iM30982d2 = c24877v.m30982d();
        ActionBarContextView actionBarContextView = layoutInflaterFactory2C19613h.f63185X;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z10 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutInflaterFactory2C19613h.f63185X.getLayoutParams();
            boolean z12 = true;
            if (layoutInflaterFactory2C19613h.f63185X.isShown()) {
                if (layoutInflaterFactory2C19613h.f63172F0 == null) {
                    layoutInflaterFactory2C19613h.f63172F0 = new Rect();
                    layoutInflaterFactory2C19613h.f63173G0 = new Rect();
                }
                Rect rect = layoutInflaterFactory2C19613h.f63172F0;
                Rect rect2 = layoutInflaterFactory2C19613h.f63173G0;
                rect.set(c24877v.m30980b(), c24877v.m30982d(), c24877v.m30981c(), c24877v.m30979a());
                C21705d0.m28401a(layoutInflaterFactory2C19613h.f63191d0, rect, rect2);
                int i10 = rect.top;
                int i11 = rect.left;
                int i12 = rect.right;
                ViewGroup viewGroup = layoutInflaterFactory2C19613h.f63191d0;
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                C24877V c24877vM30948a = C24861E.e.m30948a(viewGroup);
                int iM30980b = c24877vM30948a == null ? 0 : c24877vM30948a.m30980b();
                int iM30981c = c24877vM30948a == null ? 0 : c24877vM30948a.m30981c();
                if (marginLayoutParams.topMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12) {
                    z11 = false;
                } else {
                    marginLayoutParams.topMargin = i10;
                    marginLayoutParams.leftMargin = i11;
                    marginLayoutParams.rightMargin = i12;
                    z11 = true;
                }
                Context context = layoutInflaterFactory2C19613h.f63200l;
                if (i10 <= 0 || layoutInflaterFactory2C19613h.f63193f0 != null) {
                    View view2 = layoutInflaterFactory2C19613h.f63193f0;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i13 = marginLayoutParams2.height;
                        int i14 = marginLayoutParams.topMargin;
                        if (i13 != i14 || marginLayoutParams2.leftMargin != iM30980b || marginLayoutParams2.rightMargin != iM30981c) {
                            marginLayoutParams2.height = i14;
                            marginLayoutParams2.leftMargin = iM30980b;
                            marginLayoutParams2.rightMargin = iM30981c;
                            layoutInflaterFactory2C19613h.f63193f0.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    layoutInflaterFactory2C19613h.f63193f0 = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iM30980b;
                    layoutParams.rightMargin = iM30981c;
                    layoutInflaterFactory2C19613h.f63191d0.addView(layoutInflaterFactory2C19613h.f63193f0, -1, layoutParams);
                }
                View view4 = layoutInflaterFactory2C19613h.f63193f0;
                z12 = view4 != null;
                if (z12 && view4.getVisibility() != 0) {
                    View view5 = layoutInflaterFactory2C19613h.f63193f0;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? context.getColor(R.color.abc_decor_view_status_guard_light) : context.getColor(R.color.abc_decor_view_status_guard));
                }
                if (!layoutInflaterFactory2C19613h.f63199k0 && z12) {
                    iM30982d2 = 0;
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
                layoutInflaterFactory2C19613h.f63185X.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = layoutInflaterFactory2C19613h.f63193f0;
        if (view6 != null) {
            view6.setVisibility(z10 ? 0 : 8);
        }
        return C24861E.m30922g(view, iM30982d != iM30982d2 ? c24877v.m30983f(c24877v.m30980b(), iM30982d2, c24877v.m30981c(), c24877v.m30979a()) : c24877v);
    }
}
