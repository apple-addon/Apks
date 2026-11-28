package H;

import T4.C2364n;
import androidx.paging.C2951y;
import p506z0.D1;

/* JADX INFO: renamed from: H.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1196x extends kotlin.jvm.internal.n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5903c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1196x(Object obj, int i10, Object obj2) {
        super(1);
        this.f5901a = i10;
        this.f5902b = obj;
        this.f5903c = obj2;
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
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        C2951y c2951y;
        C2951y c2951yA;
        switch (this.f5901a) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                r rVar = (r) this.f5902b;
                D1 d10 = (D1) rVar.f5858e.d(rVar.f5854a.f6561d.getValue());
                long j10 = d10 != null ? ((O1.l) d10.getValue()).f14406a : 0L;
                long j11 = iIntValue;
                return (Integer) ((p308oi.l) this.f5903c).invoke(Integer.valueOf((-((int) (rVar.f5855b.a((j11 << 32) | (j11 & 4294967295L), j10, O1.n.Ltr) >> 32))) + ((int) (j10 >> 32))));
            default:
                C2364n c2364n = (C2364n) obj;
                if (c2364n == null || (c2951y = c2364n.f21026d) == null) {
                    c2951y = C2951y.f32878d;
                }
                C2951y c2951y2 = c2364n != null ? c2364n.f21027e : null;
                T4.D loadType = (T4.D) this.f5902b;
                c2951y.getClass();
                kotlin.jvm.internal.l.g(loadType, "loadType");
                int i10 = C2951y.a.f32882a[loadType.ordinal()];
                if (i10 == 1) {
                    c2951yA = C2951y.a(c2951y, 3);
                } else if (i10 == 2) {
                    c2951yA = C2951y.a(c2951y, 5);
                } else {
                    if (i10 != 3) {
                        throw new p020ai.n();
                    }
                    c2951yA = C2951y.a(c2951y, 6);
                }
                return androidx.paging.A.a((androidx.paging.A) this.f5903c, c2364n, c2951yA, c2951y2);
        }
    }
}
