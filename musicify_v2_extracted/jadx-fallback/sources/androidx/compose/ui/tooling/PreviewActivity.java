package androidx.compose.ui.tooling;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/tooling/PreviewActivity;", "Le/i;", "<init>", "()V", "ui-tooling"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreviewActivity extends p089e.i {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ int f30175W = 0;

    public PreviewActivity() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(android.os.Bundle r13) {
            r12 = this;
            super.onCreate(r13)
            android.content.pm.ApplicationInfo r13 = r12.getApplicationInfo()
            int r13 = r13.flags
            r13 = r13 & 2
            if (r13 != 0) goto L11
            r12.finish()
            return
        L11:
            android.content.Intent r13 = r12.getIntent()
            if (r13 == 0) goto L114
            java.lang.String r0 = "composable"
            java.lang.String r13 = r13.getStringExtra(r0)
            if (r13 == 0) goto L114
            r0 = 46
            java.lang.String r1 = Gj.A.j0(r13, r0)
            java.lang.String r13 = Gj.A.f0(r0, r13, r13)
            android.content.Intent r0 = r12.getIntent()
            java.lang.String r2 = "parameterProviderClassName"
            java.lang.String r0 = r0.getStringExtra(r2)
            r2 = 1
            if (r0 == 0) goto L104
            r3 = 0
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.ClassNotFoundException -> L3c
            goto L3d
        L3c:
            r0 = r3
        L3d:
            android.content.Intent r4 = r12.getIntent()
            java.lang.String r5 = "parameterProviderIndex"
            r6 = -1
            int r4 = r4.getIntExtra(r5, r6)
            r5 = 0
            if (r0 == 0) goto Ldd
            java.lang.reflect.Constructor[] r0 = r0.getConstructors()     // Catch: p287ni.c -> Ld5
            int r6 = r0.length     // Catch: p287ni.c -> Ld5
            r9 = r3
            r7 = r5
            r8 = r7
        L53:
            if (r7 >= r6) goto L66
            r10 = r0[r7]     // Catch: p287ni.c -> Ld5
            java.lang.Class[] r11 = r10.getParameterTypes()     // Catch: p287ni.c -> Ld5
            int r11 = r11.length     // Catch: p287ni.c -> Ld5
            if (r11 != 0) goto L63
            if (r8 == 0) goto L61
            goto L6a
        L61:
            r8 = r2
            r9 = r10
        L63:
            int r7 = r7 + 1
            goto L53
        L66:
            if (r8 != 0) goto L69
            goto L6a
        L69:
            r3 = r9
        L6a:
            if (r3 == 0) goto Lcd
            r3.setAccessible(r2)     // Catch: p287ni.c -> Ld5
            java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch: p287ni.c -> Ld5
            java.lang.Object r0 = r3.newInstance(r0)     // Catch: p287ni.c -> Ld5
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.ui.tooling.preview.PreviewParameterProvider<*>"
            kotlin.jvm.internal.l.e(r0, r3)     // Catch: p287ni.c -> Ld5
            M1.a r0 = (M1.a) r0     // Catch: p287ni.c -> Ld5
            if (r4 >= 0) goto L97
            Fj.i r3 = r0.a()     // Catch: p287ni.c -> Ld5
            int r0 = r0.getCount()     // Catch: p287ni.c -> Ld5
            java.util.Iterator r3 = r3.iterator()     // Catch: p287ni.c -> Ld5
            java.lang.Object[] r4 = new java.lang.Object[r0]     // Catch: p287ni.c -> Ld5
        L8c:
            if (r5 >= r0) goto Ldf
            java.lang.Object r6 = r3.next()     // Catch: p287ni.c -> Ld5
            r4[r5] = r6     // Catch: p287ni.c -> Ld5
            int r5 = r5 + 1
            goto L8c
        L97:
            Fj.i r0 = r0.a()     // Catch: p287ni.c -> Ld5
            java.lang.Object r0 = Fj.t.B(r0, r4)     // Catch: p287ni.c -> Ld5
            java.util.List r0 = Bd.c.l(r0)     // Catch: p287ni.c -> Ld5
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: p287ni.c -> Ld5
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: p287ni.c -> Ld5
            r4 = 10
            int r4 = p042bi.p.A(r0, r4)     // Catch: p287ni.c -> Ld5
            r3.<init>(r4)     // Catch: p287ni.c -> Ld5
            java.util.Iterator r0 = r0.iterator()     // Catch: p287ni.c -> Ld5
        Lb4:
            boolean r4 = r0.hasNext()     // Catch: p287ni.c -> Ld5
            if (r4 == 0) goto Lc6
            java.lang.Object r4 = r0.next()     // Catch: p287ni.c -> Ld5
            java.lang.Object r4 = Kf.f.j(r4)     // Catch: p287ni.c -> Ld5
            r3.add(r4)     // Catch: p287ni.c -> Ld5
            goto Lb4
        Lc6:
            java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch: p287ni.c -> Ld5
            java.lang.Object[] r4 = r3.toArray(r0)     // Catch: p287ni.c -> Ld5
            goto Ldf
        Lcd:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException     // Catch: p287ni.c -> Ld5
            java.lang.String r13 = "PreviewParameterProvider constructor can not have parameters"
            r12.<init>(r13)     // Catch: p287ni.c -> Ld5
            throw r12     // Catch: p287ni.c -> Ld5
        Ld5:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "Deploying Compose Previews with PreviewParameterProvider arguments requires adding a dependency to the kotlin-reflect library.\nConsider adding 'debugImplementation \"org.jetbrains.kotlin:kotlin-reflect:$kotlin_version\"' to the module's build.gradle."
            r12.<init>(r13)
            throw r12
        Ldd:
            java.lang.Object[] r4 = new java.lang.Object[r5]
        Ldf:
            int r0 = r4.length
            if (r0 <= r2) goto Lf3
            L1.e r0 = new L1.e
            r0.<init>(r1, r13, r4)
            H0.h r13 = new H0.h
            r1 = -861939235(0xffffffffcc9fd9dd, float:-8.3807976E7)
            r13.<init>(r1, r0, r2)
            p110f.f.a(r12, r13)
            goto L114
        Lf3:
            L1.f r0 = new L1.f
            r0.<init>(r1, r13, r4)
            H0.h r13 = new H0.h
            r1 = -1901447514(0xffffffff8eaa36a6, float:-4.196086E-30)
            r13.<init>(r1, r0, r2)
            p110f.f.a(r12, r13)
            goto L114
        L104:
            L1.d r0 = new L1.d
            r0.<init>(r1, r13)
            H0.h r13 = new H0.h
            r1 = -840626948(0xffffffffcde50cfc, float:-4.8035418E8)
            r13.<init>(r1, r0, r2)
            p110f.f.a(r12, r13)
        L114:
            return
    }
}
