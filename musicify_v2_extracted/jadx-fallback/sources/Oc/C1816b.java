package Oc;

/* JADX INFO: renamed from: Oc.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1816b<Data> implements Oc.r<byte[], Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Oc.C1816b.InterfaceC0155b<Data> f14925a;

    /* JADX INFO: renamed from: Oc.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Oc.s<byte[], java.nio.ByteBuffer> {

        /* JADX INFO: renamed from: Oc.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0154a implements Oc.C1816b.InterfaceC0155b<java.nio.ByteBuffer> {
            @Override // Oc.C1816b.InterfaceC0155b
            public final java.lang.Class<java.nio.ByteBuffer> a() {
                    r0 = this;
                    java.lang.Class<java.nio.ByteBuffer> r0 = java.nio.ByteBuffer.class
                    return r0
            }

            @Override // Oc.C1816b.InterfaceC0155b
            public final java.nio.ByteBuffer b(byte[] r1) {
                    r0 = this;
                    java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r1)
                    return r0
            }
        }

        @Override // Oc.s
        public final Oc.r<byte[], java.nio.ByteBuffer> c(Oc.v r1) {
                r0 = this;
                Oc.b r0 = new Oc.b
                Oc.b$a$a r1 = new Oc.b$a$a
                r1.<init>()
                r0.<init>(r1)
                return r0
        }
    }

    /* JADX INFO: renamed from: Oc.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0155b<Data> {
        java.lang.Class<Data> a();

        Data b(byte[] r1);
    }

    /* JADX INFO: renamed from: Oc.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c<Data> implements com.bumptech.glide.load.data.d<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f14926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Oc.C1816b.InterfaceC0155b<Data> f14927b;

        public c(byte[] r1, Oc.C1816b.InterfaceC0155b<Data> r2) {
                r0 = this;
                r0.<init>()
                r0.f14926a = r1
                r0.f14927b = r2
                return
        }

        @Override // com.bumptech.glide.load.data.d
        public final java.lang.Class<Data> a() {
                r0 = this;
                Oc.b$b<Data> r0 = r0.f14927b
                java.lang.Class r0 = r0.a()
                return r0
        }

        @Override // com.bumptech.glide.load.data.d
        public final void b() {
                r0 = this;
                return
        }

        @Override // com.bumptech.glide.load.data.d
        public final void cancel() {
                r0 = this;
                return
        }

        @Override // com.bumptech.glide.load.data.d
        public final Ic.a d() {
                r0 = this;
                Ic.a r0 = Ic.a.LOCAL
                return r0
        }

        @Override // com.bumptech.glide.load.data.d
        public final void e(com.bumptech.glide.g r1, com.bumptech.glide.load.data.d.a<? super Data> r2) {
                r0 = this;
                Oc.b$b<Data> r1 = r0.f14927b
                byte[] r0 = r0.f14926a
                java.lang.Object r0 = r1.b(r0)
                r2.f(r0)
                return
        }
    }

    /* JADX INFO: renamed from: Oc.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d implements Oc.s<byte[], java.io.InputStream> {

        /* JADX INFO: renamed from: Oc.b$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Oc.C1816b.InterfaceC0155b<java.io.InputStream> {
            @Override // Oc.C1816b.InterfaceC0155b
            public final java.lang.Class<java.io.InputStream> a() {
                    r0 = this;
                    java.lang.Class<java.io.InputStream> r0 = java.io.InputStream.class
                    return r0
            }

            @Override // Oc.C1816b.InterfaceC0155b
            public final java.io.InputStream b(byte[] r1) {
                    r0 = this;
                    java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
                    r0.<init>(r1)
                    return r0
            }
        }

        @Override // Oc.s
        public final Oc.r<byte[], java.io.InputStream> c(Oc.v r1) {
                r0 = this;
                Oc.b r0 = new Oc.b
                Oc.b$d$a r1 = new Oc.b$d$a
                r1.<init>()
                r0.<init>(r1)
                return r0
        }
    }

    public C1816b(Oc.C1816b.InterfaceC0155b<Data> r1) {
            r0 = this;
            r0.<init>()
            r0.f14925a = r1
            return
    }

    @Override // Oc.r
    public final /* bridge */ /* synthetic */ boolean a(byte[] r1) {
            r0 = this;
            byte[] r1 = (byte[]) r1
            r0 = 1
            return r0
    }

    @Override // Oc.r
    public final Oc.r.a b(byte[] r1, int r2, int r3, Ic.i r4) {
            r0 = this;
            byte[] r1 = (byte[]) r1
            Oc.r$a r2 = new Oc.r$a
            dd.d r3 = new dd.d
            r3.<init>(r1)
            Oc.b$c r4 = new Oc.b$c
            Oc.b$b<Data> r0 = r0.f14925a
            r4.<init>(r1, r0)
            r2.<init>(r3, r4)
            return r2
    }
}
