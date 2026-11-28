package p469Wb;

import ai.C8537n;
import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18780h;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19961C;
import la.C20236f0;
import p210Ji.C2933e;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p293O.C4178S;
import p293O.C4235n1;
import p295O1.C4305s;
import p314P.C4544e;
import p476Wi.C7508v;
import p683i1.C19081x;
import p683i1.InterfaceC19060c;
import p703j1.C19258a;
import p703j1.C19259b;
import p703j1.C19261d;
import p803oi.InterfaceC21237p;
import p837qi.C22829a;
import p902ui.C23539j;

/* JADX INFO: renamed from: Wb.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsGestureKt$swipeActionsGesture$2", m24904f = "SwipeActionsGesture.kt", m24905l = {50, 71, 87}, m24906m = "invokeSuspend")
public final class C7460w extends AbstractC18780h implements InterfaceC21237p<InterfaceC19060c, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public C19960B f25294a;

    /* JADX INFO: renamed from: b */
    public C19961C f25295b;

    /* JADX INFO: renamed from: c */
    public int f25296c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f25297d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C7456s f25298e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f25299f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C7435A f25300g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C7508v f25301h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC4052G f25302j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C7439b f25303k;

    /* JADX INFO: renamed from: Wb.w$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsGestureKt$swipeActionsGesture$2$3", m24904f = "SwipeActionsGesture.kt", m24905l = {94}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f25304a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C7435A f25305b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ float f25306c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C7456s f25307d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f25308e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C7435A c7435a, float f10, C7456s c7456s, int i10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f25305b = c7435a;
            this.f25306c = f10;
            this.f25307d = c7456s;
            this.f25308e = i10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f25305b, this.f25306c, this.f25307d, this.f25308e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f25304a;
            C7435A c7435a = this.f25305b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f25304a = 1;
                if (c7435a.m9886g(this.f25306c, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            float fMo31756a = c7435a.f25182e.mo31756a();
            int i11 = this.f25308e;
            C7456s c7456s = this.f25307d;
            if (fMo31756a == 0.0f) {
                c7456s.m9892a(i11);
            } else {
                c7456s.m9893b(Integer.valueOf(i11));
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7460w(C7456s c7456s, int i10, C7435A c7435a, C7508v c7508v, InterfaceC4052G interfaceC4052G, C7439b c7439b, Continuation<? super C7460w> continuation) {
        super(2, continuation);
        this.f25298e = c7456s;
        this.f25299f = i10;
        this.f25300g = c7435a;
        this.f25301h = c7508v;
        this.f25302j = interfaceC4052G;
        this.f25303k = c7439b;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C7460w c7460w = new C7460w(this.f25298e, this.f25299f, this.f25300g, this.f25301h, this.f25302j, this.f25303k, continuation);
        c7460w.f25297d = obj;
        return c7460w;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC19060c interfaceC19060c, Continuation<? super Unit> continuation) {
        return ((C7460w) create(interfaceC19060c, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b3, code lost:
    
        if (r14 > (r12 - r13)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00bf, code lost:
    
        if (r14 < r13) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c3, code lost:
    
        return kotlin.Unit.f64582a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0123, code lost:
    
        if (p293O.C4178S.m6335g(r8, r4.f61093a, r2, r17) == r1) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC19060c interfaceC19060c;
        Object objM6397c;
        C19960B c19960b;
        Object objM6330b;
        InterfaceC19060c interfaceC19060c2;
        C19961C c19961c;
        Integer num;
        C19081x c19081x;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f25296c;
        C7508v c7508v = this.f25301h;
        C7435A c7435a = this.f25300g;
        C7456s c7456s = this.f25298e;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            interfaceC19060c = (InterfaceC19060c) this.f25297d;
            this.f25297d = interfaceC19060c;
            this.f25296c = 1;
            objM6397c = C4235n1.m6397c(interfaceC19060c, null, this, 2);
            if (objM6397c != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            interfaceC19060c = (InterfaceC19060c) this.f25297d;
            C8541r.m11034b(obj);
            objM6397c = obj;
        } else {
            if (i10 == 2) {
                c19961c = this.f25295b;
                C19960B c19960b2 = this.f25294a;
                InterfaceC19060c interfaceC19060c3 = (InterfaceC19060c) this.f25297d;
                C8541r.m11034b(obj);
                interfaceC19060c2 = interfaceC19060c3;
                c19960b = c19960b2;
                objM6330b = obj;
                c19081x = (C19081x) objM6330b;
                if (c19081x == null && c19960b.f64583a) {
                    c7435a.m9881b(c19961c.f64584a);
                    C4544e c4544e = new C4544e(c7508v, 2, c7435a);
                    this.f25297d = null;
                    this.f25294a = null;
                    this.f25295b = null;
                    this.f25296c = 3;
                } else {
                    c7456s.m9893b(null);
                }
                return Unit.f64582a;
            }
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        C4101g.m6221c(this.f25302j, null, null, new a(c7435a, C4305s.m6526b(c7508v.m9959c(C2933e.m4756b(Float.MAX_VALUE, Float.MAX_VALUE))), this.f25298e, this.f25299f, null), 3);
        return Unit.f64582a;
        C19081x c19081x2 = (C19081x) objM6397c;
        if (((Integer) c7456s.f25282a.getValue()) != null && ((num = (Integer) c7456s.f25282a.getValue()) == null || num.intValue() != this.f25299f)) {
            c7456s.m9893b(null);
        }
        long jMo25272a = interfaceC19060c.mo25272a();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c19081x2.f61095c >> 32));
        EnumC7437C enumC7437C = (EnumC7437C) c7435a.f25186i.getValue();
        if (enumC7437C != null && (r13 = C23539j.m29860h(C22829a.m29134b(c7435a.m9883d()), 0, (r12 = (int) (jMo25272a >> 32)))) > 0) {
            int i11 = C7457t.f25283a[enumC7437C.ordinal()];
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new C8537n();
                }
            }
            return Unit.f64582a;
        }
        C19259b c19259b = (C19259b) c7508v.f25487c;
        C19261d c19261d = c19259b.f61552a;
        C19258a[] c19258aArr = c19261d.f61560d;
        C20236f0.m26740v(c19258aArr, null, 0, c19258aArr.length);
        c19261d.f61561e = 0;
        C19261d c19261d2 = c19259b.f61553b;
        C19258a[] c19258aArr2 = c19261d2.f61560d;
        C20236f0.m26740v(c19258aArr2, null, 0, c19258aArr2.length);
        c19261d2.f61561e = 0;
        c19259b.f61554c = 0L;
        c19960b = new C19960B();
        C19961C c19961c2 = new C19961C();
        C7459v c7459v = new C7459v(c7435a, this.f25303k, c19960b, c19961c2);
        this.f25297d = interfaceC19060c;
        this.f25294a = c19960b;
        this.f25295b = c19961c2;
        this.f25296c = 2;
        objM6330b = C4178S.m6330b(interfaceC19060c, c19081x2.f61093a, c7459v, this);
        if (objM6330b != enumC18475a) {
            interfaceC19060c2 = interfaceC19060c;
            c19961c = c19961c2;
            c19081x = (C19081x) objM6330b;
            if (c19081x == null) {
            }
            c7456s.m9893b(null);
            return Unit.f64582a;
        }
        return enumC18475a;
    }
}
