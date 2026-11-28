package com.apple.mediaservices.amskit.datastorage;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u000eJ\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000f¢\u0006\u0004\b\t\u0010\u0010J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0010J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0013¢\u0006\u0004\b\t\u0010\u0014J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0015¢\u0006\u0004\b\t\u0010\u0016J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0017¢\u0006\u0004\b\t\u0010\u0018J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0019¢\u0006\u0004\b\t\u0010\u001aJ\u001d\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001aJ\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u001c¢\u0006\u0004\b\t\u0010\u001dJ\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010\u0010J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020 ¢\u0006\u0004\b\t\u0010!J\u0015\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u0017¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0017¢\u0006\u0004\b%\u0010&J/\u0010)\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0'H\u0086\bø\u0001\u0000¢\u0006\u0004\b)\u0010*J/\u0010,\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\b0'H\u0086\bø\u0001\u0000¢\u0006\u0004\b,\u0010*J/\u0010-\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0'H\u0086\bø\u0001\u0000¢\u0006\u0004\b-\u0010*J/\u0010.\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\b0'H\u0086\bø\u0001\u0000¢\u0006\u0004\b.\u0010*R\u0014\u0010/\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00061"}, d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;", "", "<init>", "()V", "", "key", "", "unused", "", "put", "(Ljava/lang/String;Ljava/lang/Void;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "value", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V", "(Ljava/lang/String;Ljava/lang/String;)V", "", "(Ljava/lang/String;J)V", "Lai/z;", "put-2TYgG_w", "", "(Ljava/lang/String;D)V", "", "(Ljava/lang/String;Z)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;)V", "putByMove", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V", "LHj/a;", "put-HG0u8IE", "", "(Ljava/lang/String;[B)V", "map", "mergeFrom", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "build", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "Lkotlin/Function1;", "block", "putAnyMap", "(Ljava/lang/String;Loi/l;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorBuilder;", "putAnyVector", "putJsonObject", "putJsonArray", "data", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@com.apple.mediaservices.amskit.datastorage.AMSAnyDSL
public final class AMSAnyMapBuilder {
    private final com.apple.mediaservices.amskit.datastorage.AMSAnyMap data;

    public AMSAnyMapBuilder() {
            r1 = this;
            r1.<init>()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMap
            r0.<init>()
            r1.data = r0
            return
    }

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap build() {
            r0 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.data
            return r0
    }

    public final void mergeFrom(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
            r1 = this;
            java.lang.String r0 = "map"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r1.data
            r1.merge(r2)
            return
    }

    public final void put(java.lang.String r2, double r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r1.data
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r0.<init>(r3)
            r1.insert$AMSKit_fullRelease(r2, r0)
            return
    }

    public final void put(java.lang.String r2, long r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r1.data
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r0.<init>(r3)
            r1.insert$AMSKit_fullRelease(r2, r0)
            return
    }

    public final void put(java.lang.String r2, com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r1.data
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r0.<init>(r3)
            r1.insert$AMSKit_fullRelease(r2, r0)
            return
    }

    public final void put(java.lang.String r2, com.apple.mediaservices.amskit.datastorage.AMSAny r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r1.data
            r1.insert$AMSKit_fullRelease(r2, r3)
            return
    }

    public final void put(java.lang.String r2, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r1.data
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r0.<init>(r3)
            r1.insert$AMSKit_fullRelease(r2, r0)
            return
    }

    public final void put(java.lang.String r2, com.apple.mediaservices.amskit.datastorage.AMSAnyVector r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r1.data
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r0.<init>(r3)
            r1.insert$AMSKit_fullRelease(r2, r0)
            return
    }

    public final void put(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r1.data
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r0.<init>(r3)
            r1.insert$AMSKit_fullRelease(r2, r0)
            return
    }

    public final void put(java.lang.String r1, java.lang.Void r2) {
            r0 = this;
            java.lang.String r2 = "key"
            kotlin.jvm.internal.l.g(r1, r2)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.data
            com.apple.mediaservices.amskit.datastorage.AMSAny r2 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r2.<init>()
            r0.insert$AMSKit_fullRelease(r1, r2)
            return
    }

    public final void put(java.lang.String r2, boolean r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r1.data
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r0.<init>(r3)
            r1.insert$AMSKit_fullRelease(r2, r0)
            return
    }

    public final void put(java.lang.String r2, byte[] r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r1.data
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r0.<init>(r3)
            r1.insert$AMSKit_fullRelease(r2, r0)
            return
    }

    /* JADX INFO: renamed from: put-2TYgG_w, reason: not valid java name */
    public final void m211put2TYgG_w(java.lang.String r2, long r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r1.data
            com.apple.mediaservices.amskit.datastorage.AMSAny$Companion r0 = com.apple.mediaservices.amskit.datastorage.AMSAny.Companion
            com.apple.mediaservices.amskit.datastorage.AMSAny r3 = r0.m210invokeVKZWuLQ(r3)
            r1.insert$AMSKit_fullRelease(r2, r3)
            return
    }

    /* JADX INFO: renamed from: put-HG0u8IE, reason: not valid java name */
    public final void m212putHG0u8IE(java.lang.String r3, long r4) {
            r2 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r0 = new com.apple.mediaservices.amskit.bindings.Chrono$TimePoint
            r1 = 0
            r0.<init>(r4, r1)
            r2.put(r3, r0)
            return
    }

    public final void putAnyMap(java.lang.String r2, p308oi.l<? super com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder, kotlin.Unit> r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "block"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder
            r0.<init>()
            r3.invoke(r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = r0.build()
            r1.putByMove(r2, r3)
            return
    }

    public final void putAnyVector(java.lang.String r2, p308oi.l<? super com.apple.mediaservices.amskit.datastorage.AMSAnyVectorBuilder, kotlin.Unit> r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "block"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyVectorBuilder r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyVectorBuilder
            r0.<init>()
            r3.invoke(r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector r3 = r0.build()
            r1.putByMove(r2, r3)
            return
    }

    public final void putByMove(java.lang.String r2, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r1.data
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r0.<init>(r3)
            r1.insertByMove$AMSKit_fullRelease(r2, r0)
            return
    }

    public final void putByMove(java.lang.String r2, com.apple.mediaservices.amskit.datastorage.AMSAnyVector r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r1.data
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r0.<init>(r3)
            r1.insertByMove$AMSKit_fullRelease(r2, r0)
            return
    }

    public final void putJsonArray(java.lang.String r2, p308oi.l<? super com.apple.mediaservices.amskit.datastorage.AMSAnyVectorBuilder, kotlin.Unit> r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "block"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyVectorBuilder r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyVectorBuilder
            r0.<init>()
            r3.invoke(r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector r3 = r0.build()
            r1.putByMove(r2, r3)
            return
    }

    public final void putJsonObject(java.lang.String r2, p308oi.l<? super com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder, kotlin.Unit> r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "block"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder
            r0.<init>()
            r3.invoke(r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = r0.build()
            r1.putByMove(r2, r3)
            return
    }
}
