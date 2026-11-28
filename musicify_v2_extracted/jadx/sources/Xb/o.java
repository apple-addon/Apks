package Xb;

import S.InterfaceC2095v;
import kotlin.Unit;
import p506z0.InterfaceC6988n;
import p507z1.Q;
import p507z1.T;
import p507z1.U;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class o implements p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f26282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X f26283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f26284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Q, String> f26285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H0.h f26286e;

    public o(String str, X x10, int i10, p308oi.l lVar, H0.h hVar) {
        this.f26282a = str;
        this.f26283b = x10;
        this.f26284c = i10;
        this.f26285d = lVar;
        this.f26286e = hVar;
    }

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
    @Override // p308oi.q
    public final Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2095v BoxWithConstraints = interfaceC2095v;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            T tA = U.a(interfaceC6988n2);
            long jC = BoxWithConstraints.c();
            interfaceC6988n2.P(759608427);
            boolean zO = interfaceC6988n2.O(this.f26282a) | interfaceC6988n2.O(this.f26283b) | interfaceC6988n2.f(jC) | interfaceC6988n2.e(this.f26284c) | interfaceC6988n2.e(2);
            p308oi.l<Q, String> lVar = this.f26285d;
            boolean zO2 = zO | interfaceC6988n2.O(lVar) | interfaceC6988n2.O(tA);
            String strA = interfaceC6988n2.A();
            if (zO2 || strA == InterfaceC6988n.a.f86081a) {
                strA = lVar.invoke(T.a(tA, this.f26282a, this.f26283b, this.f26284c, BoxWithConstraints.c(), 968));
                interfaceC6988n2.t(strA);
            }
            interfaceC6988n2.J();
            this.f26286e.invoke((String) strA, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
