package p456wa;

import C4.f;
import I.C1231c;
import I.C1235e;
import I.C1251m;
import I.C1255o;
import I.D;
import I.M;
import K.A0;
import Nj.C1699g;
import Nj.G;
import O0.h;
import O1.c;
import O1.j;
import Qj.InterfaceC1833h;
import Qj.m0;
import Rb.n;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.D0;
import U.InterfaceC2412l;
import U.L;
import U.w;
import V0.C2541g;
import V0.C2548n;
import V0.C2558y;
import Z2.I0;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Build;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.v;
import p150gi.e;
import p150gi.i;
import p242la.C5335f0;
import p252m1.InterfaceC5434a0;
import p268mh.C5525w;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.p;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6995q0;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;
import p506z0.T;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Q7.c f81915a = new Q7.c(3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I0 f81916b = new I0(2, (byte) 0);

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.replayinapp.ReplayBackgroundShaderKt$BottomShader$1$1", f = "ReplayBackgroundShader.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f81917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C1231c<Float, C1255o> f81918b;

        /* JADX INFO: renamed from: wa.J$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "com.apple.android.music.replayinapp.ReplayBackgroundShaderKt$BottomShader$1$1$1", f = "ReplayBackgroundShader.kt", l = {BR.notes}, m = "invokeSuspend")
        public static final class C0868a extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f81919a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1231c<Float, C1255o> f81920b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0868a(C1231c<Float, C1255o> c1231c, Continuation<? super C0868a> continuation) {
                super(2, continuation);
                this.f81920b = c1231c;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0868a(this.f81920b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((C0868a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f81919a;
                if (i10 == 0) {
                    r.b(obj);
                    Float f10 = new Float(360.0f);
                    M mA = C1251m.a(C1251m.f(16000, 0, D.f6597d, 2), null, 6);
                    this.f81919a = 1;
                    if (C1231c.c(this.f81920b, f10, mA, null, this, 12) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C1231c<Float, C1255o> c1231c, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f81918b = c1231c;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f81918b, continuation);
            aVar.f81917a = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            C1699g.c((G) this.f81917a, null, null, new C0868a(this.f81918b, null), 3);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.replayinapp.ReplayBackgroundShaderKt$BottomShader$2$1", f = "ReplayBackgroundShader.kt", l = {337}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f81921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ L f81922b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f81923c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC6995q0 f81924d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC6995q0 f81925a;

            public a(InterfaceC6995q0 interfaceC6995q0) {
                this.f81925a = interfaceC6995q0;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                this.f81925a.o(((Number) obj).floatValue());
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(L l, float f10, InterfaceC6995q0 interfaceC6995q0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f81922b = l;
            this.f81923c = f10;
            this.f81924d = interfaceC6995q0;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f81922b, this.f81923c, this.f81924d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f81921a;
            if (i10 == 0) {
                r.b(obj);
                final L l = this.f81922b;
                final float f10 = this.f81923c;
                m0 m0VarL = f.l(new p308oi.a() { // from class: wa.K
                    @Override // p308oi.a
                    public final Object invoke() {
                        float fA;
                        w wVarJ = l.j();
                        InterfaceC2412l interfaceC2412l = (InterfaceC2412l) v.m0(wVarJ.h());
                        if (interfaceC2412l == null || interfaceC2412l.getIndex() != wVarJ.k() - 1) {
                            fA = f10;
                        } else {
                            InterfaceC2412l interfaceC2412l2 = (InterfaceC2412l) v.m0(wVarJ.h());
                            int size = interfaceC2412l2 != null ? interfaceC2412l2.getSize() : 0;
                            int i11 = wVarJ.i();
                            InterfaceC2412l interfaceC2412l3 = (InterfaceC2412l) v.m0(wVarJ.h());
                            fA = size - (i11 - (interfaceC2412l3 != null ? interfaceC2412l3.a() : 0));
                        }
                        return Float.valueOf(fA);
                    }
                });
                a aVar2 = new a(this.f81924d);
                this.f81921a = 1;
                if (m0VarL.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.replayinapp.ReplayBackgroundShaderKt$TopShader$1$1", f = "ReplayBackgroundShader.kt", l = {}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f81926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C1231c<Float, C1255o> f81927b;

        /* JADX INFO: compiled from: MusicApp */
        @e(c = "com.apple.android.music.replayinapp.ReplayBackgroundShaderKt$TopShader$1$1$1", f = "ReplayBackgroundShader.kt", l = {BR.duration}, m = "invokeSuspend")
        public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f81928a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1231c<Float, C1255o> f81929b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C1231c<Float, C1255o> c1231c, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f81929b = c1231c;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f81929b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f81928a;
                if (i10 == 0) {
                    r.b(obj);
                    Float f10 = new Float(360.0f);
                    M mA = C1251m.a(C1251m.f(16000, 0, D.f6597d, 2), null, 6);
                    this.f81928a = 1;
                    if (C1231c.c(this.f81929b, f10, mA, null, this, 12) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C1231c<Float, C1255o> c1231c, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f81927b = c1231c;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f81927b, continuation);
            cVar.f81926a = obj;
            return cVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            C1699g.c((G) this.f81926a, null, null, new a(this.f81927b, null), 3);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final int i10, final int i11, L l, InterfaceC6988n interfaceC6988n) {
        final L l10 = l;
        C6994q c6994qI = interfaceC6988n.i(1816119288);
        int i12 = (c6994qI.e(i10) ? 4 : 2) | i11 | (c6994qI.O(l10) ? 32 : 16);
        if ((i12 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            T t9 = AndroidCompositionLocals_androidKt.f29971a;
            float f10 = ExtensionsKt.f(((Configuration) c6994qI.y(t9)).screenWidthDp, c6994qI);
            float f11 = ExtensionsKt.f(((Configuration) c6994qI.y(t9)).screenHeightDp, c6994qI) / 3.0f;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f10 / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(ExtensionsKt.f(F0.f81892f, c6994qI))) & 4294967295L) | (((long) Float.floatToRawIntBits(f10 / 1.5f)) << 32);
            long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (((long) Float.floatToRawIntBits(f11)) << 32);
            int i13 = i12 & 14;
            List listA = P0.a(c6994qI, i10);
            List list = listA;
            if (list == null || list.isEmpty()) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p(i10, l10, i11) { // from class: wa.F

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f81885a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ L f81886b;

                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(1);
                            L l11 = this.f81886b;
                            J.a(this.f81885a, iM, l11, (InterfaceC6988n) obj);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            c6994qI.P(1290488495);
            boolean z10 = i13 == 4;
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z10 || objA == c0912a) {
                objA = f.h(L.a(((C2558y) listA.get(1)).f23313a, jFloatToRawIntBits));
                c6994qI.t(objA);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
            c6994qI.Y(false);
            c6994qI.P(1290497070);
            boolean z11 = i13 == 4;
            Object objA2 = c6994qI.A();
            if (z11 || objA2 == c0912a) {
                objA2 = f.h(L.a(((C2558y) listA.get(0)).f23313a, jFloatToRawIntBits2));
                c6994qI.t(objA2);
            }
            InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objA2;
            c6994qI.Y(false);
            c6994qI.P(1290505581);
            boolean z12 = i13 == 4;
            Object objA3 = c6994qI.A();
            if (z12 || objA3 == c0912a) {
                objA3 = f.h(L.a(((C2558y) listA.get(2)).f23313a, jFloatToRawIntBits3));
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            l10 = l;
            b((Bitmap) interfaceC7000t0.getValue(), (Bitmap) interfaceC7000t1.getValue(), (Bitmap) ((InterfaceC7000t0) objA3).getValue(), jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, l10, c6994qI, 3670016 & (i12 << 15));
        }
        S0 s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new p(i10, l10, i11) { // from class: wa.G

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f81896a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ L f81897b;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    L l11 = this.f81897b;
                    J.a(this.f81896a, iM, l11, (InterfaceC6988n) obj);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r0v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v6 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v6 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v7 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v6 ??, new type: float
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static final void b(android.graphics.Bitmap r23, android.graphics.Bitmap r24, android.graphics.Bitmap r25, long r26, long r28, long r30, U.L r32, p506z0.InterfaceC6988n r33, int r34) {
        /*
            Method dump skipped, instruction units count: 885
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p456wa.J.b(android.graphics.Bitmap, android.graphics.Bitmap, android.graphics.Bitmap, long, long, long, U.L, z0.n, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(final int i10, final p308oi.a<Float> aVar, final p308oi.a<Float> translateY, InterfaceC6988n interfaceC6988n, final int i11) {
        boolean z10;
        final p308oi.a<Float> alpha = aVar;
        l.g(alpha, "alpha");
        l.g(translateY, "translateY");
        C6994q c6994qI = interfaceC6988n.i(1874533931);
        int i12 = (c6994qI.e(i10) ? 4 : 2) | i11;
        if ((i12 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            T t9 = AndroidCompositionLocals_androidKt.f29971a;
            int iF = ExtensionsKt.f(((Configuration) c6994qI.y(t9)).screenWidthDp, c6994qI);
            int iF2 = ExtensionsKt.f(((Configuration) c6994qI.y(t9)).screenHeightDp, c6994qI);
            float f10 = iF;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(ExtensionsKt.f(F0.f81887a, c6994qI))) & 4294967295L) | (((long) Float.floatToRawIntBits(f10 / 2.0f)) << 32);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(ExtensionsKt.f(F0.f81890d, c6994qI))) << 32) | (((long) Float.floatToRawIntBits(iF2 / 2.5f)) & 4294967295L);
            long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(ExtensionsKt.f(F0.f81891e, c6994qI))) & 4294967295L) | (((long) Float.floatToRawIntBits(f10 / 1.5f)) << 32);
            int i13 = i12 & 14;
            List listA = P0.a(c6994qI, i10);
            List list = listA;
            if (list == null || list.isEmpty()) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p(i10, aVar, translateY, i11) { // from class: wa.D

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f81873a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ a f81874b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ a f81875c;

                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(BR.thumbnailBGColor);
                            a aVar2 = this.f81874b;
                            a aVar3 = this.f81875c;
                            J.c(this.f81873a, aVar2, aVar3, (InterfaceC6988n) obj, iM);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            c6994qI.P(465351509);
            boolean z11 = i13 == 4;
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z11 || objA == c0912a) {
                objA = f.h(L.a(((C2558y) listA.get(1)).f23313a, jFloatToRawIntBits));
                c6994qI.t(objA);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
            c6994qI.Y(false);
            c6994qI.P(465360084);
            boolean z12 = i13 == 4;
            Object objA2 = c6994qI.A();
            if (z12 || objA2 == c0912a) {
                z10 = false;
                objA2 = f.h(L.a(((C2558y) listA.get(0)).f23313a, jFloatToRawIntBits2));
                c6994qI.t(objA2);
            } else {
                z10 = false;
            }
            InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objA2;
            c6994qI.Y(z10);
            c6994qI.P(465368595);
            boolean z13 = i13 == 4;
            Object objA3 = c6994qI.A();
            if (z13 || objA3 == c0912a) {
                objA3 = f.h(L.a(((C2558y) listA.get(2)).f23313a, jFloatToRawIntBits3));
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            alpha = aVar;
            d((Bitmap) interfaceC7000t0.getValue(), (Bitmap) interfaceC7000t1.getValue(), (Bitmap) ((InterfaceC7000t0) objA3).getValue(), alpha, translateY, c6994qI, 27648);
        }
        S0 s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new p(i10, alpha, translateY, i11) { // from class: wa.E

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f81880a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ a f81881b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ a f81882c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(BR.thumbnailBGColor);
                    a aVar2 = this.f81881b;
                    a aVar3 = this.f81882c;
                    J.c(this.f81880a, aVar2, aVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(final Bitmap bitmap, final Bitmap bitmap2, final Bitmap bitmap3, final p308oi.a<Float> aVar, final p308oi.a<Float> aVar2, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(404652917);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(bitmap) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(bitmap2) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(bitmap3) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(aVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(aVar2) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            int iF = ExtensionsKt.f(F0.f81895i, c6994qI);
            c6994qI.P(903031795);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C1235e.a(0.0f);
                c6994qI.t(objA);
            }
            C1231c c1231c = (C1231c) objA;
            c6994qI.Y(false);
            Unit unit = Unit.f62964a;
            c6994qI.P(903033820);
            boolean zC = c6994qI.C(c1231c);
            Object objA2 = c6994qI.A();
            C2548n c2548n = null;
            if (zC || objA2 == c0912a) {
                objA2 = new c(c1231c, null);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            V.g(unit, (p) objA2, c6994qI);
            float f10 = ExtensionsKt.f(F0.f81894h, c6994qI);
            c6994qI.P(903048636);
            Object objA3 = c6994qI.A();
            if (objA3 == c0912a) {
                if (Build.VERSION.SDK_INT >= 31) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(f10, f10, Shader.TileMode.CLAMP);
                    l.f(renderEffectCreateBlurEffect, "createBlurEffect(...)");
                    c2548n = new C2548n(renderEffectCreateBlurEffect);
                }
                objA3 = f.h(c2548n);
                c6994qI.t(objA3);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA3;
            c6994qI.Y(false);
            C5525w c5525w = (C5525w) c6994qI.y(n.f17007b);
            O0.i.a aVar3 = O0.i.a.f14365a;
            O0.i iVarD = C2062f1.d(aVar3, 1.0f);
            if (c5525w != null) {
                iVarD = Gj.f.k(iVarD, c5525w, 0.0f, 6);
            }
            c6994qI.P(903071460);
            boolean z10 = ((i11 & 57344) == 16384) | ((i11 & 7168) == 2048);
            Object objA4 = c6994qI.A();
            if (z10 || objA4 == c0912a) {
                objA4 = new Xb.b(aVar, aVar2, interfaceC7000t0, 2);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            O0.i iVarA = V0.L.a(iVarD, (p308oi.l) objA4);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = h.c(iVarA, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            C2086q c2086q = C2086q.f18836a;
            c6994qI.P(1869341695);
            O0.e eVar = O0.c.a.f14341c;
            if (bitmap != null) {
                final int iIntValue = ((Number) f81916b.invoke(c1231c.d(), Integer.valueOf(iF))).intValue();
                final int iIntValue2 = ((Number) f81915a.invoke(c1231c.d(), Integer.valueOf(iF))).intValue();
                final int iF2 = ExtensionsKt.f(F0.f81888b, c6994qI);
                final int iF3 = ExtensionsKt.f(F0.f81889c, c6994qI);
                O0.i iVarG = C5335f0.G(c2086q.a(aVar3, eVar), ((p036bc.l) c6994qI.y(n.f17008c)).f35819d ? 10.0f : -10.0f);
                c6994qI.P(1869364615);
                boolean zE = c6994qI.e(iIntValue) | c6994qI.e(iF2) | c6994qI.e(iIntValue2) | c6994qI.e(iF3);
                Object objA5 = c6994qI.A();
                if (zE || objA5 == c0912a) {
                    objA5 = new p308oi.l() { // from class: wa.H
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            c offset = (c) obj;
                            l.g(offset, "$this$offset");
                            return new j((((long) (iIntValue + iF2)) << 32) | (((long) (iIntValue2 + iF3)) & 4294967295L));
                        }
                    };
                    c6994qI.t(objA5);
                }
                c6994qI.Y(false);
                A0.c(new C2541g(bitmap), null, D0.a(iVarG, (p308oi.l) objA5), null, c6994qI, 48, BR.isProfileEditMode);
            }
            c6994qI.Y(false);
            c6994qI.P(1869376565);
            if (bitmap2 != null) {
                final int iF4 = ExtensionsKt.f(F0.f81890d / 1.5f, c6994qI);
                O0.i iVarA2 = c2086q.a(aVar3, eVar);
                c6994qI.P(1869385305);
                boolean zE2 = c6994qI.e(iF4);
                Object objA6 = c6994qI.A();
                if (zE2 || objA6 == c0912a) {
                    objA6 = new p308oi.l() { // from class: wa.I
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            c offset = (c) obj;
                            l.g(offset, "$this$offset");
                            return new j((((long) iF4) << 32) | (((long) 0) & 4294967295L));
                        }
                    };
                    c6994qI.t(objA6);
                }
                c6994qI.Y(false);
                A0.c(new C2541g(bitmap2), null, D0.a(iVarA2, (p308oi.l) objA6), null, c6994qI, 48, BR.isProfileEditMode);
            }
            c6994qI.Y(false);
            c6994qI.P(1869395256);
            if (bitmap3 != null) {
                final int iF5 = ExtensionsKt.f(F0.f81891e / 1.5f, c6994qI) * (-1);
                O0.i iVarA3 = c2086q.a(aVar3, eVar);
                c6994qI.P(1869404121);
                boolean zE3 = c6994qI.e(iF5);
                Object objA7 = c6994qI.A();
                if (zE3 || objA7 == c0912a) {
                    objA7 = new p308oi.l() { // from class: wa.x
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            c offset = (c) obj;
                            l.g(offset, "$this$offset");
                            return new j((((long) iF5) & 4294967295L) | (((long) 0) << 32));
                        }
                    };
                    c6994qI.t(objA7);
                }
                c6994qI.Y(false);
                A0.c(new C2541g(bitmap3), null, D0.a(iVarA3, (p308oi.l) objA7), null, c6994qI, 48, BR.isProfileEditMode);
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: wa.y
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    J.d(bitmap, bitmap2, bitmap3, aVar, aVar2, (InterfaceC6988n) obj, o.m(i10 | 1));
                    return Unit.f62964a;
                }
            };
        }
    }
}
