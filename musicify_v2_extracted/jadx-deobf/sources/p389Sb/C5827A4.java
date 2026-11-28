package p389Sb;

import ai.C8537n;
import ai.C8541r;
import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18780h;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19961C;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1721l;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p293O.C4178S;
import p293O.C4219i0;
import p293O.C4224k;
import p293O.C4235n1;
import p293O.C4239p;
import p293O.InterfaceC4190Y;
import p306Oc.C4446c;
import p356R.C4907d;
import p683i1.C19081x;
import p683i1.InterfaceC19043E;
import p683i1.InterfaceC19060c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Sb.A4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5827A4 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4239p<Object> f19578a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4052G f19579b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6106n4 f19580c;

    /* JADX INFO: renamed from: Sb.A4$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.SwipeToRevealKt$anchoredHorizontalDraggable$1$1", m24904f = "SwipeToReveal.kt", m24905l = {C13449BR.inviter_email_id, C13449BR.isActivated, C13449BR.isDownloading}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18780h implements InterfaceC21237p<InterfaceC19060c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public C19961C f19581a;

        /* JADX INFO: renamed from: b */
        public C19960B f19582b;

        /* JADX INFO: renamed from: c */
        public int f19583c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f19584d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C4239p<Object> f19585e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC4052G f19586f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ C6106n4 f19587g;

        /* JADX INFO: renamed from: Sb.A4$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.SwipeToRevealKt$anchoredHorizontalDraggable$1$1$2", m24904f = "SwipeToReveal.kt", m24905l = {224}, m24906m = "invokeSuspend")
        public static final class C26023a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f19588a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C4239p<Object> f19589b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26023a(C4239p<Object> c4239p, Continuation<? super C26023a> continuation) {
                super(2, continuation);
                this.f19589b = c4239p;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C26023a(this.f19589b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((C26023a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                Object objMo6360b;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f19588a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.f19588a = 1;
                    C4239p<Object> c4239p = this.f19589b;
                    if (!c4239p.m6415d()) {
                        C4907d.m7139a("AnchoredDraggableState was configured through a constructor without providing positional and velocity threshold. This overload of settle has been deprecated. Please refer to AnchoredDraggableState#settle(animationSpec) for more information.");
                    }
                    T value = c4239p.f14345g.getValue();
                    InterfaceC4190Y<Object> interfaceC4190YM6414c = c4239p.m6414c();
                    float fM6416e = c4239p.m6416e();
                    C6081k0 c6081k0 = c4239p.f14340b;
                    if (c6081k0 == null) {
                        C19981l.m26531m("positionalThreshold");
                        throw null;
                    }
                    C6113o4 c6113o4 = c4239p.f14341c;
                    if (c6113o4 == null) {
                        C19981l.m26531m("velocityThreshold");
                        throw null;
                    }
                    if (Float.isNaN(fM6416e)) {
                        throw new IllegalArgumentException("The offset provided to computeTarget must not be NaN.");
                    }
                    if (Math.abs(0.0f) > 0.0f) {
                        if (Math.abs(0.0f) >= Math.abs(((Number) c6113o4.invoke()).floatValue())) {
                            objMo6360b = interfaceC4190YM6414c.mo6359a(fM6416e, false);
                            C19981l.m26522d(objMo6360b);
                        } else {
                            Object objMo6359a = interfaceC4190YM6414c.mo6359a(fM6416e, false);
                            C19981l.m26522d(objMo6359a);
                            float fMo6361c = interfaceC4190YM6414c.mo6361c(objMo6359a);
                            Object objMo6359a2 = interfaceC4190YM6414c.mo6359a(fM6416e, true);
                            C19981l.m26522d(objMo6359a2);
                            float fMo6361c2 = interfaceC4190YM6414c.mo6361c(objMo6359a2);
                            boolean z10 = Math.abs(fMo6361c2 - fM6416e) >= Math.abs(((Number) c6081k0.invoke(Float.valueOf(Math.abs(fMo6361c - fMo6361c2)))).floatValue());
                            if (z10) {
                                objMo6360b = objMo6359a;
                            } else {
                                if (z10) {
                                    throw new C8537n();
                                }
                                objMo6360b = objMo6359a2;
                            }
                        }
                    } else {
                        objMo6360b = interfaceC4190YM6414c.mo6360b(fM6416e);
                        C19981l.m26522d(objMo6360b);
                    }
                    if ((c4239p.f14339a.invoke(objMo6360b).booleanValue() ? C4224k.m6384e(c4239p, objMo6360b, this) : C4224k.m6384e(c4239p, value, this)) == enumC18475a) {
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
        public a(C4239p<Object> c4239p, InterfaceC4052G interfaceC4052G, C6106n4 c6106n4, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f19585e = c4239p;
            this.f19586f = interfaceC4052G;
            this.f19587g = c6106n4;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f19585e, this.f19586f, this.f19587g, continuation);
            aVar.f19584d = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC19060c interfaceC19060c, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC19060c, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x008f, code lost:
        
            if (p293O.C4178S.m6335g(r5, r12.f61093a, r1, r11) == r0) goto L26;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC19060c interfaceC19060c;
            C19961C c19961c;
            C19960B c19960b;
            C19081x c19081x;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f19583c;
            C4239p<Object> c4239p = this.f19585e;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC19060c interfaceC19060c2 = (InterfaceC19060c) this.f19584d;
                this.f19584d = interfaceC19060c2;
                this.f19583c = 1;
                Object objM6397c = C4235n1.m6397c(interfaceC19060c2, null, this, 2);
                if (objM6397c != enumC18475a) {
                    interfaceC19060c = interfaceC19060c2;
                    obj = objM6397c;
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                InterfaceC19060c interfaceC19060c3 = (InterfaceC19060c) this.f19584d;
                C8541r.m11034b(obj);
                interfaceC19060c = interfaceC19060c3;
            } else {
                if (i10 == 2) {
                    c19960b = this.f19582b;
                    c19961c = this.f19581a;
                    interfaceC19060c = (InterfaceC19060c) this.f19584d;
                    C8541r.m11034b(obj);
                    c19081x = (C19081x) obj;
                    if (c19081x != null && c19960b.f64583a) {
                        c4239p.m6413b(c19961c.f64584a);
                        C1721l c1721l = new C1721l(c4239p, 1);
                        this.f19584d = null;
                        this.f19581a = null;
                        this.f19582b = null;
                        this.f19583c = 3;
                    }
                    return Unit.f64582a;
                }
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C4101g.m6221c(this.f19586f, null, null, new C26023a(c4239p, null), 3);
            return Unit.f64582a;
            final C19961C c19961c2 = new C19961C();
            final C19960B c19960b2 = new C19960B();
            long j10 = ((C19081x) obj).f61093a;
            final C6106n4 c6106n4 = this.f19587g;
            InterfaceC21237p interfaceC21237p = new InterfaceC21237p() { // from class: Sb.z4
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj2, Object obj3) {
                    C19081x c19081x2 = (C19081x) obj2;
                    float fFloatValue = ((Float) obj3).floatValue();
                    long jM6775m = C4446c.m6775m(c19081x2, true);
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jM6775m >> 32));
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM6775m & 4294967295L));
                    C6106n4 c6106n5 = c6106n4;
                    c6106n5.getClass();
                    boolean z10 = ((float) Math.atan2((double) Math.abs(fIntBitsToFloat2), (double) Math.abs(fIntBitsToFloat))) < c6106n5.f20601d;
                    c19960b2.f64583a = z10;
                    if (z10) {
                        c19081x2.m25297a();
                        c19961c2.f64584a = fFloatValue;
                    }
                    return Unit.f64582a;
                }
            };
            this.f19584d = interfaceC19060c;
            this.f19581a = c19961c2;
            this.f19582b = c19960b2;
            this.f19583c = 2;
            obj = C4178S.m6330b(interfaceC19060c, j10, interfaceC21237p, this);
            if (obj != enumC18475a) {
                c19961c = c19961c2;
                c19960b = c19960b2;
                c19081x = (C19081x) obj;
                if (c19081x != null) {
                    c4239p.m6413b(c19961c.f64584a);
                    C1721l c1721l2 = new C1721l(c4239p, 1);
                    this.f19584d = null;
                    this.f19581a = null;
                    this.f19582b = null;
                    this.f19583c = 3;
                }
                return Unit.f64582a;
            }
            return enumC18475a;
        }
    }

    public C5827A4(C4239p<Object> c4239p, InterfaceC4052G interfaceC4052G, C6106n4 c6106n4) {
        this.f19578a = c4239p;
        this.f19579b = interfaceC4052G;
        this.f19580c = c6106n4;
    }

    @Override // androidx.compose.p555ui.input.pointer.PointerInputEventHandler
    public final Object invoke(InterfaceC19043E interfaceC19043E, Continuation<? super Unit> continuation) {
        Object objM6373b = C4219i0.m6373b(interfaceC19043E, new a(this.f19578a, this.f19579b, this.f19580c, null), continuation);
        return objM6373b == EnumC18475a.COROUTINE_SUSPENDED ? objM6373b : Unit.f64582a;
    }
}
