package p322pc;

import G4.L;
import H0.i;
import O1.f;
import O1.h;
import X2.j;
import X2.s;
import Z2.H;
import android.content.Context;
import android.content.Intent;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p005a3.n;
import p135g3.B;
import p135g3.t;
import p135g3.y;
import p135g3.z;
import p263mc.E;
import p263mc.InterfaceC5482a;
import p263mc.InterfaceC5503w;
import p263mc.x;
import p302oc.b;
import p308oi.p;
import p308oi.q;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class O {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<z, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Intent f68401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC5482a f68402b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f68403c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ float f68404d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f68405e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f68406f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f68407g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f68408h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ Context f68409j;

        public a(Intent intent, InterfaceC5482a interfaceC5482a, float f10, float f11, String str, String str2, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, Context context) {
            this.f68401a = intent;
            this.f68402b = interfaceC5482a;
            this.f68403c = f10;
            this.f68404d = f11;
            this.f68405e = str;
            this.f68406f = str2;
            this.f68407g = interfaceC7000t0;
            this.f68408h = interfaceC7000t1;
            this.f68409j = context;
        }

        @Override // p308oi.q
        public final Unit invoke(z zVar, InterfaceC6988n interfaceC6988n, Integer num) {
            z Row = zVar;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            num.intValue();
            l.g(Row, "$this$Row");
            y.a(t.d(L.b(H.a(B.g(B.c(s.a.f25535a)), b.f67342k), n.a(this.f68401a)), b.f67344n, 0.0f, 0.0f, 0.0f, 14), 0, 1, i.c(1060667263, true, new N(this.f68402b, this.f68403c, this.f68404d, this.f68405e, this.f68406f, this.f68407g, this.f68408h, this.f68409j), interfaceC6988n2), interfaceC6988n2, 3072, 2);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0061  */
    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:35:0x0096  */
    /* JADX WARN: Code duplicated, block: B:36:0x0098  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00af A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:69:0x0138  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    public static final void a(final InterfaceC5482a entity, float f10, boolean z10, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        float f11;
        float f12;
        Context context;
        boolean z11;
        double d10;
        float f13;
        float f14;
        p263mc.O o10;
        x xVar;
        String subtitle;
        InterfaceC5503w interfaceC5503w;
        Intent intentF;
        C6994q c6994q;
        final float f15;
        final boolean z12;
        S0 s0A0;
        l.g(entity, "entity");
        C6994q c6994qI = interfaceC6988n.i(70231623);
        if ((i10 & 6) == 0) {
            i12 = i10 | ((i10 & 8) == 0 ? c6994qI.O(entity) : c6994qI.C(entity) ? 4 : 2);
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 == 0) {
            if ((i10 & 48) == 0) {
                f11 = f10;
                i12 |= c6994qI.d(f11) ? 32 : 16;
            }
            if (((i12 | BR.showDescription) & BR.forceLyricsButtonEnabled) == 146 || !c6994qI.j()) {
                if (i13 != 0) {
                    f12 = b.f67353x;
                } else {
                    f12 = f11;
                }
                E1 e10 = j.f25517b;
                context = (Context) c6994qI.y(e10);
                float f16 = ((Context) c6994qI.y(e10)).getResources().getConfiguration().fontScale;
                if (f.a(h.c(((h) c6994qI.y(j.f25516a)).f14399a), b.f67340i) <= 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                d10 = f16;
                if (d10 < 1.5d && z11) {
                    f14 = b.f67355z;
                } else if (d10 > 1.15d || !z11) {
                    if (d10 > 1.15d) {
                        f14 = b.f67354y;
                    } else {
                        f13 = f12;
                    }
                    o10 = p263mc.O.f65263a;
                    o10.getClass();
                    InterfaceC7000t0 interfaceC7000t0C = C4.f.c(p263mc.O.f65273k, c6994qI);
                    InterfaceC7000t0 interfaceC7000t0C2 = C4.f.c(p263mc.O.f65274m, c6994qI);
                    if (entity instanceof x) {
                        xVar = (x) entity;
                    } else {
                        xVar = null;
                    }
                    if (xVar != null) {
                        subtitle = xVar.getSubtitle();
                    } else {
                        subtitle = null;
                    }
                    if (entity instanceof InterfaceC5503w) {
                        interfaceC5503w = (InterfaceC5503w) entity;
                    } else {
                        interfaceC5503w = null;
                    }
                    String caption = interfaceC5503w != null ? interfaceC5503w.getCaption() : null;
                    if (entity instanceof E) {
                        intentF = p263mc.O.g(context);
                    } else {
                        intentF = p263mc.O.f(o10, entity.a(), 2);
                    }
                    s sVarG = B.g(B.c(s.a.f25535a));
                    float f17 = b.f67343m;
                    s sVarD = t.d(sVarG, f17, 0.0f, f17, 0.0f, 10);
                    H0.h hVarC = i.c(209738595, true, new a(intentF, entity, f16, f13, caption, subtitle, interfaceC7000t0C2, interfaceC7000t0C, context), c6994qI);
                    c6994q = c6994qI;
                    y.a(sVarD, 0, 0, hVarC, c6994q, 3072, 6);
                    f15 = f12;
                    z12 = true;
                } else {
                    f14 = b.f67353x;
                }
                f13 = f14;
                o10 = p263mc.O.f65263a;
                o10.getClass();
                InterfaceC7000t0 interfaceC7000t0C3 = C4.f.c(p263mc.O.f65273k, c6994qI);
                InterfaceC7000t0 interfaceC7000t0C4 = C4.f.c(p263mc.O.f65274m, c6994qI);
                if (entity instanceof x) {
                    xVar = (x) entity;
                } else {
                    xVar = null;
                }
                if (xVar != null) {
                    subtitle = xVar.getSubtitle();
                } else {
                    subtitle = null;
                }
                if (entity instanceof InterfaceC5503w) {
                    interfaceC5503w = (InterfaceC5503w) entity;
                } else {
                    interfaceC5503w = null;
                }
                if (interfaceC5503w != null) {
                }
                if (entity instanceof E) {
                    intentF = p263mc.O.g(context);
                } else {
                    intentF = p263mc.O.f(o10, entity.a(), 2);
                }
                s sVarG2 = B.g(B.c(s.a.f25535a));
                float f18 = b.f67343m;
                s sVarD2 = t.d(sVarG2, f18, 0.0f, f18, 0.0f, 10);
                H0.h hVarC2 = i.c(209738595, true, new a(intentF, entity, f16, f13, caption, subtitle, interfaceC7000t0C4, interfaceC7000t0C3, context), c6994qI);
                c6994q = c6994qI;
                y.a(sVarD2, 0, 0, hVarC2, c6994q, 3072, 6);
                f15 = f12;
                z12 = true;
            } else {
                c6994qI.I();
                z12 = z10;
                f15 = f11;
                c6994q = c6994qI;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: pc.J
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        boolean z13 = z12;
                        O.a(entity, f15, z13, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 48;
        f11 = f10;
        if (((i12 | BR.showDescription) & BR.forceLyricsButtonEnabled) == 146) {
            if (i13 != 0) {
                f12 = b.f67353x;
            } else {
                f12 = f11;
            }
            E1 e11 = j.f25517b;
            context = (Context) c6994qI.y(e11);
            float f19 = ((Context) c6994qI.y(e11)).getResources().getConfiguration().fontScale;
            if (f.a(h.c(((h) c6994qI.y(j.f25516a)).f14399a), b.f67340i) <= 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            d10 = f19;
            if (d10 < 1.5d) {
                if (d10 > 1.15d) {
                    if (d10 > 1.15d) {
                        f14 = b.f67354y;
                        f13 = f14;
                    } else {
                        f13 = f12;
                    }
                } else if (d10 > 1.15d) {
                    f14 = b.f67354y;
                    f13 = f14;
                } else {
                    f13 = f12;
                }
            } else if (d10 > 1.15d) {
                if (d10 > 1.15d) {
                    f14 = b.f67354y;
                    f13 = f14;
                } else {
                    f13 = f12;
                }
            } else if (d10 > 1.15d) {
                f14 = b.f67354y;
                f13 = f14;
            } else {
                f13 = f12;
            }
            o10 = p263mc.O.f65263a;
            o10.getClass();
            InterfaceC7000t0 interfaceC7000t0C5 = C4.f.c(p263mc.O.f65273k, c6994qI);
            InterfaceC7000t0 interfaceC7000t0C6 = C4.f.c(p263mc.O.f65274m, c6994qI);
            if (entity instanceof x) {
                xVar = (x) entity;
            } else {
                xVar = null;
            }
            if (xVar != null) {
                subtitle = xVar.getSubtitle();
            } else {
                subtitle = null;
            }
            if (entity instanceof InterfaceC5503w) {
                interfaceC5503w = (InterfaceC5503w) entity;
            } else {
                interfaceC5503w = null;
            }
            if (interfaceC5503w != null) {
            }
            if (entity instanceof E) {
                intentF = p263mc.O.g(context);
            } else {
                intentF = p263mc.O.f(o10, entity.a(), 2);
            }
            s sVarG3 = B.g(B.c(s.a.f25535a));
            float f110 = b.f67343m;
            s sVarD3 = t.d(sVarG3, f110, 0.0f, f110, 0.0f, 10);
            H0.h hVarC3 = i.c(209738595, true, new a(intentF, entity, f19, f13, caption, subtitle, interfaceC7000t0C6, interfaceC7000t0C5, context), c6994qI);
            c6994q = c6994qI;
            y.a(sVarD3, 0, 0, hVarC3, c6994q, 3072, 6);
            f15 = f12;
            z12 = true;
        } else {
            if (i13 != 0) {
                f12 = b.f67353x;
            } else {
                f12 = f11;
            }
            E1 e12 = j.f25517b;
            context = (Context) c6994qI.y(e12);
            float f111 = ((Context) c6994qI.y(e12)).getResources().getConfiguration().fontScale;
            if (f.a(h.c(((h) c6994qI.y(j.f25516a)).f14399a), b.f67340i) <= 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            d10 = f111;
            if (d10 < 1.5d) {
                if (d10 > 1.15d) {
                    if (d10 > 1.15d) {
                        f14 = b.f67354y;
                        f13 = f14;
                    } else {
                        f13 = f12;
                    }
                } else if (d10 > 1.15d) {
                    f14 = b.f67354y;
                    f13 = f14;
                } else {
                    f13 = f12;
                }
            } else if (d10 > 1.15d) {
                if (d10 > 1.15d) {
                    f14 = b.f67354y;
                    f13 = f14;
                } else {
                    f13 = f12;
                }
            } else if (d10 > 1.15d) {
                f14 = b.f67354y;
                f13 = f14;
            } else {
                f13 = f12;
            }
            o10 = p263mc.O.f65263a;
            o10.getClass();
            InterfaceC7000t0 interfaceC7000t0C7 = C4.f.c(p263mc.O.f65273k, c6994qI);
            InterfaceC7000t0 interfaceC7000t0C8 = C4.f.c(p263mc.O.f65274m, c6994qI);
            if (entity instanceof x) {
                xVar = (x) entity;
            } else {
                xVar = null;
            }
            if (xVar != null) {
                subtitle = xVar.getSubtitle();
            } else {
                subtitle = null;
            }
            if (entity instanceof InterfaceC5503w) {
                interfaceC5503w = (InterfaceC5503w) entity;
            } else {
                interfaceC5503w = null;
            }
            if (interfaceC5503w != null) {
            }
            if (entity instanceof E) {
                intentF = p263mc.O.g(context);
            } else {
                intentF = p263mc.O.f(o10, entity.a(), 2);
            }
            s sVarG4 = B.g(B.c(s.a.f25535a));
            float f112 = b.f67343m;
            s sVarD4 = t.d(sVarG4, f112, 0.0f, f112, 0.0f, 10);
            H0.h hVarC4 = i.c(209738595, true, new a(intentF, entity, f111, f13, caption, subtitle, interfaceC7000t0C8, interfaceC7000t0C7, context), c6994qI);
            c6994q = c6994qI;
            y.a(sVarD4, 0, 0, hVarC4, c6994q, 3072, 6);
            f15 = f12;
            z12 = true;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: pc.J
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    boolean z13 = z12;
                    O.a(entity, f15, z13, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
