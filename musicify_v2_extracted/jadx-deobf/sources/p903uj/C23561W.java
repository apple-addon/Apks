package p903uj;

import bi.C10085x;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.C19981l;
import p019Aj.AbstractC0144C;
import p019Aj.AbstractC0148c;
import p019Aj.AbstractC0150e;
import p019Aj.C0143B;
import p019Aj.C0149d;
import p019Aj.C0157l;
import p019Aj.C0163r;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: uj.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23561W extends AbstractC0150e<AbstractC23559U<?>, AbstractC23559U<?>> {

    /* JADX INFO: renamed from: b */
    public static final a f78775b = new a(0);

    /* JADX INFO: renamed from: c */
    public static final C23561W f78776c = new C23561W(C10085x.f36819a);

    /* JADX INFO: renamed from: uj.W$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC0144C {
        /* JADX INFO: renamed from: j */
        public static C23561W m29897j(List list) {
            return list.isEmpty() ? C23561W.f78776c : new C23561W(list);
        }

        /* JADX INFO: renamed from: k */
        public final int m29898k(ConcurrentHashMap concurrentHashMap, String str, C0143B c0143b) {
            int iIntValue;
            C19981l.m26525g(concurrentHashMap, "<this>");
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
                        Object objInvoke = c0143b.invoke(str);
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

    public C23561W() {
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
    public C23561W(List<? extends AbstractC23559U<?>> list) {
        C0157l c0157l = C0157l.f495a;
        C19981l.m26523e(c0157l, "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
        this.f483a = c0157l;
        for (AbstractC23559U<?> abstractC23559U : list) {
            InterfaceC23815d<? extends T> tClass = abstractC23559U.mo29894b();
            C19981l.m26525g(tClass, "tClass");
            String strMo26514h = tClass.mo26514h();
            C19981l.m26522d(strMo26514h);
            a aVar = f78775b;
            int iM29898k = aVar.m29898k((ConcurrentHashMap) aVar.f471a, strMo26514h, new C0143B(aVar, 0));
            int iMo332d = this.f483a.mo332d();
            if (iMo332d != 0) {
                if (iMo332d == 1) {
                    AbstractC0148c<T> abstractC0148c = this.f483a;
                    try {
                        C19981l.m26523e(abstractC0148c, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
                        C0163r c0163r = (C0163r) abstractC0148c;
                        int i10 = c0163r.f503b;
                        if (i10 == iM29898k) {
                            this.f483a = new C0163r(iM29898k, abstractC23559U);
                        } else {
                            C0149d c0149d = new C0149d();
                            c0149d.f479a = new Object[20];
                            c0149d.f480b = 0;
                            this.f483a = c0149d;
                            c0149d.mo333e(i10, c0163r.f502a);
                        }
                    } catch (ClassCastException e10) {
                        throw new IllegalStateException(AbstractC0150e.m335e(abstractC0148c, 1, "OneElementArrayMap"), e10);
                    }
                }
                this.f483a.mo333e(iM29898k, abstractC23559U);
            } else {
                AbstractC0148c<T> abstractC0148c2 = this.f483a;
                if (!(abstractC0148c2 instanceof C0157l)) {
                    throw new IllegalStateException(AbstractC0150e.m335e(abstractC0148c2, 0, "EmptyArrayMap"));
                }
                this.f483a = new C0163r(iM29898k, abstractC23559U);
            }
        }
    }
}
