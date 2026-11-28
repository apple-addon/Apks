package p040bg;

import com.google.crypto.tink.shaded.protobuf.P;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f<KeyProtoT extends com.google.crypto.tink.shaded.protobuf.P> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Class<KeyProtoT> f36127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Map<java.lang.Class<?>, bg.f.b<?, KeyProtoT>> f36128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Class<?> f36129c;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<KeyFormatProtoT extends com.google.crypto.tink.shaded.protobuf.P, KeyT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Class<KeyFormatProtoT> f36130a;

        public a(java.lang.Class<KeyFormatProtoT> r1) {
                r0 = this;
                r0.<init>()
                r0.f36130a = r1
                return
        }

        public abstract KeyT a(KeyFormatProtoT r1) throws java.security.GeneralSecurityException;

        public abstract KeyFormatProtoT b(com.google.crypto.tink.shaded.protobuf.AbstractC4857h r1) throws com.google.crypto.tink.shaded.protobuf.C4874z;

        public abstract void c(KeyFormatProtoT r1) throws java.security.GeneralSecurityException;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<PrimitiveT, KeyT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Class<PrimitiveT> f36131a;

        public b(java.lang.Class<PrimitiveT> r1) {
                r0 = this;
                r0.<init>()
                r0.f36131a = r1
                return
        }

        public abstract java.lang.Object a(com.google.crypto.tink.shaded.protobuf.P r1) throws java.security.GeneralSecurityException;
    }

    @java.lang.SafeVarargs
    public f(java.lang.Class<KeyProtoT> r7, bg.f.b<?, KeyProtoT>... r8) {
            r6 = this;
            r6.<init>()
            r6.f36127a = r7
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            int r0 = r8.length
            r1 = 0
            r2 = r1
        Ld:
            if (r2 >= r0) goto L32
            r3 = r8[r2]
            java.lang.Class<PrimitiveT> r4 = r3.f36131a
            boolean r4 = r7.containsKey(r4)
            java.lang.Class<PrimitiveT> r5 = r3.f36131a
            if (r4 != 0) goto L21
            r7.put(r5, r3)
            int r2 = r2 + 1
            goto Ld
        L21:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "KeyTypeManager constructed with duplicate factories for primitive "
            r7.<init>(r8)
            java.lang.String r7 = H.C1151a.d(r5, r7)
            r6.<init>(r7)
            throw r6
        L32:
            int r0 = r8.length
            if (r0 <= 0) goto L3c
            r8 = r8[r1]
            java.lang.Class<PrimitiveT> r8 = r8.f36131a
            r6.f36129c = r8
            goto L40
        L3c:
            java.lang.Class<java.lang.Void> r8 = java.lang.Void.class
            r6.f36129c = r8
        L40:
            java.util.Map r7 = java.util.Collections.unmodifiableMap(r7)
            r6.f36128b = r7
            return
    }

    public abstract java.lang.String a();

    public final <P> P b(KeyProtoT r2, java.lang.Class<P> r3) throws java.security.GeneralSecurityException {
            r1 = this;
            java.util.Map<java.lang.Class<?>, bg.f$b<?, KeyProtoT extends com.google.crypto.tink.shaded.protobuf.P>> r1 = r1.f36128b
            java.lang.Object r1 = r1.get(r3)
            bg.f$b r1 = (bg.f.b) r1
            if (r1 == 0) goto Lf
            java.lang.Object r1 = r1.a(r2)
            return r1
        Lf:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "Requested primitive class "
            r2.<init>(r0)
            java.lang.String r3 = r3.getCanonicalName()
            r2.append(r3)
            java.lang.String r3 = " not supported."
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    public abstract bg.f.a<?, KeyProtoT> c();

    public abstract ig.y.c d();

    public abstract KeyProtoT e(com.google.crypto.tink.shaded.protobuf.AbstractC4857h r1) throws com.google.crypto.tink.shaded.protobuf.C4874z;

    public abstract void f(KeyProtoT r1) throws java.security.GeneralSecurityException;
}
