package com.apple.mediaservices.amsuikit.pageview.authentication;

import Fj.i;
import Fj.t;
import I.U0;
import I.V0;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSExceptionKt;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import gk.AbstractC5005c;
import gk.l;
import gk.m;
import gk.y;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0004\"\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t\"\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSException;", "LFj/i;", "Lgk/y;", "userInfoSequence", "(Lcom/apple/mediaservices/amskit/AMSException;)LFj/i;", "", "httpCodeSequence", "", "TAG", "Ljava/lang/String;", "CONTINUATION_KEY_TOKEN", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UICredentialsAuthenticationTaskKt {
    private static final String CONTINUATION_KEY_TOKEN = "com.apple.gs.ck";
    private static final String TAG = "IdMSAuthenticationTask";

    /* JADX INFO: Access modifiers changed from: private */
    public static final i<Integer> httpCodeSequence(AMSException aMSException) {
        return t.I(userInfoSequence(aMSException), new V0(6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer httpCodeSequence$lambda$2(y userInfo) {
        l lVar;
        kotlin.jvm.internal.l.g(userInfo, "userInfo");
        try {
            if (((l) userInfo.get(AMSException.HTTPResponseCode)) != null && (lVar = (l) userInfo.get(AMSException.HTTPResponseCode)) != null) {
                return Integer.valueOf(m.h(m.l(lVar)));
            }
        } catch (IllegalArgumentException unused) {
        }
        return null;
    }

    private static final i<y> userInfoSequence(AMSException aMSException) {
        return t.I(AMSExceptionKt.amsErrorsSequence(aMSException), new U0(7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y userInfoSequence$lambda$1(AMSException aMSException) {
        AMSAnyMap aMSAnyMap;
        String json$default;
        l lVarE;
        if (aMSException == null || (aMSAnyMap = aMSException.userInfo) == null || (json$default = AMSAnyMap.toJson$default(aMSAnyMap, null, 1, null)) == null || (lVarE = AbstractC5005c.f58899d.e(json$default)) == null) {
            return null;
        }
        return m.k(lVarE);
    }
}
