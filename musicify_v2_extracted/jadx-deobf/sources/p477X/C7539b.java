package p477X;

import android.view.View;
import bi.C10076o;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import kotlin.jvm.internal.C19981l;
import p214K1.C3074f;
import p803oi.InterfaceC21237p;
import p902ui.C23539j;

/* JADX INFO: renamed from: X.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7539b implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25617a;

    public /* synthetic */ C7539b(int i10) {
        this.f25617a = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        boolean z10;
        switch (this.f25617a) {
            case 0:
                C7541d c7541d = (C7541d) obj2;
                return C10076o.m14390t(Integer.valueOf(c7541d.m9983l()), Float.valueOf(C23539j.m29859g(c7541d.m9984m(), -0.5f, 0.5f)), Integer.valueOf(c7541d.mo9986o()));
            case 1:
                FullWidthAlphaGradientFlexboxLayout wordViewsContainer = (FullWidthAlphaGradientFlexboxLayout) obj;
                int iIntValue = ((Integer) obj2).intValue();
                C19981l.m26525g(wordViewsContainer, "wordViewsContainer");
                View viewFindViewById = wordViewsContainer.findViewById(iIntValue);
                if (viewFindViewById != null) {
                    wordViewsContainer.removeView(viewFindViewById);
                    FullWidthAlphaGradientFlexboxLayout.C12077a c12077aM16132A = FullWidthAlphaGradientFlexboxLayout.m16132A(wordViewsContainer);
                    FullWidthAlphaGradientFlexboxLayout.EnumC12078b position = FullWidthAlphaGradientFlexboxLayout.EnumC12078b.TOP;
                    C19981l.m26525g(position, "position");
                    z10 = true;
                    if (c12077aM16132A != null) {
                        wordViewsContainer.f43524T.remove(c12077aM16132A.f43529c);
                    }
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            default:
                return Float.valueOf(((C3074f.a) obj2).f9983a);
        }
    }
}
