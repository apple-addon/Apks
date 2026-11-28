package com.apple.mediaservices.amskit.network;

import ai.C8537n;
import ai.C8538o;
import ai.C8541r;
import ai.InterfaceC8527d;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bag.BagImpl;
import com.apple.mediaservices.amskit.bindings.BundleInfoWrapper;
import com.apple.mediaservices.amskit.bindings.Chrono;
import com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings;
import com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestTaskOptionsBuilder;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.dialoghandling.DialogRequest;
import com.apple.mediaservices.amskit.dialoghandling.DialogResult;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p078Dc.C0844a;
import p149Gj.C1710a;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;
import p279N5.C3874b0;
import p292Nj.C4050F;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0004\u0010\u0011\u0012\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0087@¢\u0006\u0002\u0010\rJ,\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0087@¢\u0006\u0002\u0010\r¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "encodeResult", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;", "option", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performForResult", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;", "OptionsBuilder", "Options", "Result", "IHandler", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ExecuteHTTPRequestTask {
    public static final ExecuteHTTPRequestTask INSTANCE = new ExecuteHTTPRequestTask();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0096@¢\u0006\u0002\u0010\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$IHandler;", "", "handleDialog", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "request", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleOpenUrl", "", "url", "Ljava/net/URL;", "(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public interface IHandler {
        static /* synthetic */ Object handleDialog$suspendImpl(IHandler iHandler, DialogRequest dialogRequest, Continuation<? super Expected<DialogResult>> continuation) {
            return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.notSupported, AMSException.Category.Generic, "This handler doesn't support dialogs.", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
        }

        static /* synthetic */ Object handleOpenUrl$suspendImpl(IHandler iHandler, URL url, Continuation<? super Expected<Unit>> continuation) {
            return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.noProvider, AMSException.Category.Dialog, "No IOpenURLProvider found, unable to handle a deep link. deepLink = " + url, (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
        }

        default Object handleDialog(DialogRequest dialogRequest, Continuation<? super Expected<DialogResult>> continuation) {
            return handleDialog$suspendImpl(this, dialogRequest, continuation);
        }

        default Object handleOpenUrl(URL url, Continuation<? super Expected<Unit>> continuation) {
            return handleOpenUrl$suspendImpl(this, url, continuation);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0011\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0019\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0010R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010!\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b \u0010\u0010¨\u0006#"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;", "", "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;", "native", "LNj/G;", "handlerCoroutineScope", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;LNj/G;)V", "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;", "getNative$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;", "LNj/G;", "getHandlerCoroutineScope$AMSKit_fullRelease", "()LNj/G;", "", "getCanPersistAccountHeaders", "()Z", "canPersistAccountHeaders", "", "getGrandSlamTokenIdentifier", "()Ljava/lang/String;", "grandSlamTokenIdentifier", "", "getMaxRetryCount", "()B", "maxRetryCount", "getSendLoadURLMetrics", "sendLoadURLMetrics", "LHj/a;", "getTimeout-FghU774", "()LHj/a;", "timeout", "getUrlKnownToBeTrusted", "urlKnownToBeTrusted", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Options {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final InterfaceC4052G handlerCoroutineScope;
        private final ExecuteHTTPRequestBindings.Options native;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0086\bø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;", "", "cb", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;", "build", "(Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Loi/l;)Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public static /* synthetic */ Options build$default(Companion companion, Bag bag, AndroidBundleInfo bundleInfo, InterfaceC21233l cb2, int i10, Object obj) {
                if ((i10 & 4) != 0) {
                    cb2 = new InterfaceC21233l<OptionsBuilder, Unit>() { // from class: com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Options$Companion$build$1
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(ExecuteHTTPRequestTask.OptionsBuilder optionsBuilder) {
                            C19981l.m26525g(optionsBuilder, "<this>");
                        }

                        @Override // p803oi.InterfaceC21233l
                        public /* bridge */ /* synthetic */ Unit invoke(ExecuteHTTPRequestTask.OptionsBuilder optionsBuilder) {
                            invoke2(optionsBuilder);
                            return Unit.f64582a;
                        }
                    };
                }
                C19981l.m26525g(bag, "bag");
                C19981l.m26525g(bundleInfo, "bundleInfo");
                C19981l.m26525g(cb2, "cb");
                OptionsBuilder optionsBuilder = new OptionsBuilder(bag, bundleInfo);
                cb2.invoke(optionsBuilder);
                return optionsBuilder.build();
            }

            public final Options build(Bag bag, AndroidBundleInfo bundleInfo, InterfaceC21233l<? super OptionsBuilder, Unit> cb2) {
                C19981l.m26525g(bag, "bag");
                C19981l.m26525g(bundleInfo, "bundleInfo");
                C19981l.m26525g(cb2, "cb");
                OptionsBuilder optionsBuilder = new OptionsBuilder(bag, bundleInfo);
                cb2.invoke(optionsBuilder);
                return optionsBuilder.build();
            }

            private Companion() {
            }
        }

        public Options(ExecuteHTTPRequestBindings.Options options, InterfaceC4052G handlerCoroutineScope) {
            C19981l.m26525g(options, "native");
            C19981l.m26525g(handlerCoroutineScope, "handlerCoroutineScope");
            this.native = options;
            this.handlerCoroutineScope = handlerCoroutineScope;
        }

        public final boolean getCanPersistAccountHeaders() {
            return this.native.getCanPersistAccountHeaders();
        }

        public final String getGrandSlamTokenIdentifier() {
            return this.native.getGrandSlamTokenIdentifier();
        }

        /* JADX INFO: renamed from: getHandlerCoroutineScope$AMSKit_fullRelease, reason: from getter */
        public final InterfaceC4052G getHandlerCoroutineScope() {
            return this.handlerCoroutineScope;
        }

        public final byte getMaxRetryCount() {
            return (byte) this.native.getMaxRetryCount();
        }

        /* JADX INFO: renamed from: getNative$AMSKit_fullRelease, reason: from getter */
        public final ExecuteHTTPRequestBindings.Options getNative() {
            return this.native;
        }

        public final boolean getSendLoadURLMetrics() {
            return this.native.getSendLoadURLMetrics();
        }

        /* JADX INFO: renamed from: getTimeout-FghU774, reason: not valid java name */
        public final C2035a m32578getTimeoutFghU774() {
            Chrono.Milliseconds timeout = this.native.getTimeout();
            if (timeout == null) {
                return null;
            }
            long jCount = timeout.count();
            int i10 = C2035a.f6615d;
            return new C2035a(C1710a.m2908v(jCount, EnumC2037c.MILLISECONDS));
        }

        public final boolean getUrlKnownToBeTrusted() {
            return this.native.getURLKnownToBeTrusted();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;", "", "result", "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;)V", "httpResponse", "Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "getHttpResponse", "()Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getAccount", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Result {
        private final MediaAccount account;
        private final HTTPResponse httpResponse;

        public Result(ExecuteHTTPRequestBindings.Result result) {
            C19981l.m26525g(result, "result");
            this.httpResponse = new HTTPResponse(result.getResponse());
            MediaAccountAdaptor account = result.getAccount();
            this.account = account != null ? new MediaAccount(account) : null;
        }

        public final MediaAccount getAccount() {
            return this.account;
        }

        public final HTTPResponse getHttpResponse() {
            return this.httpResponse;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$perform$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask", m24904f = "ExecuteHTTPRequestTask.kt", m24905l = {172}, m24906m = "perform")
    public static final class C158771 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C158771(Continuation<? super C158771> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExecuteHTTPRequestTask.this.perform(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask", m24904f = "ExecuteHTTPRequestTask.kt", m24905l = {C13449BR.isFloatingSearchBarHidden}, m24906m = "performForResult")
    public static final class C158791 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C158791(Continuation<? super C158791> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExecuteHTTPRequestTask.this.performForResult(null, null, null, this);
        }
    }

    private ExecuteHTTPRequestTask() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HTTPResponse perform$lambda$0(Result it) {
        C19981l.m26525g(it, "it");
        return it.getHttpResponse();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object perform(AMSKit aMSKit, EncodeHTTPRequestTask.Result result, Options options, Continuation<? super Expected<HTTPResponse>> continuation) {
        C158771 c158771;
        if (continuation instanceof C158771) {
            c158771 = (C158771) continuation;
            int i10 = c158771.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c158771.label = i10 - Integer.MIN_VALUE;
            } else {
                c158771 = new C158771(continuation);
            }
        } else {
            c158771 = new C158771(continuation);
        }
        Object objPerformForResult = c158771.result;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c158771.label;
        if (i11 == 0) {
            C8541r.m11034b(objPerformForResult);
            c158771.label = 1;
            objPerformForResult = performForResult(aMSKit, result, options, c158771);
            if (objPerformForResult == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objPerformForResult);
        }
        return ExpectedKt.map((Expected) objPerformForResult, new C0844a(8));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object performForResult(AMSKit aMSKit, EncodeHTTPRequestTask.Result result, Options options, Continuation<? super Expected<Result>> continuation) {
        C158791 c158791;
        if (continuation instanceof C158791) {
            c158791 = (C158791) continuation;
            int i10 = c158791.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c158791.label = i10 - Integer.MIN_VALUE;
            } else {
                c158791 = new C158791(continuation);
            }
        } else {
            c158791 = new C158791(continuation);
        }
        Object objM6146e = c158791.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c158791.label;
        if (i11 == 0) {
            C8541r.m11034b(objM6146e);
            C15878x52845488 c15878x52845488 = new C15878x52845488(null, aMSKit, result, options, options);
            c158791.label = 1;
            objM6146e = C4054H.m6146e(c15878x52845488, c158791);
            if (objM6146e == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM6146e);
        }
        Expected expected = (Expected) objM6146e;
        if (!(expected instanceof Expected.Success)) {
            if (!(expected instanceof Expected.Failure)) {
                throw new C8537n();
            }
            return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
        }
        AutoCloseable autoCloseable = (AutoCloseable) ((Expected.Success) expected).getValue();
        try {
            ExecuteHTTPRequestBindings.Result result2 = (ExecuteHTTPRequestBindings.Result) autoCloseable;
            Expected.Companion companion = Expected.INSTANCE;
            C19981l.m26522d(result2);
            Expected expectedSuccess = companion.success(new Result(result2));
            C3874b0.m5957b(autoCloseable, null);
            return expectedSuccess;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(autoCloseable, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR$\u0010&\u001a\u00020 2\u0006\u0010!\u001a\u00020 8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00068G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u00100\u001a\u00020+2\u0006\u0010!\u001a\u00020+8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u00106\u001a\u0004\u0018\u0001012\b\u0010!\u001a\u0004\u0018\u0001018G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010<\u001a\u0002072\u0006\u0010!\u001a\u0002078G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R$\u0010?\u001a\u00020+2\u0006\u0010!\u001a\u00020+8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b=\u0010-\"\u0004\b>\u0010/R$\u0010E\u001a\u00020@2\u0006\u0010!\u001a\u00020@8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010H\u001a\u00020+2\u0006\u0010!\u001a\u00020+8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bF\u0010-\"\u0004\bG\u0010/¨\u0006I"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;", "", "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestTaskOptionsBuilder;", "native", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestTaskOptionsBuilder;)V", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "androidBundleInfo", "(Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;", "build", "()Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$IHandler;", "handler", "", "withHandler", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$IHandler;)V", "Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;", "withHandler$AMSKit_fullRelease", "(Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;)V", "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestTaskOptionsBuilder;", "getNative$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestTaskOptionsBuilder;", "LNj/G;", "handlerCoroutineScope", "LNj/G;", "getHandlerCoroutineScope$AMSKit_fullRelease", "()LNj/G;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "value", "getAdditionalLoadUrlMetrics", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "setAdditionalLoadUrlMetrics", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "additionalLoadUrlMetrics", "getBag", "()Lcom/apple/mediaservices/amskit/bag/Bag;", "setBag", "(Lcom/apple/mediaservices/amskit/bag/Bag;)V", "", "getCanPersistAccountHeaders", "()Z", "setCanPersistAccountHeaders", "(Z)V", "canPersistAccountHeaders", "", "getGrandSlamTokenIdentifier", "()Ljava/lang/String;", "setGrandSlamTokenIdentifier", "(Ljava/lang/String;)V", "grandSlamTokenIdentifier", "", "getMaxRetryCount", "()B", "setMaxRetryCount", "(B)V", "maxRetryCount", "getSendLoadURLMetrics", "setSendLoadURLMetrics", "sendLoadURLMetrics", "LHj/a;", "getTimeout-UwyO8pc", "()J", "setTimeout-LRDsOJo", "(J)V", "timeout", "getUrlKnownToBeTrusted", "setUrlKnownToBeTrusted", "urlKnownToBeTrusted", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class OptionsBuilder {
        private final InterfaceC4052G handlerCoroutineScope;
        private final ExecuteHTTPRequestTaskOptionsBuilder native;

        public OptionsBuilder(ExecuteHTTPRequestTaskOptionsBuilder executeHTTPRequestTaskOptionsBuilder) {
            C19981l.m26525g(executeHTTPRequestTaskOptionsBuilder, "native");
            this.native = executeHTTPRequestTaskOptionsBuilder;
            C7858c c7858c = C4087Y.f13770a;
            this.handlerCoroutineScope = C4054H.m6142a(ExecutorC7857b.f26834b.plus(new C4050F("ExecuteHTTPRequestTask")));
        }

        public final Options build() {
            ExecuteHTTPRequestBindings.Options optionsBuild = this.native.build();
            C19981l.m26524f(optionsBuild, "build(...)");
            return new Options(optionsBuild, this.handlerCoroutineScope);
        }

        @InterfaceC8527d
        public final AMSAnyMap getAdditionalLoadUrlMetrics() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final Bag getBag() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final boolean getCanPersistAccountHeaders() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final String getGrandSlamTokenIdentifier() {
            throw new C8538o();
        }

        /* JADX INFO: renamed from: getHandlerCoroutineScope$AMSKit_fullRelease, reason: from getter */
        public final InterfaceC4052G getHandlerCoroutineScope() {
            return this.handlerCoroutineScope;
        }

        @InterfaceC8527d
        public final byte getMaxRetryCount() {
            throw new C8538o();
        }

        /* JADX INFO: renamed from: getNative$AMSKit_fullRelease, reason: from getter */
        public final ExecuteHTTPRequestTaskOptionsBuilder getNative() {
            return this.native;
        }

        @InterfaceC8527d
        public final boolean getSendLoadURLMetrics() {
            throw new C8538o();
        }

        @InterfaceC8527d
        /* JADX INFO: renamed from: getTimeout-UwyO8pc, reason: not valid java name */
        public final long m32579getTimeoutUwyO8pc() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final boolean getUrlKnownToBeTrusted() {
            throw new C8538o();
        }

        public final void setAdditionalLoadUrlMetrics(AMSAnyMap value) {
            C19981l.m26525g(value, "value");
            this.native.withAdditionalLoadUrlMetrics(value.getInternal());
        }

        public final void setBag(Bag value) {
            C19981l.m26525g(value, "value");
            this.native.withBag(((BagImpl) value).getBag());
        }

        public final void setCanPersistAccountHeaders(boolean z10) {
            this.native.withCanPersistAccountHeaders(z10);
        }

        public final void setGrandSlamTokenIdentifier(String str) {
            this.native.withGrandSlamTokenIdentifier(str);
        }

        public final void setMaxRetryCount(byte b10) {
            this.native.withMaxRetryCount(b10);
        }

        public final void setSendLoadURLMetrics(boolean z10) {
            this.native.withSendLoadURLMetrics(z10);
        }

        /* JADX INFO: renamed from: setTimeout-LRDsOJo, reason: not valid java name */
        public final void m32580setTimeoutLRDsOJo(long j10) {
            this.native.withTimeout(new Chrono.Milliseconds(C2035a.m3373n(j10)));
        }

        public final void setUrlKnownToBeTrusted(boolean z10) {
            this.native.withURLKnownToBeTrusted(z10);
        }

        public final void withHandler(AMSKit amsKit, IHandler handler) {
            C19981l.m26525g(amsKit, "amsKit");
            C19981l.m26525g(handler, "handler");
            IHandlerAdaptor iHandlerAdaptorWrap = IHandlerAdaptorKt.wrap(handler, amsKit, this.handlerCoroutineScope);
            try {
                this.native.withHandler(iHandlerAdaptorWrap);
                C3874b0.m5957b(iHandlerAdaptorWrap, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C3874b0.m5957b(iHandlerAdaptorWrap, th2);
                    throw th3;
                }
            }
        }

        public final void withHandler$AMSKit_fullRelease(IHandlerAdaptor handler) {
            C19981l.m26525g(handler, "handler");
            this.native.withHandler(handler);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public OptionsBuilder(Bag bag, AndroidBundleInfo androidBundleInfo) {
            this(new ExecuteHTTPRequestTaskOptionsBuilder(((BagImpl) bag).getBag(), BundleInfoWrapper.INSTANCE.invoke(androidBundleInfo)));
            C19981l.m26525g(bag, "bag");
            C19981l.m26525g(androidBundleInfo, "androidBundleInfo");
        }
    }
}
