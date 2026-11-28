package com.apple.android.music.common.controllers;

import ai.C8541r;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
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
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/common/controllers/UpgradeReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UpgradeReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f42608a = 0;

    /* JADX INFO: renamed from: com.apple.android.music.common.controllers.UpgradeReceiver$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11836a extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            int i10 = UpgradeReceiver.f42608a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.controllers.UpgradeReceiver$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.controllers.UpgradeReceiver$onReceive$1", m24904f = "UpgradeReceiver.kt", m24905l = {36}, m24906m = "invokeSuspend")
    public static final class C11837b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f42609a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BroadcastReceiver.PendingResult f42610b;

        /* JADX INFO: renamed from: com.apple.android.music.common.controllers.UpgradeReceiver$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.common.controllers.UpgradeReceiver$onReceive$1$1", m24904f = "UpgradeReceiver.kt", m24905l = {37, 38}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f42611a;

            public a() {
                throw null;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(2, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
            
                if (r7 == r0) goto L20;
             */
            @Override // gi.AbstractC18773a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f42611a;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C8541r.m11034b(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                    }
                    return Unit.f64582a;
                }
                C8541r.m11034b(obj);
                C19422c c19422c = C19422c.f62311a;
                this.f42611a = 1;
                c19422c.getClass();
                obj = C19422c.m25780f().m25680e(C19422c.f62327i, new Long(0L), this);
                if (obj != enumC18475a) {
                }
                return enumC18475a;
                if (((Number) obj).longValue() == 0) {
                    C19422c c19422c2 = C19422c.f62311a;
                    this.f42611a = 2;
                    c19422c2.getClass();
                    Object objM25682g = C19422c.m25780f().m25682g(C19422c.f62333o, Boolean.TRUE, this);
                    if (objM25682g != enumC18475a) {
                        objM25682g = Unit.f64582a;
                    }
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11837b(BroadcastReceiver.PendingResult pendingResult, Continuation<? super C11837b> continuation) {
            super(2, continuation);
            this.f42610b = pendingResult;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11837b(this.f42610b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11837b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f42609a;
            BroadcastReceiver.PendingResult pendingResult = this.f42610b;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    a aVar = new a(2, null);
                    this.f42609a = 1;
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
        Objects.toString(intent);
        Objects.toString(context);
        if (context == null) {
            return;
        }
        BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
        C11836a c11836a = new C11836a(InterfaceC4046D.a.f13735a);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b.plus(C1725p.m2943c()).plus(c11836a)), null, null, new C11837b(pendingResultGoAsync, null), 3);
    }
}
