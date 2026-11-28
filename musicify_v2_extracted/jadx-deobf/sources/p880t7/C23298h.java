package p880t7;

import ai.C8541r;
import bi.AbstractC10064c;
import com.apple.android.music.library3.C12947Q0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p073D7.InterfaceC0810p;
import p212K.EnumC2970O0;
import p292Nj.C4073Q0;
import p292Nj.C4076S0;
import p292Nj.InterfaceC4052G;
import p355Qj.C4853a0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p402T4.C6283B;
import p418U.C6509L;
import p418U.C6510M;
import p423U4.C6611e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: t7.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection2.composables.effects.RowRevealEffectKt$RowRevealEffect$1$1", m24904f = "RowRevealEffect.kt", m24905l = {61}, m24906m = "invokeSuspend")
public final class C23298h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f77876a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23299i f77877b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6611e<InterfaceC0810p> f77878c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f77879d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25516D1<Integer> f77880e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f77881f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C6509L f77882g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC25623t0 f77883h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC25623t0 f77884j;

    /* JADX INFO: renamed from: t7.h$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.composables.effects.RowRevealEffectKt$RowRevealEffect$1$1$1", m24904f = "RowRevealEffect.kt", m24905l = {69}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f77885a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6611e<InterfaceC0810p> f77886b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C23299i f77887c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f77888d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC25516D1<Integer> f77889e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f77890f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ C6509L f77891g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ InterfaceC25623t0 f77892h;

        /* JADX INFO: renamed from: t7.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26270a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ int f77893a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C6509L f77894b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ InterfaceC25623t0 f77895c;

            /* JADX INFO: renamed from: t7.h$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.composables.effects.RowRevealEffectKt$RowRevealEffect$1$1$1$2", m24904f = "RowRevealEffect.kt", m24905l = {71}, m24906m = "emit")
            public static final class C26271a extends AbstractC18775c {

                /* JADX INFO: renamed from: a */
                public C26270a f77896a;

                /* JADX INFO: renamed from: b */
                public /* synthetic */ Object f77897b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C26270a<T> f77898c;

                /* JADX INFO: renamed from: d */
                public int f77899d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C26271a(C26270a<? super T> c26270a, Continuation<? super C26271a> continuation) {
                    super(continuation);
                    this.f77898c = c26270a;
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    this.f77897b = obj;
                    this.f77899d |= Integer.MIN_VALUE;
                    return this.f77898c.m29606c(0, this);
                }
            }

            public C26270a(int i10, C6509L c6509l, InterfaceC25623t0 interfaceC25623t0) {
                this.f77893a = i10;
                this.f77894b = c6509l;
                this.f77895c = interfaceC25623t0;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX INFO: renamed from: c */
            public final Object m29606c(int i10, Continuation<? super Unit> continuation) {
                C26271a c26271a;
                if (continuation instanceof C26271a) {
                    c26271a = (C26271a) continuation;
                    int i11 = c26271a.f77899d;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c26271a.f77899d = i11 - Integer.MIN_VALUE;
                    } else {
                        c26271a = new C26271a(this, continuation);
                    }
                } else {
                    c26271a = new C26271a(this, continuation);
                }
                Object obj = c26271a.f77897b;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i12 = c26271a.f77899d;
                if (i12 == 0) {
                    C8541r.m11034b(obj);
                    c26271a.f77896a = this;
                    c26271a.f77899d = 1;
                    C6509L c6509l = this.f77894b;
                    Object objMo4863a = c6509l.mo4863a(EnumC2970O0.Default, new C6510M(c6509l, i10, this.f77893a, null), c26271a);
                    if (objMo4863a != enumC18475a) {
                        objMo4863a = Unit.f64582a;
                    }
                    if (objMo4863a == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = c26271a.f77896a;
                    C8541r.m11034b(obj);
                }
                ((InterfaceC21222a) this.f77895c.getValue()).invoke();
                return Unit.f64582a;
            }

            @Override // p355Qj.InterfaceC4866h
            public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m29606c(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6611e c6611e, C23299i c23299i, int i10, InterfaceC25516D1 interfaceC25516D1, int i11, C6509L c6509l, InterfaceC25623t0 interfaceC25623t0, Continuation continuation) {
            super(2, continuation);
            this.f77886b = c6611e;
            this.f77887c = c23299i;
            this.f77888d = i10;
            this.f77889e = interfaceC25516D1;
            this.f77890f = i11;
            this.f77891g = c6509l;
            this.f77892h = interfaceC25623t0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C6509L c6509l = this.f77891g;
            InterfaceC25623t0 interfaceC25623t0 = this.f77892h;
            return new a(this.f77886b, this.f77887c, this.f77888d, this.f77889e, this.f77890f, c6509l, interfaceC25623t0, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f77885a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                final C23299i c23299i = this.f77887c;
                final int i11 = this.f77888d;
                final InterfaceC25516D1<Integer> interfaceC25516D1 = this.f77889e;
                final C6611e<InterfaceC0810p> c6611e = this.f77886b;
                InterfaceC4864g interfaceC4864gM16685o = C12947Q0.m16685o(new C4853a0(C0558f.m1097l(new InterfaceC21222a() { // from class: t7.g
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        C6283B items = (C6283B) c6611e.f22350d.getValue();
                        C23299i c23299i2 = c23299i;
                        C19981l.m26525g(items, "items");
                        String rowKey = c23299i2.f77900a;
                        C19981l.m26525g(rowKey, "rowKey");
                        AbstractC10064c.b bVar = new AbstractC10064c.b();
                        int i12 = 0;
                        while (true) {
                            if (!bVar.hasNext()) {
                                i12 = -1;
                                break;
                            }
                            InterfaceC0810p interfaceC0810p = (InterfaceC0810p) bVar.next();
                            if (interfaceC0810p != null && C19981l.m26521c(interfaceC0810p.mo1460a(), rowKey)) {
                                break;
                            }
                            i12++;
                        }
                        Integer numValueOf = i12 < 0 ? null : Integer.valueOf(i12 + i11);
                        if (numValueOf == null || numValueOf.intValue() >= ((Number) interfaceC25516D1.getValue()).intValue()) {
                            return null;
                        }
                        return numValueOf;
                    }
                })));
                C26270a c26270a = new C26270a(this.f77890f, this.f77891g, this.f77892h);
                this.f77885a = 1;
                if (interfaceC4864gM16685o.collect(c26270a, this) == enumC18475a) {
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
    public C23298h(C23299i c23299i, C6611e c6611e, int i10, InterfaceC25516D1 interfaceC25516D1, int i11, C6509L c6509l, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, Continuation continuation) {
        super(2, continuation);
        this.f77877b = c23299i;
        this.f77878c = c6611e;
        this.f77879d = i10;
        this.f77880e = interfaceC25516D1;
        this.f77881f = i11;
        this.f77882g = c6509l;
        this.f77883h = interfaceC25623t0;
        this.f77884j = interfaceC25623t1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InterfaceC25623t0 interfaceC25623t0 = this.f77883h;
        InterfaceC25623t0 interfaceC25623t1 = this.f77884j;
        return new C23298h(this.f77877b, this.f77878c, this.f77879d, this.f77880e, this.f77881f, this.f77882g, interfaceC25623t0, interfaceC25623t1, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C23298h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v11 */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f77876a;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C23299i c23299i = this.f77877b;
                if (!c23299i.f77902c) {
                    return Unit.f64582a;
                }
                a aVar = new a(this.f77878c, c23299i, this.f77879d, this.f77880e, this.f77881f, this.f77882g, this.f77883h, null);
                this.f77876a = 1;
                Object objM6183b = C4076S0.m6183b(5000L, aVar, this);
                this = objM6183b;
                if (objM6183b == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                this = this;
            }
        } catch (C4073Q0 unused) {
            ((InterfaceC21222a) this.f77884j.getValue()).invoke();
        }
        return Unit.f64582a;
    }
}
