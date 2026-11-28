package F8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.download.v3.producer.DownloadablesFactoryImpl$switchToInternalStorage$2", f = "DownloadablesFactoryImpl.kt", l = {548, 549}, m = "invokeSuspend")
public final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4081a;

    public g() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            F8.g r0 = new F8.g
            r1 = 2
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            F8.g r0 = (F8.g) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f4081a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r5)
            goto L48
        L10:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L18:
            p020ai.r.b(r5)
            goto L2f
        L1c:
            p020ai.r.b(r5)
            ja.J r5 = p202ja.J.f60481a
            com.apple.android.music.download.g r1 = com.apple.android.music.download.g.APPSPACE
            r4.f4081a = r3
            r5.getClass()
            java.lang.Object r5 = p202ja.J.j(r1, r4)
            if (r5 != r0) goto L2f
            goto L47
        L2f:
            ja.J r5 = p202ja.J.f60481a
            Ma.b$b r1 = Ma.b.EnumC0117b.DOWNLOAD_LOCATION_INTERNAL_STORAGE
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = "toString(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            r4.f4081a = r2
            r5.getClass()
            java.lang.Object r4 = p202ja.J.i(r1, r4)
            if (r4 != r0) goto L48
        L47:
            return r0
        L48:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
