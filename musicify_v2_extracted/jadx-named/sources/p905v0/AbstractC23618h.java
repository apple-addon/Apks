package p905v0;

import ai.C8541r;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.playback.C13449BR;
import ee.C18287h;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p108F.C1181H;
import p150H.C1787a;
import p170I.C2047D;
import p170I.C2075R0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p295O1.C4299m;
import p295O1.InterfaceC4289c;
import p335Q.C4699a;
import p335Q.C4700b;
import p335Q.C4701c;
import p335Q.C4702d;
import p335Q.C4703e;
import p335Q.C4705g;
import p335Q.C4706h;
import p335Q.InterfaceC4708j;
import p335Q.InterfaceC4709k;
import p335Q.InterfaceC4711m;
import p355Qj.C4881o0;
import p355Qj.InterfaceC4866h;
import p388Sa.C5815t;
import p419U0.C6543c;
import p419U0.C6546f;
import p438V0.C6984c;
import p438V0.C7017y;
import p438V0.InterfaceC6957C;
import p438V0.InterfaceC7016x;
import p478X0.C7564a;
import p478X0.InterfaceC7568e;
import p786o1.C20962H;
import p786o1.C21004i;
import p786o1.C21008k;
import p786o1.C21024s;
import p786o1.InterfaceC20948A;
import p786o1.InterfaceC21002h;
import p786o1.InterfaceC21022r;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p837qi.C22829a;

/* JADX INFO: renamed from: v0.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC23618h extends InterfaceC4280i.c implements InterfaceC21002h, InterfaceC21022r, InterfaceC20948A {

    /* JADX INFO: renamed from: L */
    public final InterfaceC4709k f78873L;

    /* JADX INFO: renamed from: M */
    public final boolean f78874M;

    /* JADX INFO: renamed from: Q */
    public final float f78875Q;

    /* JADX INFO: renamed from: T */
    public final InterfaceC6957C f78876T;

    /* JADX INFO: renamed from: U */
    public final InterfaceC21222a<C23612b> f78877U;

    /* JADX INFO: renamed from: V */
    public C23621k f78878V;

    /* JADX INFO: renamed from: W */
    public float f78879W;

    /* JADX INFO: renamed from: Y */
    public boolean f78881Y;

    /* JADX INFO: renamed from: X */
    public long f78880X = 0;

    /* JADX INFO: renamed from: Z */
    public final C1181H<InterfaceC4711m> f78882Z = new C1181H<>((Object) null);

    /* JADX INFO: renamed from: v0.h$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.material.ripple.RippleNode$onAttach$1", m24904f = "Ripple.kt", m24905l = {C13449BR.rtlMirror}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f78883a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f78884b;

        /* JADX INFO: renamed from: v0.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26274a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AbstractC23618h f78886a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC4052G f78887b;

            public C26274a(AbstractC23618h abstractC23618h, InterfaceC4052G interfaceC4052G) {
                this.f78886a = abstractC23618h;
                this.f78887b = interfaceC4052G;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                float f10;
                InterfaceC4708j interfaceC4708j = (InterfaceC4708j) obj;
                boolean z10 = interfaceC4708j instanceof InterfaceC4711m;
                AbstractC23618h abstractC23618h = this.f78886a;
                if (!z10) {
                    C23621k c23621k = abstractC23618h.f78878V;
                    if (c23621k == null) {
                        c23621k = new C23621k(abstractC23618h.f78877U, abstractC23618h.f78874M);
                        C21024s.m27795a(abstractC23618h);
                        abstractC23618h.f78878V = c23621k;
                    }
                    boolean z11 = interfaceC4708j instanceof C4705g;
                    ArrayList arrayList = c23621k.f78898d;
                    if (z11) {
                        arrayList.add(interfaceC4708j);
                    } else if (interfaceC4708j instanceof C4706h) {
                        arrayList.remove(((C4706h) interfaceC4708j).f15763a);
                    } else if (interfaceC4708j instanceof C4702d) {
                        arrayList.add(interfaceC4708j);
                    } else if (interfaceC4708j instanceof C4703e) {
                        arrayList.remove(((C4703e) interfaceC4708j).f15757a);
                    } else if (interfaceC4708j instanceof C4700b) {
                        arrayList.add(interfaceC4708j);
                    } else if (interfaceC4708j instanceof C4701c) {
                        arrayList.remove(((C4701c) interfaceC4708j).f15756a);
                    } else if (interfaceC4708j instanceof C4699a) {
                        arrayList.remove(((C4699a) interfaceC4708j).f15755a);
                    }
                    InterfaceC4708j interfaceC4708j2 = (InterfaceC4708j) C10083v.m14457m0(arrayList);
                    if (!C19981l.m26521c(c23621k.f78899e, interfaceC4708j2)) {
                        InterfaceC4052G interfaceC4052G = this.f78887b;
                        if (interfaceC4708j2 != null) {
                            C23612b c23612bInvoke = c23621k.f78896b.invoke();
                            boolean z12 = interfaceC4708j2 instanceof C4705g;
                            if (z12) {
                                f10 = c23612bInvoke.f78857c;
                            } else if (interfaceC4708j2 instanceof C4702d) {
                                f10 = c23612bInvoke.f78856b;
                            } else {
                                f10 = interfaceC4708j2 instanceof C4700b ? c23612bInvoke.f78855a : 0.0f;
                            }
                            C2075R0<Float> c2075r0 = C23617g.f78872a;
                            if (!z12 && ((interfaceC4708j2 instanceof C4702d) || (interfaceC4708j2 instanceof C4700b))) {
                                c2075r0 = new C2075R0<>(45, C2047D.f6662d, 2);
                            }
                            C4101g.m6221c(interfaceC4052G, null, null, new C23619i(c23621k, f10, c2075r0, null), 3);
                        } else {
                            InterfaceC4708j interfaceC4708j3 = c23621k.f78899e;
                            C2075R0<Float> c2075r1 = C23617g.f78872a;
                            boolean z13 = interfaceC4708j3 instanceof C4705g;
                            C2075R0<Float> c2075r2 = C23617g.f78872a;
                            if (!z13 && !(interfaceC4708j3 instanceof C4702d) && (interfaceC4708j3 instanceof C4700b)) {
                                c2075r2 = new C2075R0<>(C13449BR.friendsSetting, C2047D.f6662d, 2);
                            }
                            C4101g.m6221c(interfaceC4052G, null, null, new C23620j(c23621k, c2075r2, null), 3);
                        }
                        c23621k.f78899e = interfaceC4708j2;
                    }
                } else if (abstractC23618h.f78881Y) {
                    abstractC23618h.m29971r2((InterfaceC4711m) interfaceC4708j);
                } else {
                    abstractC23618h.f78882Z.m2024g(interfaceC4708j);
                }
                return Unit.f64582a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = AbstractC23618h.this.new a(continuation);
            aVar.f78884b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f78883a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f78884b;
                AbstractC23618h abstractC23618h = AbstractC23618h.this;
                C4881o0 c4881o0Mo6987c = abstractC23618h.f78873L.mo6987c();
                C26274a c26274a = new C26274a(abstractC23618h, interfaceC4052G);
                this.f78883a = 1;
                c4881o0Mo6987c.getClass();
                if (C4881o0.m7109l(c4881o0Mo6987c, c26274a, this) == enumC18475a) {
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

    public AbstractC23618h(InterfaceC4709k interfaceC4709k, boolean z10, float f10, InterfaceC6957C interfaceC6957C, InterfaceC21222a interfaceC21222a) {
        this.f78873L = interfaceC4709k;
        this.f78874M = z10;
        this.f78875Q = f10;
        this.f78876T = interfaceC6957C;
        this.f78877U = interfaceC21222a;
    }

    @Override // p786o1.InterfaceC20948A
    /* JADX INFO: renamed from: f */
    public final void mo6423f(long j10) {
        float fMo6312A1;
        this.f78881Y = true;
        InterfaceC4289c interfaceC4289c = C21008k.m27770g(this).f68150b0;
        this.f78880X = C4299m.m6495c(j10);
        float f10 = this.f78875Q;
        if (Float.isNaN(f10)) {
            long j11 = this.f78880X;
            float f11 = C23613c.f78859a;
            float fM8835d = C6546f.m8835d(j11);
            fMo6312A1 = C6543c.m8813c((((long) Float.floatToRawIntBits(C6546f.m8833b(j11))) & 4294967295L) | (Float.floatToRawIntBits(fM8835d) << 32)) / 2.0f;
            if (this.f78874M) {
                fMo6312A1 += interfaceC4289c.mo6312A1(C23613c.f78859a);
            }
        } else {
            fMo6312A1 = interfaceC4289c.mo6312A1(f10);
        }
        this.f78879W = fMo6312A1;
        C1181H<InterfaceC4711m> c1181h = this.f78882Z;
        Object[] objArr = c1181h.f3536a;
        int i10 = c1181h.f3537b;
        for (int i11 = 0; i11 < i10; i11++) {
            m29971r2((InterfaceC4711m) objArr[i11]);
        }
        c1181h.m2027j();
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: g2 */
    public final boolean mo4788g2() {
        return false;
    }

    @Override // p786o1.InterfaceC21022r
    /* JADX INFO: renamed from: i */
    public final void mo4790i(C20962H c20962h) throws Throwable {
        long j10;
        c20962h.mo10035Z1();
        C23621k c23621k = this.f78878V;
        C7564a c7564a = c20962h.f68192a;
        if (c23621k != null) {
            float f10 = this.f78879W;
            long jMo9332a = this.f78876T.mo9332a();
            float fFloatValue = c23621k.f78897c.m3481d().floatValue();
            if (fFloatValue > 0.0f) {
                long jM9469b = C7017y.m9469b(jMo9332a, fFloatValue);
                if (c23621k.f78895a) {
                    float fM8835d = C6546f.m8835d(c7564a.mo10050c());
                    float fM8833b = C6546f.m8833b(c7564a.mo10050c());
                    C7564a.b bVar = c7564a.f25710b;
                    long jM10022d = bVar.m10022d();
                    bVar.m10019a().save();
                    try {
                        bVar.f25717a.m10032g(0.0f, 0.0f, fM8835d, fM8833b, 1);
                        j10 = jM10022d;
                        try {
                            InterfaceC7568e.m10045k1(c20962h, jM9469b, f10, 0L, null, null, 0, 124);
                            C1787a.m3023i(bVar, j10);
                        } catch (Throwable th2) {
                            th = th2;
                            C1787a.m3023i(bVar, j10);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        j10 = jM10022d;
                    }
                } else {
                    InterfaceC7568e.m10045k1(c20962h, jM9469b, f10, 0L, null, null, 0, 124);
                }
            }
        }
        C23611a c23611a = (C23611a) this;
        InterfaceC7016x interfaceC7016xM10019a = c7564a.f25710b.m10019a();
        C23616f c23616f = c23611a.f78854b0;
        if (c23616f != null) {
            c23616f.m29970e(c23611a.f78880X, C22829a.m29134b(c23611a.f78879W), c23611a.f78876T.mo9332a(), c23611a.f78877U.invoke().f78858d);
            c23616f.draw(C6984c.m9427b(interfaceC7016xM10019a));
        }
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: j2 */
    public final void mo2987j2() {
        C4101g.m6221c(m6437f2(), null, null, new a(null), 3);
    }

    /* JADX INFO: renamed from: r2 */
    public final void m29971r2(InterfaceC4711m interfaceC4711m) {
        if (!(interfaceC4711m instanceof InterfaceC4711m.b)) {
            if (interfaceC4711m instanceof InterfaceC4711m.c) {
                InterfaceC4711m.b bVar = ((InterfaceC4711m.c) interfaceC4711m).f15772a;
                C23616f c23616f = ((C23611a) this).f78854b0;
                if (c23616f != null) {
                    c23616f.m29969d();
                    return;
                }
                return;
            }
            if (interfaceC4711m instanceof InterfaceC4711m.a) {
                InterfaceC4711m.b bVar2 = ((InterfaceC4711m.a) interfaceC4711m).f15770a;
                C23616f c23616f2 = ((C23611a) this).f78854b0;
                if (c23616f2 != null) {
                    c23616f2.m29969d();
                    return;
                }
                return;
            }
            return;
        }
        InterfaceC4711m.b bVar3 = (InterfaceC4711m.b) interfaceC4711m;
        long j10 = this.f78880X;
        float f10 = this.f78879W;
        C23611a c23611a = (C23611a) this;
        C23614d c23614d = c23611a.f78853a0;
        if (c23614d == null) {
            Object obj = (View) C21004i.m27763a(c23611a, AndroidCompositionLocals_androidKt.f30413f);
            while (!(obj instanceof ViewGroup)) {
                ViewParent parent = ((View) obj).getParent();
                if (!(parent instanceof View)) {
                    throw new IllegalArgumentException(("Couldn't find a valid parent for " + obj + ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?").toString());
                }
                obj = parent;
            }
            ViewGroup viewGroup = (ViewGroup) obj;
            int childCount = viewGroup.getChildCount();
            int i10 = 0;
            while (true) {
                if (i10 >= childCount) {
                    C23614d c23614d2 = new C23614d(viewGroup.getContext());
                    viewGroup.addView(c23614d2);
                    c23614d = c23614d2;
                    break;
                } else {
                    View childAt = viewGroup.getChildAt(i10);
                    if (childAt instanceof C23614d) {
                        c23614d = (C23614d) childAt;
                        break;
                    }
                    i10++;
                }
            }
            c23611a.f78853a0 = c23614d;
            C19981l.m26522d(c23614d);
        }
        C18287h c18287h = c23614d.f78863d;
        C23616f c23616f3 = (C23616f) ((LinkedHashMap) c18287h.f58773a).get(c23611a);
        if (c23616f3 == null) {
            ArrayList arrayList = c23614d.f78862c;
            C19981l.m26525g(arrayList, "<this>");
            c23616f3 = (C23616f) (arrayList.isEmpty() ? null : arrayList.remove(0));
            LinkedHashMap linkedHashMap = (LinkedHashMap) c18287h.f58774b;
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) c18287h.f58773a;
            if (c23616f3 == null) {
                int i11 = c23614d.f78864e;
                ArrayList arrayList2 = c23614d.f78861b;
                if (i11 > C10076o.m14389s(arrayList2)) {
                    c23616f3 = new C23616f(c23614d.getContext());
                    c23614d.addView(c23616f3);
                    arrayList2.add(c23616f3);
                } else {
                    c23616f3 = (C23616f) arrayList2.get(c23614d.f78864e);
                    InterfaceC23615e interfaceC23615e = (InterfaceC23615e) linkedHashMap.get(c23616f3);
                    if (interfaceC23615e != null) {
                        interfaceC23615e.mo29965n1();
                        C23616f c23616f4 = (C23616f) linkedHashMap2.get(interfaceC23615e);
                        if (c23616f4 != null) {
                        }
                        linkedHashMap2.remove(interfaceC23615e);
                        c23616f3.m29968c();
                    }
                }
                int i12 = c23614d.f78864e;
                if (i12 < c23614d.f78860a - 1) {
                    c23614d.f78864e = i12 + 1;
                } else {
                    c23614d.f78864e = 0;
                }
            }
            linkedHashMap2.put(c23611a, c23616f3);
            linkedHashMap.put(c23616f3, c23611a);
        }
        C23616f c23616f5 = c23616f3;
        c23616f5.m29967b(bVar3, c23611a.f78874M, j10, C22829a.m29134b(f10), c23611a.f78876T.mo9332a(), c23611a.f78877U.invoke().f78858d, new C5815t(c23611a, 9));
        c23611a.f78854b0 = c23616f5;
        C21024s.m27795a(c23611a);
    }
}
