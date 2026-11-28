package com.google.android.gms.internal.measurement;

import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f53609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4646m2 f53610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4646m2 f53611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final K3 f53612d;

    public U0() {
        C c10 = new C();
        c10.f53393a = new HashMap();
        c10.f53394b = new N();
        C4712w c4712w = new C4712w();
        c4712w.f53929a.add(T.BITWISE_AND);
        c4712w.f53929a.add(T.BITWISE_LEFT_SHIFT);
        c4712w.f53929a.add(T.BITWISE_NOT);
        c4712w.f53929a.add(T.BITWISE_OR);
        c4712w.f53929a.add(T.BITWISE_RIGHT_SHIFT);
        c4712w.f53929a.add(T.BITWISE_UNSIGNED_RIGHT_SHIFT);
        c4712w.f53929a.add(T.BITWISE_XOR);
        c10.b(c4712w);
        B b10 = new B();
        b10.f53929a.add(T.EQUALS);
        b10.f53929a.add(T.GREATER_THAN);
        b10.f53929a.add(T.GREATER_THAN_EQUALS);
        b10.f53929a.add(T.IDENTITY_EQUALS);
        b10.f53929a.add(T.IDENTITY_NOT_EQUALS);
        b10.f53929a.add(T.LESS_THAN);
        b10.f53929a.add(T.LESS_THAN_EQUALS);
        b10.f53929a.add(T.NOT_EQUALS);
        c10.b(b10);
        D d10 = new D();
        d10.f53929a.add(T.APPLY);
        d10.f53929a.add(T.BLOCK);
        d10.f53929a.add(T.BREAK);
        d10.f53929a.add(T.CASE);
        d10.f53929a.add(T.DEFAULT);
        d10.f53929a.add(T.CONTINUE);
        d10.f53929a.add(T.DEFINE_FUNCTION);
        d10.f53929a.add(T.FN);
        d10.f53929a.add(T.IF);
        d10.f53929a.add(T.QUOTE);
        d10.f53929a.add(T.RETURN);
        d10.f53929a.add(T.SWITCH);
        d10.f53929a.add(T.TERNARY);
        c10.b(d10);
        G g10 = new G();
        g10.f53929a.add(T.AND);
        g10.f53929a.add(T.NOT);
        g10.f53929a.add(T.OR);
        c10.b(g10);
        I i10 = new I();
        i10.f53929a.add(T.FOR_IN);
        i10.f53929a.add(T.FOR_IN_CONST);
        i10.f53929a.add(T.FOR_IN_LET);
        i10.f53929a.add(T.FOR_LET);
        i10.f53929a.add(T.FOR_OF);
        i10.f53929a.add(T.FOR_OF_CONST);
        i10.f53929a.add(T.FOR_OF_LET);
        i10.f53929a.add(T.WHILE);
        c10.b(i10);
        M m10 = new M();
        m10.f53929a.add(T.ADD);
        m10.f53929a.add(T.DIVIDE);
        m10.f53929a.add(T.MODULUS);
        m10.f53929a.add(T.MULTIPLY);
        m10.f53929a.add(T.NEGATE);
        m10.f53929a.add(T.POST_DECREMENT);
        m10.f53929a.add(T.POST_INCREMENT);
        m10.f53929a.add(T.PRE_DECREMENT);
        m10.f53929a.add(T.PRE_INCREMENT);
        m10.f53929a.add(T.SUBTRACT);
        c10.b(m10);
        Q q2 = new Q();
        q2.f53929a.add(T.ASSIGN);
        q2.f53929a.add(T.CONST);
        q2.f53929a.add(T.CREATE_ARRAY);
        q2.f53929a.add(T.CREATE_OBJECT);
        q2.f53929a.add(T.EXPRESSION_LIST);
        q2.f53929a.add(T.GET);
        q2.f53929a.add(T.GET_INDEX);
        q2.f53929a.add(T.GET_PROPERTY);
        q2.f53929a.add(T.NULL);
        q2.f53929a.add(T.SET_PROPERTY);
        q2.f53929a.add(T.TYPEOF);
        q2.f53929a.add(T.UNDEFINED);
        q2.f53929a.add(T.VAR);
        c10.b(q2);
        this.f53609a = c10;
        C4646m2 c4646m2 = new C4646m2(null, c10);
        this.f53611c = c4646m2;
        this.f53610b = c4646m2.d();
        K3 k10 = new K3();
        k10.f53473a = new HashMap();
        this.f53612d = k10;
        c4646m2.g("require", new f6(k10));
        k10.f53473a.put("internal.platform", new CallableC4727y0());
        c4646m2.g("runtime.counter", new C4622j(Double.valueOf(0.0d)));
    }

    public final InterfaceC4671q a(C4646m2 c4646m2, C4590e2... c4590e2Arr) {
        InterfaceC4671q interfaceC4671qA = InterfaceC4671q.f53848v;
        for (C4590e2 c4590e2 : c4590e2Arr) {
            interfaceC4671qA = Y2.a(c4590e2);
            C4735z1.g(this.f53611c);
            if ((interfaceC4671qA instanceof C4691t) || (interfaceC4671qA instanceof r)) {
                interfaceC4671qA = this.f53609a.a(c4646m2, interfaceC4671qA);
            }
        }
        return interfaceC4671qA;
    }
}
