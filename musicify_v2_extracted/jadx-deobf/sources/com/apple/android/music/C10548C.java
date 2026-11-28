package com.apple.android.music;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p108F.C1201b;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p712ja.C19422c;
import p722k.AbstractC19611f;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.AppleMusicApplication$onStoreApiInitialization$5", m24904f = "AppleMusicApplication.kt", m24905l = {629}, m24906m = "invokeSuspend")
public final class C10548C extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f38509a;

    /* JADX INFO: renamed from: com.apple.android.music.C$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public static final a<T> f38510a = new a<>();

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            int iIntValue = ((Number) obj).intValue();
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            AbstractC19611f.c cVar = AbstractC19611f.f63149a;
            if ((iIntValue == -1 || iIntValue == 0 || iIntValue == 1 || iIntValue == 2 || iIntValue == 3) && AbstractC19611f.f63150b != iIntValue) {
                AbstractC19611f.f63150b = iIntValue;
                synchronized (AbstractC19611f.f63156h) {
                    try {
                        C1201b<WeakReference<AbstractC19611f>> c1201b = AbstractC19611f.f63155g;
                        c1201b.getClass();
                        C1201b.a aVar = new C1201b.a();
                        while (aVar.hasNext()) {
                            AbstractC19611f abstractC19611f = (AbstractC19611f) ((WeakReference) aVar.next()).get();
                            if (abstractC19611f != null) {
                                abstractC19611f.mo26107d();
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return Unit.f64582a;
        }
    }

    public C10548C() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C10548C(2, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C10548C) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f38509a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C19422c.f62311a.getClass();
            InterfaceC4864g interfaceC4864gM25678c = C19422c.m25780f().m25678c(C19422c.f62340v, -1);
            InterfaceC4866h interfaceC4866h = a.f38510a;
            this.f38509a = 1;
            if (interfaceC4864gM25678c.collect(interfaceC4866h, this) == enumC18475a) {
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
