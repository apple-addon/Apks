package p358r8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.diagnostics.FpdiHealthProbe$probeKeyAttestation$probe$1", f = "FpdiHealthProbe.kt", l = {}, m = "invokeSuspend")
public final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {
    public d() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            r8.d r0 = new r8.d
            r1 = 2
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            r8.d r0 = (p358r8.d) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r7)
            r8.a r6 = p358r8.a.f74842a
            r6.getClass()
            android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L52
            r8.h r6 = p358r8.h.f74871a     // Catch: java.lang.Throwable -> L52
            r6.getClass()     // Catch: java.lang.Throwable -> L52
            java.util.List r6 = p358r8.h.b()     // Catch: java.lang.Throwable -> L52
            android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L52
            boolean r7 = r6.isEmpty()     // Catch: java.lang.Throwable -> L52
            if (r7 == 0) goto L22
            java.lang.String r6 = "ok"
            goto L58
        L22:
            r7 = r6
            java.lang.Iterable r7 = (java.lang.Iterable) r7     // Catch: java.lang.Throwable -> L52
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L52
        L29:
            boolean r0 = r7.hasNext()     // Catch: java.lang.Throwable -> L52
            if (r0 == 0) goto L3d
            java.lang.Object r0 = r7.next()     // Catch: java.lang.Throwable -> L52
            java.lang.Throwable r0 = (java.lang.Throwable) r0     // Catch: java.lang.Throwable -> L52
            com.google.firebase.crashlytics.FirebaseCrashlytics r1 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()     // Catch: java.lang.Throwable -> L52
            r1.recordException(r0)     // Catch: java.lang.Throwable -> L52
            goto L29
        L3d:
            r0 = r6
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Throwable -> L52
            java.lang.String r1 = ","
            O.d r4 = new O.d     // Catch: java.lang.Throwable -> L52
            r6 = 9
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L52
            r2 = 0
            r3 = 0
            r5 = 30
            java.lang.String r6 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L52
            goto L58
        L52:
            r0 = move-exception
            r6 = r0
            ai.q$a r6 = p020ai.r.a(r6)
        L58:
            java.lang.Throwable r7 = p020ai.q.a(r6)
            if (r7 != 0) goto L5f
            goto L7c
        L5f:
            com.google.firebase.crashlytics.FirebaseCrashlytics r6 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()     // Catch: java.lang.Throwable -> L69
            r6.recordException(r7)     // Catch: java.lang.Throwable -> L69
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L69
            goto L6e
        L69:
            r0 = move-exception
            r6 = r0
            p020ai.r.a(r6)
        L6e:
            java.lang.Class r6 = r7.getClass()
            java.lang.String r6 = r6.getSimpleName()
            java.lang.String r7 = "threw:"
            java.lang.String r6 = r7.concat(r6)
        L7c:
            java.lang.String r6 = (java.lang.String) r6
            return r6
    }
}
