package R4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16848a;

    public /* synthetic */ b(int r1) {
            r0 = this;
            r0.f16848a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            int r4 = r4.f16848a
            switch(r4) {
                case 0: goto L4a;
                case 1: goto L45;
                case 2: goto L40;
                case 3: goto L34;
                case 4: goto L13;
                default: goto L5;
            }
        L5:
            E1.L r4 = new E1.L
            r0 = 0
            r1 = 0
            r3 = 7
            r4.<init>(r3, r1, r0)
            z0.C0 r4 = C4.f.h(r4)
            return r4
        L13:
            sb.d$b r4 = p382sb.d.f75574a
            java.lang.String r0 = "impl"
            kotlin.jvm.internal.l.g(r4, r0)
            sb.d$b r0 = sb.d.b.AndroidAsync
            if (r4 != r0) goto L24
            sb.e r4 = new sb.e
            r4.<init>()
            goto L33
        L24:
            sb.d$b r0 = sb.d.b.Ktor
            if (r4 != r0) goto L2e
            sb.f r4 = new sb.f
            r4.<init>()
            goto L33
        L2e:
            sb.g r4 = new sb.g
            r4.<init>()
        L33:
            return r4
        L34:
            com.apple.android.music.browse.m r4 = com.apple.android.music.browse.m.f38382a
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            z0.C0 r0 = com.apple.android.music.browse.m.f38383b
            r0.setValue(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L40:
            android.os.Bundle r4 = com.apple.android.music.applecurator.AppleCuratorViewModel.c()
            return r4
        L45:
            kotlin.Unit r4 = com.apple.android.music.settings2.model.AccountSettingsViewModel.m()
            return r4
        L4a:
            s3.c r4 = new s3.c
            r4.<init>()
            I.Y0 r0 = new I.Y0
            r1 = 2
            r0.<init>(r1)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<R4.c$a> r2 = R4.c.a.class
            vi.d r1 = r1.b(r2)
            r4.a(r1, r0)
            s3.b r4 = r4.b()
            return r4
    }
}
