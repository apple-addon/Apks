package C2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j extends kotlin.jvm.internal.n implements p308oi.l<Xd.f, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.credentials.playservices.HiddenActivity f1606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1607b;

    public j(androidx.credentials.playservices.HiddenActivity r1, int r2) {
            r0 = this;
            r0.f1606a = r1
            r0.f1607b = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(Xd.f r10) {
            r9 = this;
            androidx.credentials.playservices.HiddenActivity r1 = r9.f1606a
            Xd.f r10 = (Xd.f) r10
            r0 = 1
            r1.f30547b = r0     // Catch: android.content.IntentSender.SendIntentException -> L18
            android.app.PendingIntent r10 = r10.f26352a     // Catch: android.content.IntentSender.SendIntentException -> L18
            android.content.IntentSender r2 = r10.getIntentSender()     // Catch: android.content.IntentSender.SendIntentException -> L18
            int r3 = r9.f1607b     // Catch: android.content.IntentSender.SendIntentException -> L18
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r4 = 0
            r1.startIntentSenderForResult(r2, r3, r4, r5, r6, r7, r8)     // Catch: android.content.IntentSender.SendIntentException -> L18
            goto L36
        L18:
            r0 = move-exception
            r9 = r0
            android.os.ResultReceiver r10 = r1.f30546a
            kotlin.jvm.internal.l.d(r10)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "During save password, found UI intent sender failure: "
            r0.<init>(r2)
            java.lang.String r9 = r9.getMessage()
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            java.lang.String r0 = "CREATE_UNKNOWN"
            r1.a(r10, r0, r9)
        L36:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
