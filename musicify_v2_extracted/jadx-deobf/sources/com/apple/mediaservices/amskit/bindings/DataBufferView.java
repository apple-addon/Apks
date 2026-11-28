package com.apple.mediaservices.amskit.bindings;

import com.apple.android.music.playback.util.PlayerConstants;
import java.lang.ref.Reference;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import p279N5.C3874b0;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Data Storage/Any.hpp"})
@Namespace("AMSCore")
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0013\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\nJ\u0013\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0082 J\u001d\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\r\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0082 J\t\u0010\r\u001a\u00020\u0007H\u0083 J\t\u0010\b\u001a\u00020\tH\u0086 J\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u00020\u0011H\u0007¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/DataBufferView;", "Lorg/bytedeco/javacpp/Pointer;", "dataBuffer", "Lcom/apple/mediaservices/amskit/bindings/DataBuffer;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)V", "value", "Lorg/bytedeco/javacpp/BytePointer;", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "", "(Lorg/bytedeco/javacpp/BytePointer;I)V", "allocate", "", "data", "getData", "", "getDataAsByteBuffer", "Ljava/nio/ByteBuffer;", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"DataBufferView"})
public final class DataBufferView extends Pointer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0004*\u00020\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006H\u0080\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/DataBufferView$Companion;", "", "<init>", "()V", "T", "", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;", "block", "withDataBufferView$AMSKit_fullRelease", "([BLoi/l;)Ljava/lang/Object;", "withDataBufferView", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final <T> T withDataBufferView$AMSKit_fullRelease(byte[] bArr, InterfaceC21233l<? super DataBufferView, ? extends T> block) {
            C19981l.m26525g(bArr, "<this>");
            C19981l.m26525g(block, "block");
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            try {
                BytePointer bytePointer = new BytePointer(byteBufferWrap);
                try {
                    DataBufferView dataBufferView = new DataBufferView(bytePointer, bArr.length, null);
                    try {
                        T tInvoke = block.invoke(dataBufferView);
                        dataBufferView.close();
                        bytePointer.close();
                        Reference.reachabilityFence(bArr);
                        Reference.reachabilityFence(byteBufferWrap);
                        return tInvoke;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C3874b0.m5957b(dataBufferView, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        C3874b0.m5957b(bytePointer, th4);
                        throw th5;
                    }
                }
            } catch (Throwable th6) {
                Reference.reachabilityFence(bArr);
                Reference.reachabilityFence(byteBufferWrap);
                throw th6;
            }
        }

        private Companion() {
        }
    }

    public /* synthetic */ DataBufferView(BytePointer bytePointer, int i10, C19976g c19976g) {
        this(bytePointer, i10);
    }

    private final native void allocate(@ByRef DataBuffer dataBuffer);

    private final native void allocate(@Cast({"const char*"}) BytePointer data, @Cast({"std::size_t"}) int size);

    @Cast({"signed char *"})
    private final native BytePointer data();

    public final byte[] getData() throws Exception {
        byte[] bArr = new byte[size()];
        BytePointer bytePointerData = data();
        try {
            bytePointerData.get(bArr);
            bytePointerData.close();
            return bArr;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(bytePointerData, th2);
                throw th3;
            }
        }
    }

    @DangerousSharedMemoryApi
    public final ByteBuffer getDataAsByteBuffer() throws Exception {
        BytePointer bytePointerData = data();
        try {
            long size = size();
            ByteBuffer byteBufferAsByteBuffer = bytePointerData.capacity(size).limit(size).asByteBuffer();
            bytePointerData.close();
            C19981l.m26524f(byteBufferAsByteBuffer, "use(...)");
            return byteBufferAsByteBuffer;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(bytePointerData, th2);
                throw th3;
            }
        }
    }

    public final native int size();

    public DataBufferView(DataBuffer dataBuffer) {
        C19981l.m26525g(dataBuffer, "dataBuffer");
        allocate(dataBuffer);
    }

    @DangerousSharedMemoryApi
    private DataBufferView(BytePointer bytePointer, int i10) {
        allocate(bytePointer, i10);
    }
}
