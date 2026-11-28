package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/typeadapter/ArtworkUrlSerializer;", "Lbk/c;", "", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/lang/String;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/lang/String;", "FIELD_NAME_URL", "Ljava/lang/String;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ArtworkUrlSerializer implements p044bk.c<java.lang.String> {
    public static final java.lang.String FIELD_NAME_URL = "url";
    public static final com.apple.android.music.typeadapter.ArtworkUrlSerializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.typeadapter.ArtworkUrlSerializer r0 = new com.apple.android.music.typeadapter.ArtworkUrlSerializer
            r0.<init>()
            com.apple.android.music.typeadapter.ArtworkUrlSerializer.INSTANCE = r0
            r0 = 0
            dk.e[] r0 = new p088dk.e[r0]
            java.lang.String r1 = "ArtworkUrl"
            dk.f r0 = p088dk.h.b(r1, r0)
            com.apple.android.music.typeadapter.ArtworkUrlSerializer.descriptor = r0
            return
    }

    private ArtworkUrlSerializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            java.lang.String r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.b
    public java.lang.String deserialize(ek.c r4) {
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
            if (r4 == 0) goto L5c
            gk.l r3 = r4.A()
            boolean r4 = r3 instanceof gk.w
            if (r4 == 0) goto L19
            goto L5b
        L19:
            boolean r4 = r3 instanceof gk.y
            if (r4 != 0) goto L1e
            goto L5b
        L1e:
            gk.y r3 = (gk.y) r3
            java.util.Map<java.lang.String, gk.l> r3 = r3.f58943a
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L2a:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L5b
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r1 = r4.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r4 = r4.getValue()
            gk.l r4 = (gk.l) r4
            java.lang.String r2 = "url"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L2a
            boolean r1 = r4 instanceof gk.B
            if (r1 == 0) goto L2a
            gk.B r4 = (gk.B) r4
            boolean r1 = r4.f()
            if (r1 == 0) goto L2a
            java.lang.String r3 = r4.d()
            return r3
        L5b:
            return r0
        L5c:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "This serializer can only be used with JSON"
            r3.<init>(r4)
            throw r3
    }

    @Override // p044bk.j, p044bk.b
    public p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.typeadapter.ArtworkUrlSerializer.descriptor
            return r0
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            java.lang.String r2 = (java.lang.String) r2
            r0.serialize(r1, r2)
            return
    }

    public void serialize(ek.d r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r1 = "encoder"
            kotlin.jvm.internal.l.g(r2, r1)
            boolean r1 = r2 instanceof gk.p
            if (r1 == 0) goto Lc
            gk.p r2 = (gk.p) r2
            goto Ld
        Lc:
            r2 = 0
        Ld:
            if (r2 == 0) goto L27
            gk.z r1 = new gk.z
            r1.<init>()
            if (r3 == 0) goto L1f
            java.lang.String r0 = "url"
            gk.B r3 = gk.m.c(r3)
            r1.b(r3, r0)
        L1f:
            gk.y r1 = r1.a()
            r2.E(r1)
            return
        L27:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "This serializer can only be used with JSON"
            r1.<init>(r2)
            throw r1
    }
}
