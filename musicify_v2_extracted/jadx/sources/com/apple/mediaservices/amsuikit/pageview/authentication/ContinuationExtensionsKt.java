package com.apple.mediaservices.amsuikit.pageview.authentication;

import Nj.InterfaceC1705j;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a'\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\b\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"T", "LNj/j;", "value", "", "resumeIfActive", "(LNj/j;Ljava/lang/Object;)V", "", "exception", "resumeWithExceptionIfActive", "(LNj/j;Ljava/lang/Throwable;)V", "", "TAG", "Ljava/lang/String;", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ContinuationExtensionsKt {
    private static final String TAG = "IdMSAuthenticationTask";

    public static final <T> void resumeIfActive(InterfaceC1705j<? super T> interfaceC1705j, T t9) {
        l.g(interfaceC1705j, "<this>");
        if (interfaceC1705j.isActive()) {
            interfaceC1705j.resumeWith(t9);
        } else {
            Objects.toString(t9);
        }
    }

    public static final <T> void resumeWithExceptionIfActive(InterfaceC1705j<? super T> interfaceC1705j, Throwable exception) {
        l.g(interfaceC1705j, "<this>");
        l.g(exception, "exception");
        if (interfaceC1705j.isActive()) {
            interfaceC1705j.resumeWith(r.a(exception));
        } else {
            exception.toString();
        }
    }
}
