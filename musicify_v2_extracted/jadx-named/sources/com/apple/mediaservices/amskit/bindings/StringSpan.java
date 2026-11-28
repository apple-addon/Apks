package com.apple.mediaservices.amskit.bindings;

import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.playback.util.PlayerConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"std::span<const std::string_view>"})
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0011\b\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\u00032\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0083 J\t\u0010\n\u001a\u00020\fH\u0096 J\u0013\u0010\r\u001a\u00020\u00032\b\b\u0001\u0010\u000e\u001a\u00020\fH\u0097 ¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/StringSpan;", "Lorg/bytedeco/javacpp/Pointer;", "Lcom/apple/mediaservices/amskit/bindings/INativeVector;", "Lcom/apple/mediaservices/amskit/bindings/StringView;", "vec", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/StringView;)V", "allocate", "", LookupType.ITEM, PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "", "", "at", "i", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Properties(inherit = {NativeLibraryConfig.class})
public final class StringSpan extends Pointer implements INativeVector<StringView> {
    @DangerousSharedMemoryApi
    public StringSpan(StringView vec) {
        C19981l.m26525g(vec, "vec");
        allocate(vec, 1);
    }

    private final native void allocate(@ByPtr StringView item, @ByVal int size);

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.INativeVector
    @ByVal
    @Name({"operator[]"})
    /* JADX INFO: renamed from: at */
    public native StringView mo19695at(@Cast({"size_t"}) long i10);

    @Override // com.apple.mediaservices.amskit.bindings.INativeVector
    public native long size();
}
