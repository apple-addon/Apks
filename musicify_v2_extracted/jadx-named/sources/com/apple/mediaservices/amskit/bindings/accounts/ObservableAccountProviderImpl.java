package com.apple.mediaservices.amskit.bindings.accounts;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Accounts/AccountProvider.hpp"})
@Namespace("::AMSCore")
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0011\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0083 ¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderImpl;", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;", "subject", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;)V", "allocate", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"IObservableAccountProvider"})
public class ObservableAccountProviderImpl extends AccountProviderImpl {
    public ObservableAccountProviderImpl(AccountChangedSubjectImpl subject) {
        C19981l.m26525g(subject, "subject");
        allocate(subject);
    }

    @Name({"::std::make_shared<JavaCPP__0003a_0003aAMSCore_0003a_0003aIObservableAccountProvider>"})
    @SharedPtr
    private final native void allocate(@ByVal @Cast({"", "::std::shared_ptr<AMSCore::IAccountProvider::AccountChangedSubject>"}) @SharedPtr AccountChangedSubjectImpl subject);
}
