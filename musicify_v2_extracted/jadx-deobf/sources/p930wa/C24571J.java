package p930wa;

import ai.C8541r;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Build;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10083v;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import mh.C20704w;
import p048C4.C0558f;
import p149Gj.C1715f;
import p170I.C2047D;
import p170I.C2065M;
import p170I.C2098c;
import p170I.C2104e;
import p170I.C2128m;
import p170I.C2134o;
import p212K.C2942A0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4296j;
import p295O1.InterfaceC4289c;
import p343Q7.C4744c;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4866h;
import p368Rb.C5068n;
import p377S.C5522D0;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p418U.C6509L;
import p418U.InterfaceC6526l;
import p418U.InterfaceC6537w;
import p438V0.C6966L;
import p438V0.C6992g;
import p438V0.C7006n;
import p438V0.C7017y;
import p488Xb.C7778b;
import p520Z2.C8066I0;
import p568bc.C9927l;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25551T;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25614q0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: wa.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24571J {

    /* JADX INFO: renamed from: a */
    public static final C4744c f83756a = new C4744c(3);

    /* JADX INFO: renamed from: b */
    public static final C8066I0 f83757b = new C8066I0(2, (byte) 0);

    /* JADX INFO: renamed from: wa.J$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayBackgroundShaderKt$BottomShader$1$1", m24904f = "ReplayBackgroundShader.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f83758a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C2098c<Float, C2134o> f83759b;

        /* JADX INFO: renamed from: wa.J$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayBackgroundShaderKt$BottomShader$1$1$1", m24904f = "ReplayBackgroundShader.kt", m24905l = {C13449BR.notes}, m24906m = "invokeSuspend")
        public static final class C26280a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f83760a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C2098c<Float, C2134o> f83761b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26280a(C2098c<Float, C2134o> c2098c, Continuation<? super C26280a> continuation) {
                super(2, continuation);
                this.f83761b = c2098c;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C26280a(this.f83761b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((C26280a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f83760a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    Float f10 = new Float(360.0f);
                    C2065M c2065mM3504a = C2128m.m3504a(C2128m.m3509f(16000, 0, C2047D.f6662d, 2), null, 6);
                    this.f83760a = 1;
                    if (C2098c.m3480c(this.f83761b, f10, c2065mM3504a, null, this, 12) == enumC18475a) {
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
        public a(C2098c<Float, C2134o> c2098c, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f83759b = c2098c;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f83759b, continuation);
            aVar.f83758a = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C4101g.m6221c((InterfaceC4052G) this.f83758a, null, null, new C26280a(this.f83759b, null), 3);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: wa.J$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayBackgroundShaderKt$BottomShader$2$1", m24904f = "ReplayBackgroundShader.kt", m24905l = {337}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f83762a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6509L f83763b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ float f83764c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC25614q0 f83765d;

        /* JADX INFO: renamed from: wa.J$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC25614q0 f83766a;

            public a(InterfaceC25614q0 interfaceC25614q0) {
                this.f83766a = interfaceC25614q0;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                this.f83766a.mo31896o(((Number) obj).floatValue());
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C6509L c6509l, float f10, InterfaceC25614q0 interfaceC25614q0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f83763b = c6509l;
            this.f83764c = f10;
            this.f83765d = interfaceC25614q0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f83763b, this.f83764c, this.f83765d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f83762a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                final C6509L c6509l = this.f83763b;
                final float f10 = this.f83764c;
                C4877m0 c4877m0M1097l = C0558f.m1097l(new InterfaceC21222a() { // from class: wa.K
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        float fMo8727a;
                        InterfaceC6537w interfaceC6537wM8759j = c6509l.m8759j();
                        InterfaceC6526l interfaceC6526l = (InterfaceC6526l) C10083v.m14457m0(interfaceC6537wM8759j.mo8799h());
                        if (interfaceC6526l == null || interfaceC6526l.getIndex() != interfaceC6537wM8759j.mo8801k() - 1) {
                            fMo8727a = f10;
                        } else {
                            InterfaceC6526l interfaceC6526l2 = (InterfaceC6526l) C10083v.m14457m0(interfaceC6537wM8759j.mo8799h());
                            int size = interfaceC6526l2 != null ? interfaceC6526l2.getSize() : 0;
                            int iMo8800i = interfaceC6537wM8759j.mo8800i();
                            InterfaceC6526l interfaceC6526l3 = (InterfaceC6526l) C10083v.m14457m0(interfaceC6537wM8759j.mo8799h());
                            fMo8727a = size - (iMo8800i - (interfaceC6526l3 != null ? interfaceC6526l3.mo8727a() : 0));
                        }
                        return Float.valueOf(fMo8727a);
                    }
                });
                a aVar = new a(this.f83765d);
                this.f83762a = 1;
                if (c4877m0M1097l.collect(aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: wa.J$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayBackgroundShaderKt$TopShader$1$1", m24904f = "ReplayBackgroundShader.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f83767a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C2098c<Float, C2134o> f83768b;

        /* JADX INFO: renamed from: wa.J$c$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayBackgroundShaderKt$TopShader$1$1$1", m24904f = "ReplayBackgroundShader.kt", m24905l = {C13449BR.duration}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f83769a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C2098c<Float, C2134o> f83770b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2098c<Float, C2134o> c2098c, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f83770b = c2098c;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f83770b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f83769a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    Float f10 = new Float(360.0f);
                    C2065M c2065mM3504a = C2128m.m3504a(C2128m.m3509f(16000, 0, C2047D.f6662d, 2), null, 6);
                    this.f83769a = 1;
                    if (C2098c.m3480c(this.f83770b, f10, c2065mM3504a, null, this, 12) == enumC18475a) {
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
        public c(C2098c<Float, C2134o> c2098c, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f83768b = c2098c;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f83768b, continuation);
            cVar.f83767a = obj;
            return cVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C4101g.m6221c((InterfaceC4052G) this.f83767a, null, null, new a(this.f83768b, null), 3);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m30653a(final int i10, final int i11, C6509L c6509l, InterfaceC25604n interfaceC25604n) {
        final C6509L c6509l2 = c6509l;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1816119288);
        int i12 = (c25613qMo31819i.mo31815e(i10) ? 4 : 2) | i11 | (c25613qMo31819i.mo31809O(c6509l2) ? 32 : 16);
        if ((i12 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C25551T c25551t = AndroidCompositionLocals_androidKt.f30408a;
            float fM19300f = ExtensionsKt.m19300f(((Configuration) c25613qMo31819i.mo31835y(c25551t)).screenWidthDp, c25613qMo31819i);
            float fM19300f2 = ExtensionsKt.m19300f(((Configuration) c25613qMo31819i.mo31835y(c25551t)).screenHeightDp, c25613qMo31819i) / 3.0f;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fM19300f / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(fM19300f2)) & 4294967295L);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(ExtensionsKt.m19300f(C24564F0.f83732f, c25613qMo31819i))) & 4294967295L) | (((long) Float.floatToRawIntBits(fM19300f / 1.5f)) << 32);
            long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(fM19300f2)) & 4294967295L) | (((long) Float.floatToRawIntBits(fM19300f2)) << 32);
            int i13 = i12 & 14;
            List listM30663a = C24584P0.m30663a(c25613qMo31819i, i10);
            List list = listM30663a;
            if (list == null || list.isEmpty()) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, c6509l2, i11) { // from class: wa.F

                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ int f83725a;

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ C6509L f83726b;

                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(1);
                            C6509L c6509l3 = this.f83726b;
                            C24571J.m30653a(this.f83725a, iM16738m, c6509l3, (InterfaceC25604n) obj);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            c25613qMo31819i.mo31810P(1290488495);
            boolean z10 = i13 == 4;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z10 || objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(C24575L.m30659a(((C7017y) listM30663a.get(1)).f23614a, jFloatToRawIntBits));
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(1290497070);
            boolean z11 = i13 == 4;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z11 || objMo31795A2 == c26305a) {
                objMo31795A2 = C0558f.m1093h(C24575L.m30659a(((C7017y) listM30663a.get(0)).f23614a, jFloatToRawIntBits2));
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(1290505581);
            boolean z12 = i13 == 4;
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (z12 || objMo31795A3 == c26305a) {
                objMo31795A3 = C0558f.m1093h(C24575L.m30659a(((C7017y) listM30663a.get(2)).f23614a, jFloatToRawIntBits3));
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            c6509l2 = c6509l;
            m30654b((Bitmap) interfaceC25623t0.getValue(), (Bitmap) interfaceC25623t1.getValue(), (Bitmap) ((InterfaceC25623t0) objMo31795A3).getValue(), jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, c6509l2, c25613qMo31819i, 3670016 & (i12 << 15));
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new InterfaceC21237p(i10, c6509l2, i11) { // from class: wa.G

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ int f83736a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C6509L f83737b;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C6509L c6509l3 = this.f83737b;
                    C24571J.m30653a(this.f83736a, iM16738m, c6509l3, (InterfaceC25604n) obj);
                    return Unit.f64582a;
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
    /* JADX INFO: renamed from: b */
    public static final void m30654b(android.graphics.Bitmap r23, android.graphics.Bitmap r24, android.graphics.Bitmap r25, long r26, long r28, long r30, p418U.C6509L r32, p984z0.InterfaceC25604n r33, int r34) {
        /*
            Method dump skipped, instruction units count: 885
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p930wa.C24571J.m30654b(android.graphics.Bitmap, android.graphics.Bitmap, android.graphics.Bitmap, long, long, long, U.L, z0.n, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static final void m30655c(final int i10, final InterfaceC21222a<Float> interfaceC21222a, final InterfaceC21222a<Float> translateY, InterfaceC25604n interfaceC25604n, final int i11) {
        boolean z10;
        final InterfaceC21222a<Float> alpha = interfaceC21222a;
        C19981l.m26525g(alpha, "alpha");
        C19981l.m26525g(translateY, "translateY");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1874533931);
        int i12 = (c25613qMo31819i.mo31815e(i10) ? 4 : 2) | i11;
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C25551T c25551t = AndroidCompositionLocals_androidKt.f30408a;
            int iM19300f = ExtensionsKt.m19300f(((Configuration) c25613qMo31819i.mo31835y(c25551t)).screenWidthDp, c25613qMo31819i);
            int iM19300f2 = ExtensionsKt.m19300f(((Configuration) c25613qMo31819i.mo31835y(c25551t)).screenHeightDp, c25613qMo31819i);
            float f10 = iM19300f;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(ExtensionsKt.m19300f(C24564F0.f83727a, c25613qMo31819i))) & 4294967295L) | (((long) Float.floatToRawIntBits(f10 / 2.0f)) << 32);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(ExtensionsKt.m19300f(C24564F0.f83730d, c25613qMo31819i))) << 32) | (((long) Float.floatToRawIntBits(iM19300f2 / 2.5f)) & 4294967295L);
            long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(ExtensionsKt.m19300f(C24564F0.f83731e, c25613qMo31819i))) & 4294967295L) | (((long) Float.floatToRawIntBits(f10 / 1.5f)) << 32);
            int i13 = i12 & 14;
            List listM30663a = C24584P0.m30663a(c25613qMo31819i, i10);
            List list = listM30663a;
            if (list == null || list.isEmpty()) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, interfaceC21222a, translateY, i11) { // from class: wa.D

                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ int f83713a;

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ InterfaceC21222a f83714b;

                        /* JADX INFO: renamed from: c */
                        public final /* synthetic */ InterfaceC21222a f83715c;

                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(C13449BR.thumbnailBGColor);
                            InterfaceC21222a interfaceC21222a2 = this.f83714b;
                            InterfaceC21222a interfaceC21222a3 = this.f83715c;
                            C24571J.m30655c(this.f83713a, interfaceC21222a2, interfaceC21222a3, (InterfaceC25604n) obj, iM16738m);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            c25613qMo31819i.mo31810P(465351509);
            boolean z11 = i13 == 4;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z11 || objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(C24575L.m30659a(((C7017y) listM30663a.get(1)).f23614a, jFloatToRawIntBits));
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(465360084);
            boolean z12 = i13 == 4;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z12 || objMo31795A2 == c26305a) {
                z10 = false;
                objMo31795A2 = C0558f.m1093h(C24575L.m30659a(((C7017y) listM30663a.get(0)).f23614a, jFloatToRawIntBits2));
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                z10 = false;
            }
            InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) objMo31795A2;
            c25613qMo31819i.m31917Y(z10);
            c25613qMo31819i.mo31810P(465368595);
            boolean z13 = i13 == 4;
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (z13 || objMo31795A3 == c26305a) {
                objMo31795A3 = C0558f.m1093h(C24575L.m30659a(((C7017y) listM30663a.get(2)).f23614a, jFloatToRawIntBits3));
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            alpha = interfaceC21222a;
            m30656d((Bitmap) interfaceC25623t0.getValue(), (Bitmap) interfaceC25623t1.getValue(), (Bitmap) ((InterfaceC25623t0) objMo31795A3).getValue(), alpha, translateY, c25613qMo31819i, 27648);
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new InterfaceC21237p(i10, alpha, translateY, i11) { // from class: wa.E

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ int f83720a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21222a f83721b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21222a f83722c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(C13449BR.thumbnailBGColor);
                    InterfaceC21222a interfaceC21222a2 = this.f83721b;
                    InterfaceC21222a interfaceC21222a3 = this.f83722c;
                    C24571J.m30655c(this.f83720a, interfaceC21222a2, interfaceC21222a3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m30656d(final Bitmap bitmap, final Bitmap bitmap2, final Bitmap bitmap3, final InterfaceC21222a<Float> interfaceC21222a, final InterfaceC21222a<Float> interfaceC21222a2, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(404652917);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(bitmap) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(bitmap2) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(bitmap3) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            int iM19300f = ExtensionsKt.m19300f(C24564F0.f83735i, c25613qMo31819i);
            c25613qMo31819i.mo31810P(903031795);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C2104e.m3484a(0.0f);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C2098c c2098c = (C2098c) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            Unit unit = Unit.f64582a;
            c25613qMo31819i.mo31810P(903033820);
            boolean zMo31797C = c25613qMo31819i.mo31797C(c2098c);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            C7006n c7006n = null;
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new c(c2098c, null);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            float fM19300f = ExtensionsKt.m19300f(C24564F0.f83734h, c25613qMo31819i);
            c25613qMo31819i.mo31810P(903048636);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (objMo31795A3 == c26305a) {
                if (Build.VERSION.SDK_INT >= 31) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(fM19300f, fM19300f, Shader.TileMode.CLAMP);
                    C19981l.m26524f(renderEffectCreateBlurEffect, "createBlurEffect(...)");
                    c7006n = new C7006n(renderEffectCreateBlurEffect);
                }
                objMo31795A3 = C0558f.m1093h(c7006n);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A3;
            c25613qMo31819i.m31917Y(false);
            C20704w c20704w = (C20704w) c25613qMo31819i.mo31835y(C5068n.f17223b);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
            if (c20704w != null) {
                interfaceC4280iM8193d = C1715f.m2925k(interfaceC4280iM8193d, c20704w, 0.0f, 6);
            }
            c25613qMo31819i.mo31810P(903071460);
            boolean z10 = ((i11 & 57344) == 16384) | ((i11 & 7168) == 2048);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A4 == c26305a) {
                objMo31795A4 = new C7778b(interfaceC21222a, interfaceC21222a2, interfaceC25623t0, 2);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM8193d, (InterfaceC21233l) objMo31795A4);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM9336a, c25613qMo31819i);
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
            C5620q c5620q = C5620q.f19077a;
            c25613qMo31819i.mo31810P(1869341695);
            C4276e c4276e = InterfaceC4274c.a.f14522c;
            if (bitmap != null) {
                final int iIntValue = ((Number) f83757b.invoke(c2098c.m3481d(), Integer.valueOf(iM19300f))).intValue();
                final int iIntValue2 = ((Number) f83756a.invoke(c2098c.m3481d(), Integer.valueOf(iM19300f))).intValue();
                final int iM19300f2 = ExtensionsKt.m19300f(C24564F0.f83728b, c25613qMo31819i);
                final int iM19300f3 = ExtensionsKt.m19300f(C24564F0.f83729c, c25613qMo31819i);
                InterfaceC4280i interfaceC4280iM26716G = C20236f0.m26716G(c5620q.mo8226a(aVar, c4276e), ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36372d ? 10.0f : -10.0f);
                c25613qMo31819i.mo31810P(1869364615);
                boolean zMo31815e = c25613qMo31819i.mo31815e(iIntValue) | c25613qMo31819i.mo31815e(iM19300f2) | c25613qMo31819i.mo31815e(iIntValue2) | c25613qMo31819i.mo31815e(iM19300f3);
                Object objMo31795A5 = c25613qMo31819i.mo31795A();
                if (zMo31815e || objMo31795A5 == c26305a) {
                    objMo31795A5 = new InterfaceC21233l() { // from class: wa.H
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            InterfaceC4289c offset = (InterfaceC4289c) obj;
                            C19981l.m26525g(offset, "$this$offset");
                            return new C4296j((((long) (iIntValue + iM19300f2)) << 32) | (((long) (iIntValue2 + iM19300f3)) & 4294967295L));
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A5);
                }
                c25613qMo31819i.m31917Y(false);
                C2942A0.m4781c(new C6992g(bitmap), null, C5522D0.m8127a(interfaceC4280iM26716G, (InterfaceC21233l) objMo31795A5), null, c25613qMo31819i, 48, C13449BR.isProfileEditMode);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(1869376565);
            if (bitmap2 != null) {
                final int iM19300f4 = ExtensionsKt.m19300f(C24564F0.f83730d / 1.5f, c25613qMo31819i);
                InterfaceC4280i interfaceC4280iMo8226a = c5620q.mo8226a(aVar, c4276e);
                c25613qMo31819i.mo31810P(1869385305);
                boolean zMo31815e2 = c25613qMo31819i.mo31815e(iM19300f4);
                Object objMo31795A6 = c25613qMo31819i.mo31795A();
                if (zMo31815e2 || objMo31795A6 == c26305a) {
                    objMo31795A6 = new InterfaceC21233l() { // from class: wa.I
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            InterfaceC4289c offset = (InterfaceC4289c) obj;
                            C19981l.m26525g(offset, "$this$offset");
                            return new C4296j((((long) iM19300f4) << 32) | (((long) 0) & 4294967295L));
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A6);
                }
                c25613qMo31819i.m31917Y(false);
                C2942A0.m4781c(new C6992g(bitmap2), null, C5522D0.m8127a(interfaceC4280iMo8226a, (InterfaceC21233l) objMo31795A6), null, c25613qMo31819i, 48, C13449BR.isProfileEditMode);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(1869395256);
            if (bitmap3 != null) {
                final int iM19300f5 = ExtensionsKt.m19300f(C24564F0.f83731e / 1.5f, c25613qMo31819i) * (-1);
                InterfaceC4280i interfaceC4280iMo8226a2 = c5620q.mo8226a(aVar, c4276e);
                c25613qMo31819i.mo31810P(1869404121);
                boolean zMo31815e3 = c25613qMo31819i.mo31815e(iM19300f5);
                Object objMo31795A7 = c25613qMo31819i.mo31795A();
                if (zMo31815e3 || objMo31795A7 == c26305a) {
                    objMo31795A7 = new InterfaceC21233l() { // from class: wa.x
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            InterfaceC4289c offset = (InterfaceC4289c) obj;
                            C19981l.m26525g(offset, "$this$offset");
                            return new C4296j((((long) iM19300f5) & 4294967295L) | (((long) 0) << 32));
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A7);
                }
                c25613qMo31819i.m31917Y(false);
                C2942A0.m4781c(new C6992g(bitmap3), null, C5522D0.m8127a(interfaceC4280iMo8226a2, (InterfaceC21233l) objMo31795A7), null, c25613qMo31819i, 48, C13449BR.isProfileEditMode);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: wa.y
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    C24571J.m30656d(bitmap, bitmap2, bitmap3, interfaceC21222a, interfaceC21222a2, (InterfaceC25604n) obj, C13017o.m16738m(i10 | 1));
                    return Unit.f64582a;
                }
            };
        }
    }
}
