package com.apple.mediaservices.amskit.datastorage;

import com.apple.mediaservices.amskit.bindings.Chrono;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u000eJ\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000f¢\u0006\u0004\b\t\u0010\u0010J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0010J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0013¢\u0006\u0004\b\t\u0010\u0014J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0015¢\u0006\u0004\b\t\u0010\u0016J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0017¢\u0006\u0004\b\t\u0010\u0018J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0019¢\u0006\u0004\b\t\u0010\u001aJ\u001d\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001aJ\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u001c¢\u0006\u0004\b\t\u0010\u001dJ\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010\u0010J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020 ¢\u0006\u0004\b\t\u0010!J\u0015\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u0017¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0017¢\u0006\u0004\b%\u0010&J/\u0010)\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0'H\u0086\bø\u0001\u0000¢\u0006\u0004\b)\u0010*J/\u0010,\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\b0'H\u0086\bø\u0001\u0000¢\u0006\u0004\b,\u0010*J/\u0010-\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0'H\u0086\bø\u0001\u0000¢\u0006\u0004\b-\u0010*J/\u0010.\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\b0'H\u0086\bø\u0001\u0000¢\u0006\u0004\b.\u0010*R\u0014\u0010/\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00061"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;", "", "<init>", "()V", "", "key", "", "unused", "", "put", "(Ljava/lang/String;Ljava/lang/Void;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "value", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V", "(Ljava/lang/String;Ljava/lang/String;)V", "", "(Ljava/lang/String;J)V", "Lai/z;", "put-2TYgG_w", "", "(Ljava/lang/String;D)V", "", "(Ljava/lang/String;Z)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;)V", "putByMove", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V", "LHj/a;", "put-HG0u8IE", "", "(Ljava/lang/String;[B)V", "map", "mergeFrom", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "build", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "Lkotlin/Function1;", "block", "putAnyMap", "(Ljava/lang/String;Loi/l;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorBuilder;", "putAnyVector", "putJsonObject", "putJsonArray", "data", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@AMSAnyDSL
public final class AMSAnyMapBuilder {
    private final AMSAnyMap data = new AMSAnyMap();

    /* JADX INFO: renamed from: build, reason: from getter */
    public final AMSAnyMap getData() {
        return this.data;
    }

    public final void mergeFrom(AMSAnyMap map) {
        C19981l.m26525g(map, "map");
        this.data.merge(map);
    }

    public final void put(String key, Void unused) {
        C19981l.m26525g(key, "key");
        this.data.insert$AMSKit_fullRelease(key, new AMSAny());
    }

    /* JADX INFO: renamed from: put-2TYgG_w, reason: not valid java name */
    public final void m32516put2TYgG_w(String key, long value) {
        C19981l.m26525g(key, "key");
        this.data.insert$AMSKit_fullRelease(key, AMSAny.INSTANCE.m32515invokeVKZWuLQ(value));
    }

    /* JADX INFO: renamed from: put-HG0u8IE, reason: not valid java name */
    public final void m32517putHG0u8IE(String key, long value) {
        C19981l.m26525g(key, "key");
        put(key, new Chrono.TimePoint(value, null));
    }

    public final void putAnyMap(String key, InterfaceC21233l<? super AMSAnyMapBuilder, Unit> block) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(block, "block");
        AMSAnyMapBuilder aMSAnyMapBuilder = new AMSAnyMapBuilder();
        block.invoke(aMSAnyMapBuilder);
        putByMove(key, aMSAnyMapBuilder.getData());
    }

    public final void putAnyVector(String key, InterfaceC21233l<? super AMSAnyVectorBuilder, Unit> block) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(block, "block");
        AMSAnyVectorBuilder aMSAnyVectorBuilder = new AMSAnyVectorBuilder();
        block.invoke(aMSAnyVectorBuilder);
        putByMove(key, aMSAnyVectorBuilder.getData());
    }

    public final void putByMove(String key, AMSAnyMap value) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(value, "value");
        this.data.insertByMove$AMSKit_fullRelease(key, new AMSAny(value));
    }

    public final void putJsonArray(String key, InterfaceC21233l<? super AMSAnyVectorBuilder, Unit> block) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(block, "block");
        AMSAnyVectorBuilder aMSAnyVectorBuilder = new AMSAnyVectorBuilder();
        block.invoke(aMSAnyVectorBuilder);
        putByMove(key, aMSAnyVectorBuilder.getData());
    }

    public final void putJsonObject(String key, InterfaceC21233l<? super AMSAnyMapBuilder, Unit> block) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(block, "block");
        AMSAnyMapBuilder aMSAnyMapBuilder = new AMSAnyMapBuilder();
        block.invoke(aMSAnyMapBuilder);
        putByMove(key, aMSAnyMapBuilder.getData());
    }

    public final void put(String key, AMSAny value) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(value, "value");
        this.data.insert$AMSKit_fullRelease(key, value);
    }

    public final void putByMove(String key, AMSAnyVector value) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(value, "value");
        this.data.insertByMove$AMSKit_fullRelease(key, new AMSAny(value));
    }

    public final void put(String key, String value) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(value, "value");
        this.data.insert$AMSKit_fullRelease(key, new AMSAny(value));
    }

    public final void put(String key, long value) {
        C19981l.m26525g(key, "key");
        this.data.insert$AMSKit_fullRelease(key, new AMSAny(value));
    }

    public final void put(String key, double value) {
        C19981l.m26525g(key, "key");
        this.data.insert$AMSKit_fullRelease(key, new AMSAny(value));
    }

    public final void put(String key, boolean value) {
        C19981l.m26525g(key, "key");
        this.data.insert$AMSKit_fullRelease(key, new AMSAny(value));
    }

    public final void put(String key, AMSAnyMap value) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(value, "value");
        this.data.insert$AMSKit_fullRelease(key, new AMSAny(value));
    }

    public final void put(String key, AMSAnyVector value) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(value, "value");
        this.data.insert$AMSKit_fullRelease(key, new AMSAny(value));
    }

    public final void put(String key, Chrono.TimePoint value) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(value, "value");
        this.data.insert$AMSKit_fullRelease(key, new AMSAny(value));
    }

    public final void put(String key, byte[] value) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(value, "value");
        this.data.insert$AMSKit_fullRelease(key, new AMSAny(value));
    }
}
