package com.apple.mediaservices.amsfacade;

import Nj.C1699g;
import Nj.G;
import Nj.Y;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR(\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\r\u0010\u000b\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amsfacade/MetricsClientId;", "", "<init>", "()V", "LNj/G;", "scope", "", "refresh", "(LNj/G;)V", "", "TAG", "Ljava/lang/String;", "value", "cachedId", "getCachedId", "()Ljava/lang/String;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MetricsClientId {
    private static final String TAG = "MetricsClientId";
    private static volatile String cachedId;
    public static final MetricsClientId INSTANCE = new MetricsClientId();
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.MetricsClientId$refresh$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amsfacade.MetricsClientId$refresh$1", f = "MetricsClientId.kt", l = {28}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            String str;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    AmsApi amsApi = AmsApiKt.getAmsApi();
                    this.label = 1;
                    obj = amsApi.getMetricsClientId(this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                str = (String) obj;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                str = null;
            }
            if (str == null || str.length() == 0) {
                MetricsClientId.INSTANCE.getCachedId();
                return Unit.f62964a;
            }
            MetricsClientId.cachedId = str;
            return Unit.f62964a;
        }
    }

    private MetricsClientId() {
    }

    public final String getCachedId() {
        return cachedId;
    }

    public final void refresh(G scope) {
        l.g(scope, "scope");
        Xj.c cVar = Y.f13596a;
        C1699g.c(scope, Xj.b.f26480b, null, new AnonymousClass1(null), 2);
    }
}
