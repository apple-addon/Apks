package com.apple.mediaservices.amsfacade;

import ai.InterfaceC8527d;
import android.content.Context;
import android.os.Bundle;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001'B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0006\u001a\u00020\u0005H§@¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0007H¦@¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\fH¦@¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fH¦@¢\u0006\u0004\b\u0010\u0010\u000bJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\fH¦@¢\u0006\u0004\b\u0011\u0010\u000bJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\fH¦@¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u0013\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u0014\u0010\u000bJ\u000f\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0016\u0010\u0004JJ\u0010\"\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0014\u0010\u001f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0004\u0012\u00020\u00150\u001dH @¢\u0006\u0004\b \u0010!R&\u0010&\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150#\u0012\u0004\u0012\u00020\u00150\u001d8 X \u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006("}, m26487d2 = {"Lcom/apple/mediaservices/amsfacade/AmsApi;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "<init>", "()V", "Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;", "authType", "Lcom/apple/mediaservices/amsfacade/ErrorCode;", "signIn", "(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signOut", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "loginToICloud", "acceptPrivacy", "", "needsPrivacyAcceptance", "getMetricsClientId", "getMediaToken", "performHeartBeat", "performBootstrapAuthenticateTask", "", "reset", "Landroid/content/Context;", "context", "LNj/G;", "scope", "Landroid/os/Bundle;", "signInBundle", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "onPageViewState", "performUISignIn$app_fuseRelease", "(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performUISignIn", "Lkotlin/Function0;", "getPageViewWrapper$app_fuseRelease", "()Loi/q;", "pageViewWrapper", "AuthType", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class AmsApi implements AutoCloseable {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m26487d2 = {"Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;", "", "<init>", "(Ljava/lang/String;I)V", "Silent", "SilentPreferred", "Interactive", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum AuthType {
        Silent,
        SilentPreferred,
        Interactive;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        public static InterfaceC18961a<AuthType> getEntries() {
            return $ENTRIES;
        }
    }

    public static /* synthetic */ Object performUISignIn$app_fuseRelease$default(AmsApi amsApi, Context context, InterfaceC4052G interfaceC4052G, AuthType authType, Bundle bundle, InterfaceC21233l interfaceC21233l, Continuation continuation, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: performUISignIn");
        }
        if ((i10 & 8) != 0) {
            bundle = null;
        }
        return amsApi.performUISignIn$app_fuseRelease(context, interfaceC4052G, authType, bundle, interfaceC21233l, continuation);
    }

    public static /* synthetic */ Object signIn$default(AmsApi amsApi, AuthType authType, Continuation continuation, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: signIn");
        }
        if ((i10 & 1) != 0) {
            authType = AuthType.Interactive;
        }
        return amsApi.signIn(authType, continuation);
    }

    public abstract Object acceptPrivacy(Continuation<? super ErrorCode> continuation);

    public abstract Object getMediaToken(Continuation<? super String> continuation);

    public abstract Object getMetricsClientId(Continuation<? super String> continuation);

    public abstract InterfaceC21238q<InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit>, InterfaceC25604n, Integer, Unit> getPageViewWrapper$app_fuseRelease();

    public abstract Object loginToICloud(Continuation<? super String> continuation);

    public abstract Object needsPrivacyAcceptance(Continuation<? super Boolean> continuation);

    public abstract Object performBootstrapAuthenticateTask(Continuation<? super ErrorCode> continuation);

    public abstract Object performHeartBeat(Continuation<? super ErrorCode> continuation);

    public abstract Object performUISignIn$app_fuseRelease(Context context, InterfaceC4052G interfaceC4052G, AuthType authType, Bundle bundle, InterfaceC21233l<? super PageViewState, Unit> interfaceC21233l, Continuation<? super ErrorCode> continuation);

    public abstract void reset();

    @InterfaceC8527d
    public abstract Object signIn(AuthType authType, Continuation<? super ErrorCode> continuation);

    public abstract Object signOut(Continuation<? super ErrorCode> continuation);
}
