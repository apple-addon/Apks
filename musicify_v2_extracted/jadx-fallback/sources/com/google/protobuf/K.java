package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.nio.charset.Charset f55772a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.nio.charset.Charset f55773b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f55774c = null;

    /* JADX INFO: compiled from: MusicApp */
    public interface a extends com.google.protobuf.K.j<java.lang.Boolean> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b extends com.google.protobuf.K.j<java.lang.Double> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        int getNumber();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d<T extends com.google.protobuf.K.c> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        boolean a(int r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface f extends com.google.protobuf.K.j<java.lang.Float> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface g extends com.google.protobuf.K.j<java.lang.Integer> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h<F, T> extends java.util.AbstractList<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<F> f55775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.google.protobuf.K.h.a<F, T> f55776b;

        /* JADX INFO: compiled from: MusicApp */
        public interface a<F, T> {
            T convert(F r1);
        }

        public h(java.util.List<F> r1, com.google.protobuf.K.h.a<F, T> r2) {
                r0 = this;
                r0.<init>()
                r0.f55775a = r1
                r0.f55776b = r2
                return
        }

        @Override // java.util.AbstractList, java.util.List
        public final T get(int r2) {
                r1 = this;
                java.util.List<F> r0 = r1.f55775a
                java.lang.Object r2 = r0.get(r2)
                com.google.protobuf.K$h$a<F, T> r1 = r1.f55776b
                java.lang.Object r1 = r1.convert(r2)
                return r1
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
                r0 = this;
                java.util.List<F> r0 = r0.f55775a
                int r0 = r0.size()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface i extends com.google.protobuf.K.j<java.lang.Long> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface j<E> extends java.util.List<E>, java.util.RandomAccess {
        void i();

        boolean j();

        com.google.protobuf.K.j<E> k(int r1);
    }

    static {
            java.lang.String r0 = "US-ASCII"
            java.nio.charset.Charset.forName(r0)
            java.lang.String r0 = "UTF-8"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            com.google.protobuf.K.f55772a = r0
            java.lang.String r0 = "ISO-8859-1"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            com.google.protobuf.K.f55773b = r0
            r0 = 0
            byte[] r1 = new byte[r0]
            com.google.protobuf.K.f55774c = r1
            java.nio.ByteBuffer.wrap(r1)
            com.google.protobuf.AbstractC4892i.h(r1, r0, r0, r0)
            return
    }

    public static void a(java.lang.Object r0, java.lang.String r1) {
            if (r0 == 0) goto L3
            return
        L3:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r1)
            throw r0
    }

    public static int b(boolean r0) {
            if (r0 == 0) goto L5
            r0 = 1231(0x4cf, float:1.725E-42)
            return r0
        L5:
            r0 = 1237(0x4d5, float:1.733E-42)
            return r0
    }

    public static int c(long r2) {
            r0 = 32
            long r0 = r2 >>> r0
            long r2 = r2 ^ r0
            int r2 = (int) r2
            return r2
    }
}
