package androidx.credentials.playservices;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/credentials/playservices/HiddenActivity;", "Landroid/app/Activity;", "<init>", "()V", "credentials-play-services-auth_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class HiddenActivity extends android.app.Activity {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f30545c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.os.ResultReceiver f30546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f30547b;

    public HiddenActivity() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void a(android.os.ResultReceiver r2, java.lang.String r3, java.lang.String r4) {
            r1 = this;
            java.util.Set<java.lang.Integer> r0 = D2.a.f2539a
            D2.a.C0025a.a(r2, r3, r4)
            r1.finish()
            return
    }

    @Override // android.app.Activity
    public final void onActivityResult(int r3, int r4, android.content.Intent r5) {
            r2 = this;
            super.onActivityResult(r3, r4, r5)
            android.os.ResultReceiver r0 = r2.f30546a
            if (r0 == 0) goto Lc
            java.util.Set<java.lang.Integer> r1 = D2.a.f2539a
            D2.a.C0025a.b(r0, r3, r4, r5)
        Lc:
            r3 = 0
            r2.f30547b = r3
            r2.finish()
            return
    }

    @Override // android.app.Activity
    public final void onCreate(android.os.Bundle r15) {
            r14 = this;
            super.onCreate(r15)
            r0 = 0
            r14.overridePendingTransition(r0, r0)
            android.content.Intent r1 = r14.getIntent()
            java.lang.String r2 = "TYPE"
            java.lang.String r1 = r1.getStringExtra(r2)
            android.content.Intent r2 = r14.getIntent()
            java.lang.String r3 = "RESULT_RECEIVER"
            android.os.Parcelable r2 = r2.getParcelableExtra(r3)
            android.os.ResultReceiver r2 = (android.os.ResultReceiver) r2
            r14.f30546a = r2
            if (r2 != 0) goto L24
            r14.finish()
        L24:
            if (r15 == 0) goto L2e
            java.lang.String r2 = "androidx.credentials.playservices.AWAITING_RESULT"
            boolean r15 = r15.getBoolean(r2, r0)
            r14.f30547b = r15
        L2e:
            boolean r15 = r14.f30547b
            if (r15 == 0) goto L34
            goto L256
        L34:
            if (r1 == 0) goto L257
            int r15 = r1.hashCode()
            r2 = 0
            r3 = 1
            java.lang.String r4 = "ACTIVITY_REQUEST_CODE"
            java.lang.String r5 = "REQUEST_TYPE"
            switch(r15) {
                case -441061071: goto L1ab;
                case 15545322: goto L134;
                case 1246634622: goto Lc0;
                case 1980564212: goto L45;
                default: goto L43;
            }
        L43:
            goto L257
        L45:
            java.lang.String r15 = "SIGN_IN_INTENT"
            boolean r15 = r1.equals(r15)
            if (r15 != 0) goto L4f
            goto L257
        L4f:
            android.content.Intent r15 = r14.getIntent()
            android.os.Parcelable r15 = r15.getParcelableExtra(r5)
            Xd.d r15 = (Xd.d) r15
            android.content.Intent r1 = r14.getIntent()
            int r1 = r1.getIntExtra(r4, r3)
            if (r15 == 0) goto Lba
            Ee.l r2 = new Ee.l
            Xd.s r3 = new Xd.s
            r3.<init>()
            r2.<init>(r14, r3)
            java.lang.String r5 = r15.f26343a
            p283ne.C5538m.h(r5)
            Xd.d r4 = new Xd.d
            boolean r9 = r15.f26347e
            int r10 = r15.f26348f
            java.lang.String r6 = r15.f26344b
            java.lang.String r7 = r2.l
            java.lang.String r8 = r15.f26346d
            r4.<init>(r5, r6, r7, r8, r9, r10)
            le.p$a r15 = p245le.AbstractC5411p.a()
            je.d r3 = Ee.n.f3380b
            je.d[] r3 = new p206je.C5157d[]{r3}
            r15.f64448c = r3
            Ee.g r3 = new Ee.g
            r3.<init>(r2, r4)
            r15.f64446a = r3
            r3 = 1555(0x613, float:2.179E-42)
            r15.f64449d = r3
            le.P r15 = r15.a()
            Ve.F r2 = r2.d(r0, r15)
            C2.l r15 = new C2.l
            r15.<init>(r14, r1)
            C2.e r1 = new C2.e
            r1.<init>(r15, r0)
            r2.getClass()
            Ve.E r15 = Ve.m.f24188a
            r2.g(r15, r1)
            C2.f r0 = new C2.f
            r0.<init>(r14)
            r2.e(r15, r0)
        Lba:
            if (r2 != 0) goto L256
            r14.finish()
            return
        Lc0:
            java.lang.String r15 = "CREATE_PASSWORD"
            boolean r15 = r1.equals(r15)
            if (r15 != 0) goto Lca
            goto L257
        Lca:
            android.content.Intent r15 = r14.getIntent()
            android.os.Parcelable r15 = r15.getParcelableExtra(r5)
            Xd.e r15 = (Xd.e) r15
            android.content.Intent r1 = r14.getIntent()
            int r1 = r1.getIntExtra(r4, r3)
            if (r15 == 0) goto L12e
            Ee.d r2 = new Ee.d
            Xd.j r3 = new Xd.j
            r3.<init>()
            r2.<init>(r14, r3)
            Xd.e r3 = new Xd.e
            Xd.g r4 = r15.f26349a
            java.lang.String r5 = r2.l
            int r15 = r15.f26351c
            r3.<init>(r4, r5, r15)
            le.p$a r15 = p245le.AbstractC5411p.a()
            je.d r4 = Ee.n.f3379a
            je.d[] r4 = new p206je.C5157d[]{r4}
            r15.f64448c = r4
            B5.c r4 = new B5.c
            r4.<init>(r2, r3)
            r15.f64446a = r4
            r15.f64447b = r0
            r3 = 1536(0x600, float:2.152E-42)
            r15.f64449d = r3
            le.P r15 = r15.a()
            Ve.F r2 = r2.d(r0, r15)
            C2.j r15 = new C2.j
            r15.<init>(r14, r1)
            C2.c r1 = new C2.c
            r1.<init>(r15, r0)
            r2.getClass()
            Ve.E r15 = Ve.m.f24188a
            r2.g(r15, r1)
            C2.d r0 = new C2.d
            r0.<init>(r14)
            r2.e(r15, r0)
        L12e:
            if (r2 != 0) goto L256
            r14.finish()
            return
        L134:
            java.lang.String r15 = "CREATE_PUBLIC_KEY_CREDENTIAL"
            boolean r15 = r1.equals(r15)
            if (r15 != 0) goto L13e
            goto L257
        L13e:
            android.content.Intent r15 = r14.getIntent()
            android.os.Parcelable r15 = r15.getParcelableExtra(r5)
            ze.j r15 = (p519ze.C7094j) r15
            android.content.Intent r1 = r14.getIntent()
            int r1 = r1.getIntExtra(r4, r3)
            if (r15 == 0) goto L1a5
            int r2 = p479xe.a.f83822a
            ye.a r3 = new ye.a
            ke.a$d$c r7 = ke.a.d.f62857G
            Ei.k0 r2 = new Ei.k0
            r4 = 9
            r2.<init>(r4)
            android.os.Looper r4 = r14.getMainLooper()
            java.lang.String r5 = "Looper must not be null."
            p283ne.C5538m.i(r4, r5)
            ke.f$a r8 = new ke.f$a
            r8.<init>(r2, r4)
            ke.a r6 = p499ye.a.l
            r5 = r14
            r4 = r14
            r3.<init>(r4, r5, r6, r7, r8)
            le.p$a r2 = p245le.AbstractC5411p.a()
            com.google.android.gms.internal.cast.g0 r4 = new com.google.android.gms.internal.cast.g0
            r4.<init>(r3, r15)
            r2.f64446a = r4
            r15 = 5407(0x151f, float:7.577E-42)
            r2.f64449d = r15
            le.P r15 = r2.a()
            Ve.F r2 = r3.d(r0, r15)
            C2.k r15 = new C2.k
            r15.<init>(r14, r1)
            C2.a r1 = new C2.a
            r1.<init>(r15, r0)
            r2.getClass()
            Ve.E r15 = Ve.m.f24188a
            r2.g(r15, r1)
            C2.b r1 = new C2.b
            r1.<init>(r14, r0)
            r2.e(r15, r1)
        L1a5:
            if (r2 != 0) goto L256
            r14.finish()
            return
        L1ab:
            java.lang.String r15 = "BEGIN_SIGN_IN"
            boolean r15 = r1.equals(r15)
            if (r15 != 0) goto L1b5
            goto L257
        L1b5:
            android.content.Intent r15 = r14.getIntent()
            android.os.Parcelable r15 = r15.getParcelableExtra(r5)
            Xd.a r15 = (Xd.a) r15
            android.content.Intent r1 = r14.getIntent()
            int r1 = r1.getIntExtra(r4, r3)
            if (r15 == 0) goto L251
            Ee.l r3 = new Ee.l
            Xd.s r4 = new Xd.s
            r4.<init>()
            r3.<init>(r14, r4)
            Xd.a$d r4 = new Xd.a$d
            r4.<init>(r0)
            Xd.a$a r5 = new Xd.a$a
            r9 = 1
            r10 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r11 = 0
            r12 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            Xd.a$c r4 = new Xd.a$c
            r4.<init>(r0, r2, r2)
            Xd.a$b r4 = new Xd.a$b
            r4.<init>(r0, r2)
            Xd.a$a r7 = r15.f26321b
            p283ne.C5538m.h(r7)
            Xd.a$d r6 = r15.f26320a
            p283ne.C5538m.h(r6)
            Xd.a$c r11 = r15.f26325f
            p283ne.C5538m.h(r11)
            Xd.a$b r12 = r15.f26326g
            p283ne.C5538m.h(r12)
            Xd.a r5 = new Xd.a
            int r10 = r15.f26324e
            boolean r13 = r15.f26327h
            java.lang.String r8 = r3.l
            boolean r9 = r15.f26323d
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
            le.p$a r15 = p245le.AbstractC5411p.a()
            je.d r2 = new je.d
            java.lang.String r4 = "auth_api_credentials_begin_sign_in"
            r6 = 8
            r2.<init>(r4, r6)
            je.d[] r2 = new p206je.C5157d[]{r2}
            r15.f64448c = r2
            Ee.f r2 = new Ee.f
            r2.<init>(r3, r5)
            r15.f64446a = r2
            r15.f64447b = r0
            r2 = 1553(0x611, float:2.176E-42)
            r15.f64449d = r2
            le.P r15 = r15.a()
            Ve.F r2 = r3.d(r0, r15)
            C2.i r15 = new C2.i
            r15.<init>(r14, r1)
            C2.g r0 = new C2.g
            r0.<init>(r15)
            r2.getClass()
            Ve.E r15 = Ve.m.f24188a
            r2.g(r15, r0)
            C2.h r0 = new C2.h
            r0.<init>(r14)
            r2.e(r15, r0)
        L251:
            if (r2 != 0) goto L256
            r14.finish()
        L256:
            return
        L257:
            r14.finish()
            return
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(android.os.Bundle r3) {
            r2 = this;
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "androidx.credentials.playservices.AWAITING_RESULT"
            boolean r1 = r2.f30547b
            r3.putBoolean(r0, r1)
            super.onSaveInstanceState(r3)
            return
    }
}
