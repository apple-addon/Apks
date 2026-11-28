package com.apple.mediaservices.amsuikit.pageview.authentication;

import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSExceptionKt;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1471t;
import p128Fj.InterfaceC1460i;
import p170I.C2081U0;
import p170I.C2083V0;
import p660gk.AbstractC18808c;
import p660gk.AbstractC18817l;
import p660gk.C18818m;
import p660gk.C18830y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0004\"\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t\"\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSException;", "LFj/i;", "Lgk/y;", "userInfoSequence", "(Lcom/apple/mediaservices/amskit/AMSException;)LFj/i;", "", "httpCodeSequence", "", "TAG", "Ljava/lang/String;", "CONTINUATION_KEY_TOKEN", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UICredentialsAuthenticationTaskKt {
    private static final String CONTINUATION_KEY_TOKEN = "com.apple.gs.ck";
    private static final String TAG = "IdMSAuthenticationTask";

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1460i<Integer> httpCodeSequence(AMSException aMSException) {
        return C1471t.m2517I(userInfoSequence(aMSException), new C2083V0(6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer httpCodeSequence$lambda$2(C18830y userInfo) {
        AbstractC18817l abstractC18817l;
        C19981l.m26525g(userInfo, "userInfo");
        try {
            if (((AbstractC18817l) userInfo.get(AMSException.HTTPResponseCode)) != null && (abstractC18817l = (AbstractC18817l) userInfo.get(AMSException.HTTPResponseCode)) != null) {
                return Integer.valueOf(C18818m.m25066h(C18818m.m25070l(abstractC18817l)));
            }
        } catch (IllegalArgumentException unused) {
        }
        return null;
    }

    private static final InterfaceC1460i<C18830y> userInfoSequence(AMSException aMSException) {
        return C1471t.m2517I(AMSExceptionKt.amsErrorsSequence(aMSException), new C2081U0(7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C18830y userInfoSequence$lambda$1(AMSException aMSException) {
        AMSAnyMap aMSAnyMap;
        String json$default;
        AbstractC18817l abstractC18817lM25054e;
        if (aMSException == null || (aMSAnyMap = aMSException.userInfo) == null || (json$default = AMSAnyMap.toJson$default(aMSAnyMap, null, 1, null)) == null || (abstractC18817lM25054e = AbstractC18808c.f60459d.m25054e(json$default)) == null) {
            return null;
        }
        return C18818m.m25069k(abstractC18817lM25054e);
    }
}
