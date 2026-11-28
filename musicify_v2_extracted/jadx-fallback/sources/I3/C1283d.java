package I3;

/* JADX INFO: renamed from: I3.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1283d implements C3.C1004w.a, com.airbnb.epoxy.AbstractC3245w.b, Dh.e, p311p0.E, rf.j.a {
    public static java.lang.String d(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            r0.append(r2)
            r0.append(r3)
            r0.append(r4)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public static java.lang.String e(java.lang.StringBuilder r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4) {
            r0.append(r1)
            r0.append(r2)
            r0.append(r3)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            return r0
    }

    public static void f(java.lang.StringBuilder r0, int r1, java.lang.String r2, int r3, java.lang.String r4) {
            r0.append(r1)
            r0.append(r2)
            r0.append(r3)
            r0.append(r4)
            return
    }

    @Override // rf.j.a
    public void a(android.animation.ValueAnimator r1, android.view.View r2) {
            r0 = this;
            java.lang.Object r0 = r1.getAnimatedValue()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            r2.setTranslationY(r0)
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            com.apple.android.medialibrary.results.SVMediaError r1 = (com.apple.android.medialibrary.results.SVMediaError) r1
            com.apple.android.music.pushnotifications.controllers.PushNotificationsService.d(r1)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3245w.b
    public int b(int r1, int r2, int r3) {
            r0 = this;
            int r0 = com.apple.android.music.library2.LibraryMainContentEpoxyController.j(r1, r2, r3)
            return r0
    }

    @Override // p311p0.E
    public p311p0.D c(p311p0.d0 r5) {
            r4 = this;
            p0.D r4 = r5.f67588b
            if (r4 != 0) goto Lb
            p0.E$a$b r4 = p0.E.a.b.f67509a
            p0.D r4 = p311p0.H.a(r5, r4)
            return r4
        Lb:
            p0.B r0 = r5.f67589c
            boolean r1 = r5.f67587a
            p0.D$a r2 = r4.f67498b
            p0.D$a r3 = r4.f67497a
            if (r1 == 0) goto L1d
            p0.D$a r0 = p311p0.H.b(r5, r0, r3)
            r1 = r2
            r2 = r3
            r3 = r0
            goto L22
        L1d:
            p0.D$a r0 = p311p0.H.b(r5, r0, r2)
            r1 = r0
        L22:
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto L29
            return r4
        L29:
            p0.n r4 = r5.a()
            p0.n r0 = p311p0.EnumC5631n.CROSSED
            if (r4 == r0) goto L42
            p0.n r4 = r5.a()
            p0.n r0 = p311p0.EnumC5631n.COLLAPSED
            if (r4 != r0) goto L40
            int r4 = r3.f67501b
            int r0 = r1.f67501b
            if (r4 <= r0) goto L40
            goto L42
        L40:
            r4 = 0
            goto L43
        L42:
            r4 = 1
        L43:
            p0.D r0 = new p0.D
            r0.<init>(r3, r1, r4)
            p0.D r4 = p311p0.H.e(r0, r5)
            return r4
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
