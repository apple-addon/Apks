package com.apple.mediaservices.amskit.bindings.privacy;

import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdString;
import org.bytedeco.javacpp.annotation.UniquePtr;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Privacy/PrivacyProvider.hpp", "AMSKit/Android/library/src/main/cpp/AndroidPrivacyBundle.hpp"})
@Namespace("::AMSCore")
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0083 J\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0097 ¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyProviderBindings;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "getBundle", "Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;", AMSStableIdentifier.COLUMN_IDENTIFIER, "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"IPrivacyProvider"})
public class IPrivacyProviderBindings extends Pointer {
    public IPrivacyProviderBindings() {
        allocate();
    }

    @Name({"::std::make_shared<JavaCPP__0003a_0003aAMSCore_0003a_0003aIPrivacyProvider>"})
    @SharedPtr
    private final native void allocate();

    @NoException(true)
    @UniquePtr("AMSCore::IPrivacyBundle")
    @Virtual(true)
    @Cast({"", "std::unique_ptr<AMSCore::IPrivacyBundle>"})
    @Const({true, true, true})
    public native IPrivacyBundle getBundle(@ByRef @Const @StdString String identifier);
}
