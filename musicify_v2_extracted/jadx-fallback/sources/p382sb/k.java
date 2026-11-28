package p382sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements jk.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f75594a = 0;

    @Override // jk.m
    public final java.util.List<jk.l> b(jk.u r8) {
            r7 = this;
            java.lang.String r7 = "url"
            kotlin.jvm.internal.l.g(r8, r7)
            lb.b r7 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r7 = r7.a()
            long r2 = r7.dsid()
            lb.b r7 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r0 = r7.e()
            java.net.URL r7 = new java.net.URL     // Catch: java.net.MalformedURLException -> L6e
            java.lang.String r1 = r8.f61460i     // Catch: java.net.MalformedURLException -> L6e
            r7.<init>(r1)     // Catch: java.net.MalformedURLException -> L6e
            java.lang.String r1 = r7.toString()
            java.lang.String r7 = "toString(...)"
            kotlin.jvm.internal.l.f(r1, r7)
            r6 = 0
            r4 = 0
            r5 = 4
            java.lang.String r7 = com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface.DefaultImpls.getCookieForHttpHeader$default(r0, r1, r2, r4, r5, r6)
            java.lang.String r0 = ";"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1 = 6
            java.util.List r7 = Gj.A.a0(r7, r0, r1)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r7 = r7.iterator()
        L46:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L5e
            java.lang.Object r1 = r7.next()
            java.lang.String r1 = (java.lang.String) r1
            java.util.regex.Pattern r2 = jk.l.f61412j
            jk.l r1 = jk.l.b.b(r8, r1)
            if (r1 == 0) goto L46
            r0.add(r1)
            goto L46
        L5e:
            r0.size()
            java.lang.String r3 = ">>>"
            r4 = 0
            java.lang.String r1 = ">>>, <<<"
            java.lang.String r2 = "<<<"
            r5 = 56
            p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            return r0
        L6e:
            r0 = move-exception
            r7 = r0
            java.lang.RuntimeException r8 = new java.lang.RuntimeException
            r8.<init>(r7)
            throw r8
    }

    @Override // jk.m
    public final void c(jk.u r1, java.util.List<jk.l> r2) {
            r0 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }
}
