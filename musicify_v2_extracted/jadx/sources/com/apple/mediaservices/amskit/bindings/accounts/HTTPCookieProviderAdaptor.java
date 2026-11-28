package com.apple.mediaservices.amskit.bindings.accounts;

import Fj.t;
import Nj.G;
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
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.n;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;", "cookieProvider", "<init>", "(LNj/G;Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;)V", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;", "cookie", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "addCookieVirtual", "(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;", AccountProperties.Cookies, "addCookiesVirtual", "(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "clearVirtual", "()Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask;", "getCookiesVirtual", "()Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask;", "LNj/G;", "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HTTPCookieProviderAdaptor extends HTTPCookieProviderImpl {
    private final ICookieProvider cookieProvider;
    private final G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$addCookieVirtual$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$addCookieVirtual$1", f = "HTTPCookieProviderAdaptor.kt", l = {22}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ HTTPCookieImpl $cookie;
        final /* synthetic */ UnitTask.Completable $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(HTTPCookieImpl hTTPCookieImpl, UnitTask.Completable completable, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$cookie = hTTPCookieImpl;
            this.$task = completable;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HTTPCookieProviderAdaptor.this.new AnonymousClass1(this.$cookie, this.$task, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                ICookieProvider iCookieProvider = HTTPCookieProviderAdaptor.this.cookieProvider;
                Cookie javaCookie = HTTPCookieImplKt.toJavaCookie(this.$cookie);
                this.label = 1;
                obj = iCookieProvider.addCookie(javaCookie, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            ((Expected) obj).getOrThrow();
            this.$task.complete(new ExpectedUnit());
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$addCookiesVirtual$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$addCookiesVirtual$1", f = "HTTPCookieProviderAdaptor.kt", l = {34}, m = "invokeSuspend")
    public static final class C42281 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ HTTPCookieVector $cookies;
        final /* synthetic */ UnitTask.Completable $task;
        int label;
        final /* synthetic */ HTTPCookieProviderAdaptor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C42281(HTTPCookieVector hTTPCookieVector, HTTPCookieProviderAdaptor hTTPCookieProviderAdaptor, UnitTask.Completable completable, Continuation<? super C42281> continuation) {
            super(2, continuation);
            this.$cookies = hTTPCookieVector;
            this.this$0 = hTTPCookieProviderAdaptor;
            this.$task = completable;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C42281(this.$cookies, this.this$0, this.$task, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                List<Cookie> listM = t.M(t.H(this.$cookies.asSequence(), new a()));
                ICookieProvider iCookieProvider = this.this$0.cookieProvider;
                this.label = 1;
                obj = iCookieProvider.addCookies(listM, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            ((Expected) obj).getOrThrow();
            this.$task.complete(new ExpectedUnit());
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C42281) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$clearVirtual$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$clearVirtual$1", f = "HTTPCookieProviderAdaptor.kt", l = {45}, m = "invokeSuspend")
    public static final class C42291 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ UnitTask.Completable $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C42291(UnitTask.Completable completable, Continuation<? super C42291> continuation) {
            super(2, continuation);
            this.$task = completable;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HTTPCookieProviderAdaptor.this.new C42291(this.$task, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                ICookieProvider iCookieProvider = HTTPCookieProviderAdaptor.this.cookieProvider;
                this.label = 1;
                obj = iCookieProvider.clear(this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            ((Expected) obj).getOrThrow();
            this.$task.complete(new ExpectedUnit());
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C42291) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$getCookiesVirtual$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$getCookiesVirtual$1", f = "HTTPCookieProviderAdaptor.kt", l = {57}, m = "invokeSuspend")
    public static final class C42301 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ HTTPCookieVectorTask.Completable $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C42301(HTTPCookieVectorTask.Completable completable, Continuation<? super C42301> continuation) {
            super(2, continuation);
            this.$task = completable;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HTTPCookieProviderAdaptor.this.new C42301(this.$task, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                ICookieProvider iCookieProvider = HTTPCookieProviderAdaptor.this.cookieProvider;
                this.label = 1;
                obj = iCookieProvider.getCookies(this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            Expected expected = (Expected) obj;
            HTTPCookieVectorTask.Completable completable = this.$task;
            if (!(expected instanceof Expected.Success)) {
                if (!(expected instanceof Expected.Failure)) {
                    throw new n();
                }
                completable.complete(new ExpectedHTTPCookieVector(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException())));
                return Unit.f62964a;
            }
            List list = (List) ((Expected.Success) expected).getValue();
            HTTPCookieVector hTTPCookieVector = new HTTPCookieVector();
            hTTPCookieVector.reserve(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                hTTPCookieVector.emplaceBack(HTTPCookieImplKt.toHTTPCookieImpl((Cookie) it.next()));
            }
            this.$task.complete(new ExpectedHTTPCookieVector(hTTPCookieVector));
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C42301) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    public HTTPCookieProviderAdaptor(G scope, ICookieProvider cookieProvider) {
        l.g(scope, "scope");
        l.g(cookieProvider, "cookieProvider");
        this.scope = scope;
        this.cookieProvider = cookieProvider;
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl
    public UnitTask addCookieVirtual(HTTPCookieImpl cookie) {
        l.g(cookie, "cookie");
        UnitTask.Completable completableMake = UnitTask.Completable.make();
        G g10 = this.scope;
        l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new AnonymousClass1(cookie, completableMake, null));
        UnitTask unitTaskTakeTask = completableMake.takeTask();
        l.f(unitTaskTakeTask, "takeTask(...)");
        return unitTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl
    public UnitTask addCookiesVirtual(HTTPCookieVector cookies) {
        l.g(cookies, "cookies");
        UnitTask.Completable completableMake = UnitTask.Completable.make();
        G g10 = this.scope;
        l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new C42281(cookies, this, completableMake, null));
        UnitTask unitTaskTakeTask = completableMake.takeTask();
        l.f(unitTaskTakeTask, "takeTask(...)");
        return unitTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl
    public UnitTask clearVirtual() {
        UnitTask.Completable completableMake = UnitTask.Completable.make();
        G g10 = this.scope;
        l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new C42291(completableMake, null));
        UnitTask unitTaskTakeTask = completableMake.takeTask();
        l.f(unitTaskTakeTask, "takeTask(...)");
        return unitTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl
    public HTTPCookieVectorTask getCookiesVirtual() {
        HTTPCookieVectorTask.Completable completableMake = HTTPCookieVectorTask.Completable.make();
        G g10 = this.scope;
        l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new C42301(completableMake, null));
        HTTPCookieVectorTask hTTPCookieVectorTaskTakeTask = completableMake.takeTask();
        l.f(hTTPCookieVectorTaskTakeTask, "takeTask(...)");
        return hTTPCookieVectorTaskTakeTask;
    }
}
