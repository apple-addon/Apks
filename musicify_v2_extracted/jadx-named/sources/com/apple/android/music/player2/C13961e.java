package com.apple.android.music.player2;

import ai.C8541r;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9146P;
import androidx.window.layout.adapter.sidecar.SidecarCompat;
import bi.C10083v;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p093E5.C1001c;
import p114F5.C1289k;
import p135G5.C1556l;
import p135G5.C1557m;
import p135G5.C1558n;
import p135G5.C1561q;
import p135G5.InterfaceC1546b;
import p135G5.InterfaceC1553i;
import p156H5.InterfaceC1899a;
import p197J5.C2830g;
import p292Nj.C4087Y;
import p292Nj.InterfaceC4052G;
import p355Qj.C4854b;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC21971G;

/* JADX INFO: renamed from: com.apple.android.music.player2.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player2.FullScreenVideoActivity$setupListeners$2", m24904f = "FullScreenVideoActivity.kt", m24905l = {C13449BR.reaction}, m24906m = "invokeSuspend")
public final class C13961e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f48677a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FullScreenVideoActivity f48678b;

    /* JADX INFO: renamed from: com.apple.android.music.player2.e$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player2.FullScreenVideoActivity$setupListeners$2$1", m24904f = "FullScreenVideoActivity.kt", m24905l = {C13449BR.recyclerViewPool}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f48679a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ FullScreenVideoActivity f48680b;

        /* JADX INFO: renamed from: com.apple.android.music.player2.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26176a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ FullScreenVideoActivity f48681a;

            public C26176a(FullScreenVideoActivity fullScreenVideoActivity) {
                this.f48681a = fullScreenVideoActivity;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                Iterable iterable = (Iterable) ((C1558n) obj).f5090a;
                ArrayList arrayList = new ArrayList();
                for (T t9 : iterable) {
                    if (t9 instanceof InterfaceC1546b) {
                        arrayList.add(t9);
                    }
                }
                InterfaceC1546b interfaceC1546b = (InterfaceC1546b) C10083v.m14448d0(arrayList);
                int i10 = FullScreenVideoActivity.f48494n0;
                if (interfaceC1546b != null) {
                    interfaceC1546b.mo2658a();
                }
                Objects.toString(interfaceC1546b);
                FullScreenVideoActivity fullScreenVideoActivity = this.f48681a;
                AbstractC21971G abstractC21971G = fullScreenVideoActivity.f48501j0;
                if (abstractC21971G == null) {
                    C19981l.m26531m("binding");
                    throw null;
                }
                abstractC21971G.mo28602p0(FullScreenVideoActivity.m17532S(fullScreenVideoActivity, interfaceC1546b));
                fullScreenVideoActivity.m17534U().setTableTopPosture(FullScreenVideoActivity.m17532S(fullScreenVideoActivity, interfaceC1546b));
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FullScreenVideoActivity fullScreenVideoActivity, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f48680b = fullScreenVideoActivity;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f48680b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            SidecarCompat sidecarCompat;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f48679a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC1553i.a aVar = InterfaceC1553i.f5077m;
                FullScreenVideoActivity fullScreenVideoActivity = this.f48680b;
                aVar.getClass();
                Object obj2 = (InterfaceC1899a) InterfaceC1553i.a.f5079b.getValue();
                if (obj2 == null) {
                    C2830g c2830g = C2830g.f9273c;
                    if (C2830g.f9273c == null) {
                        ReentrantLock reentrantLock = C2830g.f9274d;
                        reentrantLock.lock();
                        try {
                            if (C2830g.f9273c == null) {
                                try {
                                    C1289k c1289kM13922b = SidecarCompat.C9545a.m13922b();
                                    if (c1289kM13922b != null) {
                                        C1289k other = C1289k.f3915f;
                                        C19981l.m26525g(other, "other");
                                        Object value = c1289kM13922b.f3920e.getValue();
                                        C19981l.m26524f(value, "getValue(...)");
                                        Object value2 = other.f3920e.getValue();
                                        C19981l.m26524f(value2, "getValue(...)");
                                        if (((BigInteger) value).compareTo((BigInteger) value2) >= 0) {
                                            sidecarCompat = new SidecarCompat(fullScreenVideoActivity);
                                            if (!sidecarCompat.m13920e()) {
                                            }
                                        }
                                        C2830g.f9273c = new C2830g(sidecarCompat);
                                    }
                                } catch (Throwable unused) {
                                }
                                sidecarCompat = null;
                                C2830g.f9273c = new C2830g(sidecarCompat);
                            }
                            Unit unit = Unit.f64582a;
                            reentrantLock.unlock();
                        } catch (Throwable th2) {
                            reentrantLock.unlock();
                            throw th2;
                        }
                    }
                    obj2 = C2830g.f9273c;
                    C19981l.m26522d(obj2);
                }
                new C1561q();
                new C1001c();
                C1557m c1557m = new C1557m();
                c1557m.f5089a = obj2;
                InterfaceC1553i.a.f5080c.getClass();
                C4854b c4854bM16678h = C12947Q0.m16678h(new C1556l(c1557m, this.f48680b, null));
                C7858c c7858c = C4087Y.f13770a;
                InterfaceC4864g interfaceC4864gM16696z = C12947Q0.m16696z(c4854bM16678h, C6890q.f23247a);
                C26176a c26176a = new C26176a(this.f48680b);
                this.f48679a = 1;
                if (interfaceC4864gM16696z.collect(c26176a, this) == enumC18475a) {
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
    public C13961e(FullScreenVideoActivity fullScreenVideoActivity, Continuation<? super C13961e> continuation) {
        super(2, continuation);
        this.f48678b = fullScreenVideoActivity;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13961e(this.f48678b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13961e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f48677a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            FullScreenVideoActivity fullScreenVideoActivity = this.f48678b;
            AbstractC9187u.b bVar = AbstractC9187u.b.STARTED;
            a aVar = new a(fullScreenVideoActivity, null);
            this.f48677a = 1;
            if (C9146P.m12786a(fullScreenVideoActivity.f63366a, bVar, aVar, this) == enumC18475a) {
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
