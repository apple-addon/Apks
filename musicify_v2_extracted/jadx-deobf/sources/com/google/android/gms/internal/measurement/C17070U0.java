package com.google.android.gms.internal.measurement;

import java.util.HashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.U0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17070U0 {

    /* JADX INFO: renamed from: a */
    public final C16944C f55052a;

    /* JADX INFO: renamed from: b */
    public final C17204m2 f55053b;

    /* JADX INFO: renamed from: c */
    public final C17204m2 f55054c;

    /* JADX INFO: renamed from: d */
    public final C17004K3 f55055d;

    public C17070U0() {
        C16944C c16944c = new C16944C();
        c16944c.f54834a = new HashMap();
        c16944c.f54835b = new C17021N();
        C17271w c17271w = new C17271w();
        c17271w.f55374a.add(EnumC17062T.BITWISE_AND);
        c17271w.f55374a.add(EnumC17062T.BITWISE_LEFT_SHIFT);
        c17271w.f55374a.add(EnumC17062T.BITWISE_NOT);
        c17271w.f55374a.add(EnumC17062T.BITWISE_OR);
        c17271w.f55374a.add(EnumC17062T.BITWISE_RIGHT_SHIFT);
        c17271w.f55374a.add(EnumC17062T.BITWISE_UNSIGNED_RIGHT_SHIFT);
        c17271w.f55374a.add(EnumC17062T.BITWISE_XOR);
        c16944c.m20745b(c17271w);
        C16937B c16937b = new C16937B();
        c16937b.f55374a.add(EnumC17062T.EQUALS);
        c16937b.f55374a.add(EnumC17062T.GREATER_THAN);
        c16937b.f55374a.add(EnumC17062T.GREATER_THAN_EQUALS);
        c16937b.f55374a.add(EnumC17062T.IDENTITY_EQUALS);
        c16937b.f55374a.add(EnumC17062T.IDENTITY_NOT_EQUALS);
        c16937b.f55374a.add(EnumC17062T.LESS_THAN);
        c16937b.f55374a.add(EnumC17062T.LESS_THAN_EQUALS);
        c16937b.f55374a.add(EnumC17062T.NOT_EQUALS);
        c16944c.m20745b(c16937b);
        C16951D c16951d = new C16951D();
        c16951d.f55374a.add(EnumC17062T.APPLY);
        c16951d.f55374a.add(EnumC17062T.BLOCK);
        c16951d.f55374a.add(EnumC17062T.BREAK);
        c16951d.f55374a.add(EnumC17062T.CASE);
        c16951d.f55374a.add(EnumC17062T.DEFAULT);
        c16951d.f55374a.add(EnumC17062T.CONTINUE);
        c16951d.f55374a.add(EnumC17062T.DEFINE_FUNCTION);
        c16951d.f55374a.add(EnumC17062T.FN);
        c16951d.f55374a.add(EnumC17062T.IF);
        c16951d.f55374a.add(EnumC17062T.QUOTE);
        c16951d.f55374a.add(EnumC17062T.RETURN);
        c16951d.f55374a.add(EnumC17062T.SWITCH);
        c16951d.f55374a.add(EnumC17062T.TERNARY);
        c16944c.m20745b(c16951d);
        C16972G c16972g = new C16972G();
        c16972g.f55374a.add(EnumC17062T.AND);
        c16972g.f55374a.add(EnumC17062T.NOT);
        c16972g.f55374a.add(EnumC17062T.OR);
        c16944c.m20745b(c16972g);
        C16986I c16986i = new C16986I();
        c16986i.f55374a.add(EnumC17062T.FOR_IN);
        c16986i.f55374a.add(EnumC17062T.FOR_IN_CONST);
        c16986i.f55374a.add(EnumC17062T.FOR_IN_LET);
        c16986i.f55374a.add(EnumC17062T.FOR_LET);
        c16986i.f55374a.add(EnumC17062T.FOR_OF);
        c16986i.f55374a.add(EnumC17062T.FOR_OF_CONST);
        c16986i.f55374a.add(EnumC17062T.FOR_OF_LET);
        c16986i.f55374a.add(EnumC17062T.WHILE);
        c16944c.m20745b(c16986i);
        C17014M c17014m = new C17014M();
        c17014m.f55374a.add(EnumC17062T.ADD);
        c17014m.f55374a.add(EnumC17062T.DIVIDE);
        c17014m.f55374a.add(EnumC17062T.MODULUS);
        c17014m.f55374a.add(EnumC17062T.MULTIPLY);
        c17014m.f55374a.add(EnumC17062T.NEGATE);
        c17014m.f55374a.add(EnumC17062T.POST_DECREMENT);
        c17014m.f55374a.add(EnumC17062T.POST_INCREMENT);
        c17014m.f55374a.add(EnumC17062T.PRE_DECREMENT);
        c17014m.f55374a.add(EnumC17062T.PRE_INCREMENT);
        c17014m.f55374a.add(EnumC17062T.SUBTRACT);
        c16944c.m20745b(c17014m);
        C17042Q c17042q = new C17042Q();
        c17042q.f55374a.add(EnumC17062T.ASSIGN);
        c17042q.f55374a.add(EnumC17062T.CONST);
        c17042q.f55374a.add(EnumC17062T.CREATE_ARRAY);
        c17042q.f55374a.add(EnumC17062T.CREATE_OBJECT);
        c17042q.f55374a.add(EnumC17062T.EXPRESSION_LIST);
        c17042q.f55374a.add(EnumC17062T.GET);
        c17042q.f55374a.add(EnumC17062T.GET_INDEX);
        c17042q.f55374a.add(EnumC17062T.GET_PROPERTY);
        c17042q.f55374a.add(EnumC17062T.NULL);
        c17042q.f55374a.add(EnumC17062T.SET_PROPERTY);
        c17042q.f55374a.add(EnumC17062T.TYPEOF);
        c17042q.f55374a.add(EnumC17062T.UNDEFINED);
        c17042q.f55374a.add(EnumC17062T.VAR);
        c16944c.m20745b(c17042q);
        this.f55052a = c16944c;
        C17204m2 c17204m2 = new C17204m2(null, c16944c);
        this.f55054c = c17204m2;
        this.f55053b = c17204m2.m21602d();
        C17004K3 c17004k3 = new C17004K3();
        c17004k3.f54914a = new HashMap();
        this.f55055d = c17004k3;
        c17204m2.m21605g("require", new C17158f6(c17004k3));
        c17004k3.f54914a.put("internal.platform", new CallableC17286y0());
        c17204m2.m21605g("runtime.counter", new C17180j(Double.valueOf(0.0d)));
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC17229q m21332a(C17204m2 c17204m2, C17146e2... c17146e2Arr) {
        InterfaceC17229q interfaceC17229qM21385a = InterfaceC17229q.f55292v;
        for (C17146e2 c17146e2 : c17146e2Arr) {
            interfaceC17229qM21385a = C17100Y2.m21385a(c17146e2);
            C17294z1.m21761g(this.f55054c);
            if ((interfaceC17229qM21385a instanceof C17250t) || (interfaceC17229qM21385a instanceof C17236r)) {
                interfaceC17229qM21385a = this.f55052a.m20744a(c17204m2, interfaceC17229qM21385a);
            }
        }
        return interfaceC17229qM21385a;
    }
}
