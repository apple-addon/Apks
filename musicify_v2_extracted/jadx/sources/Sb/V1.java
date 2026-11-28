package Sb;

import Ck.C1019d;
import K.C1557s;
import K.InterfaceC1548n;
import Qj.InterfaceC1833h;
import android.content.Context;
import android.view.Surface;
import android.view.TextureView;
import com.apple.android.music.figarometrics.events.ComponentRenderEvent;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.controller.SimpleMediaPlayerController;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class V1 {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.component.MotionTextureViewKt$MotionTextureView$1$1", f = "MotionTextureView.kt", l = {94}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f19879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Rb.q> f19880b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.D1<Boolean> f19881c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f19882d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f19883e;

        /* JADX INFO: renamed from: Sb.V1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0201a<T> implements InterfaceC1833h {
            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                Pair pair = (Pair) obj;
                Rb.q qVar = (Rb.q) pair.component1();
                boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
                if (qVar == null) {
                    return Unit.f62964a;
                }
                if (zBooleanValue) {
                    qVar.b();
                } else {
                    qVar.a();
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC7000t0<Rb.q> interfaceC7000t0, p506z0.D1<Boolean> d10, String str, String str2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f19880b = interfaceC7000t0;
            this.f19881c = d10;
            this.f19882d = str;
            this.f19883e = str2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f19880b, this.f19881c, this.f19882d, this.f19883e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f19879a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Qj.m0 m0VarL = C4.f.l(new U1(this.f19880b, 0, this.f19881c));
                C0201a c0201a = new C0201a();
                this.f19879a = 1;
                if (m0VarL.collect(c0201a, this) == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.component.MotionTextureViewKt$MotionTextureView$3$1$1", f = "MotionTextureView.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.s<K.v1, Surface, Integer, Integer, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ K.v1 f19884a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Surface f19885b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ int f19886c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ int f19887d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Rb.q f19888e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Rb.q> f19889f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ ComponentRenderEvent f19890g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<P1, Unit> f19891h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Rb.q qVar, InterfaceC7000t0<Rb.q> interfaceC7000t0, ComponentRenderEvent componentRenderEvent, p308oi.l<? super P1, Unit> lVar, Continuation<? super b> continuation) {
            super(5, continuation);
            this.f19888e = qVar;
            this.f19889f = interfaceC7000t0;
            this.f19890g = componentRenderEvent;
            this.f19891h = lVar;
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            K.v1 v1Var = this.f19884a;
            Surface surface = this.f19885b;
            int i10 = this.f19886c;
            int i11 = this.f19887d;
            Rb.q qVar = this.f19888e;
            qVar.d(surface, i10, i11);
            this.f19889f.setValue(qVar);
            v1Var.b(new C1019d(qVar, surface, this.f19890g, this.f19891h, this.f19889f));
            return Unit.f62964a;
        }

        @Override // p308oi.s
        public final Object k(K.v1 v1Var, Surface surface, Integer num, Integer num2, Continuation<? super Unit> continuation) {
            int iIntValue = num.intValue();
            int iIntValue2 = num2.intValue();
            Rb.q qVar = this.f19888e;
            ComponentRenderEvent componentRenderEvent = this.f19890g;
            p308oi.l<P1, Unit> lVar = this.f19891h;
            b bVar = new b(qVar, this.f19889f, componentRenderEvent, lVar, continuation);
            bVar.f19884a = v1Var;
            bVar.f19885b = surface;
            bVar.f19886c = iIntValue;
            bVar.f19887d = iIntValue2;
            return bVar.invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f19892a;

        static {
            int[] iArr = new int[O1.values().length];
            try {
                iArr[O1.PlainTexture.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[O1.ExternalSurface.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f19892a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0193  */
    /* JADX WARN: Code duplicated, block: B:103:0x019c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:106:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:109:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:111:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:115:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:119:0x0211  */
    /* JADX WARN: Code duplicated, block: B:120:0x0213  */
    /* JADX WARN: Code duplicated, block: B:123:0x0227  */
    /* JADX WARN: Code duplicated, block: B:124:0x0229  */
    /* JADX WARN: Code duplicated, block: B:128:0x0234  */
    /* JADX WARN: Code duplicated, block: B:131:0x023c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:132:0x023e  */
    /* JADX WARN: Code duplicated, block: B:136:0x0264  */
    /* JADX WARN: Code duplicated, block: B:138:0x026d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0284  */
    /* JADX WARN: Code duplicated, block: B:145:0x02be  */
    /* JADX WARN: Code duplicated, block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x0098  */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00db  */
    /* JADX WARN: Code duplicated, block: B:73:0x00de  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:83:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:86:0x0119  */
    /* JADX WARN: Code duplicated, block: B:89:0x0155 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x015b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0185  */
    /* JADX WARN: Code duplicated, block: B:96:0x0187  */
    /* JADX WARN: Code duplicated, block: B:99:0x0191  */
    public static final void a(final O0.i iVar, final String videoAssetUrl, final String str, final String str2, final String str3, O1 o10, p308oi.l<? super P1, Unit> lVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        O1 o11;
        int i13;
        p308oi.l<? super P1, Unit> lVar2;
        int i14;
        O1 o12;
        final Y7.a aVar;
        int i15;
        boolean z10;
        int i16;
        boolean z11;
        boolean z12;
        InterfaceC6988n.a.C0912a c0912a;
        Object obj;
        final ComponentRenderEvent componentRenderEvent;
        Object objD;
        InterfaceC7000t0 interfaceC7000t0;
        InterfaceC7000t0 interfaceC7000t0C;
        p308oi.a aVar2;
        boolean zO;
        Object objA;
        p506z0.D1 d10;
        int i17;
        boolean z13;
        int i18;
        boolean z14;
        boolean z15;
        Object objA2;
        int i19;
        boolean z16;
        final InterfaceC7000t0 interfaceC7000t1;
        int i20;
        Object objA3;
        p308oi.l<? super P1, Unit> lVar3;
        C6994q c6994q;
        C6994q c6994q2;
        final O1 o13;
        final p308oi.l<? super P1, Unit> lVar4;
        SimpleMediaPlayerController simpleMediaPlayerControllerA;
        final SimpleMediaPlayerController simpleMediaPlayerController;
        boolean z17;
        boolean z18;
        boolean z19;
        Object objA4;
        boolean z20;
        final p308oi.l<? super P1, Unit> lVar5;
        p506z0.S0 s0A0;
        kotlin.jvm.internal.l.g(videoAssetUrl, "videoAssetUrl");
        C6994q c6994qI = interfaceC6988n.i(-1639814749);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(videoAssetUrl) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(str) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c6994qI.O(str2) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c6994qI.O(str3) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        int i21 = i11 & 32;
        if (i21 == 0) {
            if ((196608 & i10) == 0) {
                o11 = o10;
                i12 |= c6994qI.O(o11) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i13 = i11 & 64;
            if (i13 != 0) {
                i12 |= 1572864;
                lVar2 = lVar;
            } else {
                lVar2 = lVar;
                if ((i10 & 1572864) == 0) {
                    if (c6994qI.C(lVar2)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i12 |= i14;
                }
            }
            if ((i12 & 599187) == 599186 || !c6994qI.j()) {
                if (i21 != 0) {
                    o12 = O1.ExternalSurface;
                } else {
                    o12 = o11;
                }
                if (i13 != 0) {
                    lVar2 = null;
                }
                aVar = (Y7.a) c6994qI.y(Rb.n.f17015j);
                c6994qI.P(1284809029);
                i15 = i12 & 7168;
                if (i15 == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i16 = i12 & 112;
                if (i16 == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z10 | z11;
                Object objA5 = c6994qI.A();
                c0912a = InterfaceC6988n.a.f86081a;
                if (!z12 || objA5 == c0912a) {
                    ComponentRenderEvent componentRenderEvent2 = new ComponentRenderEvent(str2, str3);
                    componentRenderEvent2.setComponentPlaceholderAppearTime(System.currentTimeMillis());
                    c6994qI.t(componentRenderEvent2);
                    obj = componentRenderEvent2;
                } else {
                    obj = objA5;
                }
                componentRenderEvent = (ComponentRenderEvent) obj;
                objD = J3.C.d(1284838460, c6994qI, false);
                if (objD == c0912a) {
                    objD = C4.f.h(null);
                    c6994qI.t(objD);
                }
                interfaceC7000t0 = (InterfaceC7000t0) objD;
                c6994qI.Y(false);
                interfaceC7000t0C = C4.f.c(((androidx.lifecycle.C) c6994qI.y(p333q3.c.f69365a)).getLifecycle().c(), c6994qI);
                aVar2 = (p308oi.a) c6994qI.y(Rb.n.f17018n);
                c6994qI.P(1284867239);
                zO = c6994qI.O(aVar2);
                objA = c6994qI.A();
                if (zO || objA == c0912a) {
                    objA = C4.f.f(new Rb.F(aVar2, 1, interfaceC7000t0C));
                    c6994qI.t(objA);
                }
                d10 = (p506z0.D1) objA;
                c6994qI.Y(false);
                Unit unit = Unit.f62964a;
                c6994qI.P(1284885509);
                boolean zO2 = c6994qI.O(d10);
                i17 = i12 & 896;
                if (i17 == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean z21 = zO2 | z13;
                i18 = i12;
                if (i15 == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z21 | z14;
                objA2 = c6994qI.A();
                if (!z15 || objA2 == c0912a) {
                    i19 = i17;
                    z16 = false;
                    objA2 = new a(interfaceC7000t0, d10, str, str2, null);
                    interfaceC7000t1 = interfaceC7000t0;
                    c6994qI.t(objA2);
                } else {
                    i19 = i17;
                    interfaceC7000t1 = interfaceC7000t0;
                    z16 = false;
                }
                c6994qI.Y(z16);
                p506z0.V.g(unit, (p308oi.p) objA2, c6994qI);
                i20 = c.f19892a[o12.ordinal()];
                if (i20 == 1) {
                    p308oi.l<? super P1, Unit> lVar6 = lVar2;
                    boolean z22 = z16;
                    c6994qI.P(1177288485);
                    c6994qI.P(1284919876);
                    objA3 = c6994qI.A();
                    if (objA3 == c0912a) {
                        objA3 = new D1.g(interfaceC7000t1, 3);
                        c6994qI.t(objA3);
                    }
                    c6994qI.Y(z22);
                    int i22 = i18 >> 3;
                    lVar3 = lVar6;
                    C6994q c6994q3 = c6994qI;
                    b(iVar, str, componentRenderEvent, aVar, videoAssetUrl, lVar3, (p308oi.l) objA3, c6994q3, (i18 & 14) | 1572864 | (i22 & 112) | ((i18 << 9) & 57344) | (i22 & 458752));
                    c6994q3.Y(z22);
                    c6994q = c6994q3;
                } else {
                    if (i20 != 2) {
                        throw J3.A.a(1284902846, c6994qI, z16);
                    }
                    c6994qI.P(1177957961);
                    c6994qI.P(1284924045);
                    simpleMediaPlayerControllerA = c6994qI.A();
                    if (simpleMediaPlayerControllerA == c0912a) {
                        Y7.e.f26802a.getClass();
                        simpleMediaPlayerControllerA = Y7.e.f26803b.a();
                        if (simpleMediaPlayerControllerA == null) {
                            simpleMediaPlayerControllerA = new SimpleMediaPlayerController();
                        }
                        c6994qI.t(simpleMediaPlayerControllerA);
                    }
                    simpleMediaPlayerController = (SimpleMediaPlayerController) simpleMediaPlayerControllerA;
                    c6994qI.Y(z16);
                    c6994qI.P(1284929738);
                    boolean zC = c6994qI.C(simpleMediaPlayerController);
                    if (i16 == 32) {
                        z17 = true;
                    } else {
                        z17 = z16;
                    }
                    boolean zC2 = zC | z17 | c6994qI.C(aVar) | c6994qI.C(componentRenderEvent);
                    if (i19 == 256) {
                        z18 = true;
                    } else {
                        z18 = z16;
                    }
                    z19 = ((i18 & 3670016) != 1048576 ? z16 : true) | zC2 | z18;
                    objA4 = c6994qI.A();
                    if (!z19 || objA4 == c0912a) {
                        z20 = z16;
                        lVar5 = lVar2;
                        p308oi.l lVar7 = new p308oi.l() { // from class: Sb.Q1
                            @Override // p308oi.l
                            public final Object invoke(Object obj2) {
                                InterfaceC1548n AndroidEmbeddedExternalSurface = (InterfaceC1548n) obj2;
                                kotlin.jvm.internal.l.g(AndroidEmbeddedExternalSurface, "$this$AndroidEmbeddedExternalSurface");
                                p308oi.l lVar8 = lVar5;
                                O4.z zVar = new O4.z(lVar8, 1);
                                String str4 = str;
                                SimpleMediaPlayerController simpleMediaPlayerController2 = simpleMediaPlayerController;
                                String str5 = videoAssetUrl;
                                Y7.a aVar3 = aVar;
                                ComponentRenderEvent componentRenderEvent3 = componentRenderEvent;
                                AndroidEmbeddedExternalSurface.a(new V1.b(new Rb.q(simpleMediaPlayerController2, str5, aVar3, componentRenderEvent3, str4, zVar), interfaceC7000t1, componentRenderEvent3, lVar8, null));
                                return Unit.f62964a;
                            }
                        };
                        c6994qI.t(lVar7);
                        objA4 = lVar7;
                    } else {
                        z20 = z16;
                        lVar5 = lVar2;
                    }
                    c6994qI.Y(z20);
                    C1557s.a(iVar, z20, (p308oi.l) objA4, c6994qI, i18 & 14);
                    c6994qI.Y(z20);
                    lVar3 = lVar5;
                    c6994q = c6994qI;
                }
                c6994q2 = c6994q;
                o13 = o12;
                lVar4 = lVar3;
            } else {
                c6994qI.I();
                o13 = o11;
                c6994q2 = c6994qI;
                lVar4 = lVar2;
            }
            s0A0 = c6994q2.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Sb.R1
                    @Override // p308oi.p
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        String str4 = str3;
                        p308oi.l lVar8 = lVar4;
                        V1.a(iVar, videoAssetUrl, str, str2, str4, o13, lVar8, (InterfaceC6988n) obj2, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 196608;
        o11 = o10;
        i13 = i11 & 64;
        if (i13 != 0) {
            i12 |= 1572864;
            lVar2 = lVar;
        } else {
            lVar2 = lVar;
            if ((i10 & 1572864) == 0) {
                if (c6994qI.C(lVar2)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i12 |= i14;
            }
        }
        if ((i12 & 599187) == 599186) {
            if (i21 != 0) {
                o12 = O1.ExternalSurface;
            } else {
                o12 = o11;
            }
            if (i13 != 0) {
                lVar2 = null;
            }
            aVar = (Y7.a) c6994qI.y(Rb.n.f17015j);
            c6994qI.P(1284809029);
            i15 = i12 & 7168;
            if (i15 == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            i16 = i12 & 112;
            if (i16 == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = z10 | z11;
            Object objA6 = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (z12) {
                ComponentRenderEvent componentRenderEvent3 = new ComponentRenderEvent(str2, str3);
                componentRenderEvent3.setComponentPlaceholderAppearTime(System.currentTimeMillis());
                c6994qI.t(componentRenderEvent3);
                obj = componentRenderEvent3;
            } else {
                ComponentRenderEvent componentRenderEvent4 = new ComponentRenderEvent(str2, str3);
                componentRenderEvent4.setComponentPlaceholderAppearTime(System.currentTimeMillis());
                c6994qI.t(componentRenderEvent4);
                obj = componentRenderEvent4;
            }
            componentRenderEvent = (ComponentRenderEvent) obj;
            objD = J3.C.d(1284838460, c6994qI, false);
            if (objD == c0912a) {
                objD = C4.f.h(null);
                c6994qI.t(objD);
            }
            interfaceC7000t0 = (InterfaceC7000t0) objD;
            c6994qI.Y(false);
            interfaceC7000t0C = C4.f.c(((androidx.lifecycle.C) c6994qI.y(p333q3.c.f69365a)).getLifecycle().c(), c6994qI);
            aVar2 = (p308oi.a) c6994qI.y(Rb.n.f17018n);
            c6994qI.P(1284867239);
            zO = c6994qI.O(aVar2);
            objA = c6994qI.A();
            if (zO) {
                objA = C4.f.f(new Rb.F(aVar2, 1, interfaceC7000t0C));
                c6994qI.t(objA);
            } else {
                objA = C4.f.f(new Rb.F(aVar2, 1, interfaceC7000t0C));
                c6994qI.t(objA);
            }
            d10 = (p506z0.D1) objA;
            c6994qI.Y(false);
            Unit unit2 = Unit.f62964a;
            c6994qI.P(1284885509);
            boolean zO3 = c6994qI.O(d10);
            i17 = i12 & 896;
            if (i17 == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean z23 = zO3 | z13;
            i18 = i12;
            if (i15 == 2048) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = z23 | z14;
            objA2 = c6994qI.A();
            if (z15) {
                i19 = i17;
                z16 = false;
                objA2 = new a(interfaceC7000t0, d10, str, str2, null);
                interfaceC7000t1 = interfaceC7000t0;
                c6994qI.t(objA2);
            } else {
                i19 = i17;
                z16 = false;
                objA2 = new a(interfaceC7000t0, d10, str, str2, null);
                interfaceC7000t1 = interfaceC7000t0;
                c6994qI.t(objA2);
            }
            c6994qI.Y(z16);
            p506z0.V.g(unit2, (p308oi.p) objA2, c6994qI);
            i20 = c.f19892a[o12.ordinal()];
            if (i20 == 1) {
                p308oi.l<? super P1, Unit> lVar8 = lVar2;
                boolean z24 = z16;
                c6994qI.P(1177288485);
                c6994qI.P(1284919876);
                objA3 = c6994qI.A();
                if (objA3 == c0912a) {
                    objA3 = new D1.g(interfaceC7000t1, 3);
                    c6994qI.t(objA3);
                }
                c6994qI.Y(z24);
                int i23 = i18 >> 3;
                lVar3 = lVar8;
                C6994q c6994q4 = c6994qI;
                b(iVar, str, componentRenderEvent, aVar, videoAssetUrl, lVar3, (p308oi.l) objA3, c6994q4, (i18 & 14) | 1572864 | (i23 & 112) | ((i18 << 9) & 57344) | (i23 & 458752));
                c6994q4.Y(z24);
                c6994q = c6994q4;
            } else {
                if (i20 != 2) {
                    throw J3.A.a(1284902846, c6994qI, z16);
                }
                c6994qI.P(1177957961);
                c6994qI.P(1284924045);
                simpleMediaPlayerControllerA = c6994qI.A();
                if (simpleMediaPlayerControllerA == c0912a) {
                    Y7.e.f26802a.getClass();
                    simpleMediaPlayerControllerA = Y7.e.f26803b.a();
                    if (simpleMediaPlayerControllerA == null) {
                        simpleMediaPlayerControllerA = new SimpleMediaPlayerController();
                    }
                    c6994qI.t(simpleMediaPlayerControllerA);
                }
                simpleMediaPlayerController = (SimpleMediaPlayerController) simpleMediaPlayerControllerA;
                c6994qI.Y(z16);
                c6994qI.P(1284929738);
                boolean zC3 = c6994qI.C(simpleMediaPlayerController);
                if (i16 == 32) {
                    z17 = true;
                } else {
                    z17 = z16;
                }
                boolean zC4 = zC3 | z17 | c6994qI.C(aVar) | c6994qI.C(componentRenderEvent);
                if (i19 == 256) {
                    z18 = true;
                } else {
                    z18 = z16;
                }
                z19 = ((i18 & 3670016) != 1048576 ? z16 : true) | zC4 | z18;
                objA4 = c6994qI.A();
                if (z19) {
                    z20 = z16;
                    lVar5 = lVar2;
                    p308oi.l lVar9 = new p308oi.l() { // from class: Sb.Q1
                        @Override // p308oi.l
                        public final Object invoke(Object obj2) {
                            InterfaceC1548n AndroidEmbeddedExternalSurface = (InterfaceC1548n) obj2;
                            kotlin.jvm.internal.l.g(AndroidEmbeddedExternalSurface, "$this$AndroidEmbeddedExternalSurface");
                            p308oi.l lVar10 = lVar5;
                            O4.z zVar = new O4.z(lVar10, 1);
                            String str4 = str;
                            SimpleMediaPlayerController simpleMediaPlayerController2 = simpleMediaPlayerController;
                            String str5 = videoAssetUrl;
                            Y7.a aVar3 = aVar;
                            ComponentRenderEvent componentRenderEvent5 = componentRenderEvent;
                            AndroidEmbeddedExternalSurface.a(new V1.b(new Rb.q(simpleMediaPlayerController2, str5, aVar3, componentRenderEvent5, str4, zVar), interfaceC7000t1, componentRenderEvent5, lVar10, null));
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(lVar9);
                    objA4 = lVar9;
                } else {
                    z20 = z16;
                    lVar5 = lVar2;
                    p308oi.l lVar10 = new p308oi.l() { // from class: Sb.Q1
                        @Override // p308oi.l
                        public final Object invoke(Object obj2) {
                            InterfaceC1548n AndroidEmbeddedExternalSurface = (InterfaceC1548n) obj2;
                            kotlin.jvm.internal.l.g(AndroidEmbeddedExternalSurface, "$this$AndroidEmbeddedExternalSurface");
                            p308oi.l lVar11 = lVar5;
                            O4.z zVar = new O4.z(lVar11, 1);
                            String str4 = str;
                            SimpleMediaPlayerController simpleMediaPlayerController2 = simpleMediaPlayerController;
                            String str5 = videoAssetUrl;
                            Y7.a aVar3 = aVar;
                            ComponentRenderEvent componentRenderEvent5 = componentRenderEvent;
                            AndroidEmbeddedExternalSurface.a(new V1.b(new Rb.q(simpleMediaPlayerController2, str5, aVar3, componentRenderEvent5, str4, zVar), interfaceC7000t1, componentRenderEvent5, lVar11, null));
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(lVar10);
                    objA4 = lVar10;
                }
                c6994qI.Y(z20);
                C1557s.a(iVar, z20, (p308oi.l) objA4, c6994qI, i18 & 14);
                c6994qI.Y(z20);
                lVar3 = lVar5;
                c6994q = c6994qI;
            }
            c6994q2 = c6994q;
            o13 = o12;
            lVar4 = lVar3;
        } else {
            if (i21 != 0) {
                o12 = O1.ExternalSurface;
            } else {
                o12 = o11;
            }
            if (i13 != 0) {
                lVar2 = null;
            }
            aVar = (Y7.a) c6994qI.y(Rb.n.f17015j);
            c6994qI.P(1284809029);
            i15 = i12 & 7168;
            if (i15 == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            i16 = i12 & 112;
            if (i16 == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = z10 | z11;
            Object objA7 = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (z12) {
                ComponentRenderEvent componentRenderEvent5 = new ComponentRenderEvent(str2, str3);
                componentRenderEvent5.setComponentPlaceholderAppearTime(System.currentTimeMillis());
                c6994qI.t(componentRenderEvent5);
                obj = componentRenderEvent5;
            } else {
                ComponentRenderEvent componentRenderEvent6 = new ComponentRenderEvent(str2, str3);
                componentRenderEvent6.setComponentPlaceholderAppearTime(System.currentTimeMillis());
                c6994qI.t(componentRenderEvent6);
                obj = componentRenderEvent6;
            }
            componentRenderEvent = (ComponentRenderEvent) obj;
            objD = J3.C.d(1284838460, c6994qI, false);
            if (objD == c0912a) {
                objD = C4.f.h(null);
                c6994qI.t(objD);
            }
            interfaceC7000t0 = (InterfaceC7000t0) objD;
            c6994qI.Y(false);
            interfaceC7000t0C = C4.f.c(((androidx.lifecycle.C) c6994qI.y(p333q3.c.f69365a)).getLifecycle().c(), c6994qI);
            aVar2 = (p308oi.a) c6994qI.y(Rb.n.f17018n);
            c6994qI.P(1284867239);
            zO = c6994qI.O(aVar2);
            objA = c6994qI.A();
            if (zO) {
                objA = C4.f.f(new Rb.F(aVar2, 1, interfaceC7000t0C));
                c6994qI.t(objA);
            } else {
                objA = C4.f.f(new Rb.F(aVar2, 1, interfaceC7000t0C));
                c6994qI.t(objA);
            }
            d10 = (p506z0.D1) objA;
            c6994qI.Y(false);
            Unit unit3 = Unit.f62964a;
            c6994qI.P(1284885509);
            boolean zO4 = c6994qI.O(d10);
            i17 = i12 & 896;
            if (i17 == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean z25 = zO4 | z13;
            i18 = i12;
            if (i15 == 2048) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = z25 | z14;
            objA2 = c6994qI.A();
            if (z15) {
                i19 = i17;
                z16 = false;
                objA2 = new a(interfaceC7000t0, d10, str, str2, null);
                interfaceC7000t1 = interfaceC7000t0;
                c6994qI.t(objA2);
            } else {
                i19 = i17;
                z16 = false;
                objA2 = new a(interfaceC7000t0, d10, str, str2, null);
                interfaceC7000t1 = interfaceC7000t0;
                c6994qI.t(objA2);
            }
            c6994qI.Y(z16);
            p506z0.V.g(unit3, (p308oi.p) objA2, c6994qI);
            i20 = c.f19892a[o12.ordinal()];
            if (i20 == 1) {
                p308oi.l<? super P1, Unit> lVar11 = lVar2;
                boolean z26 = z16;
                c6994qI.P(1177288485);
                c6994qI.P(1284919876);
                objA3 = c6994qI.A();
                if (objA3 == c0912a) {
                    objA3 = new D1.g(interfaceC7000t1, 3);
                    c6994qI.t(objA3);
                }
                c6994qI.Y(z26);
                int i24 = i18 >> 3;
                lVar3 = lVar11;
                C6994q c6994q5 = c6994qI;
                b(iVar, str, componentRenderEvent, aVar, videoAssetUrl, lVar3, (p308oi.l) objA3, c6994q5, (i18 & 14) | 1572864 | (i24 & 112) | ((i18 << 9) & 57344) | (i24 & 458752));
                c6994q5.Y(z26);
                c6994q = c6994q5;
            } else {
                if (i20 != 2) {
                    throw J3.A.a(1284902846, c6994qI, z16);
                }
                c6994qI.P(1177957961);
                c6994qI.P(1284924045);
                simpleMediaPlayerControllerA = c6994qI.A();
                if (simpleMediaPlayerControllerA == c0912a) {
                    Y7.e.f26802a.getClass();
                    simpleMediaPlayerControllerA = Y7.e.f26803b.a();
                    if (simpleMediaPlayerControllerA == null) {
                        simpleMediaPlayerControllerA = new SimpleMediaPlayerController();
                    }
                    c6994qI.t(simpleMediaPlayerControllerA);
                }
                simpleMediaPlayerController = (SimpleMediaPlayerController) simpleMediaPlayerControllerA;
                c6994qI.Y(z16);
                c6994qI.P(1284929738);
                boolean zC5 = c6994qI.C(simpleMediaPlayerController);
                if (i16 == 32) {
                    z17 = true;
                } else {
                    z17 = z16;
                }
                boolean zC6 = zC5 | z17 | c6994qI.C(aVar) | c6994qI.C(componentRenderEvent);
                if (i19 == 256) {
                    z18 = true;
                } else {
                    z18 = z16;
                }
                z19 = ((i18 & 3670016) != 1048576 ? z16 : true) | zC6 | z18;
                objA4 = c6994qI.A();
                if (z19) {
                    z20 = z16;
                    lVar5 = lVar2;
                    p308oi.l lVar12 = new p308oi.l() { // from class: Sb.Q1
                        @Override // p308oi.l
                        public final Object invoke(Object obj2) {
                            InterfaceC1548n AndroidEmbeddedExternalSurface = (InterfaceC1548n) obj2;
                            kotlin.jvm.internal.l.g(AndroidEmbeddedExternalSurface, "$this$AndroidEmbeddedExternalSurface");
                            p308oi.l lVar13 = lVar5;
                            O4.z zVar = new O4.z(lVar13, 1);
                            String str4 = str;
                            SimpleMediaPlayerController simpleMediaPlayerController2 = simpleMediaPlayerController;
                            String str5 = videoAssetUrl;
                            Y7.a aVar3 = aVar;
                            ComponentRenderEvent componentRenderEvent7 = componentRenderEvent;
                            AndroidEmbeddedExternalSurface.a(new V1.b(new Rb.q(simpleMediaPlayerController2, str5, aVar3, componentRenderEvent7, str4, zVar), interfaceC7000t1, componentRenderEvent7, lVar13, null));
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(lVar12);
                    objA4 = lVar12;
                } else {
                    z20 = z16;
                    lVar5 = lVar2;
                    p308oi.l lVar13 = new p308oi.l() { // from class: Sb.Q1
                        @Override // p308oi.l
                        public final Object invoke(Object obj2) {
                            InterfaceC1548n AndroidEmbeddedExternalSurface = (InterfaceC1548n) obj2;
                            kotlin.jvm.internal.l.g(AndroidEmbeddedExternalSurface, "$this$AndroidEmbeddedExternalSurface");
                            p308oi.l lVar14 = lVar5;
                            O4.z zVar = new O4.z(lVar14, 1);
                            String str4 = str;
                            SimpleMediaPlayerController simpleMediaPlayerController2 = simpleMediaPlayerController;
                            String str5 = videoAssetUrl;
                            Y7.a aVar3 = aVar;
                            ComponentRenderEvent componentRenderEvent7 = componentRenderEvent;
                            AndroidEmbeddedExternalSurface.a(new V1.b(new Rb.q(simpleMediaPlayerController2, str5, aVar3, componentRenderEvent7, str4, zVar), interfaceC7000t1, componentRenderEvent7, lVar14, null));
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(lVar13);
                    objA4 = lVar13;
                }
                c6994qI.Y(z20);
                C1557s.a(iVar, z20, (p308oi.l) objA4, c6994qI, i18 & 14);
                c6994qI.Y(z20);
                lVar3 = lVar5;
                c6994q = c6994qI;
            }
            c6994q2 = c6994q;
            o13 = o12;
            lVar4 = lVar3;
        }
        s0A0 = c6994q2.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.R1
                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    String str4 = str3;
                    p308oi.l lVar14 = lVar4;
                    V1.a(iVar, videoAssetUrl, str, str2, str4, o13, lVar14, (InterfaceC6988n) obj2, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final O0.i iVar, final String str, ComponentRenderEvent componentRenderEvent, final Y7.a aVar, final String str2, final p308oi.l lVar, final p308oi.l lVar2, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        boolean z10;
        final ComponentRenderEvent componentRenderEvent2 = componentRenderEvent;
        C6994q c6994qI = interfaceC6988n.i(1805193893);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(str) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(componentRenderEvent2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? c6994qI.O(aVar) : c6994qI.C(aVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.O(str2) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.C(lVar) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.C(lVar2) ? 1048576 : 524288;
        }
        int i12 = i11;
        if ((599187 & i12) == 599186 && c6994qI.j()) {
            c6994qI.I();
        } else {
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            c6994qI.F(1849286031, str2);
            c6994qI.P(1849284967);
            SimpleMediaPlayerController simpleMediaPlayerControllerA = c6994qI.A();
            if (simpleMediaPlayerControllerA == c0912a) {
                Y7.e.f26802a.getClass();
                simpleMediaPlayerControllerA = Y7.e.f26803b.a();
                if (simpleMediaPlayerControllerA == null) {
                    simpleMediaPlayerControllerA = new SimpleMediaPlayerController();
                }
                c6994qI.t(simpleMediaPlayerControllerA);
            }
            SimpleMediaPlayerController simpleMediaPlayerController = (SimpleMediaPlayerController) simpleMediaPlayerControllerA;
            Object objD = J3.C.d(1849287230, c6994qI, false);
            if (objD == c0912a) {
                z10 = false;
                Rb.q qVar = new Rb.q(simpleMediaPlayerController, str2, aVar, componentRenderEvent2, str, new F7.m(lVar, 2));
                componentRenderEvent2 = componentRenderEvent2;
                c6994qI.t(qVar);
                objD = qVar;
            } else {
                z10 = false;
            }
            final Rb.q qVar2 = (Rb.q) objD;
            c6994qI.Y(z10);
            c6994qI.P(1849301009);
            int i13 = 3670016 & i12;
            boolean zC = c6994qI.C(qVar2) | (i13 == 1048576 ? true : z10) | c6994qI.C(componentRenderEvent2) | ((458752 & i12) == 131072 ? true : z10);
            Object objA = c6994qI.A();
            if (zC || objA == c0912a) {
                objA = new p308oi.l() { // from class: Sb.S1
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        Context context = (Context) obj;
                        kotlin.jvm.internal.l.g(context, "context");
                        TextureView textureView = new TextureView(context);
                        textureView.setOpaque(false);
                        textureView.setSurfaceTextureListener(new W1(qVar2, lVar2, componentRenderEvent2, lVar));
                        return textureView;
                    }
                };
                c6994qI.t(objA);
            }
            p308oi.l lVar3 = (p308oi.l) objA;
            c6994qI.Y(z10);
            c6994qI.P(1849359802);
            boolean zC2 = (i13 == 1048576 ? true : z10) | c6994qI.C(qVar2);
            Object objA2 = c6994qI.A();
            if (zC2 || objA2 == c0912a) {
                objA2 = new O.X0(lVar2, 1, qVar2);
                c6994qI.t(objA2);
            }
            c6994qI.Y(z10);
            R1.e.a(lVar3, iVar, null, (p308oi.l) objA2, null, c6994qI, (i12 << 3) & 112, 20);
            c6994qI.Y(z10);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.T1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    p308oi.l lVar4 = lVar;
                    p308oi.l lVar5 = lVar2;
                    V1.b(iVar, str, componentRenderEvent2, aVar, str2, lVar4, lVar5, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
