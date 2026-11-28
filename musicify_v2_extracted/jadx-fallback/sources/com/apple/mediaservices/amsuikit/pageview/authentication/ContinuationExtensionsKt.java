package com.apple.mediaservices.amsuikit.pageview.authentication;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a'\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\b\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"T", "LNj/j;", "value", "", "resumeIfActive", "(LNj/j;Ljava/lang/Object;)V", "", "exception", "resumeWithExceptionIfActive", "(LNj/j;Ljava/lang/Throwable;)V", "", "TAG", "Ljava/lang/String;", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ContinuationExtensionsKt {
    private static final java.lang.String TAG = "IdMSAuthenticationTask";

    public static final <T> void resumeIfActive(Nj.InterfaceC1705j<? super T> r1, T r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1.isActive()
            if (r0 == 0) goto Lf
            r1.resumeWith(r2)
            return
        Lf:
            java.util.Objects.toString(r2)
            return
    }

    public static final <T> void resumeWithExceptionIfActive(Nj.InterfaceC1705j<? super T> r1, java.lang.Throwable r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "exception"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1.isActive()
            if (r0 == 0) goto L18
            ai.q$a r2 = p020ai.r.a(r2)
            r1.resumeWith(r2)
            return
        L18:
            r2.toString()
            return
    }
}
