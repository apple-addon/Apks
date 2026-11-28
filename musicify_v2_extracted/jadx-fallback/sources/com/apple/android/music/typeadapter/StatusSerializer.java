package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/typeadapter/StatusSerializer;", "Lbk/c;", "", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/lang/Object;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/lang/Object;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StatusSerializer implements p044bk.c<java.lang.Object> {
    public static final com.apple.android.music.typeadapter.StatusSerializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.typeadapter.StatusSerializer r0 = new com.apple.android.music.typeadapter.StatusSerializer
            r0.<init>()
            com.apple.android.music.typeadapter.StatusSerializer.INSTANCE = r0
            r0 = 0
            dk.e[] r0 = new p088dk.e[r0]
            java.lang.String r1 = "StatusType"
            dk.f r0 = p088dk.h.b(r1, r0)
            com.apple.android.music.typeadapter.StatusSerializer.descriptor = r0
            return
    }

    private StatusSerializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p044bk.b
    public java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1 instanceof gk.k
            if (r0 == 0) goto Lc
            gk.k r1 = (gk.k) r1
            goto Ld
        Lc:
            r1 = 0
        Ld:
            if (r1 == 0) goto L3b
            gk.l r0 = r1.A()
            boolean r1 = r0 instanceof gk.w
            if (r1 == 0) goto L18
            goto L38
        L18:
            boolean r1 = r0 instanceof gk.B
            if (r1 == 0) goto L38
            gk.B r0 = (gk.B) r0
            boolean r1 = r0.f()
            if (r1 == 0) goto L29
            java.lang.String r0 = r0.d()
            return r0
        L29:
            java.lang.Integer r1 = gk.m.i(r0)
            if (r1 == 0) goto L38
            int r0 = gk.m.h(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L38:
            java.lang.String r0 = "success"
            return r0
        L3b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "This serializer can only be used with JSON"
            r0.<init>(r1)
            throw r0
    }

    @Override // p044bk.j, p044bk.b
    public p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.typeadapter.StatusSerializer.descriptor
            return r0
    }

    @Override // p044bk.j
    public void serialize(ek.d r1, java.lang.Object r2) {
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
            if (r1 == 0) goto L34
            boolean r0 = r2 instanceof java.lang.String
            if (r0 == 0) goto L1f
            java.lang.String r2 = (java.lang.String) r2
            gk.B r0 = gk.m.c(r2)
            goto L30
        L1f:
            boolean r0 = r2 instanceof java.lang.Integer
            if (r0 == 0) goto L2a
            java.lang.Number r2 = (java.lang.Number) r2
            gk.B r0 = gk.m.b(r2)
            goto L30
        L2a:
            java.lang.String r0 = "success"
            gk.B r0 = gk.m.c(r0)
        L30:
            r1.E(r0)
            return
        L34:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "This serializer can only be used with JSON"
            r0.<init>(r1)
            throw r0
    }
}
