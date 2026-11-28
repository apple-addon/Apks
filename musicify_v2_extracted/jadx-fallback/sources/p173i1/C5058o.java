package p173i1;

/* JADX INFO: renamed from: i1.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5058o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f59518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p173i1.C5053j f59519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f59520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f59521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f59522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f59523f;

    public C5058o() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public C5058o(java.util.List<p173i1.x> r7, p173i1.C5053j r8) {
            r6 = this;
            r6.<init>()
            r6.f59518a = r7
            r6.f59519b = r8
            android.view.MotionEvent r8 = r6.a()
            r0 = 0
            if (r8 == 0) goto L13
            int r8 = r8.getClassification()
            goto L14
        L13:
            r8 = r0
        L14:
            r6.f59520c = r8
            android.view.MotionEvent r8 = r6.a()
            if (r8 == 0) goto L21
            int r8 = r8.getButtonState()
            goto L22
        L21:
            r8 = r0
        L22:
            r6.f59521d = r8
            android.view.MotionEvent r8 = r6.a()
            if (r8 == 0) goto L2f
            int r8 = r8.getMetaState()
            goto L30
        L2f:
            r8 = r0
        L30:
            r6.f59522e = r8
            android.view.MotionEvent r8 = r6.a()
            r1 = 1
            r2 = 3
            r3 = 2
            if (r8 == 0) goto L55
            int r7 = r8.getActionMasked()
            if (r7 == 0) goto L53
            if (r7 == r1) goto L51
            if (r7 == r3) goto L4f
            switch(r7) {
                case 5: goto L53;
                case 6: goto L51;
                case 7: goto L4f;
                case 8: goto L4d;
                case 9: goto L4b;
                case 10: goto L49;
                default: goto L48;
            }
        L48:
            goto L75
        L49:
            r0 = 5
            goto L75
        L4b:
            r0 = 4
            goto L75
        L4d:
            r0 = 6
            goto L75
        L4f:
            r0 = r2
            goto L75
        L51:
            r0 = r3
            goto L75
        L53:
            r0 = r1
            goto L75
        L55:
            r8 = r7
            java.util.Collection r8 = (java.util.Collection) r8
            int r8 = r8.size()
        L5c:
            if (r0 >= r8) goto L4f
            java.lang.Object r4 = r7.get(r0)
            i1.x r4 = (p173i1.x) r4
            boolean r5 = Oc.c.g(r4)
            if (r5 == 0) goto L6b
            goto L51
        L6b:
            boolean r4 = Oc.c.e(r4)
            if (r4 == 0) goto L72
            goto L53
        L72:
            int r0 = r0 + 1
            goto L5c
        L75:
            r6.f59523f = r0
            return
    }

    public final android.view.MotionEvent a() {
            r0 = this;
            i1.j r0 = r0.f59519b
            if (r0 == 0) goto L9
            i1.z r0 = r0.f59498b
            android.view.MotionEvent r0 = r0.f59550b
            return r0
        L9:
            r0 = 0
            return r0
    }
}
