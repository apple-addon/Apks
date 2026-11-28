package com.apple.mediaservices.amskit.bindings;

import com.apple.android.music.playback.util.PlayerConstants;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;
import p279N5.C3874b0;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Data Storage/Any.hpp", "AMSKit/Android/library/src/main/cpp/StringUtils.hpp"})
@Namespace("AMSCore")
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\t\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u000b\u0010\u0006J\"\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0082 ¢\u0006\u0004\b\u000b\u0010\u0010J\u0010\u0010\u000b\u001a\u00020\nH\u0082 ¢\u0006\u0004\b\u000b\u0010\u0003J\u0010\u0010\r\u001a\u00020\u0011H\u0083 ¢\u0006\u0004\b\r\u0010\u0012J\u0010\u0010\u000f\u001a\u00020\u000eH\u0082 ¢\u0006\u0004\b\u000f\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001c\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00028\u00000\u0019H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/DataBuffer;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "", "value", "(Ljava/lang/String;)V", "", "([B)V", "str", "", "allocate", "Ljava/nio/ByteBuffer;", "data", "", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "(Ljava/nio/ByteBuffer;I)V", "Lorg/bytedeco/javacpp/BytePointer;", "()Lorg/bytedeco/javacpp/BytePointer;", "()I", "intoString", "()Ljava/lang/String;", "getData", "()[B", "T", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;", "cb", "asDataBufferView", "(Loi/l;)Ljava/lang/Object;", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"DataBuffer"})
public final class DataBuffer extends Pointer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0083 ¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/DataBuffer$Companion;", "", "<init>", "()V", "dataBufferToString", "", "dataBuffer", "Lcom/apple/mediaservices/amskit/bindings/DataBuffer;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Namespace("::AMSCore")
        @StdString
        public final String dataBufferToString(@ByRef(true) DataBuffer dataBuffer) {
            return DataBuffer.dataBufferToString(dataBuffer);
        }

        private Companion() {
        }
    }

    public DataBuffer() {
        allocate();
    }

    private final native void allocate();

    private final native void allocate(@ByVal @StdString String str);

    private final native void allocate(@Cast({"const char*"}) ByteBuffer data, int size);

    @Cast({"signed char *"})
    private final native BytePointer data();

    /* JADX INFO: Access modifiers changed from: private */
    @Namespace("::AMSCore")
    @StdString
    public static final native String dataBufferToString(@ByRef(true) DataBuffer dataBuffer);

    private final native int size();

    public final <T> T asDataBufferView(InterfaceC21233l<? super DataBufferView, ? extends T> cb2) throws Exception {
        C19981l.m26525g(cb2, "cb");
        DataBufferView dataBufferView = new DataBufferView(this);
        try {
            T tInvoke = cb2.invoke(dataBufferView);
            dataBufferView.close();
            return tInvoke;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(dataBufferView, th2);
                throw th3;
            }
        }
    }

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

    public final String intoString() {
        return INSTANCE.dataBufferToString(this);
    }

    public DataBuffer(String value) {
        C19981l.m26525g(value, "value");
        allocate(value);
    }

    public DataBuffer(byte[] value) {
        C19981l.m26525g(value, "value");
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(value);
        C19981l.m26524f(byteBufferWrap, "wrap(...)");
        allocate(byteBufferWrap, value.length);
    }
}
