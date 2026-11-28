package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/DescriptionSerializer;", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Description;", "<init>", "()V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Description;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Description;)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DescriptionSerializer implements p044bk.c<com.apple.android.music.mediaapi.models.internals.Description> {
    public static final com.apple.android.music.mediaapi.models.internals.DescriptionSerializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.models.internals.DescriptionSerializer r0 = new com.apple.android.music.mediaapi.models.internals.DescriptionSerializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.internals.DescriptionSerializer.INSTANCE = r0
            r0 = 0
            dk.e[] r0 = new p088dk.e[r0]
            java.lang.String r2 = "Description"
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
            com.apple.android.music.mediaapi.models.internals.DescriptionSerializer.descriptor = r1
            return
        L2e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Blank serial names are prohibited"
            r0.<init>(r1)
            throw r0
    }

    private DescriptionSerializer() {
            r0 = this;
            r0.<init>()
            return
    }

    private static final kotlin.Unit descriptor$lambda$0(p088dk.a r4) {
            java.lang.String r0 = "$this$buildClassSerialDescriptor"
            kotlin.jvm.internal.l.g(r4, r0)
            fk.o0 r0 = fk.o0.f58340a
            bk.c r1 = p066ck.a.b(r0)
            dk.e r1 = r1.getDescriptor()
            java.lang.String r2 = "standard"
            r3 = 4
            p088dk.a.b(r4, r2, r1, r3)
            bk.c r0 = p066ck.a.b(r0)
            dk.e r0 = r0.getDescriptor()
            java.lang.String r1 = "short"
            p088dk.a.b(r4, r1, r0, r3)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    @Override // p044bk.b
    public com.apple.android.music.mediaapi.models.internals.Description deserialize(ek.c r4) {
            r3 = this;
            java.lang.String r3 = "decoder"
            kotlin.jvm.internal.l.g(r4, r3)
            boolean r3 = r4 instanceof gk.k
            r0 = 0
            if (r3 == 0) goto Ld
            gk.k r4 = (gk.k) r4
            goto Le
        Ld:
            r4 = r0
        Le:
            if (r4 == 0) goto L6e
            gk.l r3 = r4.A()
            boolean r4 = r3 instanceof gk.B
            if (r4 == 0) goto L25
            com.apple.android.music.mediaapi.models.internals.Description r4 = new com.apple.android.music.mediaapi.models.internals.Description
            gk.B r3 = (gk.B) r3
            java.lang.String r3 = r3.d()
            r1 = 2
            r4.<init>(r3, r0, r1, r0)
            return r4
        L25:
            boolean r4 = r3 instanceof gk.y
            if (r4 == 0) goto L67
            com.apple.android.music.mediaapi.models.internals.Description r4 = new com.apple.android.music.mediaapi.models.internals.Description
            gk.y r1 = gk.m.k(r3)
            java.lang.String r2 = "standard"
            java.lang.Object r1 = r1.get(r2)
            gk.l r1 = (gk.l) r1
            if (r1 == 0) goto L47
            gk.B r1 = gk.m.l(r1)
            boolean r2 = r1 instanceof gk.w
            if (r2 == 0) goto L42
            goto L47
        L42:
            java.lang.String r1 = r1.d()
            goto L48
        L47:
            r1 = r0
        L48:
            gk.y r3 = gk.m.k(r3)
            java.lang.String r2 = "short"
            java.lang.Object r3 = r3.get(r2)
            gk.l r3 = (gk.l) r3
            if (r3 == 0) goto L63
            gk.B r3 = gk.m.l(r3)
            boolean r2 = r3 instanceof gk.w
            if (r2 == 0) goto L5f
            goto L63
        L5f:
            java.lang.String r0 = r3.d()
        L63:
            r4.<init>(r1, r0)
            return r4
        L67:
            com.apple.android.music.mediaapi.models.internals.Description r3 = new com.apple.android.music.mediaapi.models.internals.Description
            r4 = 3
            r3.<init>(r0, r0, r4, r0)
            return r3
        L6e:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "Expected JSON decoder"
            r3.<init>(r4)
            throw r3
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Description r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.DescriptionSerializer.descriptor
            return r0
    }

    public void serialize(ek.d r3, com.apple.android.music.mediaapi.models.internals.Description r4) {
            r2 = this;
            java.lang.String r2 = "encoder"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "value"
            kotlin.jvm.internal.l.g(r4, r2)
            boolean r2 = r3 instanceof gk.p
            if (r2 == 0) goto L11
            gk.p r3 = (gk.p) r3
            goto L12
        L11:
            r3 = 0
        L12:
            if (r3 == 0) goto L37
            gk.z r2 = new gk.z
            r2.<init>()
            java.lang.String r0 = r4.getStandard()
            if (r0 == 0) goto L24
            java.lang.String r1 = "standard"
            E1.M.q(r2, r1, r0)
        L24:
            java.lang.String r4 = r4.getShort()
            if (r4 == 0) goto L2f
            java.lang.String r0 = "short"
            E1.M.q(r2, r0, r4)
        L2f:
            gk.y r2 = r2.a()
            r3.E(r2)
            return
        L37:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Expected JSON encoder"
            r2.<init>(r3)
            throw r2
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Description r2 = (com.apple.android.music.mediaapi.models.internals.Description) r2
            r0.serialize(r1, r2)
            return
    }
}
