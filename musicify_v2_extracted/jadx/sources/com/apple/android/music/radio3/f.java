package com.apple.android.music.radio3;

import Ba.C;
import C3.C0993k;
import H0.h;
import J3.A;
import Nj.G;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Rb.I;
import Rb.n;
import S.C2062f1;
import S.C2076l;
import S.O0;
import S.T0;
import Sb.C2185e4;
import Sb.C2189f1;
import Sb.C2192f4;
import Sb.C2298v;
import Sb.G3;
import Sb.T3;
import U.C2403c;
import U.InterfaceC2404d;
import U.L;
import U.O;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.Link;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.BR;
import com.apple.android.music.radio3.f;
import com.apple.android.music.radio3.g;
import com.apple.android.music.storeapi.stores.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.i;
import p202ja.a1;
import p252m1.InterfaceC5434a0;
import p268mh.C5525w;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p308oi.q;
import p446w0.k6;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.RadioScreenKt$RadioScreen$1$1", f = "RadioScreen.kt", l = {83}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48318a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1832g<Unit> f48319b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ L f48320c;

        /* JADX INFO: renamed from: com.apple.android.music.radio3.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0561a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ L f48321a;

            public C0561a(L l) {
                this.f48321a = l;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                Object objF = L.f(this.f48321a, 0, continuation);
                return objF == p129fi.a.COROUTINE_SUSPENDED ? objF : Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC1832g<Unit> interfaceC1832g, L l, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f48319b = interfaceC1832g;
            this.f48320c = l;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f48319b, this.f48320c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48318a;
            if (i10 == 0) {
                r.b(obj);
                C0561a c0561a = new C0561a(this.f48320c);
                this.f48318a = 1;
                if (this.f48319b.collect(c0561a, this) == aVar) {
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
    public static final class b implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f48322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f48323b;

        public b(p308oi.a aVar, boolean z10) {
            this.f48322a = z10;
            this.f48323b = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            String strB;
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                interfaceC6988n2.P(-688570372);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    a1.f60659a.getClass();
                    objA = a1.j().c(a1.f60678u, Boolean.TRUE);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                InterfaceC7000t0 interfaceC7000t0B = p333q3.b.b((InterfaceC1832g) objA, Boolean.TRUE, interfaceC6988n2, 48);
                interfaceC6988n2.P(-688563777);
                Object objA2 = interfaceC6988n2.A();
                if (objA2 == c0912a) {
                    a1.f60659a.getClass();
                    objA2 = a1.j().c(a1.f60675r, "");
                    interfaceC6988n2.t(objA2);
                }
                interfaceC6988n2.J();
                InterfaceC7000t0 interfaceC7000t0B2 = p333q3.b.b((InterfaceC1832g) objA2, "", interfaceC6988n2, 48);
                if (((Boolean) interfaceC7000t0B.getValue()).booleanValue()) {
                    strB = C0993k.b(interfaceC6988n2, 129772749, R.string.default_welcome_button, interfaceC6988n2);
                } else {
                    interfaceC6988n2.P(129604295);
                    strB = (String) interfaceC7000t0B2.getValue();
                    if (strB.length() == 0) {
                        strB = O1.q.s(interfaceC6988n2, R.string.default_welcome_button_notrial);
                    }
                    interfaceC6988n2.J();
                }
                String str = strB;
                float f10 = C2192f4.f20155a;
                float f11 = this.f48322a ? k6.f79333a : 0;
                O0.i.a aVar = O0.i.a.f14365a;
                E1 e10 = n.f17008c;
                C2185e4.a(C2062f1.e(O0.i(aVar, ((p036bc.l) interfaceC6988n2.y(e10)).f35817b, f11 + f10, ((p036bc.l) interfaceC6988n2.y(e10)).f35817b, f10), 1.0f), str, null, this.f48323b, interfaceC6988n2, 0, 4);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ O0.i f48324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C5525w f48325b;

        public c(O0.i iVar, C5525w c5525w) {
            this.f48324a = iVar;
            this.f48325b = c5525w;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                T3.a(this.f48324a, O1.q.s(interfaceC6988n2, R.string.radio), false, true, this.f48325b, interfaceC6988n2, 3456, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f48326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ L f48327b;

        public d(L l, boolean z10) {
            this.f48326a = z10;
            this.f48327b = l;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else if (this.f48326a) {
                interfaceC6988n2.P(214612031);
                C.f988a.i(null, interfaceC6988n2, 48, 1);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(214692848);
                C.f988a.j(this.f48327b, interfaceC6988n2, 48);
                interfaceC6988n2.J();
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x02db  */
    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to calculate best type for var: r10v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v5 ??, new type: z0.q
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v5 ??, new type: z0.q
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v5 ??, new type: z0.q
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v5 ??, new type: z0.q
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
    /* JADX WARN: Failed to calculate best type for var: r10v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v6 ??, new type: z0.q
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v6 ??, new type: z0.q
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v6 ??, new type: z0.q
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v6 ??, new type: z0.q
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
    /* JADX WARN: Failed to calculate best type for var: r10v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v7 ??, new type: z0.q
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v7 ??, new type: z0.q
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v7 ??, new type: z0.q
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v7 ??, new type: z0.q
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
    /* JADX WARN: Failed to calculate best type for var: r10v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v8 ??, new type: z0.q
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v8 ??, new type: z0.q
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v0 ??, new type: z0.q
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v0 ??, new type: z0.q
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v0 z0.q, new type: z0.q
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(final g radioUiState, final p308oi.a<Unit> onUpSellButtonClick, final p<? super MediaEntity, ? super Boolean, Unit> onHeaderClicked, final q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> onLockupClicked, final q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> onLockupLongClicked, final p308oi.a<Unit> onRetryButtonClicked, final Zb.g mixedContentLockupFactory, InterfaceC6988n interfaceC6988n, final int i10) {
        Object next;
        Object obj;
        final boolean z10;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        C6994q c6994q;
        S0 s0A0;
        l.g(radioUiState, "radioUiState");
        l.g(onUpSellButtonClick, "onUpSellButtonClick");
        l.g(onHeaderClicked, "onHeaderClicked");
        l.g(onLockupClicked, "onLockupClicked");
        l.g(onLockupLongClicked, "onLockupLongClicked");
        l.g(onRetryButtonClicked, "onRetryButtonClicked");
        l.g(mixedContentLockupFactory, "mixedContentLockupFactory");
        C6994q c6994qI = interfaceC6988n.i(-1331358838);
        int i11 = i10 | (c6994qI.O(radioUiState) ? 4 : 2) | (c6994qI.C(onUpSellButtonClick) ? 32 : 16) | (c6994qI.C(onHeaderClicked) ? 256 : 128) | (c6994qI.C(onLockupClicked) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(onLockupLongClicked) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(onRetryButtonClicked) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.O(mixedContentLockupFactory) ? 1048576 : 524288);
        if ((599187 & i11) == 599186 && c6994qI.j()) {
            c6994qI.I();
        } else {
            if (!(radioUiState instanceof g.b)) {
                if (radioUiState instanceof g.a) {
                    c6994qI.P(-1919529790);
                    C2189f1.d(((g.a) radioUiState).f48328a, onRetryButtonClicked, c6994qI, (i11 >> 12) & 112, 0);
                    c6994qI.Y(false);
                } else {
                    if (!(radioUiState instanceof g.c)) {
                        throw A.a(-200466770, c6994qI, false);
                    }
                    c6994qI.P(-1919175057);
                    final Zb.g gVar = (Zb.g) c6994qI.y(n.f17013h);
                    L lA = O.a(0, c6994qI, 3);
                    InterfaceC1832g interfaceC1832g = (InterfaceC1832g) c6994qI.y(n.f17017m);
                    Unit unit = Unit.f62964a;
                    c6994qI.P(-200453993);
                    boolean zC = c6994qI.C(interfaceC1832g) | c6994qI.O(lA);
                    Object objA = c6994qI.A();
                    Object obj2 = InterfaceC6988n.a.f86081a;
                    if (zC || objA == obj2) {
                        objA = new a(interfaceC1832g, lA, null);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    V.g(unit, (p) objA, c6994qI);
                    ArrayList arrayList = ((g.c) radioUiState).f48331b;
                    final ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : arrayList) {
                        if (obj3 instanceof EditorialElement) {
                            arrayList2.add(obj3);
                        }
                    }
                    Iterator it = arrayList2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        String kind = ((EditorialElement) next).getKind();
                        if (kind != null && Integer.parseInt(kind) == 316) {
                            break;
                        }
                    }
                    EditorialElement editorialElement = (EditorialElement) next;
                    W8.c cVarB = b(316, null, (editorialElement == null || (relationships = editorialElement.getRelationships()) == null || (relationship = relationships.get("children")) == null || (entities = relationship.getEntities()) == null) ? 2 : entities.length);
                    E1 e10 = n.f17008c;
                    final int i12 = (int) ((W8.b) ((p036bc.l) c6994qI.y(e10)).f35816a.invoke(cVarB, c6994qI, 0)).f24803c;
                    O0.i.a aVar = O0.i.a.f14365a;
                    final O0.i iVarH = O0.h(aVar, ((p036bc.l) c6994qI.y(e10)).f35817b, 0.0f, 2);
                    boolean zA = I.a(c6994qI);
                    final C5525w c5525wM = Gj.f.m(c6994qI);
                    InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
                    int iHashCode = Long.hashCode(c6994qI.f86140T);
                    J0 j0T = c6994qI.T();
                    O0.i iVarC = O0.h.c(aVar, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    E.a aVar2 = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar2);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
                    H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                    H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                    H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
                    O0.i iVarK = Gj.f.k(aVar, c5525wM, 0.0f, 6);
                    C2298v.f20504a.getClass();
                    T0 t0E = C2298v.e(false, 0.0f, c6994qI, BR.showMoreOptionsButton, 2);
                    c6994qI.P(-1327020613);
                    boolean zC2 = ((i11 & 3670016) == 1048576) | ((i11 & 14) == 4) | c6994qI.c(zA) | ((i11 & 112) == 32) | c6994qI.O(iVarH) | c6994qI.O(c5525wM) | c6994qI.C(arrayList2) | ((i11 & 896) == 256) | ((i11 & 7168) == 2048) | ((57344 & i11) == 16384) | c6994qI.e(i12) | c6994qI.C(gVar);
                    Object objA2 = c6994qI.A();
                    if (zC2 || objA2 == obj2) {
                        z10 = zA;
                        obj = new p308oi.l() { // from class: oa.o
                            /* JADX WARN: Code duplicated, block: B:33:0x00a5  */
                            /* JADX WARN: Code duplicated, block: B:65:0x0110  */
                            @Override // p308oi.l
                            public final Object invoke(Object obj4) {
                                Relationship relationship2;
                                List listM0;
                                Relationship relationship3;
                                MediaEntity[] entities2;
                                Relationship relationship4;
                                MediaEntity[] entities3;
                                U.E LazyColumn = (U.E) obj4;
                                l.g(LazyColumn, "$this$LazyColumn");
                                g.c cVar = (g.c) radioUiState;
                                boolean z11 = cVar.f48330a;
                                boolean z12 = z10;
                                if (!z11) {
                                    U.E.f(LazyColumn, null, new h(1169295744, new f.b(onUpSellButtonClick, z12), true), 3);
                                }
                                O0.i iVar = iVarH;
                                if (!z12) {
                                    U.E.f(LazyColumn, null, new h(1459921719, new f.c(iVar, c5525wM), true), 3);
                                } else if (cVar.f48330a) {
                                    U.E.f(LazyColumn, null, b.f67117a, 3);
                                }
                                int i13 = 0;
                                for (Object obj5 : arrayList2) {
                                    int i14 = i13 + 1;
                                    if (i13 < 0) {
                                        p042bi.o.z();
                                        throw null;
                                    }
                                    MediaEntity mediaEntity = (MediaEntity) obj5;
                                    l.e(mediaEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.EditorialElement");
                                    EditorialElement editorialElement2 = (EditorialElement) mediaEntity;
                                    String kind2 = editorialElement2.getKind();
                                    Integer numValueOf = kind2 != null ? Integer.valueOf(Integer.parseInt(kind2)) : null;
                                    if ((numValueOf != null && numValueOf.intValue() == 488) || (numValueOf != null && numValueOf.intValue() == 316)) {
                                        Map<String, Relationship> relationships2 = editorialElement2.getRelationships();
                                        if (relationships2 != null) {
                                            relationship2 = relationships2.get("children");
                                        } else {
                                            relationship2 = null;
                                        }
                                    } else {
                                        Map<String, Relationship> relationships3 = editorialElement2.getRelationships();
                                        if (relationships3 != null) {
                                            relationship2 = relationships3.get("contents");
                                        } else {
                                            relationship2 = null;
                                        }
                                    }
                                    MediaEntity[] entities4 = relationship2 != null ? relationship2.getEntities() : null;
                                    if (entities4 == null || entities4.length == 0) {
                                        listM0 = null;
                                    } else if (p042bi.n.S(entities4) instanceof EditorialElement) {
                                        ArrayList arrayList3 = new ArrayList();
                                        for (MediaEntity mediaEntity2 : entities4) {
                                            Map<String, Relationship> relationships4 = mediaEntity2.getRelationships();
                                            if (((relationships4 == null || (relationship4 = relationships4.get("contents")) == null || (entities3 = relationship4.getEntities()) == null) ? null : (MediaEntity) p042bi.n.S(entities3)) != null) {
                                                arrayList3.add(mediaEntity2);
                                            } else if (mediaEntity2.getAttributes() != null) {
                                                Attributes attributes = mediaEntity2.getAttributes();
                                                if ((attributes != null ? attributes.getLink() : null) != null) {
                                                    arrayList3.add(mediaEntity2);
                                                }
                                            }
                                        }
                                        listM0 = arrayList3;
                                    } else {
                                        listM0 = p042bi.n.m0(entities4);
                                    }
                                    Map<String, Relationship> relationships5 = editorialElement2.getRelationships();
                                    MediaEntity mediaEntity3 = (relationships5 == null || (relationship3 = relationships5.get(EditorialElement.Relationship.ROOM)) == null || (entities2 = relationship3.getEntities()) == null) ? null : (MediaEntity) p042bi.n.S(entities2);
                                    q qVar = mediaEntity3 != null ? new q(onHeaderClicked, mediaEntity3, editorialElement2, 0) : null;
                                    final q qVar2 = onLockupClicked;
                                    q qVar3 = onLockupLongClicked;
                                    if (numValueOf != null && numValueOf.intValue() == 316) {
                                        List list = listM0;
                                        if (list != null && !list.isEmpty()) {
                                            U.E.f(LazyColumn, null, b.f67118b, 3);
                                            G3.a(LazyColumn, iVar, i12, listM0, mediaEntity.getId(), new q() { // from class: oa.r
                                                @Override // p308oi.q
                                                public final Object invoke(Object obj6, Object obj7, Object obj8) {
                                                    Integer num = (Integer) obj6;
                                                    num.intValue();
                                                    List entitiesInShelf = (List) obj7;
                                                    ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj8;
                                                    l.g(entitiesInShelf, "entitiesInShelf");
                                                    l.g(targetType, "targetType");
                                                    Bundle bundle = new Bundle();
                                                    bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                                                    qVar2.invoke(num, entitiesInShelf, bundle);
                                                    return Unit.f62964a;
                                                }
                                            }, new a(qVar3, 1), 2);
                                            U.E.f(LazyColumn, null, b.f67119c, 3);
                                        }
                                    } else {
                                        List list2 = listM0;
                                        if (numValueOf != null && numValueOf.intValue() == 391) {
                                            Link[] links = editorialElement2.getLinks();
                                            List listM1 = links != null ? p042bi.n.m0(links) : null;
                                            List list3 = listM1;
                                            if (list3 != null && !list3.isEmpty()) {
                                                U.E.f(LazyColumn, null, new h(-289058623, new t(editorialElement2, iVar, listM1, i13, qVar2), true), 3);
                                            }
                                        } else {
                                            List list4 = list2;
                                            if (list4 != null && !list4.isEmpty()) {
                                                U.E.f(LazyColumn, null, new h(-1613929567, new w(editorialElement2, mixedContentLockupFactory, gVar, numValueOf, mediaEntity, list2, qVar, qVar2, qVar3), true), 3);
                                            }
                                        }
                                    }
                                    i13 = i14;
                                }
                                return Unit.f62964a;
                            }
                        };
                        c6994qI.t(obj);
                    } else {
                        obj = objA2;
                        z10 = zA;
                    }
                    c6994qI.Y(r3);
                    C6994q c6994q2 = c6994qI;
                    C2403c.a(iVarK, lA, t0E, null, null, null, false, null, (p308oi.l) obj, c6994q2, 0, 504);
                    F.a(n.f17007b.b(c5525wM), H0.i.c(-742799088, true, new d(lA, z10), c6994q2), c6994q2, 56);
                    c6994q2.Y(true);
                    c6994q2.Y(false);
                    c6994q = c6994q2;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p(onUpSellButtonClick, onHeaderClicked, onLockupClicked, onLockupLongClicked, onRetryButtonClicked, mixedContentLockupFactory, i10) { // from class: oa.p

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ p308oi.a f67204b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ p308oi.p f67205c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ q f67206d;

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ q f67207e;

                        /* JADX INFO: renamed from: f, reason: collision with root package name */
                        public final /* synthetic */ p308oi.a f67208f;

                        /* JADX INFO: renamed from: g, reason: collision with root package name */
                        public final /* synthetic */ Zb.g f67209g;

                        @Override // p308oi.p
                        public final Object invoke(Object obj4, Object obj5) {
                            ((Integer) obj5).getClass();
                            int iM = o.m(1);
                            p308oi.a aVar3 = this.f67208f;
                            Zb.g gVar2 = this.f67209g;
                            f.a(this.f67203a, this.f67204b, this.f67205c, this.f67206d, this.f67207e, aVar3, gVar2, (InterfaceC6988n) obj4, iM);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            c6994qI.P(-1919614792);
            Sb.E1.a(null, c6994qI, 0, 1);
            c6994qI.Y(false);
        }
        c6994q = c6994qI;
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(onUpSellButtonClick, onHeaderClicked, onLockupClicked, onLockupLongClicked, onRetryButtonClicked, mixedContentLockupFactory, i10) { // from class: oa.p

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f67204b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p308oi.p f67205c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ q f67206d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ q f67207e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f67208f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ Zb.g f67209g;

                @Override // p308oi.p
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int iM = o.m(1);
                    p308oi.a aVar3 = this.f67208f;
                    Zb.g gVar2 = this.f67209g;
                    f.a(this.f67203a, this.f67204b, this.f67205c, this.f67206d, this.f67207e, aVar3, gVar2, (InterfaceC6988n) obj4, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final W8.c b(Integer num, String str, int i10) {
        if (num != null && num.intValue() == 488) {
            return W8.c.f24804a;
        }
        if (num == null || num.intValue() != 316) {
            return l.c(str, EditorialElement.DisplayStyle.EXPANDED) ? W8.c.f24804a : W8.c.f24807b;
        }
        if (i10 <= 6) {
            return W8.c.lsm6;
        }
        if (i10 == 7) {
            return W8.c.lsm7;
        }
        return i10 <= 9 ? W8.c.lsm9 : W8.c.lsm12;
    }
}
