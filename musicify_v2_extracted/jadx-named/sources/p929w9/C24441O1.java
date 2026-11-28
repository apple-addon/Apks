package p929w9;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2124k1;
import p732k9.C19871l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w9.O1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$searchAutocomplete$2", m24904f = "MediaApiImpl.kt", m24905l = {1532}, m24906m = "invokeSuspend")
public final class C24441O1 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super C19871l>, Object> {

    /* JADX INFO: renamed from: a */
    public int f82751a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24445Q f82752b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f82753c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f82754d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f82755e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24441O1(String str, String str2, Map map, Continuation continuation, C24445Q c24445q) {
        super(1, continuation);
        this.f82752b = c24445q;
        this.f82753c = map;
        this.f82754d = str;
        this.f82755e = str2;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.Map] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24441O1(this.f82754d, this.f82755e, this.f82753c, continuation, this.f82752b);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super C19871l> continuation) {
        return ((C24441O1) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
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
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f82751a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C2124k1 c2124k1 = this.f82752b.f82788o;
            if (c2124k1 == 0) {
                return null;
            }
            this.f82751a = 1;
            obj = c2124k1.m3503d(this, this.f82754d, this.f82755e, this.f82753c);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return (C19871l) obj;
    }
}
