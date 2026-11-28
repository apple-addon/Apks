package p041bh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "com.google.firebase.sessions.settings.SettingsCache$updateConfigValue$2", f = "SettingsCache.kt", l = {}, m = "invokeSuspend")
public final class j extends p150gi.i implements p308oi.p<O2.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f36204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f36205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O2.e.a<java.lang.Object> f36206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p041bh.h f36207d;

    public j(java.lang.Object r1, O2.e.a<java.lang.Object> r2, p041bh.h r3, kotlin.coroutines.Continuation<? super p041bh.j> r4) {
            r0 = this;
            r0.f36205b = r1
            r0.f36206c = r2
            r0.f36207d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            bh.j r0 = new bh.j
            O2.e$a<java.lang.Object> r1 = r3.f36206c
            bh.h r2 = r3.f36207d
            java.lang.Object r3 = r3.f36205b
            r0.<init>(r3, r1, r2, r5)
            r0.f36204a = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O2.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            O2.a r1 = (O2.a) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            bh.j r0 = (p041bh.j) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r3)
            java.lang.Object r3 = r2.f36204a
            O2.a r3 = (O2.a) r3
            java.lang.Object r0 = r2.f36205b
            O2.e$a<java.lang.Object> r1 = r2.f36206c
            if (r0 == 0) goto L13
            r3.h(r1, r0)
            goto L16
        L13:
            r3.g(r1)
        L16:
            bh.h r2 = r2.f36207d
            p041bh.h.a(r2, r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
