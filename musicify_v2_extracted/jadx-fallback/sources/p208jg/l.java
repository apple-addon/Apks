package p208jg;

import p208jg.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l<T_WRAPPER extends p208jg.m<T_ENGINE>, T_ENGINE> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.logging.Logger f61227c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.ArrayList f61228d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p208jg.l<jg.m.a, javax.crypto.Cipher> f61229e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p208jg.l<jg.m.b, javax.crypto.Mac> f61230f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T_WRAPPER f61231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f61232b;

    static {
            java.lang.Class<jg.l> r0 = p208jg.l.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            p208jg.l.f61227c = r0
            boolean r0 = p133g1.c.k()
            if (r0 == 0) goto L42
            java.lang.String r0 = "GmsCore_OpenSSL"
            java.lang.String r1 = "AndroidOpenSSL"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
        L20:
            r3 = 2
            if (r2 >= r3) goto L3f
            r3 = r0[r2]
            java.security.Provider r4 = java.security.Security.getProvider(r3)
            if (r4 == 0) goto L2f
            r1.add(r4)
            goto L3c
        L2f:
            java.lang.String r4 = "Provider "
            java.lang.String r5 = " not available"
            java.lang.String r3 = F9.j.c(r4, r3, r5)
            java.util.logging.Logger r4 = p208jg.l.f61227c
            r4.info(r3)
        L3c:
            int r2 = r2 + 1
            goto L20
        L3f:
            p208jg.l.f61228d = r1
            goto L49
        L42:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            p208jg.l.f61228d = r0
        L49:
            jg.l r0 = new jg.l
            jg.m$a r1 = new jg.m$a
            r1.<init>()
            r0.<init>(r1)
            p208jg.l.f61229e = r0
            jg.l r0 = new jg.l
            jg.m$b r1 = new jg.m$b
            r1.<init>()
            r0.<init>(r1)
            p208jg.l.f61230f = r0
            return
    }

    public l(T_WRAPPER r1) {
            r0 = this;
            r0.<init>()
            r0.f61231a = r1
            java.util.ArrayList r1 = p208jg.l.f61228d
            r0.f61232b = r1
            return
    }

    public final T_ENGINE a(java.lang.String r6) throws java.security.GeneralSecurityException {
            r5 = this;
            java.util.ArrayList r0 = r5.f61232b
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
            r2 = r1
        L8:
            boolean r3 = r0.hasNext()
            T_WRAPPER extends jg.m<T_ENGINE> r4 = r5.f61231a
            if (r3 == 0) goto L20
            java.lang.Object r3 = r0.next()
            java.security.Provider r3 = (java.security.Provider) r3
            java.lang.Object r5 = r4.a(r6, r3)     // Catch: java.lang.Exception -> L1b
            return r5
        L1b:
            r3 = move-exception
            if (r2 != 0) goto L8
            r2 = r3
            goto L8
        L20:
            java.lang.Object r5 = r4.a(r6, r1)
            return r5
    }
}
