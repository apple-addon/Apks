package p215K2;

import ai.C8535l;
import ai.C8537n;
import ai.C8540q;
import ai.C8541r;
import ai.C8543t;
import bi.C10083v;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19962D;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p019Aj.AbstractC0144C;
import p234L0.C3408a;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.C4125s;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4123r;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4864g;
import p537Zj.C8348c;
import p537Zj.C8349d;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K2.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3133m<T> implements InterfaceC3125i<T> {

    /* JADX INFO: renamed from: a */
    public final C3099P f10159a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC3113c<T> f10160b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4052G f10161c;

    /* JADX INFO: renamed from: f */
    public int f10164f;

    /* JADX INFO: renamed from: g */
    public C4059J0 f10165g;

    /* JADX INFO: renamed from: i */
    public final C3133m<T>.a f10167i;

    /* JADX INFO: renamed from: l */
    public final C3122g0<AbstractC3108Z.a<T>> f10170l;

    /* JADX INFO: renamed from: d */
    public final C4877m0 f10162d = new C4877m0(new C3137o(this, null));

    /* JADX INFO: renamed from: e */
    public final C8348c f10163e = C8349d.m10877a();

    /* JADX INFO: renamed from: h */
    public final C3094K f10166h = new C3094K();

    /* JADX INFO: renamed from: j */
    public final C8543t f10168j = C8535l.m11031b(new C3086C(this));

    /* JADX INFO: renamed from: k */
    public final C8543t f10169k = C8535l.m11031b(new C3135n(this));

    /* JADX INFO: renamed from: K2.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AbstractC0144C {

        /* JADX INFO: renamed from: c */
        public List<? extends InterfaceC21237p<? super InterfaceC3106X<T>, ? super Continuation<? super Unit>, ? extends Object>> f10171c;

        public a(List<? extends InterfaceC21237p<? super InterfaceC3106X<T>, ? super Continuation<? super Unit>, ? extends Object>> list) {
            super(2);
            this.f10171c = C10083v.m14426M0(list);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
        
            if (r7 == r1) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
        
            if (r7 == r1) goto L27;
         */
        @Override // p019Aj.AbstractC0144C
        /* JADX INFO: renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object mo323d(AbstractC18775c abstractC18775c) throws C3111b {
            C3127j c3127j;
            C3115d c3115d;
            if (abstractC18775c instanceof C3127j) {
                c3127j = (C3127j) abstractC18775c;
                int i10 = c3127j.f10133d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c3127j.f10133d = i10 - Integer.MIN_VALUE;
                } else {
                    c3127j = new C3127j(this, abstractC18775c);
                }
            } else {
                c3127j = new C3127j(this, abstractC18775c);
            }
            Object objM4925f = c3127j.f10131b;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c3127j.f10133d;
            if (i11 == 0) {
                C8541r.m11034b(objM4925f);
                List<? extends InterfaceC21237p<? super InterfaceC3106X<T>, ? super Continuation<? super Unit>, ? extends Object>> list = this.f10171c;
                C3133m<T> c3133m = C3133m.this;
                if (list == null || list.isEmpty()) {
                    c3127j.f10130a = this;
                    c3127j.f10133d = 1;
                    objM4925f = C3133m.m4925f(c3133m, false, c3127j);
                } else {
                    InterfaceC3107Y interfaceC3107YM4926g = c3133m.m4926g();
                    C3131l c3131l = new C3131l(c3133m, this, null);
                    c3127j.f10130a = this;
                    c3127j.f10133d = 2;
                    objM4925f = interfaceC3107YM4926g.mo4911c(c3131l, c3127j);
                }
                return enumC18475a;
            }
            if (i11 == 1) {
                this = c3127j.f10130a;
                C8541r.m11034b(objM4925f);
                c3115d = (C3115d) objM4925f;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = c3127j.f10130a;
                C8541r.m11034b(objM4925f);
                c3115d = (C3115d) objM4925f;
            }
            C3133m.this.f10166h.m4901b(c3115d);
            return Unit.f64582a;
        }
    }

    public C3133m(C3099P c3099p, List list, InterfaceC3113c interfaceC3113c, InterfaceC4052G interfaceC4052G) {
        this.f10159a = c3099p;
        this.f10160b = interfaceC3113c;
        this.f10161c = interfaceC4052G;
        this.f10167i = new a(list);
        this.f10170l = new C3122g0<>(interfaceC4052G, new C3089F(this), C3090G.f10025a, new C3091H(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: b */
    public static final Object m4921b(C3133m c3133m, AbstractC18775c abstractC18775c) {
        C3139p c3139p;
        C8348c c8348c;
        c3133m.getClass();
        if (abstractC18775c instanceof C3139p) {
            c3139p = (C3139p) abstractC18775c;
            int i10 = c3139p.f10198e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3139p.f10198e = i10 - Integer.MIN_VALUE;
            } else {
                c3139p = new C3139p(c3133m, abstractC18775c);
            }
        } else {
            c3139p = new C3139p(c3133m, abstractC18775c);
        }
        Object obj = c3139p.f10196c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3139p.f10198e;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c3139p.f10194a = c3133m;
            c8348c = c3133m.f10163e;
            c3139p.f10195b = c8348c;
            c3139p.f10198e = 1;
            if (c8348c.mo10873a(c3139p) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8348c c8348c2 = c3139p.f10195b;
            C3133m c3133m2 = c3139p.f10194a;
            C8541r.m11034b(obj);
            c8348c = c8348c2;
            c3133m = c3133m2;
        }
        try {
            int i12 = c3133m.f10164f - 1;
            c3133m.f10164f = i12;
            if (i12 == 0) {
                C4059J0 c4059j0 = c3133m.f10165g;
                if (c4059j0 != null) {
                    c4059j0.mo6132a(null);
                }
                c3133m.f10165g = null;
            }
            Unit unit = Unit.f64582a;
            return Unit.f64582a;
        } finally {
            c8348c.mo10874b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0079, code lost:
    
        if (r9 == r1) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007c, code lost:
    
        r8 = r11;
        r11 = r9;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00bd, code lost:
    
        if (r9 == r1) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [K2.m, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v15, types: [Nj.r] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v9, types: [K2.m] */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m4922c(C3133m c3133m, AbstractC3108Z.a aVar, AbstractC18775c abstractC18775c) {
        C3143r c3143r;
        InterfaceC4123r interfaceC4123r;
        C4125s c4125s;
        ?? r10;
        InterfaceC21237p<T, Continuation<? super T>, Object> interfaceC21237p;
        InterfaceC18310e interfaceC18310e;
        Object objMo4911c;
        ?? r11;
        c3133m.getClass();
        if (abstractC18775c instanceof C3143r) {
            c3143r = (C3143r) abstractC18775c;
            int i10 = c3143r.f10209f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3143r.f10209f = i10 - Integer.MIN_VALUE;
            } else {
                c3143r = new C3143r(c3133m, abstractC18775c);
            }
        } else {
            c3143r = new C3143r(c3133m, abstractC18775c);
        }
        Object objM11033a = c3143r.f10207d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3143r.f10209f;
        boolean z10 = true;
        try {
            if (i11 != 0) {
                try {
                    if (i11 == 1) {
                        interfaceC4123r = (InterfaceC4123r) c3143r.f10204a;
                    } else if (i11 == 2) {
                        C4125s c4125s2 = c3143r.f10206c;
                        C3133m c3133m2 = c3143r.f10205b;
                        AbstractC3108Z.a aVar2 = (AbstractC3108Z.a) c3143r.f10204a;
                        C8541r.m11034b(objM11033a);
                        c4125s = c4125s2;
                        r10 = c3133m2;
                        aVar = aVar2;
                    } else {
                        if (i11 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC4123r = (InterfaceC4123r) c3143r.f10204a;
                    }
                    C8541r.m11034b(objM11033a);
                    r11 = interfaceC4123r;
                } catch (Throwable th2) {
                    th = th2;
                    objM11033a = C8541r.m11033a(th);
                    r11 = c3133m;
                }
                Throwable thM11032a = C8540q.m11032a(objM11033a);
                if (thM11032a == null) {
                    r11.m6253u(objM11033a);
                } else {
                    r11.mo6252t(thM11032a);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(objM11033a);
            c4125s = aVar.f10083b;
            try {
                AbstractC3130k0<T> abstractC3130k0M4900a = c3133m.f10166h.m4900a();
                if (abstractC3130k0M4900a instanceof C3115d) {
                    InterfaceC21237p<T, Continuation<? super T>, Object> interfaceC21237p2 = aVar.f10082a;
                    InterfaceC18310e interfaceC18310e2 = aVar.f10085d;
                    c3143r.f10204a = c4125s;
                    c3143r.f10209f = 1;
                    try {
                        objMo4911c = c3133m.m4926g().mo4911c(new C3087D(c3133m, interfaceC18310e2, interfaceC21237p2, null), c3143r);
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        c3133m = c4125s;
                        objM11033a = C8541r.m11033a(th);
                        r11 = c3133m;
                    }
                } else {
                    if (!(abstractC3130k0M4900a instanceof C3110a0)) {
                        z10 = abstractC3130k0M4900a instanceof C3136n0;
                    }
                    if (!z10) {
                        if (abstractC3130k0M4900a instanceof C3105W) {
                            throw ((C3105W) abstractC3130k0M4900a).f10081b;
                        }
                        throw new C8537n();
                    }
                    if (abstractC3130k0M4900a != aVar.f10084c) {
                        C19981l.m26523e(abstractC3130k0M4900a, "null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$2>");
                        throw ((C3110a0) abstractC3130k0M4900a).f10086b;
                    }
                    c3143r.f10204a = aVar;
                    c3143r.f10205b = c3133m;
                    c3143r.f10206c = c4125s;
                    c3143r.f10209f = 2;
                    Object objM4927h = c3133m.m4927h(c3143r);
                    r10 = c3133m;
                    if (objM4927h == enumC18475a) {
                    }
                }
                return enumC18475a;
            } catch (Throwable th4) {
                th = th4;
                c3133m = c4125s;
                objM11033a = C8541r.m11033a(th);
                r11 = c3133m;
            }
            objMo4911c = r10.m4926g().mo4911c(new C3087D(r10, interfaceC18310e, interfaceC21237p, null), c3143r);
        } catch (Throwable th5) {
            th = th5;
            th = th;
            c3133m = c4125s;
            objM11033a = C8541r.m11033a(th);
            r11 = c3133m;
        }
        interfaceC21237p = aVar.f10082a;
        interfaceC18310e = aVar.f10085d;
        c3143r.f10204a = c4125s;
        c3143r.f10205b = null;
        c3143r.f10206c = null;
        c3143r.f10209f = 3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: d */
    public static final Object m4923d(C3133m c3133m, AbstractC18775c abstractC18775c) {
        C3145s c3145s;
        C8348c c8348c;
        c3133m.getClass();
        if (abstractC18775c instanceof C3145s) {
            c3145s = (C3145s) abstractC18775c;
            int i10 = c3145s.f10214e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3145s.f10214e = i10 - Integer.MIN_VALUE;
            } else {
                c3145s = new C3145s(c3133m, abstractC18775c);
            }
        } else {
            c3145s = new C3145s(c3133m, abstractC18775c);
        }
        Object obj = c3145s.f10212c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3145s.f10214e;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c3145s.f10210a = c3133m;
            c8348c = c3133m.f10163e;
            c3145s.f10211b = c8348c;
            c3145s.f10214e = 1;
            if (c8348c.mo10873a(c3145s) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8348c c8348c2 = c3145s.f10211b;
            C3133m c3133m2 = c3145s.f10210a;
            C8541r.m11034b(obj);
            c8348c = c8348c2;
            c3133m = c3133m2;
        }
        try {
            int i12 = c3133m.f10164f + 1;
            c3133m.f10164f = i12;
            if (i12 == 1) {
                c3133m.f10165g = C4101g.m6221c(c3133m.f10161c, null, null, new C3146t(c3133m, null), 3);
            }
            Unit unit = Unit.f64582a;
            return Unit.f64582a;
        } finally {
            c8348c.mo10874b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: e */
    public static final Object m4924e(C3133m c3133m, boolean z10, Continuation continuation) {
        C3148v c3148v;
        C3133m c3133m2;
        AbstractC3130k0 abstractC3130k0;
        C3133m c3133m3;
        Pair pair;
        AbstractC3130k0 abstractC3130k1;
        c3133m.getClass();
        if (continuation instanceof C3148v) {
            c3148v = (C3148v) continuation;
            int i10 = c3148v.f10228f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3148v.f10228f = i10 - Integer.MIN_VALUE;
            } else {
                c3148v = new C3148v(c3133m, continuation);
            }
        } else {
            c3148v = new C3148v(c3133m, continuation);
        }
        Object objMo4912d = c3148v.f10226d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3148v.f10228f;
        if (i11 == 0) {
            C8541r.m11034b(objMo4912d);
            AbstractC3130k0 abstractC3130k0M4900a = c3133m.f10166h.m4900a();
            if (abstractC3130k0M4900a instanceof C3136n0) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
            InterfaceC3107Y interfaceC3107YM4926g = c3133m.m4926g();
            c3148v.f10223a = c3133m;
            c3148v.f10224b = abstractC3130k0M4900a;
            c3148v.f10225c = z10;
            c3148v.f10228f = 1;
            Integer version = interfaceC3107YM4926g.getVersion();
            if (version != enumC18475a) {
                c3133m2 = c3133m;
                abstractC3130k0 = abstractC3130k0M4900a;
                objMo4912d = version;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                c3133m3 = c3148v.f10223a;
                C8541r.m11034b(objMo4912d);
                pair = (Pair) objMo4912d;
                abstractC3130k1 = (AbstractC3130k0) pair.component1();
                if (((Boolean) pair.component2()).booleanValue()) {
                    c3133m3.f10166h.m4901b(abstractC3130k1);
                }
                return abstractC3130k1;
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3133m3 = c3148v.f10223a;
            C8541r.m11034b(objMo4912d);
            pair = (Pair) objMo4912d;
            abstractC3130k1 = (AbstractC3130k0) pair.component1();
            if (((Boolean) pair.component2()).booleanValue()) {
                c3133m3.f10166h.m4901b(abstractC3130k1);
            }
            return abstractC3130k1;
        }
        z10 = c3148v.f10225c;
        abstractC3130k0 = c3148v.f10224b;
        c3133m2 = c3148v.f10223a;
        C8541r.m11034b(objMo4912d);
        int iIntValue = ((Number) objMo4912d).intValue();
        boolean z11 = abstractC3130k0 instanceof C3115d;
        int i12 = z11 ? abstractC3130k0.f10145a : -1;
        if (z11 && iIntValue == i12) {
            return abstractC3130k0;
        }
        if (z10) {
            InterfaceC3107Y interfaceC3107YM4926g2 = c3133m2.m4926g();
            C3149w c3149w = new C3149w(c3133m2, null);
            c3148v.f10223a = c3133m2;
            c3148v.f10224b = null;
            c3148v.f10228f = 2;
            objMo4912d = interfaceC3107YM4926g2.mo4911c(c3149w, c3148v);
            if (objMo4912d != enumC18475a) {
                c3133m3 = c3133m2;
                pair = (Pair) objMo4912d;
                abstractC3130k1 = (AbstractC3130k0) pair.component1();
                if (((Boolean) pair.component2()).booleanValue()) {
                    c3133m3.f10166h.m4901b(abstractC3130k1);
                }
                return abstractC3130k1;
            }
        } else {
            InterfaceC3107Y interfaceC3107YM4926g3 = c3133m2.m4926g();
            C3150x c3150x = new C3150x(c3133m2, i12, null);
            c3148v.f10223a = c3133m2;
            c3148v.f10224b = null;
            c3148v.f10228f = 3;
            objMo4912d = interfaceC3107YM4926g3.mo4912d(c3150x, c3148v);
            if (objMo4912d != enumC18475a) {
                c3133m3 = c3133m2;
                pair = (Pair) objMo4912d;
                abstractC3130k1 = (AbstractC3130k0) pair.component1();
                if (((Boolean) pair.component2()).booleanValue()) {
                    c3133m3.f10166h.m4901b(abstractC3130k1);
                }
                return abstractC3130k1;
            }
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a2 A[Catch: b -> 0x0062, TryCatch #0 {b -> 0x0062, blocks: (B:19:0x005d, B:54:0x0101, B:24:0x006b, B:51:0x00e3, B:32:0x0088, B:40:0x00a2, B:42:0x00a8, B:36:0x0091, B:48:0x00d0), top: B:78:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:63:0x013e A[Catch: all -> 0x016a, TryCatch #1 {all -> 0x016a, blocks: (B:61:0x012c, B:63:0x013e, B:64:0x0146), top: B:79:0x012c }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0146 A[Catch: all -> 0x016a, TRY_LEAVE, TryCatch #1 {all -> 0x016a, blocks: (B:61:0x012c, B:63:0x013e, B:64:0x0146), top: B:79:0x012c }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0156  */
    /* JADX WARN: Code duplicated, block: B:70:0x015e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: f */
    public static final Object m4925f(C3133m c3133m, boolean z10, AbstractC18775c abstractC18775c) throws C3111b {
        C3151y c3151y;
        C19964F c19964f;
        C3111b c3111b;
        C3133m c3133m2;
        boolean z11;
        C19964F c19964f2;
        C19962D c19962d;
        C3111b c3111b2;
        C3084A c3084a;
        Object objMo4911c;
        C19962D c19962d2;
        C19964F c19964f3;
        int iHashCode;
        Integer version;
        C3133m c3133m3;
        int i10;
        Object obj;
        c3133m.getClass();
        if (abstractC18775c instanceof C3151y) {
            c3151y = (C3151y) abstractC18775c;
            int i11 = c3151y.f10245j;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3151y.f10245j = i11 - Integer.MIN_VALUE;
            } else {
                c3151y = new C3151y(c3133m, abstractC18775c);
            }
        } else {
            c3151y = new C3151y(c3133m, abstractC18775c);
        }
        Object obj2 = (T) c3151y.f10243g;
        Object c3115d = EnumC18475a.COROUTINE_SUSPENDED;
        try {
            switch (c3151y.f10245j) {
                case 0:
                    C8541r.m11034b(obj2);
                    if (z10) {
                        c3151y.f10237a = c3133m;
                        c3151y.f10241e = z10;
                        c3151y.f10245j = 1;
                        obj2 = (T) c3133m.m4928i(c3151y);
                        if (obj2 != c3115d) {
                            if (obj2 != null) {
                                iHashCode = obj2.hashCode();
                            } else {
                                iHashCode = 0;
                            }
                            InterfaceC3107Y interfaceC3107YM4926g = c3133m.m4926g();
                            c3151y.f10237a = c3133m;
                            c3151y.f10238b = obj2;
                            c3151y.f10241e = z10;
                            c3151y.f10242f = iHashCode;
                            c3151y.f10245j = 2;
                            version = interfaceC3107YM4926g.getVersion();
                            if (version != c3115d) {
                                c3133m3 = c3133m;
                                i10 = iHashCode;
                                obj = obj2;
                                obj2 = (T) version;
                                return new C3115d(i10, ((Number) obj2).intValue(), obj);
                            }
                        }
                    } else {
                        InterfaceC3107Y interfaceC3107YM4926g2 = c3133m.m4926g();
                        c3151y.f10237a = c3133m;
                        c3151y.f10241e = z10;
                        c3151y.f10245j = 3;
                        obj2 = (T) interfaceC3107YM4926g2.getVersion();
                        if (obj2 != c3115d) {
                            int iIntValue = ((Number) obj2).intValue();
                            InterfaceC3107Y interfaceC3107YM4926g3 = c3133m.m4926g();
                            C3152z c3152z = new C3152z(c3133m, iIntValue, null);
                            c3151y.f10237a = c3133m;
                            c3151y.f10241e = z10;
                            c3151y.f10245j = 4;
                            obj2 = (T) interfaceC3107YM4926g3.mo4912d(c3152z, c3151y);
                            if (obj2 == c3115d) {
                            }
                            return (C3115d) obj2;
                        }
                    }
                    return c3115d;
                case 1:
                    z10 = c3151y.f10241e;
                    c3133m = (C3133m) c3151y.f10237a;
                    C8541r.m11034b(obj2);
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    InterfaceC3107Y interfaceC3107YM4926g4 = c3133m.m4926g();
                    c3151y.f10237a = c3133m;
                    c3151y.f10238b = obj2;
                    c3151y.f10241e = z10;
                    c3151y.f10242f = iHashCode;
                    c3151y.f10245j = 2;
                    version = interfaceC3107YM4926g4.getVersion();
                    if (version != c3115d) {
                        c3133m3 = c3133m;
                        i10 = iHashCode;
                        obj = obj2;
                        obj2 = (T) version;
                        return new C3115d(i10, ((Number) obj2).intValue(), obj);
                    }
                    return c3115d;
                case 2:
                    i10 = c3151y.f10242f;
                    z10 = c3151y.f10241e;
                    obj = c3151y.f10238b;
                    c3133m3 = (C3133m) c3151y.f10237a;
                    try {
                        C8541r.m11034b(obj2);
                        return new C3115d(i10, ((Number) obj2).intValue(), obj);
                    } catch (C3111b e10) {
                        e = e10;
                        c3133m = c3133m3;
                        c19964f = new C19964F();
                        InterfaceC3113c<T> interfaceC3113c = c3133m.f10160b;
                        c3151y.f10237a = c3133m;
                        c3151y.f10238b = e;
                        c3151y.f10239c = c19964f;
                        c3151y.f10240d = c19964f;
                        c3151y.f10241e = z10;
                        c3151y.f10245j = 5;
                        Object objMo4913a = interfaceC3113c.mo4913a(e);
                        if (objMo4913a != c3115d) {
                            c3111b = e;
                            obj2 = (T) objMo4913a;
                            c3133m2 = c3133m;
                            z11 = z10;
                            c19964f2 = c19964f;
                            c19964f2.f64587a = (T) obj2;
                            c19962d = new C19962D();
                            try {
                                c3084a = new C3084A(c19964f, c3133m2, c19962d, null);
                                c3151y.f10237a = c3111b;
                                c3151y.f10238b = c19964f;
                                c3151y.f10239c = c19962d;
                                c3151y.f10240d = null;
                                c3151y.f10245j = 6;
                                if (z11) {
                                    c3133m2.getClass();
                                    objMo4911c = c3084a.invoke(c3151y);
                                } else {
                                    objMo4911c = c3133m2.m4926g().mo4911c(new C3141q(c3084a, null), c3151y);
                                }
                                if (objMo4911c != c3115d) {
                                    c19962d2 = c19962d;
                                    c19964f3 = c19964f;
                                    T t9 = c19964f3.f64587a;
                                    c3115d = new C3115d(t9 != null ? t9.hashCode() : 0, c19962d2.f64585a, t9);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                c3111b2 = c3111b;
                                C3408a.m5302g(c3111b2, th);
                                throw c3111b2;
                            }
                        }
                        return c3115d;
                    }
                case 3:
                    z10 = c3151y.f10241e;
                    c3133m = (C3133m) c3151y.f10237a;
                    C8541r.m11034b(obj2);
                    int iIntValue2 = ((Number) obj2).intValue();
                    InterfaceC3107Y interfaceC3107YM4926g5 = c3133m.m4926g();
                    C3152z c3152z2 = new C3152z(c3133m, iIntValue2, null);
                    c3151y.f10237a = c3133m;
                    c3151y.f10241e = z10;
                    c3151y.f10245j = 4;
                    obj2 = (T) interfaceC3107YM4926g5.mo4912d(c3152z2, c3151y);
                    if (obj2 == c3115d) {
                        return c3115d;
                    }
                    return (C3115d) obj2;
                case 4:
                    boolean z12 = c3151y.f10241e;
                    C8541r.m11034b(obj2);
                    return (C3115d) obj2;
                case 5:
                    z11 = c3151y.f10241e;
                    c19964f2 = c3151y.f10240d;
                    c19964f = (C19964F) c3151y.f10239c;
                    c3111b = (C3111b) c3151y.f10238b;
                    c3133m2 = (C3133m) c3151y.f10237a;
                    C8541r.m11034b(obj2);
                    c19964f2.f64587a = (T) obj2;
                    c19962d = new C19962D();
                    c3084a = new C3084A(c19964f, c3133m2, c19962d, null);
                    c3151y.f10237a = c3111b;
                    c3151y.f10238b = c19964f;
                    c3151y.f10239c = c19962d;
                    c3151y.f10240d = null;
                    c3151y.f10245j = 6;
                    if (z11) {
                        c3133m2.getClass();
                        objMo4911c = c3084a.invoke(c3151y);
                    } else {
                        objMo4911c = c3133m2.m4926g().mo4911c(new C3141q(c3084a, null), c3151y);
                    }
                    if (objMo4911c != c3115d) {
                        c19962d2 = c19962d;
                        c19964f3 = c19964f;
                        T t10 = c19964f3.f64587a;
                        c3115d = new C3115d(t10 != null ? t10.hashCode() : 0, c19962d2.f64585a, t10);
                    }
                    return c3115d;
                case 6:
                    c19962d2 = (C19962D) c3151y.f10239c;
                    c19964f3 = (C19964F) c3151y.f10238b;
                    c3111b2 = (C3111b) c3151y.f10237a;
                    try {
                        C8541r.m11034b(obj2);
                        T t11 = c19964f3.f64587a;
                        c3115d = new C3115d(t11 != null ? t11.hashCode() : 0, c19962d2.f64585a, t11);
                        return c3115d;
                    } catch (Throwable th3) {
                        th = th3;
                        C3408a.m5302g(c3111b2, th);
                        throw c3111b2;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (C3111b e11) {
            e = e11;
        }
    }

    @Override // p215K2.InterfaceC3125i
    /* JADX INFO: renamed from: a */
    public final Object mo4920a(InterfaceC21237p interfaceC21237p, AbstractC18775c abstractC18775c) {
        C3142q0 c3142q0 = (C3142q0) abstractC18775c.getContext().get(C3140p0.f10199a);
        if (c3142q0 != null) {
            c3142q0.m4930d(this);
        }
        return C4101g.m6224f(new C3142q0(c3142q0, this), new C3088E(this, interfaceC21237p, null), abstractC18775c);
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC3107Y m4926g() {
        return (InterfaceC3107Y) this.f10169k.getValue();
    }

    @Override // p215K2.InterfaceC3125i
    public final InterfaceC4864g<T> getData() {
        return this.f10162d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0062, code lost:
    
        if (r2.m328i(r0) == r1) goto L26;
     */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4927h(AbstractC18775c abstractC18775c) throws Throwable {
        C3147u c3147u;
        int iIntValue;
        C3133m<T> c3133m;
        int i10;
        Throwable th2;
        if (abstractC18775c instanceof C3147u) {
            c3147u = (C3147u) abstractC18775c;
            int i11 = c3147u.f10222e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3147u.f10222e = i11 - Integer.MIN_VALUE;
            } else {
                c3147u = new C3147u(this, abstractC18775c);
            }
        } else {
            c3147u = new C3147u(this, abstractC18775c);
        }
        Object version = c3147u.f10220c;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c3147u.f10222e;
        try {
            if (i12 == 0) {
                C8541r.m11034b(version);
                InterfaceC3107Y interfaceC3107YM4926g = m4926g();
                c3147u.f10218a = this;
                c3147u.f10222e = 1;
                version = interfaceC3107YM4926g.getVersion();
                if (version != obj) {
                }
                return obj;
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = c3147u.f10219b;
                c3133m = c3147u.f10218a;
                try {
                    C8541r.m11034b(version);
                    return Unit.f64582a;
                } catch (Throwable th3) {
                    th2 = th3;
                    c3133m.f10166h.m4901b(new C3110a0(i10, th2));
                    throw th2;
                }
            }
            this = c3147u.f10218a;
            C8541r.m11034b(version);
            C3133m<T>.a aVar = this.f10167i;
            c3147u.f10218a = this;
            c3147u.f10219b = iIntValue;
            c3147u.f10222e = 2;
        } catch (Throwable th4) {
            c3133m = this;
            i10 = iIntValue;
            th2 = th4;
            c3133m.f10166h.m4901b(new C3110a0(i10, th2));
            throw th2;
        }
        iIntValue = ((Number) version).intValue();
    }

    /* JADX INFO: renamed from: i */
    public final Object m4928i(AbstractC18775c abstractC18775c) {
        return ((InterfaceC3132l0) this.f10168j.getValue()).mo4905b(new C3134m0(3, null), abstractC18775c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m4929j(Object obj, boolean z10, AbstractC18775c abstractC18775c) {
        C3092I c3092i;
        C19962D c19962d;
        if (abstractC18775c instanceof C3092I) {
            c3092i = (C3092I) abstractC18775c;
            int i10 = c3092i.f10032d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3092i.f10032d = i10 - Integer.MIN_VALUE;
            } else {
                c3092i = new C3092I(this, abstractC18775c);
            }
        } else {
            c3092i = new C3092I(this, abstractC18775c);
        }
        Object obj2 = c3092i.f10030b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3092i.f10032d;
        if (i11 == 0) {
            C8541r.m11034b(obj2);
            C19962D c19962d2 = new C19962D();
            InterfaceC3132l0 interfaceC3132l0 = (InterfaceC3132l0) this.f10168j.getValue();
            C3093J c3093j = new C3093J(c19962d2, this, obj, z10, null);
            c3092i.f10029a = c19962d2;
            c3092i.f10032d = 1;
            if (interfaceC3132l0.mo4904a(c3093j, c3092i) == enumC18475a) {
                return enumC18475a;
            }
            c19962d = c19962d2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19962d = c3092i.f10029a;
            C8541r.m11034b(obj2);
        }
        return new Integer(c19962d.f64585a);
    }
}
