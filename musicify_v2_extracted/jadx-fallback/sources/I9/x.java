package I9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class x extends p108ei.a implements Nj.D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I9.d f7546a;

    public x(I9.d r2) {
            r1 = this;
            Nj.D$a r0 = Nj.D.a.f13561a
            r1.f7546a = r2
            r1.<init>(r0)
            return
    }

    @Override // Nj.D
    public final void handleException(p108ei.e r2, java.lang.Throwable r3) {
            r1 = this;
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "Uncaught exception in playlist edit session scope: "
            r2.<init>(r0)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            I9.d r1 = r1.f7546a
            java.lang.String r1 = r1.f7402g
            if (r2 == 0) goto L21
            com.google.firebase.crashlytics.FirebaseCrashlytics r1 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            if (r1 == 0) goto L21
            com.google.firebase.crashlytics.FirebaseCrashlytics r1 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r1.log(r2)
        L21:
            return
    }
}
