package p605df;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import p771n2.C20728b;
import p855rf.C22957A;
import p943x2.C24877V;

/* JADX INFO: renamed from: df.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18148c implements C22957A.b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f58382a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BottomSheetBehavior f58383b;

    public C18148c(BottomSheetBehavior bottomSheetBehavior, boolean z10) {
        this.f58383b = bottomSheetBehavior;
        this.f58382a = z10;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007b  */
    @Override // p855rf.C22957A.b
    /* JADX INFO: renamed from: b */
    public final C24877V mo224b(View view, C24877V c24877v, C22957A.c cVar) {
        boolean z10;
        C24877V.k kVar = c24877v.f84666a;
        C20728b c20728bMo30999g = kVar.mo30999g(519);
        C20728b c20728bMo30999g2 = kVar.mo30999g(32);
        int i10 = c20728bMo30999g.f67327b;
        BottomSheetBehavior bottomSheetBehavior = this.f58383b;
        bottomSheetBehavior.f55833Y = i10;
        boolean zM29278d = C22957A.m29278d(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        if (bottomSheetBehavior.f55825L) {
            int iM30979a = c24877v.m30979a();
            bottomSheetBehavior.f55832X = iM30979a;
            paddingBottom = iM30979a + cVar.f76676d;
        }
        boolean z11 = bottomSheetBehavior.f55826M;
        int i11 = c20728bMo30999g.f67326a;
        if (z11) {
            paddingLeft = (zM29278d ? cVar.f76675c : cVar.f76673a) + i11;
        }
        boolean z12 = bottomSheetBehavior.f55827Q;
        int i12 = c20728bMo30999g.f67328c;
        if (z12) {
            paddingRight = (zM29278d ? cVar.f76673a : cVar.f76675c) + i12;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        boolean z13 = true;
        if (!bottomSheetBehavior.f55829U || marginLayoutParams.leftMargin == i11) {
            z10 = false;
        } else {
            marginLayoutParams.leftMargin = i11;
            z10 = true;
        }
        if (bottomSheetBehavior.f55830V && marginLayoutParams.rightMargin != i12) {
            marginLayoutParams.rightMargin = i12;
            z10 = true;
        }
        if (bottomSheetBehavior.f55831W) {
            int i13 = marginLayoutParams.topMargin;
            int i14 = c20728bMo30999g.f67327b;
            if (i13 != i14) {
                marginLayoutParams.topMargin = i14;
            } else {
                z13 = z10;
            }
        } else {
            z13 = z10;
        }
        if (z13) {
            view.setLayoutParams(marginLayoutParams);
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        boolean z14 = this.f58382a;
        if (z14) {
            bottomSheetBehavior.f55871y = c20728bMo30999g2.f67329d;
        }
        if (!bottomSheetBehavior.f55825L && !z14) {
            return c24877v;
        }
        bottomSheetBehavior.m22246T(false);
        return c24877v;
    }
}
