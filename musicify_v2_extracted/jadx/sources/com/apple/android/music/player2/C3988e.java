package com.apple.android.music.player2;

import Qj.C1823b;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import androidx.lifecycle.AbstractC2922u;
import androidx.window.layout.adapter.sidecar.SidecarCompat;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.player2.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player2.FullScreenVideoActivity$setupListeners$2", f = "FullScreenVideoActivity.kt", l = {BR.reaction}, m = "invokeSuspend")
public final class C3988e extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FullScreenVideoActivity f47393b;

    /* JADX INFO: renamed from: com.apple.android.music.player2.e$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player2.FullScreenVideoActivity$setupListeners$2$1", f = "FullScreenVideoActivity.kt", l = {BR.recyclerViewPool}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ FullScreenVideoActivity f47395b;

        /* JADX INFO: renamed from: com.apple.android.music.player2.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0555a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ FullScreenVideoActivity f47396a;

            public C0555a(FullScreenVideoActivity fullScreenVideoActivity) {
                this.f47396a = fullScreenVideoActivity;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                Iterable iterable = (Iterable) ((G5.n) obj).f5052a;
                ArrayList arrayList = new ArrayList();
                for (T t9 : iterable) {
                    if (t9 instanceof G5.b) {
                        arrayList.add(t9);
                    }
                }
                G5.b bVar = (G5.b) p042bi.v.d0(arrayList);
                int i10 = FullScreenVideoActivity.f47214n0;
                if (bVar != null) {
                    bVar.a();
                }
                Objects.toString(bVar);
                FullScreenVideoActivity fullScreenVideoActivity = this.f47396a;
                p338q8.G g10 = fullScreenVideoActivity.f47221j0;
                if (g10 == null) {
                    kotlin.jvm.internal.l.m("binding");
                    throw null;
                }
                g10.p0(FullScreenVideoActivity.S(fullScreenVideoActivity, bVar));
                fullScreenVideoActivity.U().setTableTopPosture(FullScreenVideoActivity.S(fullScreenVideoActivity, bVar));
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FullScreenVideoActivity fullScreenVideoActivity, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f47395b = fullScreenVideoActivity;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f47395b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            SidecarCompat sidecarCompat;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f47394a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                G5.i.a aVar2 = G5.i.f5039m;
                FullScreenVideoActivity fullScreenVideoActivity = this.f47395b;
                aVar2.getClass();
                Object obj2 = (H5.a) G5.i.a.f5041b.getValue();
                if (obj2 == null) {
                    J5.g gVar = J5.g.f9162c;
                    if (J5.g.f9162c == null) {
                        ReentrantLock reentrantLock = J5.g.f9163d;
                        reentrantLock.lock();
                        try {
                            if (J5.g.f9162c == null) {
                                try {
                                    F5.k kVarB = SidecarCompat.a.b();
                                    if (kVarB != null) {
                                        F5.k other = F5.k.f3902f;
                                        kotlin.jvm.internal.l.g(other, "other");
                                        Object value = kVarB.f3907e.getValue();
                                        kotlin.jvm.internal.l.f(value, "getValue(...)");
                                        Object value2 = other.f3907e.getValue();
                                        kotlin.jvm.internal.l.f(value2, "getValue(...)");
                                        if (((BigInteger) value).compareTo((BigInteger) value2) >= 0) {
                                            sidecarCompat = new SidecarCompat(fullScreenVideoActivity);
                                            if (!sidecarCompat.e()) {
                                            }
                                        }
                                        J5.g.f9162c = new J5.g(sidecarCompat);
                                    }
                                } catch (Throwable unused) {
                                }
                                sidecarCompat = null;
                                J5.g.f9162c = new J5.g(sidecarCompat);
                            }
                            Unit unit = Unit.f62964a;
                            reentrantLock.unlock();
                        } catch (Throwable th2) {
                            reentrantLock.unlock();
                            throw th2;
                        }
                    }
                    obj2 = J5.g.f9162c;
                    kotlin.jvm.internal.l.d(obj2);
                }
                new G5.q();
                new E5.c();
                G5.m mVar = new G5.m();
                mVar.f5051a = obj2;
                G5.i.a.f5042c.getClass();
                C1823b c1823bH = Q0.h(new G5.l(mVar, this.f47395b, null));
                Xj.c cVar = Nj.Y.f13596a;
                InterfaceC1832g interfaceC1832gZ = Q0.z(c1823bH, Uj.q.f22955a);
                C0555a c0555a = new C0555a(this.f47395b);
                this.f47394a = 1;
                if (interfaceC1832gZ.collect(c0555a, this) == aVar) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3988e(FullScreenVideoActivity fullScreenVideoActivity, Continuation<? super C3988e> continuation) {
        super(2, continuation);
        this.f47393b = fullScreenVideoActivity;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3988e(this.f47393b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3988e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f47392a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            FullScreenVideoActivity fullScreenVideoActivity = this.f47393b;
            AbstractC2922u.b bVar = AbstractC2922u.b.STARTED;
            a aVar2 = new a(fullScreenVideoActivity, null);
            this.f47392a = 1;
            if (androidx.lifecycle.P.a(fullScreenVideoActivity.f61764a, bVar, aVar2, this) == aVar) {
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
