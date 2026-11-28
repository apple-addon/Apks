package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBodySerializer;", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;", "<init>", "()V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AutoPlayRequestBodySerializer implements p044bk.c<com.apple.android.music.mediaapi.models.AutoPlayRequestBody> {
    public static final com.apple.android.music.mediaapi.models.AutoPlayRequestBodySerializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.models.AutoPlayRequestBodySerializer r0 = new com.apple.android.music.mediaapi.models.AutoPlayRequestBodySerializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.AutoPlayRequestBodySerializer.INSTANCE = r0
            r0 = 0
            dk.e[] r0 = new p088dk.e[r0]
            java.lang.String r2 = "AutoPlayRequestBody"
            boolean r1 = Gj.A.Q(r2)
            if (r1 != 0) goto L2e
            dk.a r6 = new dk.a
            r6.<init>(r2)
            descriptor$lambda$0(r6)
            dk.f r1 = new dk.f
            dk.j$a r3 = dk.j.a.f56976a
            java.util.ArrayList r4 = r6.f56942c
            int r4 = r4.size()
            java.util.List r5 = p042bi.n.m0(r0)
            r1.<init>(r2, r3, r4, r5, r6)
            com.apple.android.music.mediaapi.models.AutoPlayRequestBodySerializer.descriptor = r1
            return
        L2e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Blank serial names are prohibited"
            r0.<init>(r1)
            throw r0
    }

    private AutoPlayRequestBodySerializer() {
            r0 = this;
            r0.<init>()
            return
    }

    private static final kotlin.Unit descriptor$lambda$0(p088dk.a r3) {
            java.lang.String r0 = "$this$buildClassSerialDescriptor"
            kotlin.jvm.internal.l.g(r3, r0)
            gk.l$a r0 = gk.l.Companion
            bk.c r0 = r0.serializer()
            java.lang.String r1 = "element"
            kotlin.jvm.internal.l.g(r0, r1)
            fk.d r1 = new fk.d
            dk.e r0 = r0.getDescriptor()
            r1.<init>(r0)
            java.lang.String r0 = "data"
            r2 = 0
            r3.a(r0, r1, r2)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    private static final kotlin.Unit serialize$lambda$8$lambda$7(com.apple.android.music.mediaapi.models.AutoPlayRequestBody r2, gk.e r3) {
            java.lang.String r0 = "$this$putJsonArray"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.List r2 = r2.getData()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        Lf:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2b
            java.lang.Object r0 = r2.next()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            gk.z r1 = new gk.z
            r1.<init>()
            serialize$lambda$8$lambda$7$lambda$6$lambda$5(r0, r1)
            gk.y r0 = r1.a()
            r3.a(r0)
            goto Lf
        L2b:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static final kotlin.Unit serialize$lambda$8$lambda$7$lambda$6$lambda$5(com.apple.android.music.mediaapi.models.MediaEntity r3, gk.z r4) {
            java.lang.String r0 = "$this$addJsonObject"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = r3.getId()
            java.lang.String r1 = ""
            if (r0 != 0) goto Le
            r0 = r1
        Le:
            java.lang.String r2 = "id"
            E1.M.q(r4, r2, r0)
            java.lang.String r0 = r3.getType()
            if (r0 != 0) goto L1a
            goto L1b
        L1a:
            r1 = r0
        L1b:
            java.lang.String r0 = "type"
            E1.M.q(r4, r0, r1)
            com.apple.android.music.mediaapi.models.internals.Meta r3 = r3.getMeta()
            if (r3 == 0) goto L3d
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.getContainer()
            if (r3 == 0) goto L3d
            gk.z r0 = new gk.z
            r0.<init>()
            serialize$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(r3, r0)
            gk.y r3 = r0.a()
            java.lang.String r0 = "meta"
            r4.b(r3, r0)
        L3d:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    private static final kotlin.Unit serialize$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(com.apple.android.music.mediaapi.models.MediaEntity r1, gk.z r2) {
            java.lang.String r0 = "$this$putJsonObject"
            kotlin.jvm.internal.l.g(r2, r0)
            gk.z r0 = new gk.z
            r0.<init>()
            serialize$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1(r1, r0)
            gk.y r1 = r0.a()
            java.lang.String r0 = "container"
            r2.b(r1, r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit serialize$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1(com.apple.android.music.mediaapi.models.MediaEntity r3, gk.z r4) {
            java.lang.String r0 = "$this$putJsonObject"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = r3.getId()
            java.lang.String r1 = ""
            if (r0 != 0) goto Le
            r0 = r1
        Le:
            java.lang.String r2 = "id"
            E1.M.q(r4, r2, r0)
            java.lang.String r3 = r3.getType()
            if (r3 != 0) goto L1a
            goto L1b
        L1a:
            r1 = r3
        L1b:
            java.lang.String r3 = "type"
            E1.M.q(r4, r3, r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    @Override // p044bk.b
    public com.apple.android.music.mediaapi.models.AutoPlayRequestBody deserialize(ek.c r1) {
            r0 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r1, r0)
            ai.o r0 = new ai.o
            java.lang.String r1 = "Not needed"
            r0.<init>(r1)
            throw r0
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.AutoPlayRequestBody r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.AutoPlayRequestBodySerializer.descriptor
            return r0
    }

    public void serialize(ek.d r2, com.apple.android.music.mediaapi.models.AutoPlayRequestBody r3) {
            r1 = this;
            java.lang.String r1 = "encoder"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "value"
            kotlin.jvm.internal.l.g(r3, r1)
            boolean r1 = r2 instanceof gk.p
            if (r1 == 0) goto L11
            gk.p r2 = (gk.p) r2
            goto L12
        L11:
            r2 = 0
        L12:
            if (r2 == 0) goto L32
            gk.z r1 = new gk.z
            r1.<init>()
            gk.e r0 = new gk.e
            r0.<init>()
            serialize$lambda$8$lambda$7(r3, r0)
            gk.d r3 = r0.b()
            java.lang.String r0 = "data"
            r1.b(r3, r0)
            gk.y r1 = r1.a()
            r2.E(r1)
            return
        L32:
            bk.i r1 = new bk.i
            java.lang.String r2 = "This serializer can only be used with JSON"
            r1.<init>(r2)
            throw r1
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.AutoPlayRequestBody r2 = (com.apple.android.music.mediaapi.models.AutoPlayRequestBody) r2
            r0.serialize(r1, r2)
            return
    }
}
