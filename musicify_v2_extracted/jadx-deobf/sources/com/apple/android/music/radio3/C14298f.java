package com.apple.android.music.radio3;

import ai.C8541r;
import android.os.Bundle;
import bi.C10075n;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.Link;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.radio3.C14298f;
import com.apple.android.music.radio3.InterfaceC14299g;
import com.apple.android.music.storeapi.stores.C15338a;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p032Ba.C0280C;
import p047C3.C0532k;
import p149Gj.C1715f;
import p151H0.C1852h;
import p151H0.C1853i;
import p195J3.C2444A;
import p292Nj.InterfaceC4052G;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p368Rb.C5054I;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5589f1;
import p377S.C5605l;
import p389Sb.C5852E1;
import p389Sb.C5868G3;
import p389Sb.C5958T3;
import p389Sb.C6040e4;
import p389Sb.C6045f1;
import p389Sb.C6048f4;
import p389Sb.C6157v;
import p418U.C6509L;
import p418U.C6512O;
import p418U.C6517c;
import p418U.InterfaceC6502E;
import p418U.InterfaceC6518d;
import p466W8.C7425b;
import p466W8.EnumC7426c;
import p529Zb.InterfaceC8260g;
import p568bc.C9927l;
import p712ja.C19418a1;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p824q3.C21844b;
import p920w0.C24132k6;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.radio3.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14298f {

    /* JADX INFO: renamed from: com.apple.android.music.radio3.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.radio3.RadioScreenKt$RadioScreen$1$1", m24904f = "RadioScreen.kt", m24905l = {83}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49619a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4864g<Unit> f49620b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C6509L f49621c;

        /* JADX INFO: renamed from: com.apple.android.music.radio3.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26177a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C6509L f49622a;

            public C26177a(C6509L c6509l) {
                this.f49622a = c6509l;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                Object objM8755f = C6509L.m8755f(this.f49622a, 0, continuation);
                return objM8755f == EnumC18475a.COROUTINE_SUSPENDED ? objM8755f : Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC4864g<Unit> interfaceC4864g, C6509L c6509l, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f49620b = interfaceC4864g;
            this.f49621c = c6509l;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f49620b, this.f49621c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49619a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C26177a c26177a = new C26177a(this.f49621c);
                this.f49619a = 1;
                if (this.f49620b.collect(c26177a, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.radio3.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f49623a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21222a<Unit> f49624b;

        public b(InterfaceC21222a interfaceC21222a, boolean z10) {
            this.f49623a = z10;
            this.f49624b = interfaceC21222a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            String strM1026b;
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                interfaceC25604n2.mo31810P(-688570372);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (objMo31795A == c26305a) {
                    C19418a1.f62237a.getClass();
                    objMo31795A = C19418a1.m25769j().m25678c(C19418a1.f62257u, Boolean.TRUE);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                InterfaceC25623t0 interfaceC25623t0M28509b = C21844b.m28509b((InterfaceC4864g) objMo31795A, Boolean.TRUE, interfaceC25604n2, 48);
                interfaceC25604n2.mo31810P(-688563777);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (objMo31795A2 == c26305a) {
                    C19418a1.f62237a.getClass();
                    objMo31795A2 = C19418a1.m25769j().m25678c(C19418a1.f62254r, "");
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                interfaceC25604n2.mo31804J();
                InterfaceC25623t0 interfaceC25623t0M28509b2 = C21844b.m28509b((InterfaceC4864g) objMo31795A2, "", interfaceC25604n2, 48);
                if (((Boolean) interfaceC25623t0M28509b.getValue()).booleanValue()) {
                    strM1026b = C0532k.m1026b(interfaceC25604n2, 129772749, R.string.default_welcome_button, interfaceC25604n2);
                } else {
                    interfaceC25604n2.mo31810P(129604295);
                    strM1026b = (String) interfaceC25623t0M28509b2.getValue();
                    if (strM1026b.length() == 0) {
                        strM1026b = C4303q.m6520s(interfaceC25604n2, R.string.default_welcome_button_notrial);
                    }
                    interfaceC25604n2.mo31804J();
                }
                String str = strM1026b;
                float f10 = C6048f4.f20414a;
                float f11 = this.f49623a ? C24132k6.f81136a : 0;
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                C25519E1 c25519e1 = C5068n.f17224c;
                C6040e4.m8394a(C5589f1.m8194e(C5550O0.m8151i(aVar, ((C9927l) interfaceC25604n2.mo31835y(c25519e1)).f36370b, f11 + f10, ((C9927l) interfaceC25604n2.mo31835y(c25519e1)).f36370b, f10), 1.0f), str, null, this.f49624b, interfaceC25604n2, 0, 4);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio3.f$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4280i f49625a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20704w f49626b;

        public c(InterfaceC4280i interfaceC4280i, C20704w c20704w) {
            this.f49625a = interfaceC4280i;
            this.f49626b = c20704w;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C5958T3.m8364a(this.f49625a, C4303q.m6520s(interfaceC25604n2, R.string.radio), false, true, this.f49626b, interfaceC25604n2, 3456, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio3.f$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f49627a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6509L f49628b;

        public d(C6509L c6509l, boolean z10) {
            this.f49627a = z10;
            this.f49628b = c6509l;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else if (this.f49627a) {
                interfaceC25604n2.mo31810P(214612031);
                C0280C.f970a.m535i(null, interfaceC25604n2, 48, 1);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(214692848);
                C0280C.f970a.m536j(this.f49628b, interfaceC25604n2, 48);
                interfaceC25604n2.mo31804J();
            }
            return Unit.f64582a;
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
    /* JADX INFO: renamed from: a */
    public static final void m17712a(final InterfaceC14299g radioUiState, final InterfaceC21222a<Unit> onUpSellButtonClick, final InterfaceC21237p<? super MediaEntity, ? super Boolean, Unit> onHeaderClicked, final InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> onLockupClicked, final InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> onLockupLongClicked, final InterfaceC21222a<Unit> onRetryButtonClicked, final InterfaceC8260g mixedContentLockupFactory, InterfaceC25604n interfaceC25604n, final int i10) {
        Object next;
        Object obj;
        final boolean z10;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        C25613q c25613q;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(radioUiState, "radioUiState");
        C19981l.m26525g(onUpSellButtonClick, "onUpSellButtonClick");
        C19981l.m26525g(onHeaderClicked, "onHeaderClicked");
        C19981l.m26525g(onLockupClicked, "onLockupClicked");
        C19981l.m26525g(onLockupLongClicked, "onLockupLongClicked");
        C19981l.m26525g(onRetryButtonClicked, "onRetryButtonClicked");
        C19981l.m26525g(mixedContentLockupFactory, "mixedContentLockupFactory");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1331358838);
        int i11 = i10 | (c25613qMo31819i.mo31809O(radioUiState) ? 4 : 2) | (c25613qMo31819i.mo31797C(onUpSellButtonClick) ? 32 : 16) | (c25613qMo31819i.mo31797C(onHeaderClicked) ? 256 : 128) | (c25613qMo31819i.mo31797C(onLockupClicked) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(onLockupLongClicked) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(onRetryButtonClicked) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31809O(mixedContentLockupFactory) ? 1048576 : 524288);
        if ((599187 & i11) == 599186 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            if (!(radioUiState instanceof InterfaceC14299g.b)) {
                if (radioUiState instanceof InterfaceC14299g.a) {
                    c25613qMo31819i.mo31810P(-1919529790);
                    C6045f1.m8398d(((InterfaceC14299g.a) radioUiState).f49629a, onRetryButtonClicked, c25613qMo31819i, (i11 >> 12) & 112, 0);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    if (!(radioUiState instanceof InterfaceC14299g.c)) {
                        throw C2444A.m3845a(-200466770, c25613qMo31819i, false);
                    }
                    c25613qMo31819i.mo31810P(-1919175057);
                    final InterfaceC8260g interfaceC8260g = (InterfaceC8260g) c25613qMo31819i.mo31835y(C5068n.f17229h);
                    C6509L c6509lM8762a = C6512O.m8762a(0, c25613qMo31819i, 3);
                    InterfaceC4864g interfaceC4864g = (InterfaceC4864g) c25613qMo31819i.mo31835y(C5068n.f17234m);
                    Unit unit = Unit.f64582a;
                    c25613qMo31819i.mo31810P(-200453993);
                    boolean zMo31797C = c25613qMo31819i.mo31797C(interfaceC4864g) | c25613qMo31819i.mo31809O(c6509lM8762a);
                    Object objMo31795A = c25613qMo31819i.mo31795A();
                    Object obj2 = InterfaceC25604n.a.f87992a;
                    if (zMo31797C || objMo31795A == obj2) {
                        objMo31795A = new a(interfaceC4864g, c6509lM8762a, null);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A, c25613qMo31819i);
                    ArrayList arrayList = ((InterfaceC14299g.c) radioUiState).f49632b;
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
                    EnumC7426c enumC7426cM17713b = m17713b(316, null, (editorialElement == null || (relationships = editorialElement.getRelationships()) == null || (relationship = relationships.get("children")) == null || (entities = relationship.getEntities()) == null) ? 2 : entities.length);
                    C25519E1 c25519e1 = C5068n.f17224c;
                    final int i12 = (int) ((C7425b) ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36369a.invoke(enumC7426cM17713b, c25613qMo31819i, 0)).f25133c;
                    InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                    final InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(aVar, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b, 0.0f, 2);
                    boolean zM7345a = C5054I.m7345a(c25613qMo31819i);
                    final C20704w c20704wM2927m = C1715f.m2927m(c25613qMo31819i);
                    InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                    int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                    C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                    InterfaceC4280i interfaceC4280iM2925k = C1715f.m2925k(aVar, c20704wM2927m, 0.0f, 6);
                    C6157v.f20766a.getClass();
                    C5559T0 c5559t0M8445e = C6157v.m8445e(false, 0.0f, c25613qMo31819i, C13449BR.showMoreOptionsButton, 2);
                    c25613qMo31819i.mo31810P(-1327020613);
                    boolean zMo31813c = ((i11 & 3670016) == 1048576) | ((i11 & 14) == 4) | c25613qMo31819i.mo31813c(zM7345a) | ((i11 & 112) == 32) | c25613qMo31819i.mo31809O(interfaceC4280iM8150h) | c25613qMo31819i.mo31809O(c20704wM2927m) | c25613qMo31819i.mo31797C(arrayList2) | ((i11 & 896) == 256) | ((i11 & 7168) == 2048) | ((57344 & i11) == 16384) | c25613qMo31819i.mo31815e(i12) | c25613qMo31819i.mo31797C(interfaceC8260g);
                    Object objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (zMo31813c || objMo31795A2 == obj2) {
                        z10 = zM7345a;
                        obj = new InterfaceC21233l() { // from class: oa.o
                            /* JADX WARN: Code duplicated, block: B:33:0x00a5  */
                            /* JADX WARN: Code duplicated, block: B:65:0x0110  */
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj4) {
                                Relationship relationship2;
                                List listM14379m0;
                                Relationship relationship3;
                                MediaEntity[] entities2;
                                Relationship relationship4;
                                MediaEntity[] entities3;
                                InterfaceC6502E LazyColumn = (InterfaceC6502E) obj4;
                                C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                                InterfaceC14299g.c cVar = (InterfaceC14299g.c) radioUiState;
                                boolean z11 = cVar.f49631a;
                                boolean z12 = z10;
                                if (!z11) {
                                    InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(1169295744, new C14298f.b(onUpSellButtonClick, z12), true), 3);
                                }
                                InterfaceC4280i interfaceC4280i = interfaceC4280iM8150h;
                                if (!z12) {
                                    InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(1459921719, new C14298f.c(interfaceC4280i, c20704wM2927m), true), 3);
                                } else if (cVar.f49631a) {
                                    InterfaceC6502E.m8744f(LazyColumn, null, C21146b.f68791a, 3);
                                }
                                int i13 = 0;
                                for (Object obj5 : arrayList2) {
                                    int i14 = i13 + 1;
                                    if (i13 < 0) {
                                        C10076o.m14396z();
                                        throw null;
                                    }
                                    MediaEntity mediaEntity = (MediaEntity) obj5;
                                    C19981l.m26523e(mediaEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.EditorialElement");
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
                                        listM14379m0 = null;
                                    } else if (C10075n.m14359S(entities4) instanceof EditorialElement) {
                                        ArrayList arrayList3 = new ArrayList();
                                        for (MediaEntity mediaEntity2 : entities4) {
                                            Map<String, Relationship> relationships4 = mediaEntity2.getRelationships();
                                            if (((relationships4 == null || (relationship4 = relationships4.get("contents")) == null || (entities3 = relationship4.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities3)) != null) {
                                                arrayList3.add(mediaEntity2);
                                            } else if (mediaEntity2.getAttributes() != null) {
                                                Attributes attributes = mediaEntity2.getAttributes();
                                                if ((attributes != null ? attributes.getLink() : null) != null) {
                                                    arrayList3.add(mediaEntity2);
                                                }
                                            }
                                        }
                                        listM14379m0 = arrayList3;
                                    } else {
                                        listM14379m0 = C10075n.m14379m0(entities4);
                                    }
                                    Map<String, Relationship> relationships5 = editorialElement2.getRelationships();
                                    MediaEntity mediaEntity3 = (relationships5 == null || (relationship3 = relationships5.get(EditorialElement.Relationship.ROOM)) == null || (entities2 = relationship3.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities2);
                                    C21161q c21161q = mediaEntity3 != null ? new C21161q(onHeaderClicked, mediaEntity3, editorialElement2, 0) : null;
                                    final InterfaceC21238q interfaceC21238q = onLockupClicked;
                                    InterfaceC21238q interfaceC21238q2 = onLockupLongClicked;
                                    if (numValueOf != null && numValueOf.intValue() == 316) {
                                        List list = listM14379m0;
                                        if (list != null && !list.isEmpty()) {
                                            InterfaceC6502E.m8744f(LazyColumn, null, C21146b.f68792b, 3);
                                            C5868G3.m8331a(LazyColumn, interfaceC4280i, i12, listM14379m0, mediaEntity.getId(), new InterfaceC21238q() { // from class: oa.r
                                                @Override // p803oi.InterfaceC21238q
                                                public final Object invoke(Object obj6, Object obj7, Object obj8) {
                                                    Integer num = (Integer) obj6;
                                                    num.intValue();
                                                    List entitiesInShelf = (List) obj7;
                                                    ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj8;
                                                    C19981l.m26525g(entitiesInShelf, "entitiesInShelf");
                                                    C19981l.m26525g(targetType, "targetType");
                                                    Bundle bundle = new Bundle();
                                                    bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                                                    interfaceC21238q.invoke(num, entitiesInShelf, bundle);
                                                    return Unit.f64582a;
                                                }
                                            }, new C15338a(interfaceC21238q2, 1), 2);
                                            InterfaceC6502E.m8744f(LazyColumn, null, C21146b.f68793c, 3);
                                        }
                                    } else {
                                        List list2 = listM14379m0;
                                        if (numValueOf != null && numValueOf.intValue() == 391) {
                                            Link[] links = editorialElement2.getLinks();
                                            List listM14379m1 = links != null ? C10075n.m14379m0(links) : null;
                                            List list3 = listM14379m1;
                                            if (list3 != null && !list3.isEmpty()) {
                                                InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(-289058623, new C21164t(editorialElement2, interfaceC4280i, listM14379m1, i13, interfaceC21238q), true), 3);
                                            }
                                        } else {
                                            List list4 = list2;
                                            if (list4 != null && !list4.isEmpty()) {
                                                InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(-1613929567, new C21167w(editorialElement2, mixedContentLockupFactory, interfaceC8260g, numValueOf, mediaEntity, list2, c21161q, interfaceC21238q, interfaceC21238q2), true), 3);
                                            }
                                        }
                                    }
                                    i13 = i14;
                                }
                                return Unit.f64582a;
                            }
                        };
                        c25613qMo31819i.mo31830t(obj);
                    } else {
                        obj = objMo31795A2;
                        z10 = zM7345a;
                    }
                    c25613qMo31819i.m31917Y(r3);
                    C25613q c25613q2 = c25613qMo31819i;
                    C6517c.m8768a(interfaceC4280iM2925k, c6509lM8762a, c5559t0M8445e, null, null, null, false, null, (InterfaceC21233l) obj, c25613q2, 0, 504);
                    C25520F.m31681a(C5068n.f17223b.mo31680b(c20704wM2927m), C1853i.m3073c(-742799088, true, new d(c6509lM8762a, z10), c25613q2), c25613q2, 56);
                    c25613q2.m31917Y(true);
                    c25613q2.m31917Y(false);
                    c25613q = c25613q2;
                }
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p(onUpSellButtonClick, onHeaderClicked, onLockupClicked, onLockupLongClicked, onRetryButtonClicked, mixedContentLockupFactory, i10) { // from class: oa.p

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ InterfaceC21222a f68879b;

                        /* JADX INFO: renamed from: c */
                        public final /* synthetic */ InterfaceC21237p f68880c;

                        /* JADX INFO: renamed from: d */
                        public final /* synthetic */ InterfaceC21238q f68881d;

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ InterfaceC21238q f68882e;

                        /* JADX INFO: renamed from: f */
                        public final /* synthetic */ InterfaceC21222a f68883f;

                        /* JADX INFO: renamed from: g */
                        public final /* synthetic */ InterfaceC8260g f68884g;

                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj4, Object obj5) {
                            ((Integer) obj5).getClass();
                            int iM16738m = C13017o.m16738m(1);
                            InterfaceC21222a interfaceC21222a = this.f68883f;
                            InterfaceC8260g interfaceC8260g2 = this.f68884g;
                            C14298f.m17712a(this.f68878a, this.f68879b, this.f68880c, this.f68881d, this.f68882e, interfaceC21222a, interfaceC8260g2, (InterfaceC25604n) obj4, iM16738m);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            c25613qMo31819i.mo31810P(-1919614792);
            C5852E1.m8325a(null, c25613qMo31819i, 0, 1);
            c25613qMo31819i.m31917Y(false);
        }
        c25613q = c25613qMo31819i;
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(onUpSellButtonClick, onHeaderClicked, onLockupClicked, onLockupLongClicked, onRetryButtonClicked, mixedContentLockupFactory, i10) { // from class: oa.p

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21222a f68879b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21237p f68880c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21238q f68881d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC21238q f68882e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ InterfaceC21222a f68883f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ InterfaceC8260g f68884g;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21222a interfaceC21222a = this.f68883f;
                    InterfaceC8260g interfaceC8260g2 = this.f68884g;
                    C14298f.m17712a(this.f68878a, this.f68879b, this.f68880c, this.f68881d, this.f68882e, interfaceC21222a, interfaceC8260g2, (InterfaceC25604n) obj4, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final EnumC7426c m17713b(Integer num, String str, int i10) {
        if (num != null && num.intValue() == 488) {
            return EnumC7426c.f25134a;
        }
        if (num == null || num.intValue() != 316) {
            return C19981l.m26521c(str, EditorialElement.DisplayStyle.EXPANDED) ? EnumC7426c.f25134a : EnumC7426c.f25137b;
        }
        if (i10 <= 6) {
            return EnumC7426c.lsm6;
        }
        if (i10 == 7) {
            return EnumC7426c.lsm7;
        }
        return i10 <= 9 ? EnumC7426c.lsm9 : EnumC7426c.lsm12;
    }
}
