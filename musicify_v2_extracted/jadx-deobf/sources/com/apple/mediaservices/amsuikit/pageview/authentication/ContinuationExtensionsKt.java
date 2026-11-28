package com.apple.mediaservices.amsuikit.pageview.authentication;

import ai.C8541r;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4107j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a'\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\b\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m26487d2 = {"T", "LNj/j;", "value", "", "resumeIfActive", "(LNj/j;Ljava/lang/Object;)V", "", "exception", "resumeWithExceptionIfActive", "(LNj/j;Ljava/lang/Throwable;)V", "", "TAG", "Ljava/lang/String;", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ContinuationExtensionsKt {
    private static final String TAG = "IdMSAuthenticationTask";

    public static final <T> void resumeIfActive(InterfaceC4107j<? super T> interfaceC4107j, T t9) {
        C19981l.m26525g(interfaceC4107j, "<this>");
        if (interfaceC4107j.isActive()) {
            interfaceC4107j.resumeWith(t9);
        } else {
            Objects.toString(t9);
        }
    }

    public static final <T> void resumeWithExceptionIfActive(InterfaceC4107j<? super T> interfaceC4107j, Throwable exception) {
        C19981l.m26525g(interfaceC4107j, "<this>");
        C19981l.m26525g(exception, "exception");
        if (interfaceC4107j.isActive()) {
            interfaceC4107j.resumeWith(C8541r.m11033a(exception));
        } else {
            exception.toString();
        }
    }
}
