package p355Qj;

import ai.C8537n;
import ai.C8541r;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p093E5.C1001c;
import p292Nj.InterfaceC4052G;
import p376Rj.AbstractC5487b;
import p376Rj.C5484A;
import p436Uj.C6898y;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Qj.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", m24904f = "Share.kt", m24905l = {C13449BR.isCollaborative, C13449BR.isDescriptionEnabled, C13449BR.isDescriptionVisible, C13449BR.isExpanded}, m24906m = "invokeSuspend")
public final class C4850Y extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f16242a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4893u0 f16243b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4864g<Object> f16244c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC5487b f16245d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f16246e;

    /* JADX INFO: renamed from: Qj.Y$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1", m24904f = "Share.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<Integer, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ int f16247a;

        public a() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(2, continuation);
            aVar.f16247a = ((Number) obj).intValue();
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(Integer num, Continuation<? super Boolean> continuation) {
            return ((a) create(Integer.valueOf(num.intValue()), continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            return Boolean.valueOf(this.f16247a > 0);
        }
    }

    /* JADX INFO: renamed from: Qj.Y$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2", m24904f = "Share.kt", m24905l = {C13449BR.isExplicit}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<EnumC4889s0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f16248a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f16249b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC4864g<Object> f16250c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ AbstractC5487b f16251d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Object f16252e;

        /* JADX INFO: renamed from: Qj.Y$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f16253a;

            static {
                int[] iArr = new int[EnumC4889s0.values().length];
                try {
                    iArr[EnumC4889s0.START.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC4889s0.STOP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC4889s0.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f16253a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC4864g<Object> interfaceC4864g, InterfaceC4869i0<Object> interfaceC4869i0, Object obj, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f16250c = interfaceC4864g;
            this.f16251d = (AbstractC5487b) interfaceC4869i0;
            this.f16252e = obj;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [Qj.i0, Rj.b] */
        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f16250c, this.f16251d, this.f16252e, continuation);
            bVar.f16249b = obj;
            return bVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(EnumC4889s0 enumC4889s0, Continuation<? super Unit> continuation) {
            return ((b) create(enumC4889s0, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v2, types: [Qj.h, Qj.i0, Rj.b] */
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
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f16248a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                int i11 = a.f16253a[((EnumC4889s0) this.f16249b).ordinal()];
                ?? r10 = this.f16251d;
                if (i11 == 1) {
                    this.f16248a = 1;
                    if (this.f16250c.collect(r10, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else if (i11 != 2) {
                    if (i11 != 3) {
                        throw new C8537n();
                    }
                    C6898y c6898y = C4885q0.f16386a;
                    Object obj2 = this.f16252e;
                    if (obj2 == c6898y) {
                        r10.mo7106h();
                    } else {
                        r10.mo7104a(obj2);
                    }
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
    /* JADX WARN: Multi-variable type inference failed */
    public C4850Y(InterfaceC4893u0 interfaceC4893u0, InterfaceC4864g<Object> interfaceC4864g, InterfaceC4869i0<Object> interfaceC4869i0, Object obj, Continuation<? super C4850Y> continuation) {
        super(2, continuation);
        this.f16243b = interfaceC4893u0;
        this.f16244c = interfaceC4864g;
        this.f16245d = (AbstractC5487b) interfaceC4869i0;
        this.f16246e = obj;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [Qj.i0, Rj.b] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4850Y(this.f16243b, this.f16244c, this.f16245d, this.f16246e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C4850Y) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        if (r6.collect(r2, r8) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0056, code lost:
    
        if (r6.collect(r2, r8) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0072, code lost:
    
        if (com.apple.android.music.library3.C12947Q0.m16681k(r9, r1, r8) == r0) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [Qj.h, Qj.i0, Rj.b] */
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
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f16242a;
        ?? r10 = this.f16245d;
        InterfaceC4864g<Object> interfaceC4864g = this.f16244c;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    C8541r.m11034b(obj);
                    this.f16242a = 3;
                } else if (i10 != 3 && i10 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            C8541r.m11034b(obj);
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        C1001c c1001c = InterfaceC4893u0.a.f16418a;
        InterfaceC4893u0 interfaceC4893u0 = this.f16243b;
        if (interfaceC4893u0 != c1001c) {
            if (interfaceC4893u0 == InterfaceC4893u0.a.f16419b) {
                C5484A c5484aM7105b = r10.m7105b();
                a aVar = new a(2, null);
                this.f16242a = 2;
                if (C12947Q0.m16693w(c5484aM7105b, aVar, this) != enumC18475a) {
                    this.f16242a = 3;
                }
            } else {
                InterfaceC4864g interfaceC4864gM16685o = C12947Q0.m16685o(interfaceC4893u0.mo1723b(r10.m7105b()));
                b bVar = new b(interfaceC4864g, r10, this.f16246e, null);
                this.f16242a = 4;
            }
            return enumC18475a;
        }
        this.f16242a = 1;
    }
}
