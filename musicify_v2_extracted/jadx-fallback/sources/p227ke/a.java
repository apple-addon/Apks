package p227ke;

import ke.a.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<O extends ke.a.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p227ke.a.AbstractC0741a f62855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f62856b;

    /* JADX INFO: renamed from: ke.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC0741a<T extends ke.a.f, O> extends ke.a.e<T, O> {
        public AbstractC0741a() {
                r0 = this;
                r0.<init>()
                return
        }

        public ke.a.f a(android.content.Context r1, android.os.Looper r2, p283ne.C5529d r3, java.lang.Object r4, ke.g.a r5, ke.g.b r6) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "buildClient must be implemented"
                r0.<init>(r1)
                throw r0
        }

        @java.lang.Deprecated
        public T b(android.content.Context r1, android.os.Looper r2, p283ne.C5529d r3, O r4, ke.g.a r5, ke.g.b r6) {
                r0 = this;
                ke.a$f r0 = r0.a(r1, r2, r3, r4, r5, r6)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c<C extends ke.a.b> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public static final ke.a.d.c f62857G = null;

        /* JADX INFO: renamed from: ke.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public interface InterfaceC0742a extends ke.a.d {
            android.accounts.Account S();
        }

        /* JADX INFO: compiled from: MusicApp */
        public interface b extends ke.a.d {
            com.google.android.gms.auth.api.signin.GoogleSignInAccount u();
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c implements ke.a.d {
            public c() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }
        }

        static {
                ke.a$d$c r0 = new ke.a$d$c
                r0.<init>()
                ke.a.d.f62857G = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e<T extends ke.a.b, O> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface f extends ke.a.b {
        void a(java.lang.String r1);

        boolean b();

        java.lang.String c();

        void d(G5.m r1);

        boolean e();

        boolean g();

        void h(p283ne.InterfaceC5534i r1, java.util.Set<com.google.android.gms.common.api.Scope> r2);

        java.util.Set<com.google.android.gms.common.api.Scope> i();

        void j();

        boolean k();

        void l(p283ne.AbstractC5527b.c r1);

        int m();

        p206je.C5157d[] n();

        java.lang.String o();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g<C extends ke.a.f> extends ke.a.c<C> {
    }

    public <C extends ke.a.f> a(java.lang.String r1, p227ke.a.AbstractC0741a<C, O> r2, ke.a.g<C> r3) {
            r0 = this;
            r0.<init>()
            r0.f62856b = r1
            r0.f62855a = r2
            return
    }
}
