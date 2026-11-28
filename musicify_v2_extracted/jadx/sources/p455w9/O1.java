package p455w9;

import I.k1;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$searchAutocomplete$2", f = "MediaApiImpl.kt", l = {1532}, m = "invokeSuspend")
public final class O1 extends i implements l<Continuation<? super p222k9.l>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f80915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q f80916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f80917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f80918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f80919e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O1(String str, String str2, Map map, Continuation continuation, Q q2) {
        super(1, continuation);
        this.f80916b = q2;
        this.f80917c = map;
        this.f80918d = str;
        this.f80919e = str2;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.Map] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new O1(this.f80918d, this.f80919e, this.f80917c, continuation, this.f80916b);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super p222k9.l> continuation) {
        return ((O1) create(continuation)).invokeSuspend(Unit.f62964a);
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
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f80915a;
        if (i10 == 0) {
            r.b(obj);
            k1 k1Var = this.f80916b.f80951o;
            if (k1Var == 0) {
                return null;
            }
            this.f80915a = 1;
            obj = k1Var.d(this, this.f80918d, this.f80919e, this.f80917c);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return (p222k9.l) obj;
    }
}
