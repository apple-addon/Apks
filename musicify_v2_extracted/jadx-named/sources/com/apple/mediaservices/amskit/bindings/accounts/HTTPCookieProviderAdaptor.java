package com.apple.mediaservices.amskit.bindings.accounts;

import ai.C8537n;
import ai.C8541r;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.apple.mediaservices.amskit.accounts.Cookie;
import com.apple.mediaservices.amskit.accounts.ICookieProvider;
import com.apple.mediaservices.amskit.bindings.Error;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedHTTPCookieVector;
import com.apple.mediaservices.amskit.bindings.ExpectedUnit;
import com.apple.mediaservices.amskit.bindings.HTTPCookieVectorTask;
import com.apple.mediaservices.amskit.bindings.TaskKt;
import com.apple.mediaservices.amskit.bindings.UnitTask;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1471t;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;", "cookieProvider", "<init>", "(LNj/G;Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;)V", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;", "cookie", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "addCookieVirtual", "(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;", AccountProperties.Cookies, "addCookiesVirtual", "(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "clearVirtual", "()Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask;", "getCookiesVirtual", "()Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask;", "LNj/G;", "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class HTTPCookieProviderAdaptor extends HTTPCookieProviderImpl {
    private final ICookieProvider cookieProvider;
    private final InterfaceC4052G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$addCookieVirtual$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$addCookieVirtual$1", m24904f = "HTTPCookieProviderAdaptor.kt", m24905l = {22}, m24906m = "invokeSuspend")
    public static final class C158421 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ HTTPCookieImpl $cookie;
        final /* synthetic */ UnitTask.Completable $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158421(HTTPCookieImpl hTTPCookieImpl, UnitTask.Completable completable, Continuation<? super C158421> continuation) {
            super(2, continuation);
            this.$cookie = hTTPCookieImpl;
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HTTPCookieProviderAdaptor.this.new C158421(this.$cookie, this.$task, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                ICookieProvider iCookieProvider = HTTPCookieProviderAdaptor.this.cookieProvider;
                Cookie javaCookie = HTTPCookieImplKt.toJavaCookie(this.$cookie);
                this.label = 1;
                obj = iCookieProvider.addCookie(javaCookie, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            ((Expected) obj).getOrThrow();
            this.$task.complete(new ExpectedUnit());
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C158421) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$addCookiesVirtual$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$addCookiesVirtual$1", m24904f = "HTTPCookieProviderAdaptor.kt", m24905l = {34}, m24906m = "invokeSuspend")
    public static final class C158431 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ HTTPCookieVector $cookies;
        final /* synthetic */ UnitTask.Completable $task;
        int label;
        final /* synthetic */ HTTPCookieProviderAdaptor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158431(HTTPCookieVector hTTPCookieVector, HTTPCookieProviderAdaptor hTTPCookieProviderAdaptor, UnitTask.Completable completable, Continuation<? super C158431> continuation) {
            super(2, continuation);
            this.$cookies = hTTPCookieVector;
            this.this$0 = hTTPCookieProviderAdaptor;
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C158431(this.$cookies, this.this$0, this.$task, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                List<Cookie> listM2521M = C1471t.m2521M(C1471t.m2516H(this.$cookies.asSequence(), new C15856a()));
                ICookieProvider iCookieProvider = this.this$0.cookieProvider;
                this.label = 1;
                obj = iCookieProvider.addCookies(listM2521M, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            ((Expected) obj).getOrThrow();
            this.$task.complete(new ExpectedUnit());
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C158431) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$clearVirtual$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$clearVirtual$1", m24904f = "HTTPCookieProviderAdaptor.kt", m24905l = {45}, m24906m = "invokeSuspend")
    public static final class C158441 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ UnitTask.Completable $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158441(UnitTask.Completable completable, Continuation<? super C158441> continuation) {
            super(2, continuation);
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HTTPCookieProviderAdaptor.this.new C158441(this.$task, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                ICookieProvider iCookieProvider = HTTPCookieProviderAdaptor.this.cookieProvider;
                this.label = 1;
                obj = iCookieProvider.clear(this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            ((Expected) obj).getOrThrow();
            this.$task.complete(new ExpectedUnit());
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C158441) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$getCookiesVirtual$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$getCookiesVirtual$1", m24904f = "HTTPCookieProviderAdaptor.kt", m24905l = {57}, m24906m = "invokeSuspend")
    public static final class C158451 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ HTTPCookieVectorTask.Completable $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158451(HTTPCookieVectorTask.Completable completable, Continuation<? super C158451> continuation) {
            super(2, continuation);
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HTTPCookieProviderAdaptor.this.new C158451(this.$task, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                ICookieProvider iCookieProvider = HTTPCookieProviderAdaptor.this.cookieProvider;
                this.label = 1;
                obj = iCookieProvider.getCookies(this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Expected expected = (Expected) obj;
            HTTPCookieVectorTask.Completable completable = this.$task;
            if (!(expected instanceof Expected.Success)) {
                if (!(expected instanceof Expected.Failure)) {
                    throw new C8537n();
                }
                completable.complete(new ExpectedHTTPCookieVector(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException())));
                return Unit.f64582a;
            }
            List list = (List) ((Expected.Success) expected).getValue();
            HTTPCookieVector hTTPCookieVector = new HTTPCookieVector();
            hTTPCookieVector.reserve(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                hTTPCookieVector.emplaceBack(HTTPCookieImplKt.toHTTPCookieImpl((Cookie) it.next()));
            }
            this.$task.complete(new ExpectedHTTPCookieVector(hTTPCookieVector));
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C158451) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    public HTTPCookieProviderAdaptor(InterfaceC4052G scope, ICookieProvider cookieProvider) {
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(cookieProvider, "cookieProvider");
        this.scope = scope;
        this.cookieProvider = cookieProvider;
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl
    public UnitTask addCookieVirtual(HTTPCookieImpl cookie) {
        C19981l.m26525g(cookie, "cookie");
        UnitTask.Completable completableMake = UnitTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C158421(cookie, completableMake, null));
        UnitTask unitTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(unitTaskTakeTask, "takeTask(...)");
        return unitTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl
    public UnitTask addCookiesVirtual(HTTPCookieVector cookies) {
        C19981l.m26525g(cookies, "cookies");
        UnitTask.Completable completableMake = UnitTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C158431(cookies, this, completableMake, null));
        UnitTask unitTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(unitTaskTakeTask, "takeTask(...)");
        return unitTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl
    public UnitTask clearVirtual() {
        UnitTask.Completable completableMake = UnitTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C158441(completableMake, null));
        UnitTask unitTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(unitTaskTakeTask, "takeTask(...)");
        return unitTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl
    public HTTPCookieVectorTask getCookiesVirtual() {
        HTTPCookieVectorTask.Completable completableMake = HTTPCookieVectorTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C158451(completableMake, null));
        HTTPCookieVectorTask hTTPCookieVectorTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(hTTPCookieVectorTaskTakeTask, "takeTask(...)");
        return hTTPCookieVectorTaskTakeTask;
    }
}
