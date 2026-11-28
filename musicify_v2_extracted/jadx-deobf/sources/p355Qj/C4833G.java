package p355Qj;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19960B;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Qj.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4833G<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19960B f16158a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4866h<T> f16159b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC18781i f16160c;

    /* JADX INFO: renamed from: Qj.G$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1", m24904f = "Limit.kt", m24905l = {34, 35, 37}, m24906m = "emit")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public C4833G f16161a;

        /* JADX INFO: renamed from: b */
        public Object f16162b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f16163c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C4833G<T> f16164d;

        /* JADX INFO: renamed from: e */
        public int f16165e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C4833G<? super T> c4833g, Continuation<? super a> continuation) {
            super(continuation);
            this.f16164d = c4833g;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f16163c = obj;
            this.f16165e |= Integer.MIN_VALUE;
            return this.f16164d.emit(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4833G(C19960B c19960b, InterfaceC4866h<? super T> interfaceC4866h, InterfaceC21237p<? super T, ? super Continuation<? super Boolean>, ? extends Object> interfaceC21237p) {
        this.f16158a = c19960b;
        this.f16159b = interfaceC4866h;
        this.f16160c = (AbstractC18781i) interfaceC21237p;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0086  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
    
        if (r6.f16159b.emit(r7, r0) == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0080, code lost:
    
        if (r6.f16159b.emit(r7, r0) == r1) goto L32;
     */
    /* JADX WARN: Type inference failed for: r8v4, types: [gi.i, oi.p] */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(T t9, Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f16165e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16165e = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object objInvoke = aVar.f16163c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f16165e;
        if (i11 == 0) {
            C8541r.m11034b(objInvoke);
            if (this.f16158a.f64583a) {
                aVar.f16165e = 1;
            } else {
                aVar.f16161a = this;
                aVar.f16162b = t9;
                aVar.f16165e = 2;
                objInvoke = this.f16160c.invoke(t9, aVar);
                if (objInvoke != enumC18475a) {
                    if (!((Boolean) objInvoke).booleanValue()) {
                        return Unit.f64582a;
                    }
                    this.f16158a.f64583a = true;
                    aVar.f16161a = null;
                    aVar.f16162b = null;
                    aVar.f16165e = 3;
                }
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            C8541r.m11034b(objInvoke);
            return Unit.f64582a;
        }
        if (i11 == 2) {
            t9 = (T) aVar.f16162b;
            this = aVar.f16161a;
            C8541r.m11034b(objInvoke);
            if (!((Boolean) objInvoke).booleanValue()) {
                return Unit.f64582a;
            }
            this.f16158a.f64583a = true;
            aVar.f16161a = null;
            aVar.f16162b = null;
            aVar.f16165e = 3;
        } else {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objInvoke);
        }
        return Unit.f64582a;
    }
}
