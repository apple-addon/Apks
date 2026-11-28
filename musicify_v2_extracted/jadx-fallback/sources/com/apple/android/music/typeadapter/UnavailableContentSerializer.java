package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/apple/android/music/typeadapter/UnavailableContentSerializer;", "Lbk/c;", "", "", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/util/List;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/util/List;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UnavailableContentSerializer implements p044bk.c<java.util.List<? extends java.lang.String>> {
    public static final com.apple.android.music.typeadapter.UnavailableContentSerializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.typeadapter.UnavailableContentSerializer r0 = new com.apple.android.music.typeadapter.UnavailableContentSerializer
            r0.<init>()
            com.apple.android.music.typeadapter.UnavailableContentSerializer.INSTANCE = r0
            r0 = 0
            dk.e[] r0 = new p088dk.e[r0]
            java.lang.String r1 = "UnavailableContent"
            dk.f r0 = p088dk.h.b(r1, r0)
            com.apple.android.music.typeadapter.UnavailableContentSerializer.descriptor = r0
            return
    }

    private UnavailableContentSerializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            java.util.List r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.b
    public java.util.List<java.lang.String> deserialize(ek.c r4) {
            r3 = this;
            java.lang.String r3 = "decoder"
            kotlin.jvm.internal.l.g(r4, r3)
            boolean r3 = r4 instanceof gk.k
            if (r3 == 0) goto Lc
            gk.k r4 = (gk.k) r4
            goto Ld
        Lc:
            r4 = 0
        Ld:
            if (r4 == 0) goto L61
            gk.l r3 = r4.A()
            boolean r4 = r3 instanceof gk.w
            bi.x r0 = p042bi.x.f36258a
            if (r4 == 0) goto L1a
            return r0
        L1a:
            boolean r4 = r3 instanceof gk.y
            if (r4 != 0) goto L1f
            return r0
        L1f:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            gk.y r3 = (gk.y) r3
            java.util.Map<java.lang.String, gk.l> r3 = r3.f58943a
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L30:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L60
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            gk.l r0 = (gk.l) r0
            boolean r2 = r0 instanceof gk.B
            if (r2 == 0) goto L30
            gk.B r0 = (gk.B) r0
            java.lang.Integer r0 = gk.m.i(r0)
            if (r0 != 0) goto L55
            goto L30
        L55:
            int r0 = r0.intValue()
            r2 = 1
            if (r0 != r2) goto L30
            r4.add(r1)
            goto L30
        L60:
            return r4
        L61:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "This serializer can only be used with JSON"
            r3.<init>(r4)
            throw r3
    }

    @Override // p044bk.j, p044bk.b
    public p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.typeadapter.UnavailableContentSerializer.descriptor
            return r0
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            java.util.List r2 = (java.util.List) r2
            r0.serialize(r1, r2)
            return
    }

    public void serialize(ek.d r1, java.util.List<java.lang.String> r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1 instanceof gk.p
            if (r0 == 0) goto L11
            gk.p r1 = (gk.p) r1
            goto L12
        L11:
            r1 = 0
        L12:
            if (r1 == 0) goto L1f
            gk.y r0 = new gk.y
            bi.y r2 = p042bi.y.f36259a
            r0.<init>(r2)
            r1.E(r0)
            return
        L1f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "This serializer can only be used with JSON"
            r0.<init>(r1)
            throw r0
    }
}
