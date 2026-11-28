package com.apple.mediaservices.amskit.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0004\u0010\u0011\u0012\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0087@¢\u0006\u0002\u0010\rJ,\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0087@¢\u0006\u0002\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "encodeResult", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;", "option", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performForResult", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;", "OptionsBuilder", "Options", "Result", "IHandler", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExecuteHTTPRequestTask {
    public static final com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0096@¢\u0006\u0002\u0010\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$IHandler;", "", "handleDialog", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "request", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleOpenUrl", "", "url", "Ljava/net/URL;", "(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface IHandler {
        static /* synthetic */ java.lang.Object handleDialog$suspendImpl(com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.IHandler r9, com.apple.mediaservices.amskit.dialoghandling.DialogRequest r10, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.dialoghandling.DialogResult>> r11) {
                com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.notSupported
                com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Generic
                r7 = 56
                r8 = 0
                java.lang.String r3 = "This handler doesn't support dialogs."
                r4 = 0
                r5 = 0
                r6 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                com.apple.mediaservices.amskit.bindings.Expected r9 = r9.failure(r0)
                return r9
        }

        static /* synthetic */ java.lang.Object handleOpenUrl$suspendImpl(com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.IHandler r9, java.net.URL r10, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r11) {
                com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.noProvider
                com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Dialog
                java.lang.StringBuilder r11 = new java.lang.StringBuilder
                java.lang.String r3 = "No IOpenURLProvider found, unable to handle a deep link. deepLink = "
                r11.<init>(r3)
                r11.append(r10)
                java.lang.String r3 = r11.toString()
                r7 = 56
                r8 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                com.apple.mediaservices.amskit.bindings.Expected r9 = r9.failure(r0)
                return r9
        }

        default java.lang.Object handleDialog(com.apple.mediaservices.amskit.dialoghandling.DialogRequest r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.dialoghandling.DialogResult>> r2) {
                r0 = this;
                java.lang.Object r0 = handleDialog$suspendImpl(r0, r1, r2)
                return r0
        }

        default java.lang.Object handleOpenUrl(java.net.URL r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r2) {
                r0 = this;
                java.lang.Object r0 = handleOpenUrl$suspendImpl(r0, r1, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0011\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0019\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0010R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010!\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b \u0010\u0010¨\u0006#"}, d2 = {"Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;", "", "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;", "native", "LNj/G;", "handlerCoroutineScope", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;LNj/G;)V", "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;", "getNative$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;", "LNj/G;", "getHandlerCoroutineScope$AMSKit_fullRelease", "()LNj/G;", "", "getCanPersistAccountHeaders", "()Z", "canPersistAccountHeaders", "", "getGrandSlamTokenIdentifier", "()Ljava/lang/String;", "grandSlamTokenIdentifier", "", "getMaxRetryCount", "()B", "maxRetryCount", "getSendLoadURLMetrics", "sendLoadURLMetrics", "LHj/a;", "getTimeout-FghU774", "()LHj/a;", "timeout", "getUrlKnownToBeTrusted", "urlKnownToBeTrusted", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Options {
        public static final com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Options.Companion Companion = null;
        private final Nj.G handlerCoroutineScope;

        /* JADX INFO: renamed from: native, reason: not valid java name */
        private final com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.Options f12native;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0086\bø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, d2 = {"Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;", "", "cb", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;", "build", "(Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Loi/l;)Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public static /* synthetic */ com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Options build$default(com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Options.Companion r0, com.apple.mediaservices.amskit.bag.Bag r1, com.apple.mediaservices.amskit.AndroidBundleInfo r2, p308oi.l r3, int r4, java.lang.Object r5) {
                    r0 = r4 & 4
                    if (r0 == 0) goto L6
                    com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Options$Companion$build$1 r3 = com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Options$Companion$build$1.INSTANCE
                L6:
                    java.lang.String r0 = "bag"
                    kotlin.jvm.internal.l.g(r1, r0)
                    java.lang.String r0 = "bundleInfo"
                    kotlin.jvm.internal.l.g(r2, r0)
                    java.lang.String r0 = "cb"
                    kotlin.jvm.internal.l.g(r3, r0)
                    com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$OptionsBuilder r0 = new com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$OptionsBuilder
                    r0.<init>(r1, r2)
                    r3.invoke(r0)
                    com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Options r0 = r0.build()
                    return r0
            }

            public final com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Options build(com.apple.mediaservices.amskit.bag.Bag r1, com.apple.mediaservices.amskit.AndroidBundleInfo r2, p308oi.l<? super com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.OptionsBuilder, kotlin.Unit> r3) {
                    r0 = this;
                    java.lang.String r0 = "bag"
                    kotlin.jvm.internal.l.g(r1, r0)
                    java.lang.String r0 = "bundleInfo"
                    kotlin.jvm.internal.l.g(r2, r0)
                    java.lang.String r0 = "cb"
                    kotlin.jvm.internal.l.g(r3, r0)
                    com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$OptionsBuilder r0 = new com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$OptionsBuilder
                    r0.<init>(r1, r2)
                    r3.invoke(r0)
                    com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Options r0 = r0.build()
                    return r0
            }
        }

        static {
                com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Options$Companion r0 = new com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Options$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Options.Companion = r0
                return
        }

        public Options(com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.Options r2, Nj.G r3) {
                r1 = this;
                java.lang.String r0 = "native"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "handlerCoroutineScope"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.f12native = r2
                r1.handlerCoroutineScope = r3
                return
        }

        public final boolean getCanPersistAccountHeaders() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings$Options r0 = r0.f12native
                boolean r0 = r0.getCanPersistAccountHeaders()
                return r0
        }

        public final java.lang.String getGrandSlamTokenIdentifier() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings$Options r0 = r0.f12native
                java.lang.String r0 = r0.getGrandSlamTokenIdentifier()
                return r0
        }

        public final Nj.G getHandlerCoroutineScope$AMSKit_fullRelease() {
                r0 = this;
                Nj.G r0 = r0.handlerCoroutineScope
                return r0
        }

        public final byte getMaxRetryCount() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings$Options r0 = r0.f12native
                int r0 = r0.getMaxRetryCount()
                byte r0 = (byte) r0
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.Options getNative$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings$Options r0 = r0.f12native
                return r0
        }

        public final boolean getSendLoadURLMetrics() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings$Options r0 = r0.f12native
                boolean r0 = r0.getSendLoadURLMetrics()
                return r0
        }

        /* JADX INFO: renamed from: getTimeout-FghU774, reason: not valid java name */
        public final Hj.a m273getTimeoutFghU774() {
                r2 = this;
                com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings$Options r2 = r2.f12native
                com.apple.mediaservices.amskit.bindings.Chrono$Milliseconds r2 = r2.getTimeout()
                if (r2 == 0) goto L1a
                long r0 = r2.count()
                int r2 = Hj.a.f6551d
                Hj.c r2 = Hj.c.MILLISECONDS
                long r0 = Gj.C1149a.v(r0, r2)
                Hj.a r2 = new Hj.a
                r2.<init>(r0)
                return r2
            L1a:
                r2 = 0
                return r2
        }

        public final boolean getUrlKnownToBeTrusted() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings$Options r0 = r0.f12native
                boolean r0 = r0.getURLKnownToBeTrusted()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR$\u0010&\u001a\u00020 2\u0006\u0010!\u001a\u00020 8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00068G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u00100\u001a\u00020+2\u0006\u0010!\u001a\u00020+8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u00106\u001a\u0004\u0018\u0001012\b\u0010!\u001a\u0004\u0018\u0001018G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010<\u001a\u0002072\u0006\u0010!\u001a\u0002078G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R$\u0010?\u001a\u00020+2\u0006\u0010!\u001a\u00020+8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b=\u0010-\"\u0004\b>\u0010/R$\u0010E\u001a\u00020@2\u0006\u0010!\u001a\u00020@8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010H\u001a\u00020+2\u0006\u0010!\u001a\u00020+8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bF\u0010-\"\u0004\bG\u0010/¨\u0006I"}, d2 = {"Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;", "", "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestTaskOptionsBuilder;", "native", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestTaskOptionsBuilder;)V", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "androidBundleInfo", "(Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;", "build", "()Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$IHandler;", "handler", "", "withHandler", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$IHandler;)V", "Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;", "withHandler$AMSKit_fullRelease", "(Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;)V", "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestTaskOptionsBuilder;", "getNative$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestTaskOptionsBuilder;", "LNj/G;", "handlerCoroutineScope", "LNj/G;", "getHandlerCoroutineScope$AMSKit_fullRelease", "()LNj/G;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "value", "getAdditionalLoadUrlMetrics", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "setAdditionalLoadUrlMetrics", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "additionalLoadUrlMetrics", "getBag", "()Lcom/apple/mediaservices/amskit/bag/Bag;", "setBag", "(Lcom/apple/mediaservices/amskit/bag/Bag;)V", "", "getCanPersistAccountHeaders", "()Z", "setCanPersistAccountHeaders", "(Z)V", "canPersistAccountHeaders", "", "getGrandSlamTokenIdentifier", "()Ljava/lang/String;", "setGrandSlamTokenIdentifier", "(Ljava/lang/String;)V", "grandSlamTokenIdentifier", "", "getMaxRetryCount", "()B", "setMaxRetryCount", "(B)V", "maxRetryCount", "getSendLoadURLMetrics", "setSendLoadURLMetrics", "sendLoadURLMetrics", "LHj/a;", "getTimeout-UwyO8pc", "()J", "setTimeout-LRDsOJo", "(J)V", "timeout", "getUrlKnownToBeTrusted", "setUrlKnownToBeTrusted", "urlKnownToBeTrusted", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OptionsBuilder {
        private final Nj.G handlerCoroutineScope;

        /* JADX INFO: renamed from: native, reason: not valid java name */
        private final com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestTaskOptionsBuilder f13native;

        public OptionsBuilder(com.apple.mediaservices.amskit.bag.Bag r3, com.apple.mediaservices.amskit.AndroidBundleInfo r4) {
                r2 = this;
                java.lang.String r0 = "bag"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "androidBundleInfo"
                kotlin.jvm.internal.l.g(r4, r0)
                com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestTaskOptionsBuilder r0 = new com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestTaskOptionsBuilder
                com.apple.mediaservices.amskit.bag.BagImpl r3 = (com.apple.mediaservices.amskit.bag.BagImpl) r3
                com.apple.mediaservices.amskit.bindings.IBag r3 = r3.getBag()
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$Companion r1 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.Companion
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r4 = r1.invoke(r4)
                r0.<init>(r3, r4)
                r2.<init>(r0)
                return
        }

        public OptionsBuilder(com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestTaskOptionsBuilder r3) {
                r2 = this;
                java.lang.String r0 = "native"
                kotlin.jvm.internal.l.g(r3, r0)
                r2.<init>()
                r2.f13native = r3
                Xj.c r3 = Nj.Y.f13596a
                Xj.b r3 = Xj.b.f26480b
                Nj.F r0 = new Nj.F
                java.lang.String r1 = "ExecuteHTTPRequestTask"
                r0.<init>(r1)
                ei.e r3 = r3.plus(r0)
                Uj.d r3 = Nj.H.a(r3)
                r2.handlerCoroutineScope = r3
                return
        }

        public final com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Options build() {
                r3 = this;
                com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Options r0 = new com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Options
                com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestTaskOptionsBuilder r1 = r3.f13native
                com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings$Options r1 = r1.build()
                java.lang.String r2 = "build(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                Nj.G r3 = r3.handlerCoroutineScope
                r0.<init>(r1, r3)
                return r0
        }

        @p020ai.InterfaceC2824d
        public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getAdditionalLoadUrlMetrics() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final com.apple.mediaservices.amskit.bag.Bag getBag() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final boolean getCanPersistAccountHeaders() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final java.lang.String getGrandSlamTokenIdentifier() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        public final Nj.G getHandlerCoroutineScope$AMSKit_fullRelease() {
                r0 = this;
                Nj.G r0 = r0.handlerCoroutineScope
                return r0
        }

        @p020ai.InterfaceC2824d
        public final byte getMaxRetryCount() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        public final com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestTaskOptionsBuilder getNative$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestTaskOptionsBuilder r0 = r0.f13native
                return r0
        }

        @p020ai.InterfaceC2824d
        public final boolean getSendLoadURLMetrics() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        /* JADX INFO: renamed from: getTimeout-UwyO8pc, reason: not valid java name */
        public final long m274getTimeoutUwyO8pc() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final boolean getUrlKnownToBeTrusted() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        public final void setAdditionalLoadUrlMetrics(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestTaskOptionsBuilder r1 = r1.f13native
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2 = r2.getInternal$AMSKit_fullRelease()
                r1.withAdditionalLoadUrlMetrics(r2)
                return
        }

        public final void setBag(com.apple.mediaservices.amskit.bag.Bag r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestTaskOptionsBuilder r1 = r1.f13native
                com.apple.mediaservices.amskit.bag.BagImpl r2 = (com.apple.mediaservices.amskit.bag.BagImpl) r2
                com.apple.mediaservices.amskit.bindings.IBag r2 = r2.getBag()
                r1.withBag(r2)
                return
        }

        public final void setCanPersistAccountHeaders(boolean r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestTaskOptionsBuilder r0 = r0.f13native
                r0.withCanPersistAccountHeaders(r1)
                return
        }

        public final void setGrandSlamTokenIdentifier(java.lang.String r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestTaskOptionsBuilder r0 = r0.f13native
                r0.withGrandSlamTokenIdentifier(r1)
                return
        }

        public final void setMaxRetryCount(byte r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestTaskOptionsBuilder r0 = r0.f13native
                r0.withMaxRetryCount(r1)
                return
        }

        public final void setSendLoadURLMetrics(boolean r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestTaskOptionsBuilder r0 = r0.f13native
                r0.withSendLoadURLMetrics(r1)
                return
        }

        /* JADX INFO: renamed from: setTimeout-LRDsOJo, reason: not valid java name */
        public final void m275setTimeoutLRDsOJo(long r2) {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestTaskOptionsBuilder r1 = r1.f13native
                com.apple.mediaservices.amskit.bindings.Chrono$Milliseconds r0 = new com.apple.mediaservices.amskit.bindings.Chrono$Milliseconds
                long r2 = Hj.a.n(r2)
                r0.<init>(r2)
                r1.withTimeout(r0)
                return
        }

        public final void setUrlKnownToBeTrusted(boolean r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestTaskOptionsBuilder r0 = r0.f13native
                r0.withURLKnownToBeTrusted(r1)
                return
        }

        public final void withHandler(com.apple.mediaservices.amskit.AMSKit r2, com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.IHandler r3) {
                r1 = this;
                java.lang.String r0 = "amsKit"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "handler"
                kotlin.jvm.internal.l.g(r3, r0)
                Nj.G r0 = r1.handlerCoroutineScope
                com.apple.mediaservices.amskit.network.IHandlerAdaptor r2 = com.apple.mediaservices.amskit.network.IHandlerAdaptorKt.wrap(r3, r2, r0)
                com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestTaskOptionsBuilder r1 = r1.f13native     // Catch: java.lang.Throwable -> L1a
                r1.withHandler(r2)     // Catch: java.lang.Throwable -> L1a
                r1 = 0
                N5.b0.b(r2, r1)
                return
            L1a:
                r1 = move-exception
                throw r1     // Catch: java.lang.Throwable -> L1c
            L1c:
                r3 = move-exception
                N5.b0.b(r2, r1)
                throw r3
        }

        public final void withHandler$AMSKit_fullRelease(com.apple.mediaservices.amskit.network.IHandlerAdaptor r2) {
                r1 = this;
                java.lang.String r0 = "handler"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestTaskOptionsBuilder r1 = r1.f13native
                r1.withHandler(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;", "", "result", "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;)V", "httpResponse", "Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "getHttpResponse", "()Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getAccount", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Result {
        private final com.apple.mediaservices.amskit.accounts.MediaAccount account;
        private final com.apple.mediaservices.amskit.network.HTTPResponse httpResponse;

        public Result(com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.Result r3) {
                r2 = this;
                java.lang.String r0 = "result"
                kotlin.jvm.internal.l.g(r3, r0)
                r2.<init>()
                com.apple.mediaservices.amskit.network.HTTPResponse r0 = new com.apple.mediaservices.amskit.network.HTTPResponse
                com.apple.mediaservices.amskit.bindings.HTTPResponse r1 = r3.getResponse()
                r0.<init>(r1)
                r2.httpResponse = r0
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r3 = r3.getAccount()
                if (r3 == 0) goto L1f
                com.apple.mediaservices.amskit.accounts.MediaAccount r0 = new com.apple.mediaservices.amskit.accounts.MediaAccount
                r0.<init>(r3)
                goto L20
            L1f:
                r0 = 0
            L20:
                r2.account = r0
                return
        }

        public final com.apple.mediaservices.amskit.accounts.MediaAccount getAccount() {
                r0 = this;
                com.apple.mediaservices.amskit.accounts.MediaAccount r0 = r0.account
                return r0
        }

        public final com.apple.mediaservices.amskit.network.HTTPResponse getHttpResponse() {
                r0 = this;
                com.apple.mediaservices.amskit.network.HTTPResponse r0 = r0.httpResponse
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$perform$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask", f = "ExecuteHTTPRequestTask.kt", l = {172}, m = "perform")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.perform(r0, r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask", f = "ExecuteHTTPRequestTask.kt", l = {226}, m = "performForResult")
    public static final class C42421 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask this$0;

        public C42421(com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.C42421> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.performForResult(r0, r0, r0, r1)
                return r1
        }
    }

    static {
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask r0 = new com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask
            r0.<init>()
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.INSTANCE = r0
            return
    }

    private ExecuteHTTPRequestTask() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.network.HTTPResponse a(com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Result r0) {
            com.apple.mediaservices.amskit.network.HTTPResponse r0 = perform$lambda$0(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.network.HTTPResponse perform$lambda$0(com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Result r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amskit.network.HTTPResponse r1 = r1.getHttpResponse()
            return r1
    }

    public final java.lang.Object perform(com.apple.mediaservices.amskit.AMSKit r5, com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Result r6, com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Options r7, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.network.HTTPResponse>> r8) {
            r4 = this;
            boolean r0 = r8 instanceof com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$perform$1 r0 = (com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$perform$1 r0 = new com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$perform$1
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r8)
            goto L3b
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r8)
            r0.label = r3
            java.lang.Object r8 = r4.performForResult(r5, r6, r7, r0)
            if (r8 != r1) goto L3b
            return r1
        L3b:
            com.apple.mediaservices.amskit.bindings.Expected r8 = (com.apple.mediaservices.amskit.bindings.Expected) r8
            Dc.a r4 = new Dc.a
            r5 = 8
            r4.<init>(r5)
            com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r8, r4)
            return r4
    }

    public final java.lang.Object performForResult(com.apple.mediaservices.amskit.AMSKit r10, com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Result r11, com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Options r12, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Result>> r13) {
            r9 = this;
            boolean r0 = r13 instanceof com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.C42421
            if (r0 == 0) goto L13
            r0 = r13
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$1 r0 = (com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.C42421) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$1 r0 = new com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$1
            r0.<init>(r9, r13)
        L18:
            java.lang.Object r9 = r0.result
            fi.a r13 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r9)
            goto L45
        L27:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L2f:
            p020ai.r.b(r9)
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1 r3 = new com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1
            r4 = 0
            r8 = r12
            r5 = r10
            r6 = r11
            r7 = r12
            r3.<init>(r4, r5, r6, r7, r8)
            r0.label = r2
            java.lang.Object r9 = Nj.H.e(r3, r0)
            if (r9 != r13) goto L45
            return r13
        L45:
            com.apple.mediaservices.amskit.bindings.Expected r9 = (com.apple.mediaservices.amskit.bindings.Expected) r9
            boolean r10 = r9 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r10 == 0) goto L72
            com.apple.mediaservices.amskit.bindings.Expected$Success r9 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r9
            java.lang.Object r9 = r9.getValue()
            java.lang.AutoCloseable r9 = (java.lang.AutoCloseable) r9
            r10 = r9
            com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings$Result r10 = (com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.Result) r10     // Catch: java.lang.Throwable -> L69
            com.apple.mediaservices.amskit.bindings.Expected$Companion r11 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L69
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Result r12 = new com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Result     // Catch: java.lang.Throwable -> L69
            kotlin.jvm.internal.l.d(r10)     // Catch: java.lang.Throwable -> L69
            r12.<init>(r10)     // Catch: java.lang.Throwable -> L69
            com.apple.mediaservices.amskit.bindings.Expected r10 = r11.success(r12)     // Catch: java.lang.Throwable -> L69
            r11 = 0
            N5.b0.b(r9, r11)
            return r10
        L69:
            r0 = move-exception
            r10 = r0
            throw r10     // Catch: java.lang.Throwable -> L6c
        L6c:
            r0 = move-exception
            r11 = r0
            N5.b0.b(r9, r10)
            throw r11
        L72:
            boolean r10 = r9 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r10 == 0) goto L83
            com.apple.mediaservices.amskit.bindings.Expected$Failure r9 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r9
            com.apple.mediaservices.amskit.AMSException r9 = r9.getException()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r10 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r9 = r10.failure(r9)
            return r9
        L83:
            ai.n r9 = new ai.n
            r9.<init>()
            throw r9
    }
}
