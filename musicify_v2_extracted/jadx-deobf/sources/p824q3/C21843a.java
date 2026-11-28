package p824q3;

import ai.C8541r;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9146P;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p625ei.C18311f;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25539M0;

/* JADX INFO: renamed from: q3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1", m24904f = "FlowExt.kt", m24905l = {C13449BR.highlightScale}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21843a extends AbstractC18781i implements InterfaceC21237p<InterfaceC25539M0<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f71057a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f71058b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC9187u f71059c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC9187u.b f71060d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC4864g<Object> f71061e;

    /* JADX INFO: renamed from: q3.a$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1", m24904f = "FlowExt.kt", m24905l = {C13449BR.hometown, C13449BR.horizontalMarginOverride}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f71062a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4864g<Object> f71063b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC25539M0<Object> f71064c;

        /* JADX INFO: renamed from: q3.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26265a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC25539M0<T> f71065a;

            public C26265a(InterfaceC25539M0<T> interfaceC25539M0) {
                this.f71065a = interfaceC25539M0;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(T t9, Continuation<? super Unit> continuation) {
                this.f71065a.setValue(t9);
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: q3.a$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1$2", m24904f = "FlowExt.kt", m24905l = {C13449BR.horizontalPadding}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f71066a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC4864g<Object> f71067b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ InterfaceC25539M0<Object> f71068c;

            /* JADX INFO: renamed from: q3.a$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C26266a<T> implements InterfaceC4866h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC25539M0<T> f71069a;

                public C26266a(InterfaceC25539M0<T> interfaceC25539M0) {
                    this.f71069a = interfaceC25539M0;
                }

                @Override // p355Qj.InterfaceC4866h
                public final Object emit(T t9, Continuation<? super Unit> continuation) {
                    this.f71069a.setValue(t9);
                    return Unit.f64582a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC4864g<Object> interfaceC4864g, InterfaceC25539M0<Object> interfaceC25539M0, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f71067b = interfaceC4864g;
                this.f71068c = interfaceC25539M0;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f71067b, this.f71068c, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f71066a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C26266a c26266a = new C26266a(this.f71068c);
                    this.f71066a = 1;
                    if (this.f71067b.collect(c26266a, this) == enumC18475a) {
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
        public a(InterfaceC4864g interfaceC4864g, InterfaceC25539M0 interfaceC25539M0, Continuation continuation) {
            super(2, continuation);
            this.f71063b = interfaceC4864g;
            this.f71064c = interfaceC25539M0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f71063b, this.f71064c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
        
            if (r5.collect(r7, r6) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
        
            if (p292Nj.C4101g.m6224f(r7, r1, r6) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0044, code lost:
        
            return r0;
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
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f71062a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C18311f c18311f = C18311f.f58862a;
                boolean zEquals = c18311f.equals(c18311f);
                InterfaceC25539M0<Object> interfaceC25539M0 = this.f71064c;
                InterfaceC4864g<Object> interfaceC4864g = this.f71063b;
                if (zEquals) {
                    C26265a c26265a = new C26265a(interfaceC25539M0);
                    this.f71062a = 1;
                } else {
                    b bVar = new b(interfaceC4864g, interfaceC25539M0, null);
                    this.f71062a = 2;
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21843a(AbstractC9187u abstractC9187u, AbstractC9187u.b bVar, InterfaceC4864g interfaceC4864g, Continuation continuation) {
        super(2, continuation);
        this.f71059c = abstractC9187u;
        this.f71060d = bVar;
        this.f71061e = interfaceC4864g;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C21843a c21843a = new C21843a(this.f71059c, this.f71060d, this.f71061e, continuation);
        c21843a.f71058b = obj;
        return c21843a;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC25539M0<Object> interfaceC25539M0, Continuation<? super Unit> continuation) {
        return ((C21843a) create(interfaceC25539M0, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f71057a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            a aVar = new a(this.f71061e, (InterfaceC25539M0) this.f71058b, null);
            this.f71057a = 1;
            if (C9146P.m12786a(this.f71059c, this.f71060d, aVar, this) == enumC18475a) {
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
