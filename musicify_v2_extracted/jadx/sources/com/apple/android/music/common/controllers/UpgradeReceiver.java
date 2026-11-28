package com.apple.android.music.common.controllers;

import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.H;
import Nj.S0;
import Nj.Y;
import Xj.c;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p108ei.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/common/controllers/UpgradeReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpgradeReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f41416a = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(e eVar, Throwable th2) {
            int i10 = UpgradeReceiver.f41416a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.controllers.UpgradeReceiver$onReceive$1", f = "UpgradeReceiver.kt", l = {36}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ BroadcastReceiver.PendingResult f41418b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.common.controllers.UpgradeReceiver$onReceive$1$1", f = "UpgradeReceiver.kt", l = {37, 38}, m = "invokeSuspend")
        public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f41419a;

            public a() {
                throw null;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(2, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
            
                if (r7 == r0) goto L20;
             */
            @Override // p150gi.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    r7 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r7.f41419a
                    r2 = 0
                    r4 = 2
                    r5 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r5) goto L1a
                    if (r1 != r4) goto L12
                    p020ai.r.b(r8)
                    goto L5f
                L12:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L1a:
                    p020ai.r.b(r8)
                    goto L3a
                L1e:
                    p020ai.r.b(r8)
                    ja.c r8 = p202ja.C5107c.f60731a
                    r7.f41419a = r5
                    r8.getClass()
                    ja.E0 r8 = p202ja.C5107c.f()
                    java.lang.Long r1 = new java.lang.Long
                    r1.<init>(r2)
                    O2.e$a<java.lang.Long> r5 = p202ja.C5107c.f60747i
                    java.lang.Object r8 = r8.e(r5, r1, r7)
                    if (r8 != r0) goto L3a
                    goto L5e
                L3a:
                    java.lang.Number r8 = (java.lang.Number) r8
                    long r5 = r8.longValue()
                    int r8 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
                    if (r8 != 0) goto L5f
                    ja.c r8 = p202ja.C5107c.f60731a
                    r7.f41419a = r4
                    r8.getClass()
                    ja.E0 r8 = p202ja.C5107c.f()
                    java.lang.Boolean r1 = java.lang.Boolean.TRUE
                    O2.e$a<java.lang.Boolean> r2 = p202ja.C5107c.f60752o
                    java.lang.Object r7 = r8.g(r2, r1, r7)
                    if (r7 != r0) goto L5a
                    goto L5c
                L5a:
                    kotlin.Unit r7 = kotlin.Unit.f62964a
                L5c:
                    if (r7 != r0) goto L5f
                L5e:
                    return r0
                L5f:
                    kotlin.Unit r7 = kotlin.Unit.f62964a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.controllers.UpgradeReceiver.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(BroadcastReceiver.PendingResult pendingResult, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f41418b = pendingResult;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f41418b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41417a;
            BroadcastReceiver.PendingResult pendingResult = this.f41418b;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    a aVar2 = new a(2, null);
                    this.f41417a = 1;
                    if (S0.b(5000L, aVar2, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                pendingResult.finish();
                return Unit.f62964a;
            } catch (Throwable th2) {
                pendingResult.finish();
                throw th2;
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Objects.toString(intent);
        Objects.toString(context);
        if (context == null) {
            return;
        }
        BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
        a aVar = new a(D.a.f13561a);
        c cVar = Y.f13596a;
        C1699g.c(H.a(Xj.b.f26480b.plus(Gj.p.c()).plus(aVar)), null, null, new b(pendingResultGoAsync, null), 3);
    }
}
