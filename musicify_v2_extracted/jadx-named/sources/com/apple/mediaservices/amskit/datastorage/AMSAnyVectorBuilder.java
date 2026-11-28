package com.apple.mediaservices.amskit.datastorage;

import com.apple.mediaservices.amskit.bindings.Chrono;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\nJ\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\u0007\u0010\fJ\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\fJ\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000f¢\u0006\u0004\b\u0007\u0010\u0010J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0011¢\u0006\u0004\b\u0007\u0010\u0012J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0013¢\u0006\u0004\b\u0007\u0010\u0014J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0015¢\u0006\u0004\b\u0007\u0010\u0016J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0017¢\u0006\u0004\b\u0007\u0010\u0018J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\fJ\u0015\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u0014J\u0015\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0015¢\u0006\u0004\b\u001b\u0010\u0016J\r\u0010\u001c\u001a\u00020\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010!\u001a\u00020\u00062\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00060\u001eH\u0086\bø\u0001\u0000¢\u0006\u0004\b!\u0010\"J'\u0010#\u001a\u00020\u00062\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u001eH\u0086\bø\u0001\u0000¢\u0006\u0004\b#\u0010\"J'\u0010$\u001a\u00020\u00062\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00060\u001eH\u0086\bø\u0001\u0000¢\u0006\u0004\b$\u0010\"J'\u0010%\u001a\u00020\u00062\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u001eH\u0086\bø\u0001\u0000¢\u0006\u0004\b%\u0010\"R\u0014\u0010&\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006("}, m26487d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorBuilder;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "value", "", "add", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V", "", "(Ljava/lang/String;)V", "", "(J)V", "Lai/z;", "add-VKZWuLQ", "", "(D)V", "", "(Z)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;)V", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V", "LHj/a;", "add-LRDsOJo", "addByMove", "build", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;", "block", "addAnyMap", "(Loi/l;)V", "addAnyVector", "addJsonObject", "addJsonArray", "data", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@AMSAnyDSL
public final class AMSAnyVectorBuilder {
    private final AMSAnyVector data = new AMSAnyVector();

    public final void add(AMSAny value) {
        C19981l.m26525g(value, "value");
        this.data.add(value);
    }

    /* JADX INFO: renamed from: add-LRDsOJo, reason: not valid java name */
    public final void m32518addLRDsOJo(long value) {
        add(new Chrono.TimePoint(value, null));
    }

    /* JADX INFO: renamed from: add-VKZWuLQ, reason: not valid java name */
    public final void m32519addVKZWuLQ(long value) {
        this.data.add(AMSAny.INSTANCE.m32515invokeVKZWuLQ(value));
    }

    public final void addAnyMap(InterfaceC21233l<? super AMSAnyMapBuilder, Unit> block) {
        C19981l.m26525g(block, "block");
        AMSAnyMapBuilder aMSAnyMapBuilder = new AMSAnyMapBuilder();
        block.invoke(aMSAnyMapBuilder);
        addByMove(aMSAnyMapBuilder.getData());
    }

    public final void addAnyVector(InterfaceC21233l<? super AMSAnyVectorBuilder, Unit> block) {
        C19981l.m26525g(block, "block");
        AMSAnyVectorBuilder aMSAnyVectorBuilder = new AMSAnyVectorBuilder();
        block.invoke(aMSAnyVectorBuilder);
        addByMove(aMSAnyVectorBuilder.getData());
    }

    public final void addByMove(AMSAnyMap value) {
        C19981l.m26525g(value, "value");
        this.data.addByMove(new AMSAny(value));
    }

    public final void addJsonArray(InterfaceC21233l<? super AMSAnyVectorBuilder, Unit> block) {
        C19981l.m26525g(block, "block");
        AMSAnyVectorBuilder aMSAnyVectorBuilder = new AMSAnyVectorBuilder();
        block.invoke(aMSAnyVectorBuilder);
        addByMove(aMSAnyVectorBuilder.getData());
    }

    public final void addJsonObject(InterfaceC21233l<? super AMSAnyMapBuilder, Unit> block) {
        C19981l.m26525g(block, "block");
        AMSAnyMapBuilder aMSAnyMapBuilder = new AMSAnyMapBuilder();
        block.invoke(aMSAnyMapBuilder);
        addByMove(aMSAnyMapBuilder.getData());
    }

    /* JADX INFO: renamed from: build, reason: from getter */
    public final AMSAnyVector getData() {
        return this.data;
    }

    public final void add(String value) {
        C19981l.m26525g(value, "value");
        this.data.add(new AMSAny(value));
    }

    public final void addByMove(AMSAnyVector value) {
        C19981l.m26525g(value, "value");
        this.data.addByMove(new AMSAny(value));
    }

    public final void add(long value) {
        this.data.add(new AMSAny(value));
    }

    public final void add(double value) {
        this.data.add(new AMSAny(value));
    }

    public final void add(boolean value) {
        this.data.add(new AMSAny(value));
    }

    public final void add(AMSAnyMap value) {
        C19981l.m26525g(value, "value");
        this.data.add(new AMSAny(value));
    }

    public final void add(AMSAnyVector value) {
        C19981l.m26525g(value, "value");
        this.data.add(new AMSAny(value));
    }

    public final void add(Chrono.TimePoint value) {
        C19981l.m26525g(value, "value");
        this.data.add(new AMSAny(value));
    }
}
