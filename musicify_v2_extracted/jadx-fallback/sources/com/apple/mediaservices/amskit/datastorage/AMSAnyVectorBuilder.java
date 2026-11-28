package com.apple.mediaservices.amskit.datastorage;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\nJ\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\u0007\u0010\fJ\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\fJ\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000f¢\u0006\u0004\b\u0007\u0010\u0010J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0011¢\u0006\u0004\b\u0007\u0010\u0012J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0013¢\u0006\u0004\b\u0007\u0010\u0014J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0015¢\u0006\u0004\b\u0007\u0010\u0016J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0017¢\u0006\u0004\b\u0007\u0010\u0018J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\fJ\u0015\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u0014J\u0015\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0015¢\u0006\u0004\b\u001b\u0010\u0016J\r\u0010\u001c\u001a\u00020\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010!\u001a\u00020\u00062\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00060\u001eH\u0086\bø\u0001\u0000¢\u0006\u0004\b!\u0010\"J'\u0010#\u001a\u00020\u00062\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u001eH\u0086\bø\u0001\u0000¢\u0006\u0004\b#\u0010\"J'\u0010$\u001a\u00020\u00062\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00060\u001eH\u0086\bø\u0001\u0000¢\u0006\u0004\b$\u0010\"J'\u0010%\u001a\u00020\u00062\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u001eH\u0086\bø\u0001\u0000¢\u0006\u0004\b%\u0010\"R\u0014\u0010&\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006("}, d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorBuilder;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "value", "", "add", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V", "", "(Ljava/lang/String;)V", "", "(J)V", "Lai/z;", "add-VKZWuLQ", "", "(D)V", "", "(Z)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;)V", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V", "LHj/a;", "add-LRDsOJo", "addByMove", "build", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;", "block", "addAnyMap", "(Loi/l;)V", "addAnyVector", "addJsonObject", "addJsonArray", "data", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@com.apple.mediaservices.amskit.datastorage.AMSAnyDSL
public final class AMSAnyVectorBuilder {
    private final com.apple.mediaservices.amskit.datastorage.AMSAnyVector data;

    public AMSAnyVectorBuilder() {
            r1 = this;
            r1.<init>()
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyVector
            r0.<init>()
            r1.data = r0
            return
    }

    public final void add(double r2) {
            r1 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector r1 = r1.data
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r0.<init>(r2)
            r1.add(r0)
            return
    }

    public final void add(long r2) {
            r1 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector r1 = r1.data
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r0.<init>(r2)
            r1.add(r0)
            return
    }

    public final void add(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector r1 = r1.data
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r0.<init>(r2)
            r1.add(r0)
            return
    }

    public final void add(com.apple.mediaservices.amskit.datastorage.AMSAny r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector r1 = r1.data
            r1.add(r2)
            return
    }

    public final void add(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector r1 = r1.data
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r0.<init>(r2)
            r1.add(r0)
            return
    }

    public final void add(com.apple.mediaservices.amskit.datastorage.AMSAnyVector r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector r1 = r1.data
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r0.<init>(r2)
            r1.add(r0)
            return
    }

    public final void add(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector r1 = r1.data
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r0.<init>(r2)
            r1.add(r0)
            return
    }

    public final void add(boolean r2) {
            r1 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector r1 = r1.data
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r0.<init>(r2)
            r1.add(r0)
            return
    }

    /* JADX INFO: renamed from: add-LRDsOJo, reason: not valid java name */
    public final void m213addLRDsOJo(long r3) {
            r2 = this;
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r0 = new com.apple.mediaservices.amskit.bindings.Chrono$TimePoint
            r1 = 0
            r0.<init>(r3, r1)
            r2.add(r0)
            return
    }

    /* JADX INFO: renamed from: add-VKZWuLQ, reason: not valid java name */
    public final void m214addVKZWuLQ(long r2) {
            r1 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector r1 = r1.data
            com.apple.mediaservices.amskit.datastorage.AMSAny$Companion r0 = com.apple.mediaservices.amskit.datastorage.AMSAny.Companion
            com.apple.mediaservices.amskit.datastorage.AMSAny r2 = r0.m210invokeVKZWuLQ(r2)
            r1.add(r2)
            return
    }

    public final void addAnyMap(p308oi.l<? super com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder, kotlin.Unit> r2) {
            r1 = this;
            java.lang.String r0 = "block"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder
            r0.<init>()
            r2.invoke(r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = r0.build()
            r1.addByMove(r2)
            return
    }

    public final void addAnyVector(p308oi.l<? super com.apple.mediaservices.amskit.datastorage.AMSAnyVectorBuilder, kotlin.Unit> r2) {
            r1 = this;
            java.lang.String r0 = "block"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyVectorBuilder r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyVectorBuilder
            r0.<init>()
            r2.invoke(r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector r2 = r0.build()
            r1.addByMove(r2)
            return
    }

    public final void addByMove(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector r1 = r1.data
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r0.<init>(r2)
            r1.addByMove(r0)
            return
    }

    public final void addByMove(com.apple.mediaservices.amskit.datastorage.AMSAnyVector r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector r1 = r1.data
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r0.<init>(r2)
            r1.addByMove(r0)
            return
    }

    public final void addJsonArray(p308oi.l<? super com.apple.mediaservices.amskit.datastorage.AMSAnyVectorBuilder, kotlin.Unit> r2) {
            r1 = this;
            java.lang.String r0 = "block"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyVectorBuilder r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyVectorBuilder
            r0.<init>()
            r2.invoke(r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector r2 = r0.build()
            r1.addByMove(r2)
            return
    }

    public final void addJsonObject(p308oi.l<? super com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder, kotlin.Unit> r2) {
            r1 = this;
            java.lang.String r0 = "block"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder
            r0.<init>()
            r2.invoke(r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = r0.build()
            r1.addByMove(r2)
            return
    }

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyVector build() {
            r0 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector r0 = r0.data
            return r0
    }
}
