package com.apple.mediaservices.amskit.bindings;

import Gj.w;
import N5.b0;
import com.apple.android.music.playback.util.PlayerConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"string_view"})
@Namespace("std")
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0019\b\u0013\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0082 J\t\u0010\n\u001a\u00020\u0003H\u0083 J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J\u0006\u0010\u000b\u001a\u00020\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/StringView;", "Lorg/bytedeco/javacpp/Pointer;", "value", "Lorg/bytedeco/javacpp/BytePointer;", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "", "<init>", "(Lorg/bytedeco/javacpp/BytePointer;I)V", "allocate", "", "data", "getData", "", "string", "", "getString", "()Ljava/lang/String;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Name({"string_view"})
public final class StringView extends Pointer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0004*\u00020\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006H\u0080\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/StringView$Companion;", "", "<init>", "()V", "T", "", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/bindings/StringView;", "block", "withStringView$AMSKit_fullRelease", "(Ljava/lang/String;Loi/l;)Ljava/lang/Object;", "withStringView", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final <T> T withStringView$AMSKit_fullRelease(String str, l<? super StringView, ? extends T> block) throws Exception {
            kotlin.jvm.internal.l.g(str, "<this>");
            kotlin.jvm.internal.l.g(block, "block");
            BytePointer bytePointer = new BytePointer(str);
            try {
                StringView stringView = new StringView(bytePointer, str.length(), null);
                try {
                    T tInvoke = block.invoke(stringView);
                    stringView.close();
                    bytePointer.close();
                    return tInvoke;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        b0.b(stringView, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    b0.b(bytePointer, th4);
                    throw th5;
                }
            }
        }

        private Companion() {
        }
    }

    public /* synthetic */ StringView(BytePointer bytePointer, int i10, C5263g c5263g) {
        this(bytePointer, i10);
    }

    private final native void allocate(@Cast({"const char*"}) BytePointer data, int size);

    @Cast({"signed char *"})
    private final native BytePointer data();

    private final native int size();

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
                b0.b(bytePointerData, th2);
                throw th3;
            }
        }
    }

    public final String getString() {
        return w.w(getData());
    }

    @DangerousSharedMemoryApi
    private StringView(BytePointer bytePointer, int i10) {
        allocate(bytePointer, i10);
    }
}
