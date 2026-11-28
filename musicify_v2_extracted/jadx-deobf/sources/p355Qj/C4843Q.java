package p355Qj;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import p376Rj.C5486a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Qj.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4843Q implements InterfaceC4866h<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC18781i f16211a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19964F f16212b;

    /* JADX INFO: renamed from: Qj.Q$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$2", m24904f = "Reduce.kt", m24905l = {132}, m24906m = "emit")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public C4843Q f16213a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f16214b;

        /* JADX INFO: renamed from: c */
        public int f16215c;

        /* JADX INFO: renamed from: e */
        public Object f16217e;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f16214b = obj;
            this.f16215c |= Integer.MIN_VALUE;
            return C4843Q.this.emit(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4843Q(InterfaceC21237p interfaceC21237p, C19964F c19964f) {
        this.f16211a = (AbstractC18781i) interfaceC21237p;
        this.f16212b = c19964f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [gi.i, oi.p] */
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
    @Override // p355Qj.InterfaceC4866h
    public final Object emit(Object obj, Continuation<? super Unit> continuation) {
        a aVar;
        T t9;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f16215c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16215c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objInvoke = aVar.f16214b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f16215c;
        if (i11 == 0) {
            C8541r.m11034b(objInvoke);
            aVar.f16213a = this;
            aVar.f16217e = obj;
            aVar.f16215c = 1;
            objInvoke = this.f16211a.invoke(obj, aVar);
            t9 = obj;
            if (objInvoke == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = aVar.f16217e;
            this = aVar.f16213a;
            C8541r.m11034b(objInvoke);
            t9 = obj2;
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            return Unit.f64582a;
        }
        this.f16212b.f64587a = t9;
        throw new C5486a(this);
    }
}
