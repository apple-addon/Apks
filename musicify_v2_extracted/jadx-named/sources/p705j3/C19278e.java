package p705j3;

import ai.C8541r;
import android.content.Context;
import androidx.glance.session.SessionWorker;
import com.apple.android.music.profiles.C14043E;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: j3.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.session.IdleEventBroadcastReceiverKt$observeIdleEvents$2", m24904f = "IdleEventBroadcastReceiver.kt", m24905l = {81}, m24906m = "invokeSuspend", m24907v = 1)
public final class C19278e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public int f61621a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f61622b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f61623c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ SessionWorker.C9127d.b f61624d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ SessionWorker.C9127d.a f61625e;

    /* JADX INFO: renamed from: j3.e$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.glance.session.IdleEventBroadcastReceiverKt$observeIdleEvents$2$idleReceiver$1$1", m24904f = "IdleEventBroadcastReceiver.kt", m24905l = {77}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f61626a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ SessionWorker.C9127d.a f61627b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SessionWorker.C9127d.a aVar, Continuation continuation) {
            super(2, continuation);
            this.f61627b = aVar;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f61627b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f61626a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f61626a = 1;
                if (this.f61627b.invoke(this) == enumC18475a) {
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
    public C19278e(Context context, SessionWorker.C9127d.b bVar, SessionWorker.C9127d.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f61623c = context;
        this.f61624d = bVar;
        this.f61625e = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C19278e c19278e = new C19278e(this.f61623c, this.f61624d, this.f61625e, continuation);
        c19278e.f61622b = obj;
        return c19278e;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<Object> continuation) {
        return ((C19278e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        C19277d c19277d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f61621a;
        Context context = this.f61623c;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19277d = (C19277d) this.f61622b;
            try {
                C8541r.m11034b(obj);
                context.unregisterReceiver(c19277d);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                context.unregisterReceiver(c19277d);
                throw th;
            }
        }
        C8541r.m11034b(obj);
        C19277d c19277d2 = new C19277d(new C14043E((InterfaceC4052G) this.f61622b, 1, this.f61625e));
        context.registerReceiver(c19277d2, C19277d.f61619c);
        try {
            c19277d2.m25626a(context);
            SessionWorker.C9127d.b bVar = this.f61624d;
            this.f61622b = c19277d2;
            this.f61621a = 1;
            obj = bVar.invoke(this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
            c19277d = c19277d2;
            context.unregisterReceiver(c19277d);
            return obj;
        } catch (Throwable th3) {
            th = th3;
            c19277d = c19277d2;
            context.unregisterReceiver(c19277d);
            throw th;
        }
    }
}
