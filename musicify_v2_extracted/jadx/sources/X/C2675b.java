package X;

import android.view.View;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;

/* JADX INFO: renamed from: X.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2675b implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25277a;

    public /* synthetic */ C2675b(int i10) {
        this.f25277a = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        boolean z10;
        switch (this.f25277a) {
            case 0:
                C2677d c2677d = (C2677d) obj2;
                return p042bi.o.t(Integer.valueOf(c2677d.l()), Float.valueOf(p425ui.j.g(c2677d.m(), -0.5f, 0.5f)), Integer.valueOf(c2677d.o()));
            case 1:
                FullWidthAlphaGradientFlexboxLayout wordViewsContainer = (FullWidthAlphaGradientFlexboxLayout) obj;
                int iIntValue = ((Integer) obj2).intValue();
                kotlin.jvm.internal.l.g(wordViewsContainer, "wordViewsContainer");
                View viewFindViewById = wordViewsContainer.findViewById(iIntValue);
                if (viewFindViewById != null) {
                    wordViewsContainer.removeView(viewFindViewById);
                    FullWidthAlphaGradientFlexboxLayout.a aVarA = FullWidthAlphaGradientFlexboxLayout.A(wordViewsContainer);
                    FullWidthAlphaGradientFlexboxLayout.b position = FullWidthAlphaGradientFlexboxLayout.b.TOP;
                    kotlin.jvm.internal.l.g(position, "position");
                    z10 = true;
                    if (aVarA != null) {
                        wordViewsContainer.f42326T.remove(aVarA.f42331c);
                    }
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            default:
                return Float.valueOf(((K1.f.a) obj2).f9871a);
        }
    }
}
