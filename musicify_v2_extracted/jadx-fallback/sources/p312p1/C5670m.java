package p312p1;

/* JADX INFO: renamed from: p1.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5670m extends p468x2.C6757a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.platform.a f67948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p291o1.E f67949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.platform.a f67950f;

    public C5670m(androidx.compose.ui.platform.a r1, p291o1.E r2, androidx.compose.ui.platform.a r3) {
            r0 = this;
            r0.f67948d = r1
            r0.f67949e = r2
            r0.f67950f = r3
            r0.<init>()
            return
    }

    @Override // p468x2.C6757a
    public final void d(android.view.View r8, p488y2.j r9) {
            r7 = this;
            android.view.View$AccessibilityDelegate r0 = r7.f82839a
            android.view.accessibility.AccessibilityNodeInfo r1 = r9.f84798a
            r0.onInitializeAccessibilityNodeInfo(r8, r1)
            androidx.compose.ui.platform.a r8 = r7.f67948d
            androidx.compose.ui.platform.b r0 = r8.f30045d0
            boolean r2 = r0.v()
            if (r2 == 0) goto L15
            r2 = 0
            r1.setVisibleToUser(r2)
        L15:
            o1.E r2 = r7.f67949e
            o1.E r3 = r2.H()
        L1b:
            r4 = 0
            if (r3 == 0) goto L2e
            o1.b0 r5 = r3.f66494i0
            r6 = 8
            boolean r5 = r5.d(r6)
            if (r5 == 0) goto L29
            goto L2f
        L29:
            o1.E r3 = r3.H()
            goto L1b
        L2e:
            r3 = r4
        L2f:
            if (r3 == 0) goto L37
            int r3 = r3.f66480b
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
        L37:
            r3 = -1
            if (r4 == 0) goto L4a
            w1.B r5 = r8.getSemanticsOwner()
            w1.y r5 = r5.a()
            int r6 = r4.intValue()
            int r5 = r5.f80192g
            if (r6 != r5) goto L4e
        L4a:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
        L4e:
            int r4 = r4.intValue()
            androidx.compose.ui.platform.a r7 = r7.f67950f
            r9.f84799b = r4
            r1.setParent(r7, r4)
            int r9 = r2.f66480b
            F.z r2 = r0.f30124e0
            int r2 = r2.b(r9)
            if (r2 == r3) goto L79
            p1.X r4 = r8.getAndroidViewsHandler$ui()
            R1.b r4 = p312p1.Y0.c(r4, r2)
            if (r4 == 0) goto L71
            r1.setTraversalBefore(r4)
            goto L74
        L71:
            r1.setTraversalBefore(r7, r2)
        L74:
            java.lang.String r2 = r0.f30128g0
            androidx.compose.ui.platform.a.f(r8, r9, r1, r2)
        L79:
            F.z r2 = r0.f30126f0
            int r2 = r2.b(r9)
            if (r2 == r3) goto L97
            p1.X r3 = r8.getAndroidViewsHandler$ui()
            R1.b r3 = p312p1.Y0.c(r3, r2)
            if (r3 == 0) goto L8f
            r1.setTraversalAfter(r3)
            goto L92
        L8f:
            r1.setTraversalAfter(r7, r2)
        L92:
            java.lang.String r7 = r0.f30130h0
            androidx.compose.ui.platform.a.f(r8, r9, r1, r7)
        L97:
            return
    }
}
