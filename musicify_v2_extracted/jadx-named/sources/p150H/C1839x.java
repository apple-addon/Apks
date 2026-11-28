package p150H;

import ai.C8537n;
import androidx.paging.C9279A;
import androidx.paging.C9346y;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p295O1.C4298l;
import p295O1.EnumC4300n;
import p402T4.C6333n;
import p402T4.EnumC6285D;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25516D1;

/* JADX INFO: renamed from: H.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1839x extends AbstractC19983n implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5947a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5948b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f5949c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1839x(Object obj, int i10, Object obj2) {
        super(1);
        this.f5947a = i10;
        this.f5948b = obj;
        this.f5949c = obj2;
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
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C9346y c9346y;
        C9346y c9346yM13221a;
        switch (this.f5947a) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                C1827r c1827r = (C1827r) this.f5948b;
                InterfaceC25516D1 interfaceC25516D1 = (InterfaceC25516D1) c1827r.f5904e.m2072d(c1827r.f5900a.f6625d.getValue());
                long j10 = interfaceC25516D1 != null ? ((C4298l) interfaceC25516D1.getValue()).f14589a : 0L;
                long j11 = iIntValue;
                return (Integer) ((InterfaceC21233l) this.f5949c).invoke(Integer.valueOf((-((int) (c1827r.f5901b.mo6428a((j11 << 32) | (j11 & 4294967295L), j10, EnumC4300n.Ltr) >> 32))) + ((int) (j10 >> 32))));
            default:
                C6333n c6333n = (C6333n) obj;
                if (c6333n == null || (c9346y = c6333n.f21291d) == null) {
                    c9346y = C9346y.f33378d;
                }
                C9346y c9346y2 = c6333n != null ? c6333n.f21292e : null;
                EnumC6285D loadType = (EnumC6285D) this.f5948b;
                c9346y.getClass();
                C19981l.m26525g(loadType, "loadType");
                int i10 = C9346y.a.f33382a[loadType.ordinal()];
                if (i10 == 1) {
                    c9346yM13221a = C9346y.m13221a(c9346y, 3);
                } else if (i10 == 2) {
                    c9346yM13221a = C9346y.m13221a(c9346y, 5);
                } else {
                    if (i10 != 3) {
                        throw new C8537n();
                    }
                    c9346yM13221a = C9346y.m13221a(c9346y, 6);
                }
                return C9279A.m13116a((C9279A) this.f5949c, c6333n, c9346yM13221a, c9346y2);
        }
    }
}
