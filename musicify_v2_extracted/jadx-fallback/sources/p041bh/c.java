package p041bh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "com.google.firebase.sessions.settings.RemoteSettingsFetcher$doConfigFetch$2", f = "RemoteSettingsFetcher.kt", l = {68, 70, 73}, m = "invokeSuspend")
public final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p041bh.d f36169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f36170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p041bh.b.C0432b f36171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bh.b.c f36172e;

    public c(p041bh.d r1, java.util.Map r2, p041bh.b.C0432b r3, bh.b.c r4, kotlin.coroutines.Continuation r5) {
            r0 = this;
            r0.f36169b = r1
            r0.f36170c = r2
            r0.f36171d = r3
            r0.f36172e = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            bh.c r0 = new bh.c
            bh.b$b r3 = r6.f36171d
            bh.b$c r4 = r6.f36172e
            java.lang.Object r2 = r6.f36170c
            bh.d r1 = r6.f36169b
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            bh.c r0 = (p041bh.c) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f36168a
            bh.b$c r2 = r8.f36172e
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L26
            if (r1 == r5) goto L1e
            if (r1 == r4) goto L1e
            if (r1 != r3) goto L16
            p020ai.r.b(r9)
            goto Ldf
        L16:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1e:
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> L23
            goto Ldf
        L23:
            r9 = move-exception
            goto Lcc
        L26:
            p020ai.r.b(r9)
            bh.d r9 = r8.f36169b     // Catch: java.lang.Exception -> L23
            java.net.URL r9 = p041bh.d.a(r9)     // Catch: java.lang.Exception -> L23
            java.net.URLConnection r9 = r9.openConnection()     // Catch: java.lang.Exception -> L23
            java.lang.String r1 = "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection"
            kotlin.jvm.internal.l.e(r9, r1)     // Catch: java.lang.Exception -> L23
            javax.net.ssl.HttpsURLConnection r9 = (javax.net.ssl.HttpsURLConnection) r9     // Catch: java.lang.Exception -> L23
            java.lang.String r1 = "GET"
            r9.setRequestMethod(r1)     // Catch: java.lang.Exception -> L23
            java.lang.String r1 = "Accept"
            java.lang.String r6 = "application/json"
            r9.setRequestProperty(r1, r6)     // Catch: java.lang.Exception -> L23
            java.lang.Object r1 = r8.f36170c     // Catch: java.lang.Exception -> L23
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Exception -> L23
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Exception -> L23
        L50:
            boolean r6 = r1.hasNext()     // Catch: java.lang.Exception -> L23
            if (r6 == 0) goto L6c
            java.lang.Object r6 = r1.next()     // Catch: java.lang.Exception -> L23
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6     // Catch: java.lang.Exception -> L23
            java.lang.Object r7 = r6.getKey()     // Catch: java.lang.Exception -> L23
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> L23
            java.lang.Object r6 = r6.getValue()     // Catch: java.lang.Exception -> L23
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> L23
            r9.setRequestProperty(r7, r6)     // Catch: java.lang.Exception -> L23
            goto L50
        L6c:
            int r1 = r9.getResponseCode()     // Catch: java.lang.Exception -> L23
            r6 = 200(0xc8, float:2.8E-43)
            if (r1 != r6) goto Lb2
            java.io.InputStream r9 = r9.getInputStream()     // Catch: java.lang.Exception -> L23
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Exception -> L23
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> L23
            r4.<init>(r9)     // Catch: java.lang.Exception -> L23
            r1.<init>(r4)     // Catch: java.lang.Exception -> L23
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L23
            r4.<init>()     // Catch: java.lang.Exception -> L23
            kotlin.jvm.internal.F r6 = new kotlin.jvm.internal.F     // Catch: java.lang.Exception -> L23
            r6.<init>()     // Catch: java.lang.Exception -> L23
        L8c:
            java.lang.String r7 = r1.readLine()     // Catch: java.lang.Exception -> L23
            r6.f62969a = r7     // Catch: java.lang.Exception -> L23
            if (r7 == 0) goto L98
            r4.append(r7)     // Catch: java.lang.Exception -> L23
            goto L8c
        L98:
            r1.close()     // Catch: java.lang.Exception -> L23
            r9.close()     // Catch: java.lang.Exception -> L23
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch: java.lang.Exception -> L23
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Exception -> L23
            r9.<init>(r1)     // Catch: java.lang.Exception -> L23
            bh.b$b r1 = r8.f36171d     // Catch: java.lang.Exception -> L23
            r8.f36168a = r5     // Catch: java.lang.Exception -> L23
            java.lang.Object r8 = r1.invoke(r9, r8)     // Catch: java.lang.Exception -> L23
            if (r8 != r0) goto Ldf
            goto Lde
        Lb2:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L23
            r9.<init>()     // Catch: java.lang.Exception -> L23
            java.lang.String r5 = "Bad response code: "
            r9.append(r5)     // Catch: java.lang.Exception -> L23
            r9.append(r1)     // Catch: java.lang.Exception -> L23
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Exception -> L23
            r8.f36168a = r4     // Catch: java.lang.Exception -> L23
            java.lang.Object r8 = r2.invoke(r9, r8)     // Catch: java.lang.Exception -> L23
            if (r8 != r0) goto Ldf
            goto Lde
        Lcc:
            java.lang.String r1 = r9.getMessage()
            if (r1 != 0) goto Ld6
            java.lang.String r1 = r9.toString()
        Ld6:
            r8.f36168a = r3
            java.lang.Object r8 = r2.invoke(r1, r8)
            if (r8 != r0) goto Ldf
        Lde:
            return r0
        Ldf:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
