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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p108ei.e;
import p150gi.i;
import p202ja.C5107c;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/common/controllers/PartnerInstallReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PartnerInstallReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f41410a = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(e eVar, Throwable th2) {
            int i10 = PartnerInstallReceiver.f41410a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.controllers.PartnerInstallReceiver$onReceive$1", f = "PartnerInstallReceiver.kt", l = {35}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41411a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ BroadcastReceiver.PendingResult f41412b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f41413c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.common.controllers.PartnerInstallReceiver$onReceive$1$1", f = "PartnerInstallReceiver.kt", l = {36}, m = "invokeSuspend")
        public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f41414a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f41415b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f41415b = str;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f41415b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f41414a;
                if (i10 == 0) {
                    r.b(obj);
                    C5107c c5107c = C5107c.f60731a;
                    String str = this.f41415b;
                    this.f41414a = 1;
                    c5107c.getClass();
                    C5107c.f60727W = str;
                    Object objG = C5107c.f().g(C5107c.f60753p, str, this);
                    if (objG != aVar) {
                        objG = Unit.f62964a;
                    }
                    if (objG == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(BroadcastReceiver.PendingResult pendingResult, String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f41412b = pendingResult;
            this.f41413c = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f41412b, this.f41413c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41411a;
            BroadcastReceiver.PendingResult pendingResult = this.f41412b;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    a aVar2 = new a(this.f41413c, null);
                    this.f41411a = 1;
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
        l.g(context, "context");
        l.g(intent, "intent");
        String stringExtra = intent.getStringExtra("sourceName");
        if (stringExtra == null) {
            stringExtra = "";
        }
        BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
        a aVar = new a(D.a.f13561a);
        c cVar = Y.f13596a;
        C1699g.c(H.a(Xj.b.f26480b.plus(Gj.p.c()).plus(aVar)), null, null, new b(pendingResultGoAsync, stringExtra, null), 3);
    }
}
