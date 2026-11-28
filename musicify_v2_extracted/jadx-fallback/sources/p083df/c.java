package p083df;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements rf.A.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f56873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.bottomsheet.BottomSheetBehavior f56874b;

    public c(com.google.android.material.bottomsheet.BottomSheetBehavior r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f56874b = r1
            r0.f56873a = r2
            return
    }

    @Override // rf.A.b
    public final p468x2.V b(android.view.View r12, p468x2.V r13, rf.A.c r14) {
            r11 = this;
            x2.V$k r0 = r13.f82818a
            r1 = 519(0x207, float:7.27E-43)
            n2.b r1 = r0.g(r1)
            r2 = 32
            n2.b r0 = r0.g(r2)
            int r2 = r1.f65671b
            com.google.android.material.bottomsheet.BottomSheetBehavior r3 = r11.f56874b
            r3.f54384Y = r2
            boolean r2 = p365rf.A.d(r12)
            int r4 = r12.getPaddingBottom()
            int r5 = r12.getPaddingLeft()
            int r6 = r12.getPaddingRight()
            boolean r7 = r3.f54376L
            if (r7 == 0) goto L31
            int r4 = r13.a()
            r3.f54383X = r4
            int r7 = r14.f74954d
            int r4 = r4 + r7
        L31:
            boolean r7 = r3.f54377M
            int r8 = r1.f65670a
            if (r7 == 0) goto L3f
            if (r2 == 0) goto L3c
            int r5 = r14.f74953c
            goto L3e
        L3c:
            int r5 = r14.f74951a
        L3e:
            int r5 = r5 + r8
        L3f:
            boolean r7 = r3.f54378Q
            int r9 = r1.f65672c
            if (r7 == 0) goto L4e
            if (r2 == 0) goto L4a
            int r14 = r14.f74951a
            goto L4c
        L4a:
            int r14 = r14.f74953c
        L4c:
            int r6 = r14 + r9
        L4e:
            android.view.ViewGroup$LayoutParams r14 = r12.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r14 = (android.view.ViewGroup.MarginLayoutParams) r14
            boolean r2 = r3.f54380U
            r7 = 0
            r10 = 1
            if (r2 == 0) goto L62
            int r2 = r14.leftMargin
            if (r2 == r8) goto L62
            r14.leftMargin = r8
            r2 = r10
            goto L63
        L62:
            r2 = r7
        L63:
            boolean r8 = r3.f54381V
            if (r8 == 0) goto L6e
            int r8 = r14.rightMargin
            if (r8 == r9) goto L6e
            r14.rightMargin = r9
            r2 = r10
        L6e:
            boolean r8 = r3.f54382W
            if (r8 == 0) goto L7b
            int r8 = r14.topMargin
            int r1 = r1.f65671b
            if (r8 == r1) goto L7b
            r14.topMargin = r1
            goto L7c
        L7b:
            r10 = r2
        L7c:
            if (r10 == 0) goto L81
            r12.setLayoutParams(r14)
        L81:
            int r14 = r12.getPaddingTop()
            r12.setPadding(r5, r14, r6, r4)
            boolean r11 = r11.f56873a
            if (r11 == 0) goto L90
            int r12 = r0.f65673d
            r3.f54421y = r12
        L90:
            boolean r12 = r3.f54376L
            if (r12 != 0) goto L98
            if (r11 == 0) goto L97
            goto L98
        L97:
            return r13
        L98:
            r3.T(r7)
            return r13
    }
}
