package com.apple.mediaservices.amskit.bindings.privacy;

import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;
import org.bytedeco.javacpp.annotation.UniquePtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Privacy/PrivacyBundle.hpp", "AMSKit/Android/library/src/main/cpp/AndroidPrivacyBundle.hpp"})
@Namespace("::AMSCore")
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\bH\u0083 ¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;", "Lorg/bytedeco/javacpp/Pointer;", "", AMSStableIdentifier.COLUMN_IDENTIFIER, "Lai/z;", "version", "<init>", "(Ljava/lang/String;JLkotlin/jvm/internal/g;)V", "", "", "allocate", "(Ljava/lang/String;J)V", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class IPrivacyBundle extends Pointer {
    public /* synthetic */ IPrivacyBundle(String str, long j10, C19976g c19976g) {
        this(str, j10);
    }

    @Name({"::std::make_unique<AMSCore::AndroidPrivacyBundle>"})
    @UniquePtr
    private final native void allocate(@ByVal @StdString String identifier, long version);

    private IPrivacyBundle(String identifier, long j10) {
        C19981l.m26525g(identifier, "identifier");
        allocate(identifier, j10);
    }
}
