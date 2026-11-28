package p355Qj;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19960B;
import p376Rj.C5508w;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Qj.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4896w implements InterfaceC4864g<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4864g f16435a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC18781i f16436b;

    /* JADX INFO: renamed from: Qj.w$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1", m24904f = "Emitters.kt", m24905l = {110, C13449BR.drawableResId}, m24906m = "collect")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f16437a;

        /* JADX INFO: renamed from: b */
        public int f16438b;

        /* JADX INFO: renamed from: d */
        public Object f16440d;

        /* JADX INFO: renamed from: e */
        public InterfaceC4866h f16441e;

        /* JADX INFO: renamed from: f */
        public C19960B f16442f;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f16437a = obj;
            this.f16438b |= Integer.MIN_VALUE;
            return C4896w.this.collect(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4896w(InterfaceC4864g interfaceC4864g, InterfaceC21237p interfaceC21237p) {
        this.f16435a = interfaceC4864g;
        this.f16436b = (AbstractC18781i) interfaceC21237p;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0082, code lost:
    
        if (r6 == r1) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [Qj.w] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v0, types: [Qj.w, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [gi.c] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v7, types: [gi.c] */
    /* JADX WARN: Type inference failed for: r6v3, types: [gi.i, oi.p] */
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
    @Override // p355Qj.InterfaceC4864g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object collect(InterfaceC4866h<? super Object> interfaceC4866h, Continuation<? super Unit> continuation) {
        a aVar;
        ?? r10;
        C19960B c19960b;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f16438b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16438b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f16437a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f16438b;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                C19960B c19960b2 = new C19960B();
                c19960b2.f64583a = true;
                C4898x c4898x = new C4898x(c19960b2, interfaceC4866h);
                aVar.f16440d = this;
                aVar.f16441e = interfaceC4866h;
                aVar.f16442f = c19960b2;
                aVar.f16438b = 1;
                if (this.f16435a.collect(c4898x, aVar) != enumC18475a) {
                    r10 = this;
                    c19960b = c19960b2;
                }
                return enumC18475a;
            }
            if (i11 == 1) {
                c19960b = aVar.f16442f;
                interfaceC4866h = aVar.f16441e;
                C4896w c4896w = (C4896w) aVar.f16440d;
                C8541r.m11034b(obj);
                r10 = c4896w;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C5508w c5508w = (C5508w) aVar.f16440d;
                C8541r.m11034b(obj);
                this = c5508w;
            }
            this.releaseIntercepted();
            return Unit.f64582a;
            if (c19960b.f64583a) {
                C5508w c5508w2 = new C5508w(interfaceC4866h, aVar.getContext());
                ?? r11 = r10.f16436b;
                aVar.f16440d = c5508w2;
                aVar.f16441e = null;
                aVar.f16442f = null;
                aVar.f16438b = 2;
                Object objInvoke = r11.invoke(c5508w2, aVar);
                this = c5508w2;
            }
            return Unit.f64582a;
        } catch (Throwable th2) {
            this.releaseIntercepted();
            throw th2;
        }
    }
}
