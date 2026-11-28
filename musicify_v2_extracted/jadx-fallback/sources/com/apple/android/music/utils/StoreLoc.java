package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B1\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/utils/StoreLoc;", "Lcom/apple/android/music/model/BaseResponse;", "<init>", "()V", "", "seen0", "", "", "loc", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/Map;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$app_fuseRelease", "(Lcom/apple/android/music/utils/StoreLoc;Lek/b;Ldk/e;)V", "write$Self", "key", "getValueByKey", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/Map;", "Companion", "b", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class StoreLoc extends com.apple.android.music.model.BaseResponse {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final int $stable = 0;
    public static final com.apple.android.music.utils.StoreLoc.b Companion = null;
    public final java.util.Map<java.lang.String, java.lang.String> loc;

    /* JADX INFO: compiled from: MusicApp */
    @p020ai.InterfaceC2824d
    public /* synthetic */ class a implements fk.C<com.apple.android.music.utils.StoreLoc> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.utils.StoreLoc.a f51185a = null;
        private static final p088dk.e descriptor = null;

        static {
                com.apple.android.music.utils.StoreLoc$a r0 = new com.apple.android.music.utils.StoreLoc$a
                r0.<init>()
                com.apple.android.music.utils.StoreLoc.a.f51185a = r0
                fk.b0 r1 = new fk.b0
                java.lang.String r2 = "com.apple.android.music.utils.StoreLoc"
                r3 = 1
                r1.<init>(r2, r0, r3)
                java.lang.String r0 = "loc"
                r1.j(r0, r3)
                com.apple.android.music.utils.StoreLoc.a.descriptor = r1
                return
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
                r2 = this;
                bk.c[] r2 = com.apple.android.music.utils.StoreLoc.access$get$childSerializers$cp()
                r0 = 0
                r2 = r2[r0]
                bk.c r2 = p066ck.a.b(r2)
                r1 = 1
                bk.c[] r1 = new p044bk.c[r1]
                r1[r0] = r2
                return r1
        }

        @Override // p044bk.b
        public final java.lang.Object deserialize(ek.c r10) {
                r9 = this;
                java.lang.String r9 = "decoder"
                kotlin.jvm.internal.l.g(r10, r9)
                dk.e r9 = com.apple.android.music.utils.StoreLoc.a.descriptor
                ek.a r10 = r10.e(r9)
                bk.c[] r0 = com.apple.android.music.utils.StoreLoc.access$get$childSerializers$cp()
                r1 = 1
                r2 = 0
                r3 = 0
                r4 = r1
                r5 = r2
                r6 = r3
            L15:
                if (r4 == 0) goto L33
                int r7 = r10.v0(r9)
                r8 = -1
                if (r7 == r8) goto L31
                if (r7 != 0) goto L2b
                r5 = r0[r2]
                java.lang.Object r5 = r10.z0(r9, r2, r5, r6)
                r6 = r5
                java.util.Map r6 = (java.util.Map) r6
                r5 = r1
                goto L15
            L2b:
                bk.k r9 = new bk.k
                r9.<init>(r7)
                throw r9
            L31:
                r4 = r2
                goto L15
            L33:
                r10.c(r9)
                com.apple.android.music.utils.StoreLoc r9 = new com.apple.android.music.utils.StoreLoc
                r9.<init>(r5, r6, r3)
                return r9
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
                r0 = this;
                dk.e r0 = com.apple.android.music.utils.StoreLoc.a.descriptor
                return r0
        }

        @Override // p044bk.j
        public final void serialize(ek.d r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.utils.StoreLoc r2 = (com.apple.android.music.utils.StoreLoc) r2
                java.lang.String r0 = "encoder"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                dk.e r0 = com.apple.android.music.utils.StoreLoc.a.descriptor
                ek.b r1 = r1.mo562e(r0)
                com.apple.android.music.utils.StoreLoc.write$Self$app_fuseRelease(r2, r1, r0)
                r1.c(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public b() {
                r0 = this;
                r0.<init>()
                return
        }

        public static boolean a(com.apple.android.music.utils.StoreLoc r1, java.lang.String r2) {
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r2, r0)
                if (r1 == 0) goto L19
                java.util.Map<java.lang.String, java.lang.String> r1 = r1.loc
                if (r1 == 0) goto L19
                java.util.Set r1 = r1.keySet()
                if (r1 == 0) goto L19
                boolean r1 = r1.contains(r2)
                r2 = 1
                if (r1 != r2) goto L19
                return r2
            L19:
                r1 = 0
                return r1
        }

        public final p044bk.c<com.apple.android.music.utils.StoreLoc> serializer() {
                r0 = this;
                com.apple.android.music.utils.StoreLoc$a r0 = com.apple.android.music.utils.StoreLoc.a.f51185a
                return r0
        }
    }

    static {
            com.apple.android.music.utils.StoreLoc$b r0 = new com.apple.android.music.utils.StoreLoc$b
            r0.<init>()
            com.apple.android.music.utils.StoreLoc.Companion = r0
            r0 = 8
            com.apple.android.music.utils.StoreLoc.$stable = r0
            fk.L r0 = new fk.L
            fk.o0 r1 = fk.o0.f58340a
            r0.<init>(r1, r1)
            r1 = 1
            bk.c[] r1 = new p044bk.c[r1]
            r2 = 0
            r1[r2] = r0
            com.apple.android.music.utils.StoreLoc.$childSerializers = r1
            return
    }

    public StoreLoc() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ StoreLoc(int r1, java.util.Map r2, fk.k0 r3) {
            r0 = this;
            r0.<init>()
            r1 = r1 & 1
            if (r1 != 0) goto Lb
            r1 = 0
            r0.loc = r1
            return
        Lb:
            r0.loc = r2
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.utils.StoreLoc.$childSerializers
            return r0
    }

    public static final boolean hasValue(com.apple.android.music.utils.StoreLoc r1, java.lang.String r2) {
            com.apple.android.music.utils.StoreLoc$b r0 = com.apple.android.music.utils.StoreLoc.Companion
            r0.getClass()
            boolean r1 = com.apple.android.music.utils.StoreLoc.b.a(r1, r2)
            return r1
    }

    public static final /* synthetic */ void write$Self$app_fuseRelease(com.apple.android.music.utils.StoreLoc r2, ek.b r3, p088dk.e r4) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.utils.StoreLoc.$childSerializers
            boolean r1 = r3.u0(r4)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.util.Map<java.lang.String, java.lang.String> r1 = r2.loc
            if (r1 == 0) goto L15
        Ld:
            r1 = 0
            r0 = r0[r1]
            java.util.Map<java.lang.String, java.lang.String> r2 = r2.loc
            r3.Z(r4, r1, r0, r2)
        L15:
            return
    }

    public final java.lang.String getValueByKey(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Map<java.lang.String, java.lang.String> r0 = r1.loc
            kotlin.jvm.internal.l.d(r0)
            boolean r0 = r0.containsKey(r2)
            if (r0 == 0) goto L19
            java.util.Map<java.lang.String, java.lang.String> r1 = r1.loc
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            return r1
        L19:
            r1 = 0
            return r1
    }
}
