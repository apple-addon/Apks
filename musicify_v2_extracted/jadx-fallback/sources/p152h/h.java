package p152h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends p152h.c<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p152h.e f58966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f58967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p171i.a<java.lang.Object, java.lang.Object> f58968c;

    public h(p152h.e r1, java.lang.String r2, p171i.a<java.lang.Object, java.lang.Object> r3) {
            r0 = this;
            r0.f58966a = r1
            r0.f58967b = r2
            r0.f58968c = r3
            r0.<init>()
            return
    }

    @Override // p152h.c
    public final void a(java.lang.Object r5, k2.d.a r6) {
            r4 = this;
            h.e r0 = r4.f58966a
            java.util.LinkedHashMap r1 = r0.f58952b
            java.lang.String r2 = r4.f58967b
            java.lang.Object r1 = r1.get(r2)
            i.a<java.lang.Object, java.lang.Object> r4 = r4.f58968c
            if (r1 == 0) goto L22
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.util.ArrayList r3 = r0.f58954d
            r3.add(r2)
            r0.b(r1, r4, r5, r6)     // Catch: java.lang.Exception -> L1d
            return
        L1d:
            r4 = move-exception
            r3.remove(r2)
            throw r4
        L22:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "Attempting to launch an unregistered ActivityResultLauncher with contract "
            r6.<init>(r0)
            r6.append(r4)
            java.lang.String r4 = " and input "
            r6.append(r4)
            r6.append(r5)
            java.lang.String r4 = ". You must ensure the ActivityResultLauncher is registered before calling launch()."
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
    }

    public final void b() {
            r1 = this;
            h.e r0 = r1.f58966a
            java.lang.String r1 = r1.f58967b
            r0.f(r1)
            return
    }
}
