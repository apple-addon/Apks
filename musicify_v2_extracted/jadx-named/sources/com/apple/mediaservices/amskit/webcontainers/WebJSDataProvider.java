package com.apple.mediaservices.amskit.webcontainers;

import ai.C8541r;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.DataBuffer;
import com.apple.mediaservices.amskit.bindings.DataBufferTask;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.StringView;
import com.apple.mediaservices.amskit.bindings.UnitTask;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.BytePointer;
import p170I.C2060J0;
import p279N5.C3874b0;
import p292Nj.InterfaceC4052G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0011\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ&\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0087@¢\u0006\u0004\b\u0014\u0010\u0015J\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0087@¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0087@¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\b\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;", "", "Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;", "internal", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "owner", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Ljava/lang/Object;)V", "Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;", "getActionRegistry", "()Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;", "", "message", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "options", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "postEvent", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "postMessage", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "syncProperties", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;", "Lcom/apple/mediaservices/amskit/AMSKit;", "getAmsKit$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/AMSKit;", "LNj/G;", "getScope", "()LNj/G;", "Ljava/lang/Object;", "getOwner", "()Ljava/lang/Object;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class WebJSDataProvider {
    private final AMSKit amsKit;
    private final com.apple.mediaservices.amskit.bindings.WebJSDataProvider internal;
    private final Object owner;
    private final InterfaceC4052G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider$postEvent$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider", m24904f = "WebJSDataProvider.kt", m24905l = {26}, m24906m = "postEvent")
    public static final class C159301 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C159301(Continuation<? super C159301> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebJSDataProvider.this.postEvent(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider$postMessage$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider", m24904f = "WebJSDataProvider.kt", m24905l = {31}, m24906m = "postMessage")
    public static final class C159311 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C159311(Continuation<? super C159311> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebJSDataProvider.this.postMessage(null, this);
        }
    }

    public WebJSDataProvider(com.apple.mediaservices.amskit.bindings.WebJSDataProvider internal, AMSKit amsKit, InterfaceC4052G scope, Object owner) {
        C19981l.m26525g(internal, "internal");
        C19981l.m26525g(amsKit, "amsKit");
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(owner, "owner");
        this.internal = internal;
        this.amsKit = amsKit;
        this.scope = scope;
        this.owner = owner;
    }

    public final WebActionRegistry getActionRegistry() {
        AMSKit aMSKit = this.amsKit;
        InterfaceC4052G interfaceC4052G = this.scope;
        com.apple.mediaservices.amskit.bindings.WebActionRegistry actionRegistry = this.internal.getActionRegistry();
        C19981l.m26524f(actionRegistry, "getActionRegistry(...)");
        return new WebActionRegistry(aMSKit, interfaceC4052G, actionRegistry, this);
    }

    /* JADX INFO: renamed from: getAmsKit$AMSKit_fullRelease, reason: from getter */
    public final AMSKit getAmsKit() {
        return this.amsKit;
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.WebJSDataProvider getInternal() {
        return this.internal;
    }

    public final Object getOwner() {
        return this.owner;
    }

    public final InterfaceC4052G getScope() {
        return this.scope;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object, org.bytedeco.javacpp.BytePointer] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object postEvent(String str, AMSAnyMap aMSAnyMap, Continuation<? super Expected<Unit>> continuation) {
        C159301 c159301;
        ?? bytePointer;
        Throwable th2;
        ?? r10;
        AutoCloseable autoCloseable;
        AutoCloseable autoCloseable2;
        if (continuation instanceof C159301) {
            c159301 = (C159301) continuation;
            int i10 = c159301.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c159301.label = i10 - Integer.MIN_VALUE;
            } else {
                c159301 = new C159301(continuation);
            }
        } else {
            c159301 = new C159301(continuation);
        }
        Object obj = c159301.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c159301.label;
        C19976g c19976g = null;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            StringView.Companion companion = StringView.INSTANCE;
            bytePointer = new BytePointer(str);
            try {
                StringView stringView = new StringView(bytePointer, str.length(), c19976g);
                try {
                    UnitTask unitTaskPostEvent = this.internal.postEvent(stringView, aMSAnyMap.getInternal());
                    com.apple.mediaservices.amskit.bindings.WebJSDataProvider webJSDataProvider = this.internal;
                    c159301.L$0 = bytePointer;
                    c159301.L$1 = stringView;
                    c159301.label = 1;
                    Object objAwait = unitTaskPostEvent.await(webJSDataProvider, c159301);
                    if (objAwait == enumC18475a) {
                        return enumC18475a;
                    }
                    r10 = bytePointer;
                    obj = objAwait;
                    autoCloseable = stringView;
                } catch (Throwable th3) {
                    th2 = th3;
                    autoCloseable2 = stringView;
                    bytePointer = bytePointer;
                    throw th2;
                }
            } catch (Throwable th4) {
                th = th4;
                r10 = bytePointer;
                try {
                    throw th;
                } catch (Throwable th5) {
                    C3874b0.m5957b(r10, th);
                    throw th5;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            autoCloseable = (AutoCloseable) c159301.L$1;
            r10 = (AutoCloseable) c159301.L$0;
            try {
                C8541r.m11034b(obj);
                autoCloseable = autoCloseable;
                r10 = r10;
            } catch (Throwable th6) {
                th2 = th6;
                autoCloseable2 = autoCloseable;
                bytePointer = r10;
                try {
                    throw th2;
                } catch (Throwable th7) {
                    C3874b0.m5957b(autoCloseable2, th2);
                    throw th7;
                }
            }
        }
        Expected expected = (Expected) obj;
        try {
            C3874b0.m5957b(autoCloseable, null);
            C3874b0.m5957b(r10, null);
            return expected;
        } catch (Throwable th8) {
            th = th8;
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object postMessage(String str, Continuation<? super Expected<byte[]>> continuation) {
        C159311 c159311;
        if (continuation instanceof C159311) {
            c159311 = (C159311) continuation;
            int i10 = c159311.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c159311.label = i10 - Integer.MIN_VALUE;
            } else {
                c159311 = new C159311(continuation);
            }
        } else {
            c159311 = new C159311(continuation);
        }
        Object objAwait = c159311.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c159311.label;
        if (i11 == 0) {
            C8541r.m11034b(objAwait);
            DataBufferTask dataBufferTaskPostMessage = this.internal.postMessage(new DataBuffer(str));
            com.apple.mediaservices.amskit.bindings.WebJSDataProvider webJSDataProvider = this.internal;
            c159311.label = 1;
            objAwait = dataBufferTaskPostMessage.await(webJSDataProvider, c159311);
            if (objAwait == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objAwait);
        }
        return ExpectedKt.map((Expected) objAwait, new C2060J0(6));
    }

    public final Object syncProperties(Continuation<? super Expected<Unit>> continuation) {
        return this.internal.syncProperties().await(this.internal, continuation);
    }
}
