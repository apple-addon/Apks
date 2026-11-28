package p520Z2;

import ai.C8541r;
import android.content.BroadcastReceiver;
import android.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4054H;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p436Uj.C6877d;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Z2.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.CoroutineBroadcastReceiverKt$goAsync$2", m24904f = "CoroutineBroadcastReceiver.kt", m24905l = {54}, m24906m = "invokeSuspend", m24907v = 1)
public final class C8067J extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f28042a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6877d f28043b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BroadcastReceiver.PendingResult f28044c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC18781i f28045d;

    /* JADX INFO: renamed from: Z2.J$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.glance.appwidget.CoroutineBroadcastReceiverKt$goAsync$2$1", m24904f = "CoroutineBroadcastReceiver.kt", m24905l = {54}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f28046a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f28047b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC18781i f28048c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC21237p<? super InterfaceC4052G, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f28048c = (AbstractC18781i) interfaceC21237p;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f28048c, continuation);
            aVar.f28047b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f28046a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f28047b;
                this.f28046a = 1;
                if (this.f28048c.invoke(interfaceC4052G, this) == enumC18475a) {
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
    /* JADX WARN: Multi-variable type inference failed */
    public C8067J(C6877d c6877d, BroadcastReceiver.PendingResult pendingResult, InterfaceC21237p interfaceC21237p, Continuation continuation) {
        super(2, continuation);
        this.f28043b = c6877d;
        this.f28044c = pendingResult;
        this.f28045d = (AbstractC18781i) interfaceC21237p;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C8067J(this.f28043b, this.f28044c, this.f28045d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C8067J) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f28042a;
        C6877d c6877d = this.f28043b;
        BroadcastReceiver.PendingResult pendingResult = this.f28044c;
        try {
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    a aVar = new a(this.f28045d, null);
                    this.f28042a = 1;
                    if (C4054H.m6146e(aVar, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                try {
                    if ((th2 instanceof CancellationException) && th2.getCause() == null) {
                        Unit unit2 = Unit.f64582a;
                    } else {
                        C4060K.m6151c(Log.e("GlanceAppWidget", "BroadcastReceiver execution failed", th2));
                    }
                } catch (Throwable th3) {
                    C4054H.m6145d(c6877d, null);
                    throw th3;
                }
            }
            C4054H.m6145d(c6877d, null);
            try {
                pendingResult.finish();
            } catch (IllegalStateException unused) {
            }
            return Unit.f64582a;
        } catch (Throwable th4) {
            try {
                pendingResult.finish();
            } catch (IllegalStateException unused2) {
            }
            throw th4;
        }
    }
}
