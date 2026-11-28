package com.apple.mediaservices.amskit;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a>\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0086\b¢\u0006\u0004\b\t\u0010\n\u001aI\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0086\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\u000f*\n\u0010\u0011\"\u00020\u00102\u00020\u0010\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "errorMessage", "errorChain", "", "cause", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "userInfo", "Lcom/apple/mediaservices/amskit/AMSException;", "makeException", "(Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amskit/AMSException;", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;", "", "userInfoBuilder", "(Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Loi/l;)Lcom/apple/mediaservices/amskit/AMSException;", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSErrorCategory", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AMSErrorCodeKt {
    public static final AMSException makeException(AMSErrorCode aMSErrorCode, String errorMessage, String errorChain, Throwable th2, AMSAnyMap aMSAnyMap) {
        C19981l.m26525g(aMSErrorCode, "<this>");
        C19981l.m26525g(errorMessage, "errorMessage");
        C19981l.m26525g(errorChain, "errorChain");
        return new AMSException(aMSErrorCode, errorMessage, errorChain, th2, aMSAnyMap);
    }

    public static /* synthetic */ AMSException makeException$default(AMSErrorCode aMSErrorCode, String errorMessage, String str, Throwable th2, AMSAnyMap aMSAnyMap, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "";
        }
        String errorChain = str;
        Throwable th3 = (i10 & 4) != 0 ? null : th2;
        AMSAnyMap aMSAnyMap2 = (i10 & 8) != 0 ? null : aMSAnyMap;
        C19981l.m26525g(aMSErrorCode, "<this>");
        C19981l.m26525g(errorMessage, "errorMessage");
        C19981l.m26525g(errorChain, "errorChain");
        return new AMSException(aMSErrorCode, errorMessage, errorChain, th3, aMSAnyMap2);
    }

    public static final AMSException makeException(AMSErrorCode aMSErrorCode, String errorMessage, String errorChain, Throwable th2, InterfaceC21233l<? super AMSAnyMapBuilder, Unit> userInfoBuilder) {
        C19981l.m26525g(aMSErrorCode, "<this>");
        C19981l.m26525g(errorMessage, "errorMessage");
        C19981l.m26525g(errorChain, "errorChain");
        C19981l.m26525g(userInfoBuilder, "userInfoBuilder");
        AMSAnyMapBuilder aMSAnyMapBuilder = new AMSAnyMapBuilder();
        userInfoBuilder.invoke(aMSAnyMapBuilder);
        return new AMSException(aMSErrorCode, errorMessage, errorChain, th2, aMSAnyMapBuilder.getData());
    }

    public static /* synthetic */ AMSException makeException$default(AMSErrorCode aMSErrorCode, String errorMessage, String str, Throwable th2, InterfaceC21233l userInfoBuilder, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "";
        }
        String errorChain = str;
        if ((i10 & 4) != 0) {
            th2 = null;
        }
        C19981l.m26525g(aMSErrorCode, "<this>");
        C19981l.m26525g(errorMessage, "errorMessage");
        C19981l.m26525g(errorChain, "errorChain");
        C19981l.m26525g(userInfoBuilder, "userInfoBuilder");
        AMSAnyMapBuilder aMSAnyMapBuilder = new AMSAnyMapBuilder();
        userInfoBuilder.invoke(aMSAnyMapBuilder);
        return new AMSException(aMSErrorCode, errorMessage, errorChain, th2, aMSAnyMapBuilder.getData());
    }
}
