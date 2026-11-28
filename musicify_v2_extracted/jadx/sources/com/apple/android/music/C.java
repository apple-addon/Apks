package com.apple.android.music;

import F.C1094b;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p202ja.C5107c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.AppleMusicApplication$onStoreApiInitialization$5", f = "AppleMusicApplication.kt", l = {629}, m = "invokeSuspend")
public final class C extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37910a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a<T> f37911a = new a<>();

        /* JADX WARN: Multi-variable type inference failed */
        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            int iIntValue = ((Number) obj).intValue();
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            k.f.c cVar = p212k.f.f61551a;
            if ((iIntValue == -1 || iIntValue == 0 || iIntValue == 1 || iIntValue == 2 || iIntValue == 3) && p212k.f.f61552b != iIntValue) {
                p212k.f.f61552b = iIntValue;
                synchronized (p212k.f.f61558h) {
                    try {
                        C1094b<WeakReference<p212k.f>> c1094b = p212k.f.f61557g;
                        c1094b.getClass();
                        C1094b.a aVar = new C1094b.a();
                        while (aVar.hasNext()) {
                            p212k.f fVar = (p212k.f) ((WeakReference) aVar.next()).get();
                            if (fVar != null) {
                                fVar.d();
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return Unit.f62964a;
        }
    }

    public C() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f37910a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            C5107c.f60731a.getClass();
            InterfaceC1832g interfaceC1832gC = C5107c.f().c(C5107c.f60759v, -1);
            InterfaceC1833h interfaceC1833h = a.f37911a;
            this.f37910a = 1;
            if (interfaceC1832gC.collect(interfaceC1833h, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
