package p702j0;

import ai.C8541r;
import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p022B0.C0212c;
import p293O.C4219i0;
import p293O.C4235n1;
import p294O0.InterfaceC4280i;
import p295O1.InterfaceC4289c;
import p398T0.C6228J;
import p398T0.EnumC6226H;
import p398T0.InterfaceC6223E;
import p398T0.InterfaceC6246j;
import p419U0.C6543c;
import p683i1.C19051M;
import p683i1.C19057T;
import p683i1.C19072o;
import p683i1.C19080w;
import p683i1.C19081x;
import p683i1.EnumC19073p;
import p683i1.InterfaceC19043E;
import p683i1.InterfaceC19053O;
import p683i1.InterfaceC19060c;
import p741l1.C20115a;
import p786o1.AbstractC21012m;
import p786o1.C20967J0;
import p786o1.C21008k;
import p786o1.C21020q;
import p786o1.InterfaceC20955D0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: j0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19256c extends AbstractC21012m implements InterfaceC20955D0, InterfaceC6246j, InterfaceC6223E {

    /* JADX INFO: renamed from: Q */
    public InterfaceC21222a<Unit> f61540Q;

    /* JADX INFO: renamed from: T */
    public boolean f61541T;

    /* JADX INFO: renamed from: U */
    public final InterfaceC19053O f61542U;

    /* JADX INFO: renamed from: j0.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: j0.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1$1", m24904f = "StylusHandwriting.kt", m24905l = {C13449BR.displayTextTitle, 144, C13449BR.horizontalPadding}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class C26225a extends AbstractC18780h implements InterfaceC21237p<InterfaceC19060c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public C19081x f61544a;

            /* JADX INFO: renamed from: b */
            public EnumC19073p f61545b;

            /* JADX INFO: renamed from: c */
            public int f61546c;

            /* JADX INFO: renamed from: d */
            public /* synthetic */ Object f61547d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C19256c f61548e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26225a(C19256c c19256c, Continuation<? super C26225a> continuation) {
                super(2, continuation);
                this.f61548e = c19256c;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C26225a c26225a = new C26225a(this.f61548e, continuation);
                c26225a.f61547d = obj;
                return c26225a;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC19060c interfaceC19060c, Continuation<? super Unit> continuation) {
                return ((C26225a) create(interfaceC19060c, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Code duplicated, block: B:36:0x00b1  */
            /* JADX WARN: Code duplicated, block: B:60:0x011a  */
            /* JADX WARN: Code restructure failed: missing block: B:13:0x0054, code lost:
            
                if (r9 == r1) goto L141;
             */
            /* JADX WARN: Code restructure failed: missing block: B:140:0x0235, code lost:
            
                if (r4 == r1) goto L141;
             */
            /* JADX WARN: Code restructure failed: missing block: B:141:0x0237, code lost:
            
                return r1;
             */
            /* JADX WARN: Code restructure failed: missing block: B:39:0x00c3, code lost:
            
                if (r8 == r1) goto L141;
             */
            /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object, java.util.List] */
            /* JADX WARN: Type inference failed for: r4v36, types: [java.lang.Object, java.util.List] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:140:0x0235 -> B:142:0x0238). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00c3 -> B:41:0x00c7). Please report as a decompilation issue!!! */
            @Override // gi.AbstractC18773a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                InterfaceC19060c interfaceC19060c;
                Object objM6396b;
                C19081x c19081x;
                boolean z10;
                EnumC19073p enumC19073p;
                C19081x c19081x2;
                InterfaceC19060c interfaceC19060c2;
                EnumC19073p enumC19073p2;
                Object objMo25269H1;
                C19256c c19256c;
                Object obj2;
                C19081x c19081x3;
                InterfaceC19060c interfaceC19060c3;
                Object obj3;
                Object objMo25269H2;
                Object obj4;
                int i10;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = this.f61546c;
                C19256c c19256c2 = this.f61548e;
                int i12 = 2;
                if (i11 != 0) {
                    if (i11 == 1) {
                        interfaceC19060c = (InterfaceC19060c) this.f61547d;
                        C8541r.m11034b(obj);
                        objM6396b = obj;
                    } else if (i11 == 2) {
                        enumC19073p2 = this.f61545b;
                        c19081x2 = this.f61544a;
                        interfaceC19060c2 = (InterfaceC19060c) this.f61547d;
                        C8541r.m11034b(obj);
                        objMo25269H1 = obj;
                        C19072o c19072o = (C19072o) objMo25269H1;
                        ?? r11 = c19072o.f61080a;
                        int size = ((Collection) r11).size();
                        int i13 = 0;
                        while (true) {
                            if (i13 >= size) {
                                c19256c = c19256c2;
                                obj2 = null;
                                break;
                            }
                            obj2 = r11.get(i13);
                            C19081x c19081x4 = (C19081x) obj2;
                            c19256c = c19256c2;
                            if (!c19081x4.m25298b()) {
                                if (C19080w.m25295a(c19081x4.f61093a, c19081x2.f61093a) && c19081x4.f61096d) {
                                    break;
                                }
                            }
                            i13++;
                            c19256c2 = c19256c;
                        }
                        C19081x c19081x5 = (C19081x) obj2;
                        if (c19081x5 == null) {
                            c19081x5 = null;
                        } else {
                            if (c19081x5.f61094b - c19081x2.f61094b < interfaceC19060c2.getViewConfiguration().mo27611b() && c19072o.f61082c != 2) {
                                if (C6543c.m8813c(C6543c.m8815e(c19081x5.f61095c, c19081x2.f61095c)) <= interfaceC19060c2.getViewConfiguration().mo28160d()) {
                                    i12 = 2;
                                    c19256c2 = c19256c;
                                    this.f61547d = interfaceC19060c2;
                                    this.f61544a = c19081x2;
                                    this.f61545b = enumC19073p2;
                                    this.f61546c = i12;
                                    objMo25269H1 = interfaceC19060c2.mo25269H1(enumC19073p2, this);
                                }
                                EnumC19073p enumC19073p3 = EnumC19073p.Initial;
                                this.f61547d = interfaceC19060c3;
                                this.f61544a = c19081x3;
                                obj3 = null;
                                this.f61545b = null;
                                this.f61546c = 3;
                                objMo25269H2 = interfaceC19060c3.mo25269H1(enumC19073p3, this);
                            } else {
                                c19081x5 = null;
                            }
                        }
                        if (c19081x5 == null) {
                            return Unit.f64582a;
                        }
                        C19256c c19256c3 = c19256c;
                        if (!c19256c3.f61541T) {
                            InterfaceC4280i.c cVarM27765b = c19256c3.f14549a;
                            C0212c c0212c = null;
                            while (true) {
                                if (cVarM27765b == null) {
                                    if (!c19256c3.f14549a.f14548H) {
                                        C20115a.m26657b("visitChildren called on an unattached node");
                                    }
                                    C0212c c0212c2 = new C0212c(0, new InterfaceC4280i.c[16]);
                                    InterfaceC4280i.c cVar = c19256c3.f14549a;
                                    InterfaceC4280i.c cVar2 = cVar.f14554f;
                                    if (cVar2 == null) {
                                        C21008k.m27764a(c0212c2, cVar);
                                    } else {
                                        c0212c2.m403e(cVar2);
                                    }
                                    loop4: while (true) {
                                        int i14 = c0212c2.f734c;
                                        if (i14 == 0) {
                                            break;
                                        }
                                        InterfaceC4280i.c cVarM27765b2 = (InterfaceC4280i.c) c0212c2.m412t(i14 - 1);
                                        if ((cVarM27765b2.f14552d & 1024) == 0) {
                                            C21008k.m27764a(c0212c2, cVarM27765b2);
                                        } else {
                                            while (true) {
                                                if (cVarM27765b2 == null) {
                                                    continue;
                                                } else if ((cVarM27765b2.f14551c & 1024) != 0) {
                                                    C0212c c0212c3 = null;
                                                    while (true) {
                                                        if (cVarM27765b2 == null) {
                                                            continue;
                                                        } else {
                                                            if (cVarM27765b2 instanceof C6228J) {
                                                                ((C6228J) cVarM27765b2).mo8508v(7);
                                                                break;
                                                            }
                                                            if ((cVarM27765b2.f14551c & 1024) == 0 || !(cVarM27765b2 instanceof AbstractC21012m)) {
                                                                cVarM27765b2 = C21008k.m27765b(c0212c3);
                                                            } else {
                                                                int i15 = 0;
                                                                for (InterfaceC4280i.c cVar3 = ((AbstractC21012m) cVarM27765b2).f68456M; cVar3 != null; cVar3 = cVar3.f14554f) {
                                                                    if ((cVar3.f14551c & 1024) != 0) {
                                                                        i15++;
                                                                        if (i15 == 1) {
                                                                            cVarM27765b2 = cVar3;
                                                                        } else {
                                                                            if (c0212c3 == null) {
                                                                                c0212c3 = new C0212c(0, new InterfaceC4280i.c[16]);
                                                                            }
                                                                            if (cVarM27765b2 != null) {
                                                                                c0212c3.m403e(cVarM27765b2);
                                                                                cVarM27765b2 = null;
                                                                            }
                                                                            c0212c3.m403e(cVar3);
                                                                        }
                                                                    }
                                                                }
                                                                if (i15 != 1) {
                                                                    cVarM27765b2 = C21008k.m27765b(c0212c3);
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    cVarM27765b2 = cVarM27765b2.f14554f;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    if (cVarM27765b instanceof C6228J) {
                                        ((C6228J) cVarM27765b).mo8508v(7);
                                        break;
                                    }
                                    if ((cVarM27765b.f14551c & 1024) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                                        int i16 = 0;
                                        for (InterfaceC4280i.c cVar4 = ((AbstractC21012m) cVarM27765b).f68456M; cVar4 != null; cVar4 = cVar4.f14554f) {
                                            if ((cVar4.f14551c & 1024) != 0) {
                                                i16++;
                                                if (i16 == 1) {
                                                    cVarM27765b = cVar4;
                                                } else {
                                                    if (c0212c == null) {
                                                        c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                                    }
                                                    if (cVarM27765b != null) {
                                                        c0212c.m403e(cVarM27765b);
                                                        cVarM27765b = null;
                                                    }
                                                    c0212c.m403e(cVar4);
                                                }
                                            }
                                        }
                                        if (i16 == 1) {
                                        }
                                    }
                                    cVarM27765b = C21008k.m27765b(c0212c);
                                }
                            }
                        }
                        c19256c3.f61540Q.invoke();
                        c19081x5.m25297a();
                        c19081x3 = c19081x2;
                        interfaceC19060c3 = interfaceC19060c2;
                        EnumC19073p enumC19073p4 = EnumC19073p.Initial;
                        this.f61547d = interfaceC19060c3;
                        this.f61544a = c19081x3;
                        obj3 = null;
                        this.f61545b = null;
                        this.f61546c = 3;
                        objMo25269H2 = interfaceC19060c3.mo25269H1(enumC19073p4, this);
                    } else {
                        if (i11 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c19081x3 = this.f61544a;
                        interfaceC19060c3 = (InterfaceC19060c) this.f61547d;
                        C8541r.m11034b(obj);
                        objMo25269H2 = obj;
                        obj3 = null;
                    }
                    ?? r10 = ((C19072o) objMo25269H2).f61080a;
                    int size2 = ((Collection) r10).size();
                    int i17 = 0;
                    while (true) {
                        if (i17 >= size2) {
                            obj4 = obj3;
                            break;
                        }
                        obj4 = r10.get(i17);
                        C19081x c19081x6 = (C19081x) obj4;
                        if (!c19081x6.m25298b()) {
                            i10 = size2;
                            if (C19080w.m25295a(c19081x6.f61093a, c19081x3.f61093a) && c19081x6.f61096d) {
                                break;
                            }
                        } else {
                            i10 = size2;
                        }
                        i17++;
                        size2 = i10;
                    }
                    C19081x c19081x7 = (C19081x) obj4;
                    if (c19081x7 == null) {
                        return Unit.f64582a;
                    }
                    c19081x7.m25297a();
                    EnumC19073p enumC19073p5 = EnumC19073p.Initial;
                    this.f61547d = interfaceC19060c3;
                    this.f61544a = c19081x3;
                    obj3 = null;
                    this.f61545b = null;
                    this.f61546c = 3;
                    objMo25269H2 = interfaceC19060c3.mo25269H1(enumC19073p5, this);
                } else {
                    C8541r.m11034b(obj);
                    interfaceC19060c = (InterfaceC19060c) this.f61547d;
                    EnumC19073p enumC19073p6 = EnumC19073p.Initial;
                    this.f61547d = interfaceC19060c;
                    this.f61546c = 1;
                    objM6396b = C4235n1.m6396b(interfaceC19060c, true, enumC19073p6, this);
                }
                C19081x c19081x8 = (C19081x) objM6396b;
                int i18 = c19081x8.f61101i;
                if (i18 != 3 && i18 != 4) {
                    return Unit.f64582a;
                }
                long j10 = c19081x8.f61095c;
                int i19 = (int) (j10 >> 32);
                if (Float.intBitsToFloat(i19) >= 0.0f) {
                    c19081x = c19081x8;
                    if (Float.intBitsToFloat(i19) < ((int) (interfaceC19060c.mo25272a() >> 32))) {
                        int i20 = (int) (j10 & 4294967295L);
                        if (Float.intBitsToFloat(i20) >= 0.0f && Float.intBitsToFloat(i20) < ((int) (4294967295L & interfaceC19060c.mo25272a()))) {
                            z10 = true;
                        }
                    }
                    if (!c19256c2.f61541T || z10) {
                        enumC19073p = EnumC19073p.Initial;
                    } else {
                        enumC19073p = EnumC19073p.Main;
                    }
                    c19081x2 = c19081x;
                    interfaceC19060c2 = interfaceC19060c;
                    enumC19073p2 = enumC19073p;
                    this.f61547d = interfaceC19060c2;
                    this.f61544a = c19081x2;
                    this.f61545b = enumC19073p2;
                    this.f61546c = i12;
                    objMo25269H1 = interfaceC19060c2.mo25269H1(enumC19073p2, this);
                } else {
                    c19081x = c19081x8;
                }
                z10 = false;
                if (c19256c2.f61541T) {
                    enumC19073p = EnumC19073p.Initial;
                } else {
                    enumC19073p = EnumC19073p.Initial;
                }
                c19081x2 = c19081x;
                interfaceC19060c2 = interfaceC19060c;
                enumC19073p2 = enumC19073p;
                this.f61547d = interfaceC19060c2;
                this.f61544a = c19081x2;
                this.f61545b = enumC19073p2;
                this.f61546c = i12;
                objMo25269H1 = interfaceC19060c2.mo25269H1(enumC19073p2, this);
            }
        }

        public a() {
        }

        @Override // androidx.compose.p555ui.input.pointer.PointerInputEventHandler
        public final Object invoke(InterfaceC19043E interfaceC19043E, Continuation<? super Unit> continuation) {
            Object objM6373b = C4219i0.m6373b(interfaceC19043E, new C26225a(C19256c.this, null), continuation);
            return objM6373b == EnumC18475a.COROUTINE_SUSPENDED ? objM6373b : Unit.f64582a;
        }
    }

    public C19256c(InterfaceC21222a<Unit> interfaceC21222a) {
        this.f61540Q = interfaceC21222a;
        C19057T c19057tM25264a = C19051M.m25264a(new a());
        m27774r2(c19057tM25264a);
        this.f61542U = c19057tM25264a;
    }

    @Override // p786o1.InterfaceC20955D0
    /* JADX INFO: renamed from: S0 */
    public final long mo25279S0() {
        C21020q c21020q = C19255b.f61539a;
        InterfaceC4289c interfaceC4289c = C21008k.m27770g(this).f68150b0;
        c21020q.getClass();
        int i10 = C20967J0.f68217b;
        return C20967J0.a.m27631b(interfaceC4289c.mo6324x0(c21020q.f68466a), interfaceC4289c.mo6324x0(c21020q.f68467b), interfaceC4289c.mo6324x0(c21020q.f68468c), interfaceC4289c.mo6324x0(c21020q.f68469d));
    }

    @Override // p398T0.InterfaceC6246j
    /* JADX INFO: renamed from: d */
    public final void mo8547d(EnumC6226H enumC6226H) {
        this.f61541T = enumC6226H.mo8505a();
    }

    @Override // p786o1.InterfaceC20955D0
    /* JADX INFO: renamed from: m1 */
    public final void mo4807m1() {
        this.f61542U.mo4807m1();
    }

    @Override // p786o1.InterfaceC20955D0
    /* JADX INFO: renamed from: p0 */
    public final void mo4808p0(C19072o c19072o, EnumC19073p enumC19073p, long j10) {
        this.f61542U.mo4808p0(c19072o, enumC19073p, j10);
    }
}
