package p220k7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements p220k7.d {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f61883a = null;

        static {
                k7.c[] r0 = p220k7.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                k7.c r1 = p220k7.c.BUTTON     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                k7.c r1 = p220k7.c.CONTEXTUAL_MENU_ITEM     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                k7.e.a.f61883a = r0
                return
        }
    }

    public e() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p220k7.d
    public final boolean a() {
            r2 = this;
            com.apple.android.music.storeapi.model.BagConfig r2 = H.C1151a.b()
            r0 = 0
            if (r2 == 0) goto Lf
            boolean r2 = r2.getClassicalExperienceEnabled()
            r1 = 1
            if (r2 != r1) goto Lf
            return r1
        Lf:
            return r0
    }

    @Override // p220k7.d
    public final void b() {
            r0 = this;
            p202ja.C5107c.i()
            return
    }

    @Override // p220k7.d
    public final java.lang.String c(com.apple.android.music.mediaapi.models.Album r1) {
            r0 = this;
            if (r1 == 0) goto L15
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r1.getAttributes()
            if (r1 == 0) goto L15
            java.lang.String r1 = r1.getClassicalUrl()
            if (r1 == 0) goto L15
            boolean r0 = r0.a()
            if (r0 == 0) goto L15
            return r1
        L15:
            r0 = 0
            return r0
    }

    @Override // p220k7.d
    public final boolean d() {
            r0 = this;
            boolean r0 = p202ja.C5107c.c()
            r0 = r0 ^ 1
            return r0
    }

    @Override // p220k7.d
    public final void e(android.content.Context r14, java.lang.String r15, p220k7.c r16) {
            r13 = this;
            java.lang.String r13 = "android.intent.action.VIEW"
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r14, r0)
            java.lang.String r0 = "type"
            r1 = r16
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 2132019115(0x7f1407ab, float:1.9676556E38)
            java.lang.String r0 = r14.getString(r0)
            java.lang.String r9 = "getString(...)"
            kotlin.jvm.internal.l.f(r0, r9)
            int[] r2 = k7.e.a.f61883a
            int r3 = r1.ordinal()
            r3 = r2[r3]
            r4 = 2
            r5 = 1
            r10 = 0
            if (r3 == r5) goto L33
            if (r3 != r4) goto L2d
            java.lang.String r3 = "contextualAction"
            r8 = r3
            goto L34
        L2d:
            ai.n r13 = new ai.n
            r13.<init>()
            throw r13
        L33:
            r8 = r10
        L34:
            int r1 = r1.ordinal()
            r1 = r2[r1]
            java.lang.String r11 = "id"
            r12 = 0
            if (r1 == r5) goto L49
            if (r1 != r4) goto L43
            r5 = r10
            goto L6f
        L43:
            ai.n r13 = new ai.n
            r13.<init>()
            throw r13
        L49:
            java.lang.String r1 = p220k7.f.f61884a
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.String r2 = "OpenInAppleClassical"
            java.util.HashMap r2 = J3.B.b(r11, r2)
            java.lang.String r3 = "locationType"
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = p220k7.f.f61885b
            r2.put(r3, r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r12)
            java.lang.String r4 = "locationPosition"
            r2.put(r4, r3)
            java.lang.String r3 = "name"
            r2.put(r3, r0)
            r1.add(r2)
            r5 = r1
        L6f:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = p220k7.f.f61885b
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = p220k7.f.f61886c
            r7 = 0
            java.lang.String r3 = "OpenInAppleClassical"
            r6 = 0
            r0 = r14
            r4 = r15
            com.apple.android.music.metrics.b.u(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.android.music.storeapi.model.BagConfig r1 = H.C1151a.b()
            if (r1 == 0) goto L87
            java.lang.String r1 = r1.getClassicalExperienceAppBundleId()
            goto L88
        L87:
            r1 = r10
        L88:
            if (r1 == 0) goto L90
            boolean r2 = Gj.A.Q(r1)
            if (r2 == 0) goto L91
        L90:
            r1 = r10
        L91:
            if (r1 != 0) goto L9d
            r1 = 2132019227(0x7f14081b, float:1.9676783E38)
            java.lang.String r1 = r14.getString(r1)
            kotlin.jvm.internal.l.f(r1, r9)
        L9d:
            r2 = 268435456(0x10000000, float:2.524355E-29)
            android.content.pm.PackageManager r3 = r14.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc2
            r3.getApplicationInfo(r1, r12)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc2
            android.content.Intent r3 = new android.content.Intent
            if (r15 == 0) goto Laf
            android.net.Uri r5 = android.net.Uri.parse(r15)
            goto Lb0
        Laf:
            r5 = r10
        Lb0:
            r3.<init>(r13, r5)
            r3.setPackage(r1)
            r3.setFlags(r2)
            r14.startActivity(r3)     // Catch: java.lang.Throwable -> Lc0
            kotlin.Unit r13 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lbe
        Lbe:
            r4 = r15
            goto L105
        Lc0:
            r4 = r10
            goto L105
        Lc2:
            android.content.res.Resources r3 = r14.getResources()
            r5 = 2132019163(0x7f1407db, float:1.9676653E38)
            java.lang.String r3 = r3.getString(r5)
            kotlin.jvm.internal.l.f(r3, r9)
            android.net.Uri r3 = android.net.Uri.parse(r3)
            android.net.Uri$Builder r3 = r3.buildUpon()
            android.net.Uri$Builder r1 = r3.appendQueryParameter(r11, r1)
            if (r15 == 0) goto Le9
            java.lang.String r3 = "utm_source="
            java.lang.String r3 = r3.concat(r15)
            java.lang.String r4 = "referrer"
            r1.appendQueryParameter(r4, r3)
        Le9:
            android.net.Uri r1 = r1.build()
            android.content.Intent r3 = new android.content.Intent
            r3.<init>(r13, r1)
            r3.setFlags(r2)
            r14.startActivity(r3)     // Catch: android.content.ActivityNotFoundException -> Lfd
            java.lang.String r13 = r1.toString()     // Catch: android.content.ActivityNotFoundException -> Lfd
            goto L101
        Lfd:
            java.util.Objects.toString(r1)
            r13 = r10
        L101:
            r1.toString()
            r4 = r13
        L105:
            N8.q r13 = com.apple.android.music.metrics.b.p(r14)
            N8.q r14 = com.apple.android.music.metrics.b.p(r13)
            boolean r14 = r14.isMetricEnabled()
            if (r14 == 0) goto L121
            N8.j r14 = N8.j.c()
            com.apple.android.music.figarometrics.events.ExitEvent r0 = new com.apple.android.music.figarometrics.events.ExitEvent
            com.apple.android.music.figarometrics.events.ExitEvent$ExitType r1 = com.apple.android.music.figarometrics.events.ExitEvent.ExitType.taskSwitch
            r0.<init>(r13, r1, r4)
            r14.d(r0)
        L121:
            return
    }
}
