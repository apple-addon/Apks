package com.apple.mediaservices.amskit.datastorage;

import ai.C8549z;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.Chrono;
import com.apple.mediaservices.amskit.bindings.DataBufferView;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import java.lang.ref.Reference;
import java.nio.ByteBuffer;
import java.util.EnumSet;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.BytePointer;
import p034Bc.C0348a;
import p169Hj.C2035a;
import p279N5.C3874b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 &2\u00020\u0001:\u0001&B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006B\u0013\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\u0004\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\r¢\u0006\u0004\b\u0004\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u000f¢\u0006\u0004\b\u0004\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u0011¢\u0006\u0004\b\u0004\u0010\u0012B\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u0013¢\u0006\u0004\b\u0004\u0010\u0014B\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u0015¢\u0006\u0004\b\u0004\u0010\u0016B\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u0017¢\u0006\u0004\b\u0004\u0010\u0018B\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u0019¢\u0006\u0004\b\u0004\u0010\u001aJ\u0018\u0010\u001d\u001a\u00020\u000b2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0007J\b\u0010!\u001a\u00020\u000bH\u0016J\u0013\u0010\"\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010$\u001a\u00020%H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006'"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "", "internal", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;", "<init>", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;)V", "()V", "nothing", "", "(Ljava/lang/Void;)V", "value", "", "(Ljava/lang/String;)V", "", "(J)V", "", "(D)V", "", "(Z)V", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;)V", "", "([B)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;", "toJson", "option", "Ljava/util/EnumSet;", "Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;", "toString", "equals", "other", "hashCode", "", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AMSAny {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AMSAnyImpl internal;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0012H\u0086\u0002¢\u0006\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAny$Companion;", "", "<init>", "()V", "", "json", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "fromJson", "(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;", "string", "fromString", "(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "Lai/z;", "value", "invoke-VKZWuLQ", "(J)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "invoke", "LHj/a;", "invoke-LRDsOJo", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final Expected<AMSAny> fromJson(String json) {
            C19981l.m26525g(json, "json");
            return ExpectedKt.map(AMSAnyImpl.INSTANCE.decode(json).toExpected(), new C0348a(0));
        }

        public final AMSAny fromString(String string) {
            C19981l.m26525g(string, "string");
            return new AMSAny(AMSAnyImpl.INSTANCE.fromString(string));
        }

        /* JADX INFO: renamed from: invoke-LRDsOJo, reason: not valid java name */
        public final AMSAny m32514invokeLRDsOJo(long value) {
            return new AMSAny(new Chrono.TimePoint(value, null));
        }

        /* JADX INFO: renamed from: invoke-VKZWuLQ, reason: not valid java name */
        public final AMSAny m32515invokeVKZWuLQ(long value) {
            return AMSAnyImpl.INSTANCE.fromULong(value).wrap();
        }

        private Companion() {
        }
    }

    public AMSAny(AMSAnyImpl internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String toJson$default(AMSAny aMSAny, EnumSet enumSet, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            enumSet = EnumSet.of(EncodeOptions.None);
        }
        return aMSAny.toJson(enumSet);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (other instanceof Long) {
            return this.internal.isEqualTo(((Number) other).longValue());
        }
        if (other instanceof C8549z) {
            return this.internal.isEqualToULong(((C8549z) other).f29544a);
        }
        if (other instanceof Double) {
            return this.internal.isEqualTo(((Number) other).doubleValue());
        }
        if (other instanceof Boolean) {
            return this.internal.isEqualTo(((Boolean) other).booleanValue());
        }
        if (other instanceof Chrono.TimePoint) {
            return this.internal.isEqualTo((Chrono.TimePoint) other);
        }
        C19976g c19976g = null;
        if (other instanceof C2035a) {
            return this.internal.isEqualTo(new Chrono.TimePoint(((C2035a) other).f6616a, c19976g));
        }
        if (other instanceof String) {
            return this.internal.isEqualTo((String) other);
        }
        if (other instanceof AMSAnyMap) {
            return this.internal.isEqualTo(((AMSAnyMap) other).getInternal());
        }
        if (other instanceof AMSAnyVector) {
            return this.internal.isEqualTo(((AMSAnyVector) other).getInternal());
        }
        if (other instanceof AMSAny) {
            return this.internal.isEqualTo(((AMSAny) other).internal);
        }
        if (other instanceof AMSAnyImpl) {
            return this.internal.isEqualTo((AMSAnyImpl) other);
        }
        if (!(other instanceof byte[])) {
            return false;
        }
        DataBufferView.Companion companion = DataBufferView.INSTANCE;
        byte[] bArr = (byte[]) other;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        try {
            BytePointer bytePointer = new BytePointer(byteBufferWrap);
            try {
                DataBufferView dataBufferView = new DataBufferView(bytePointer, bArr.length, c19976g);
                try {
                    boolean zIsEqualTo = this.internal.isEqualTo(dataBufferView);
                    dataBufferView.close();
                    bytePointer.close();
                    Reference.reachabilityFence(bArr);
                    Reference.reachabilityFence(byteBufferWrap);
                    return zIsEqualTo;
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

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final AMSAnyImpl getInternal() {
        return this.internal;
    }

    public int hashCode() {
        return AMSAnyImpl.INSTANCE.hash(this.internal);
    }

    public final String toJson(EnumSet<EncodeOptions> option) {
        C19981l.m26525g(option, "option");
        return AppleMediaServicesCore.encode(this.internal, EncodeOptionsKt.toByte(option)).intoString();
    }

    public String toString() {
        return this.internal.toString();
    }

    public AMSAny() {
        this(new AMSAnyImpl());
    }

    public AMSAny(Void r10) {
        this(new AMSAnyImpl());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AMSAny(String value) {
        this(AMSAnyImpl.INSTANCE.fromString(value));
        C19981l.m26525g(value, "value");
    }

    public AMSAny(long j10) {
        this(new AMSAnyImpl(j10));
    }

    public AMSAny(double d10) {
        this(new AMSAnyImpl(d10));
    }

    public AMSAny(boolean z10) {
        this(new AMSAnyImpl(z10));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AMSAny(Chrono.TimePoint value) {
        this(new AMSAnyImpl(value));
        C19981l.m26525g(value, "value");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AMSAny(AMSAnyMap value) {
        this(new AMSAnyImpl(value.getInternal()));
        C19981l.m26525g(value, "value");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AMSAny(AMSAnyVector value) {
        this(new AMSAnyImpl(value.getInternal()));
        C19981l.m26525g(value, "value");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AMSAny(byte[] value) {
        this(AMSAnyImpl.INSTANCE.fromDataBuffer(value, value.length));
        C19981l.m26525g(value, "value");
    }
}
