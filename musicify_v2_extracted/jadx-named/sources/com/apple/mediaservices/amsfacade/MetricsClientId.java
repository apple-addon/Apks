package com.apple.mediaservices.amsfacade;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR(\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\r\u0010\u000b\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/mediaservices/amsfacade/MetricsClientId;", "", "<init>", "()V", "LNj/G;", "scope", "", "refresh", "(LNj/G;)V", "", "TAG", "Ljava/lang/String;", "value", "cachedId", "getCachedId", "()Ljava/lang/String;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MetricsClientId {
    private static final String TAG = "MetricsClientId";
    private static volatile String cachedId;
    public static final MetricsClientId INSTANCE = new MetricsClientId();
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.MetricsClientId$refresh$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsfacade.MetricsClientId$refresh$1", m24904f = "MetricsClientId.kt", m24905l = {28}, m24906m = "invokeSuspend")
    public static final class C157121 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        int label;

        public C157121(Continuation<? super C157121> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C157121(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C157121) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            String str;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    AmsApi amsApi = AmsApiKt.getAmsApi();
                    this.label = 1;
                    obj = amsApi.getMetricsClientId(this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                str = (String) obj;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                str = null;
            }
            if (str == null || str.length() == 0) {
                MetricsClientId.INSTANCE.getCachedId();
                return Unit.f64582a;
            }
            MetricsClientId.cachedId = str;
            return Unit.f64582a;
        }
    }

    private MetricsClientId() {
    }

    public final String getCachedId() {
        return cachedId;
    }

    public final void refresh(InterfaceC4052G scope) {
        C19981l.m26525g(scope, "scope");
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(scope, ExecutorC7857b.f26834b, null, new C157121(null), 2);
    }
}
