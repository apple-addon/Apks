package p426uj;

import Aj.AbstractC0945c;
import Aj.B;
import Aj.C;
import Aj.C0946d;
import Aj.e;
import Aj.r;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.l;
import p042bi.x;
import p445vi.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W extends e<U<?>, U<?>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f77019b = new a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final W f77020c = new W(x.f36258a);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends C {
        public static W j(List list) {
            return list.isEmpty() ? W.f77020c : new W(list);
        }

        public final int k(ConcurrentHashMap concurrentHashMap, String str, B b10) {
            int iIntValue;
            l.g(concurrentHashMap, "<this>");
            Integer num = (Integer) concurrentHashMap.get(str);
            if (num != null) {
                return num.intValue();
            }
            synchronized (concurrentHashMap) {
                try {
                    Integer num2 = (Integer) concurrentHashMap.get(str);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        Object objInvoke = b10.invoke(str);
                        concurrentHashMap.putIfAbsent(str, Integer.valueOf(((Number) objInvoke).intValue()));
                        iIntValue = ((Number) objInvoke).intValue();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return iIntValue;
        }
    }

    public W() {
        throw null;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public W(List<? extends U<?>> list) {
        Aj.l lVar = Aj.l.f523a;
        l.e(lVar, "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
        this.f511a = lVar;
        for (U<?> u9 : list) {
            d<? extends T> tClass = u9.b();
            l.g(tClass, "tClass");
            String strH = tClass.h();
            l.d(strH);
            a aVar = f77019b;
            int iK = aVar.k((ConcurrentHashMap) aVar.f499a, strH, new B(aVar, 0));
            int iD = this.f511a.d();
            if (iD != 0) {
                if (iD == 1) {
                    AbstractC0945c<T> abstractC0945c = this.f511a;
                    try {
                        l.e(abstractC0945c, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
                        r rVar = (r) abstractC0945c;
                        int i10 = rVar.f531b;
                        if (i10 == iK) {
                            this.f511a = new r(iK, u9);
                        } else {
                            C0946d c0946d = new C0946d();
                            c0946d.f507a = new Object[20];
                            c0946d.f508b = 0;
                            this.f511a = c0946d;
                            c0946d.e(i10, rVar.f530a);
                        }
                    } catch (ClassCastException e10) {
                        throw new IllegalStateException(e.e(abstractC0945c, 1, "OneElementArrayMap"), e10);
                    }
                }
                this.f511a.e(iK, u9);
            } else {
                AbstractC0945c<T> abstractC0945c2 = this.f511a;
                if (!(abstractC0945c2 instanceof Aj.l)) {
                    throw new IllegalStateException(e.e(abstractC0945c2, 0, "EmptyArrayMap"));
                }
                this.f511a = new r(iK, u9);
            }
        }
    }
}
