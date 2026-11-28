package p069d1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements p069d1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.view.View f56511b;

    public /* synthetic */ b(android.view.View r1, int r2) {
            r0 = this;
            r0.f56510a = r2
            r0.f56511b = r1
            r0.<init>()
            return
    }

    @Override // p069d1.a
    public final void a(int r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            android.view.View r2 = r0.f56511b
            r5 = 1
            r6 = 21
            r7 = 22
            r8 = 9
            r9 = 26
            r10 = 27
            r11 = 17
            r12 = 3
            r13 = 23
            r14 = 13
            r15 = 16
            r3 = 6
            r16 = 0
            r4 = -1
            int r0 = r0.f56510a
            switch(r0) {
                case 0: goto L75;
                default: goto L23;
            }
        L23:
            if (r1 != r15) goto L27
            r5 = r15
            goto L58
        L27:
            if (r1 != r3) goto L2b
            r5 = r3
            goto L58
        L2b:
            if (r1 != r14) goto L2f
            r5 = r14
            goto L58
        L2f:
            if (r1 != r13) goto L33
            r5 = r13
            goto L58
        L33:
            if (r1 != r12) goto L37
            r5 = r12
            goto L58
        L37:
            if (r1 != 0) goto L3c
            r5 = r16
            goto L58
        L3c:
            if (r1 != r11) goto L40
            r5 = r11
            goto L58
        L40:
            if (r1 != r10) goto L44
            r5 = r10
            goto L58
        L44:
            if (r1 != r9) goto L48
            r5 = r9
            goto L58
        L48:
            if (r1 != r8) goto L4c
            r5 = r8
            goto L58
        L4c:
            if (r1 != r7) goto L50
            r5 = r7
            goto L58
        L50:
            if (r1 != r6) goto L54
            r5 = r6
            goto L58
        L54:
            if (r1 != r5) goto L57
            goto L58
        L57:
            r5 = r4
        L58:
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            if (r5 != r4) goto L5e
            r3 = r4
            goto L6e
        L5e:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 >= r1) goto L6d
            switch(r5) {
                case 21: goto L6e;
                case 22: goto L6b;
                case 23: goto L6e;
                case 24: goto L6b;
                case 25: goto L68;
                case 26: goto L6e;
                case 27: goto L6b;
                default: goto L67;
            }
        L67:
            goto L6d
        L68:
            r3 = r16
            goto L6e
        L6b:
            r3 = 4
            goto L6e
        L6d:
            r3 = r5
        L6e:
            if (r3 != r4) goto L71
            goto L74
        L71:
            r2.performHapticFeedback(r3)
        L74:
            return
        L75:
            if (r1 != r15) goto L79
            r5 = r15
            goto Laa
        L79:
            if (r1 != r3) goto L7d
            r5 = r3
            goto Laa
        L7d:
            if (r1 != r14) goto L81
            r5 = r14
            goto Laa
        L81:
            if (r1 != r13) goto L85
            r5 = r13
            goto Laa
        L85:
            if (r1 != r12) goto L89
            r5 = r12
            goto Laa
        L89:
            if (r1 != 0) goto L8e
            r5 = r16
            goto Laa
        L8e:
            if (r1 != r11) goto L92
            r5 = r11
            goto Laa
        L92:
            if (r1 != r10) goto L96
            r5 = r10
            goto Laa
        L96:
            if (r1 != r9) goto L9a
            r5 = r9
            goto Laa
        L9a:
            if (r1 != r8) goto L9e
            r5 = r8
            goto Laa
        L9e:
            if (r1 != r7) goto La2
            r5 = r7
            goto Laa
        La2:
            if (r1 != r6) goto La6
            r5 = r6
            goto Laa
        La6:
            if (r1 != r5) goto La9
            goto Laa
        La9:
            r5 = r4
        Laa:
            androidx.compose.ui.platform.a r2 = (androidx.compose.ui.platform.a) r2
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            if (r5 != r4) goto Lb2
            r3 = r4
            goto Lc2
        Lb2:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 >= r1) goto Lc1
            switch(r5) {
                case 21: goto Lc2;
                case 22: goto Lbf;
                case 23: goto Lc2;
                case 24: goto Lbf;
                case 25: goto Lbc;
                case 26: goto Lc2;
                case 27: goto Lbf;
                default: goto Lbb;
            }
        Lbb:
            goto Lc1
        Lbc:
            r3 = r16
            goto Lc2
        Lbf:
            r3 = 4
            goto Lc2
        Lc1:
            r3 = r5
        Lc2:
            if (r3 != r4) goto Lc5
            goto Lc8
        Lc5:
            r2.performHapticFeedback(r3)
        Lc8:
            return
    }
}
