package com.apple.android.music.common.controllers;

import ai.C8541r;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1725p;
import p292Nj.C4054H;
import p292Nj.C4076S0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p712ja.C19422c;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/common/controllers/PartnerInstallReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PartnerInstallReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f42602a = 0;

    /* JADX INFO: renamed from: com.apple.android.music.common.controllers.PartnerInstallReceiver$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11834a extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            int i10 = PartnerInstallReceiver.f42602a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.controllers.PartnerInstallReceiver$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.controllers.PartnerInstallReceiver$onReceive$1", m24904f = "PartnerInstallReceiver.kt", m24905l = {35}, m24906m = "invokeSuspend")
    public static final class C11835b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f42603a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BroadcastReceiver.PendingResult f42604b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f42605c;

        /* JADX INFO: renamed from: com.apple.android.music.common.controllers.PartnerInstallReceiver$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.common.controllers.PartnerInstallReceiver$onReceive$1$1", m24904f = "PartnerInstallReceiver.kt", m24905l = {36}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f42606a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ String f42607b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f42607b = str;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f42607b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f42606a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C19422c c19422c = C19422c.f62311a;
                    String str = this.f42607b;
                    this.f42606a = 1;
                    c19422c.getClass();
                    C19422c.f62307W = str;
                    Object objM25682g = C19422c.m25780f().m25682g(C19422c.f62334p, str, this);
                    if (objM25682g != enumC18475a) {
                        objM25682g = Unit.f64582a;
                    }
                    if (objM25682g == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11835b(BroadcastReceiver.PendingResult pendingResult, String str, Continuation<? super C11835b> continuation) {
            super(2, continuation);
            this.f42604b = pendingResult;
            this.f42605c = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11835b(this.f42604b, this.f42605c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11835b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f42603a;
            BroadcastReceiver.PendingResult pendingResult = this.f42604b;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    a aVar = new a(this.f42605c, null);
                    this.f42603a = 1;
                    if (C4076S0.m6183b(5000L, aVar, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                pendingResult.finish();
                return Unit.f64582a;
            } catch (Throwable th2) {
                pendingResult.finish();
                throw th2;
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(intent, "intent");
        String stringExtra = intent.getStringExtra("sourceName");
        if (stringExtra == null) {
            stringExtra = "";
        }
        BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
        C11834a c11834a = new C11834a(InterfaceC4046D.a.f13735a);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b.plus(C1725p.m2943c()).plus(c11834a)), null, null, new C11835b(pendingResultGoAsync, stringExtra, null), 3);
    }
}
