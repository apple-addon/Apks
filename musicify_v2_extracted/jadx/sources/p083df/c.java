package p083df;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import p272n2.b;
import p365rf.A;
import p468x2.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements A.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f56873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f56874b;

    public c(BottomSheetBehavior bottomSheetBehavior, boolean z10) {
        this.f56874b = bottomSheetBehavior;
        this.f56873a = z10;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007b  */
    @Override // rf.A.b
    public final V b(View view, V v9, A.c cVar) {
        boolean z10;
        V.k kVar = v9.f82818a;
        b bVarG = kVar.g(519);
        b bVarG2 = kVar.g(32);
        int i10 = bVarG.f65671b;
        BottomSheetBehavior bottomSheetBehavior = this.f56874b;
        bottomSheetBehavior.f54384Y = i10;
        boolean zD = A.d(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        if (bottomSheetBehavior.f54376L) {
            int iA = v9.a();
            bottomSheetBehavior.f54383X = iA;
            paddingBottom = iA + cVar.f74954d;
        }
        boolean z11 = bottomSheetBehavior.f54377M;
        int i11 = bVarG.f65670a;
        if (z11) {
            paddingLeft = (zD ? cVar.f74953c : cVar.f74951a) + i11;
        }
        boolean z12 = bottomSheetBehavior.f54378Q;
        int i12 = bVarG.f65672c;
        if (z12) {
            paddingRight = (zD ? cVar.f74951a : cVar.f74953c) + i12;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        boolean z13 = true;
        if (!bottomSheetBehavior.f54380U || marginLayoutParams.leftMargin == i11) {
            z10 = false;
        } else {
            marginLayoutParams.leftMargin = i11;
            z10 = true;
        }
        if (bottomSheetBehavior.f54381V && marginLayoutParams.rightMargin != i12) {
            marginLayoutParams.rightMargin = i12;
            z10 = true;
        }
        if (bottomSheetBehavior.f54382W) {
            int i13 = marginLayoutParams.topMargin;
            int i14 = bVarG.f65671b;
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
        boolean z14 = this.f56873a;
        if (z14) {
            bottomSheetBehavior.f54421y = bVarG2.f65673d;
        }
        if (!bottomSheetBehavior.f54376L && !z14) {
            return v9;
        }
        bottomSheetBehavior.T(false);
        return v9;
    }
}
