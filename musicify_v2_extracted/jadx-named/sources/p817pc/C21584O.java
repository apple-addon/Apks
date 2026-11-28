package p817pc;

import android.content.Context;
import android.content.Intent;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.C20608E;
import mc.C20618O;
import mc.InterfaceC20626a;
import mc.InterfaceC20648w;
import mc.InterfaceC20649x;
import p048C4.C0558f;
import p134G4.C1516L;
import p151H0.C1852h;
import p151H0.C1853i;
import p295O1.C4292f;
import p295O1.C4294h;
import p480X2.C7607j;
import p480X2.InterfaceC7616s;
import p520Z2.C8063H;
import p542a3.C8401n;
import p651g3.C18637B;
import p651g3.C18660t;
import p651g3.C18665y;
import p651g3.InterfaceC18666z;
import p797oc.C21181b;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.C25519E1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: pc.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21584O {

    /* JADX INFO: renamed from: pc.O$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC18666z, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Intent f70090a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC20626a f70091b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ float f70092c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ float f70093d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f70094e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f70095f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC25623t0 f70096g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ InterfaceC25623t0 f70097h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Context f70098j;

        public a(Intent intent, InterfaceC20626a interfaceC20626a, float f10, float f11, String str, String str2, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, Context context) {
            this.f70090a = intent;
            this.f70091b = interfaceC20626a;
            this.f70092c = f10;
            this.f70093d = f11;
            this.f70094e = str;
            this.f70095f = str2;
            this.f70096g = interfaceC25623t0;
            this.f70097h = interfaceC25623t1;
            this.f70098j = context;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC18666z interfaceC18666z, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC18666z Row = interfaceC18666z;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            num.intValue();
            C19981l.m26525g(Row, "$this$Row");
            C18665y.m24791a(C18660t.m24789d(C1516L.m2613b(C8063H.m10616a(C18637B.m24774g(C18637B.m24770c(InterfaceC7616s.a.f25880a)), C21181b.f69017k), C8401n.m10906a(this.f70090a)), C21181b.f69020n, 0.0f, 0.0f, 0.0f, 14), 0, 1, C1853i.m3073c(1060667263, true, new C21583N(this.f70091b, this.f70092c, this.f70093d, this.f70094e, this.f70095f, this.f70096g, this.f70097h, this.f70098j), interfaceC25604n2), interfaceC25604n2, 3072, 2);
            return Unit.f64582a;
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
    /* JADX INFO: renamed from: a */
    public static final void m28285a(final InterfaceC20626a entity, float f10, boolean z10, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        float f11;
        float f12;
        Context context;
        boolean z11;
        double d10;
        float f13;
        float f14;
        C20618O c20618o;
        InterfaceC20649x interfaceC20649x;
        String subtitle;
        InterfaceC20648w interfaceC20648w;
        Intent intentM27177f;
        C25613q c25613q;
        final float f15;
        final boolean z12;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(entity, "entity");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(70231623);
        if ((i10 & 6) == 0) {
            i12 = i10 | ((i10 & 8) == 0 ? c25613qMo31819i.mo31809O(entity) : c25613qMo31819i.mo31797C(entity) ? 4 : 2);
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 == 0) {
            if ((i10 & 48) == 0) {
                f11 = f10;
                i12 |= c25613qMo31819i.mo31814d(f11) ? 32 : 16;
            }
            if (((i12 | C13449BR.showDescription) & C13449BR.forceLyricsButtonEnabled) == 146 || !c25613qMo31819i.mo31820j()) {
                if (i13 != 0) {
                    f12 = C21181b.f69030x;
                } else {
                    f12 = f11;
                }
                C25519E1 c25519e1 = C7607j.f25862b;
                context = (Context) c25613qMo31819i.mo31835y(c25519e1);
                float f16 = ((Context) c25613qMo31819i.mo31835y(c25519e1)).getResources().getConfiguration().fontScale;
                if (C4292f.m6471a(C4294h.m6477c(((C4294h) c25613qMo31819i.mo31835y(C7607j.f25861a)).f14582a), C21181b.f69015i) <= 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                d10 = f16;
                if (d10 < 1.5d && z11) {
                    f14 = C21181b.f69032z;
                } else if (d10 > 1.15d || !z11) {
                    if (d10 > 1.15d) {
                        f14 = C21181b.f69031y;
                    } else {
                        f13 = f12;
                    }
                    c20618o = C20618O.f66915a;
                    c20618o.getClass();
                    InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(C20618O.f66925k, c25613qMo31819i);
                    InterfaceC25623t0 interfaceC25623t0M1089c2 = C0558f.m1089c(C20618O.f66927m, c25613qMo31819i);
                    if (entity instanceof InterfaceC20649x) {
                        interfaceC20649x = (InterfaceC20649x) entity;
                    } else {
                        interfaceC20649x = null;
                    }
                    if (interfaceC20649x != null) {
                        subtitle = interfaceC20649x.getSubtitle();
                    } else {
                        subtitle = null;
                    }
                    if (entity instanceof InterfaceC20648w) {
                        interfaceC20648w = (InterfaceC20648w) entity;
                    } else {
                        interfaceC20648w = null;
                    }
                    String caption = interfaceC20648w != null ? interfaceC20648w.getCaption() : null;
                    if (entity instanceof C20608E) {
                        intentM27177f = C20618O.m27178g(context);
                    } else {
                        intentM27177f = C20618O.m27177f(c20618o, entity.mo27167a(), 2);
                    }
                    InterfaceC7616s interfaceC7616sM24774g = C18637B.m24774g(C18637B.m24770c(InterfaceC7616s.a.f25880a));
                    float f17 = C21181b.f69019m;
                    InterfaceC7616s interfaceC7616sM24789d = C18660t.m24789d(interfaceC7616sM24774g, f17, 0.0f, f17, 0.0f, 10);
                    C1852h c1852hM3073c = C1853i.m3073c(209738595, true, new a(intentM27177f, entity, f16, f13, caption, subtitle, interfaceC25623t0M1089c2, interfaceC25623t0M1089c, context), c25613qMo31819i);
                    c25613q = c25613qMo31819i;
                    C18665y.m24791a(interfaceC7616sM24789d, 0, 0, c1852hM3073c, c25613q, 3072, 6);
                    f15 = f12;
                    z12 = true;
                } else {
                    f14 = C21181b.f69030x;
                }
                f13 = f14;
                c20618o = C20618O.f66915a;
                c20618o.getClass();
                InterfaceC25623t0 interfaceC25623t0M1089c3 = C0558f.m1089c(C20618O.f66925k, c25613qMo31819i);
                InterfaceC25623t0 interfaceC25623t0M1089c4 = C0558f.m1089c(C20618O.f66927m, c25613qMo31819i);
                if (entity instanceof InterfaceC20649x) {
                    interfaceC20649x = (InterfaceC20649x) entity;
                } else {
                    interfaceC20649x = null;
                }
                if (interfaceC20649x != null) {
                    subtitle = interfaceC20649x.getSubtitle();
                } else {
                    subtitle = null;
                }
                if (entity instanceof InterfaceC20648w) {
                    interfaceC20648w = (InterfaceC20648w) entity;
                } else {
                    interfaceC20648w = null;
                }
                if (interfaceC20648w != null) {
                }
                if (entity instanceof C20608E) {
                    intentM27177f = C20618O.m27178g(context);
                } else {
                    intentM27177f = C20618O.m27177f(c20618o, entity.mo27167a(), 2);
                }
                InterfaceC7616s interfaceC7616sM24774g2 = C18637B.m24774g(C18637B.m24770c(InterfaceC7616s.a.f25880a));
                float f18 = C21181b.f69019m;
                InterfaceC7616s interfaceC7616sM24789d2 = C18660t.m24789d(interfaceC7616sM24774g2, f18, 0.0f, f18, 0.0f, 10);
                C1852h c1852hM3073c2 = C1853i.m3073c(209738595, true, new a(intentM27177f, entity, f16, f13, caption, subtitle, interfaceC25623t0M1089c4, interfaceC25623t0M1089c3, context), c25613qMo31819i);
                c25613q = c25613qMo31819i;
                C18665y.m24791a(interfaceC7616sM24789d2, 0, 0, c1852hM3073c2, c25613q, 3072, 6);
                f15 = f12;
                z12 = true;
            } else {
                c25613qMo31819i.mo31803I();
                z12 = z10;
                f15 = f11;
                c25613q = c25613qMo31819i;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: pc.J
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        boolean z13 = z12;
                        C21584O.m28285a(entity, f15, z13, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 48;
        f11 = f10;
        if (((i12 | C13449BR.showDescription) & C13449BR.forceLyricsButtonEnabled) == 146) {
            if (i13 != 0) {
                f12 = C21181b.f69030x;
            } else {
                f12 = f11;
            }
            C25519E1 c25519e2 = C7607j.f25862b;
            context = (Context) c25613qMo31819i.mo31835y(c25519e2);
            float f19 = ((Context) c25613qMo31819i.mo31835y(c25519e2)).getResources().getConfiguration().fontScale;
            if (C4292f.m6471a(C4294h.m6477c(((C4294h) c25613qMo31819i.mo31835y(C7607j.f25861a)).f14582a), C21181b.f69015i) <= 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            d10 = f19;
            if (d10 < 1.5d) {
                if (d10 > 1.15d) {
                    if (d10 > 1.15d) {
                        f14 = C21181b.f69031y;
                        f13 = f14;
                    } else {
                        f13 = f12;
                    }
                } else if (d10 > 1.15d) {
                    f14 = C21181b.f69031y;
                    f13 = f14;
                } else {
                    f13 = f12;
                }
            } else if (d10 > 1.15d) {
                if (d10 > 1.15d) {
                    f14 = C21181b.f69031y;
                    f13 = f14;
                } else {
                    f13 = f12;
                }
            } else if (d10 > 1.15d) {
                f14 = C21181b.f69031y;
                f13 = f14;
            } else {
                f13 = f12;
            }
            c20618o = C20618O.f66915a;
            c20618o.getClass();
            InterfaceC25623t0 interfaceC25623t0M1089c5 = C0558f.m1089c(C20618O.f66925k, c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M1089c6 = C0558f.m1089c(C20618O.f66927m, c25613qMo31819i);
            if (entity instanceof InterfaceC20649x) {
                interfaceC20649x = (InterfaceC20649x) entity;
            } else {
                interfaceC20649x = null;
            }
            if (interfaceC20649x != null) {
                subtitle = interfaceC20649x.getSubtitle();
            } else {
                subtitle = null;
            }
            if (entity instanceof InterfaceC20648w) {
                interfaceC20648w = (InterfaceC20648w) entity;
            } else {
                interfaceC20648w = null;
            }
            if (interfaceC20648w != null) {
            }
            if (entity instanceof C20608E) {
                intentM27177f = C20618O.m27178g(context);
            } else {
                intentM27177f = C20618O.m27177f(c20618o, entity.mo27167a(), 2);
            }
            InterfaceC7616s interfaceC7616sM24774g3 = C18637B.m24774g(C18637B.m24770c(InterfaceC7616s.a.f25880a));
            float f110 = C21181b.f69019m;
            InterfaceC7616s interfaceC7616sM24789d3 = C18660t.m24789d(interfaceC7616sM24774g3, f110, 0.0f, f110, 0.0f, 10);
            C1852h c1852hM3073c3 = C1853i.m3073c(209738595, true, new a(intentM27177f, entity, f19, f13, caption, subtitle, interfaceC25623t0M1089c6, interfaceC25623t0M1089c5, context), c25613qMo31819i);
            c25613q = c25613qMo31819i;
            C18665y.m24791a(interfaceC7616sM24789d3, 0, 0, c1852hM3073c3, c25613q, 3072, 6);
            f15 = f12;
            z12 = true;
        } else {
            if (i13 != 0) {
                f12 = C21181b.f69030x;
            } else {
                f12 = f11;
            }
            C25519E1 c25519e3 = C7607j.f25862b;
            context = (Context) c25613qMo31819i.mo31835y(c25519e3);
            float f111 = ((Context) c25613qMo31819i.mo31835y(c25519e3)).getResources().getConfiguration().fontScale;
            if (C4292f.m6471a(C4294h.m6477c(((C4294h) c25613qMo31819i.mo31835y(C7607j.f25861a)).f14582a), C21181b.f69015i) <= 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            d10 = f111;
            if (d10 < 1.5d) {
                if (d10 > 1.15d) {
                    if (d10 > 1.15d) {
                        f14 = C21181b.f69031y;
                        f13 = f14;
                    } else {
                        f13 = f12;
                    }
                } else if (d10 > 1.15d) {
                    f14 = C21181b.f69031y;
                    f13 = f14;
                } else {
                    f13 = f12;
                }
            } else if (d10 > 1.15d) {
                if (d10 > 1.15d) {
                    f14 = C21181b.f69031y;
                    f13 = f14;
                } else {
                    f13 = f12;
                }
            } else if (d10 > 1.15d) {
                f14 = C21181b.f69031y;
                f13 = f14;
            } else {
                f13 = f12;
            }
            c20618o = C20618O.f66915a;
            c20618o.getClass();
            InterfaceC25623t0 interfaceC25623t0M1089c7 = C0558f.m1089c(C20618O.f66925k, c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M1089c8 = C0558f.m1089c(C20618O.f66927m, c25613qMo31819i);
            if (entity instanceof InterfaceC20649x) {
                interfaceC20649x = (InterfaceC20649x) entity;
            } else {
                interfaceC20649x = null;
            }
            if (interfaceC20649x != null) {
                subtitle = interfaceC20649x.getSubtitle();
            } else {
                subtitle = null;
            }
            if (entity instanceof InterfaceC20648w) {
                interfaceC20648w = (InterfaceC20648w) entity;
            } else {
                interfaceC20648w = null;
            }
            if (interfaceC20648w != null) {
            }
            if (entity instanceof C20608E) {
                intentM27177f = C20618O.m27178g(context);
            } else {
                intentM27177f = C20618O.m27177f(c20618o, entity.mo27167a(), 2);
            }
            InterfaceC7616s interfaceC7616sM24774g4 = C18637B.m24774g(C18637B.m24770c(InterfaceC7616s.a.f25880a));
            float f112 = C21181b.f69019m;
            InterfaceC7616s interfaceC7616sM24789d4 = C18660t.m24789d(interfaceC7616sM24774g4, f112, 0.0f, f112, 0.0f, 10);
            C1852h c1852hM3073c4 = C1853i.m3073c(209738595, true, new a(intentM27177f, entity, f111, f13, caption, subtitle, interfaceC25623t0M1089c8, interfaceC25623t0M1089c7, context), c25613qMo31819i);
            c25613q = c25613qMo31819i;
            C18665y.m24791a(interfaceC7616sM24789d4, 0, 0, c1852hM3073c4, c25613q, 3072, 6);
            f15 = f12;
            z12 = true;
        }
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: pc.J
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    boolean z13 = z12;
                    C21584O.m28285a(entity, f15, z13, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }
}
