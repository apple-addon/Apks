package K;

import E1.C1043b;
import E1.C1055n;
import E1.InterfaceC1051j;
import Nj.C1727u0;
import T0.InterfaceC2347o;
import java.util.List;
import kotlin.Unit;
import p233l0.C5305t;
import p312p1.InterfaceC5645a1;
import p507z1.C7015c;

/* JADX INFO: renamed from: K.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1522a implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9575c;

    public /* synthetic */ C1522a(Object obj, int i10, Object obj2) {
        this.f9573a = i10;
        this.f9574b = obj;
        this.f9575c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        boolean z10 = true;
        Object obj2 = this.f9575c;
        Object obj3 = this.f9574b;
        switch (this.f9573a) {
            case 0:
                ((Q.k) obj3).a((Q.m.a) obj2);
                return Unit.f62964a;
            case 1:
                kotlin.jvm.internal.C c10 = (kotlin.jvm.internal.C) obj3;
                float fFloatValue = c10.f62966a - ((Float) obj).floatValue();
                c10.f62966a = fFloatValue;
                ((p308oi.l) obj2).invoke(Float.valueOf(fFloatValue));
                return Unit.f62964a;
            case 2:
                ((Zj.c.a) obj2).getClass();
                ((Zj.c) obj3).b(null);
                return Unit.f62964a;
            case 3:
                InterfaceC5645a1 interfaceC5645a1 = (InterfaceC5645a1) obj3;
                if (interfaceC5645a1 != null) {
                    interfaceC5645a1.b();
                }
                ((InterfaceC2347o) obj2).x(false);
                return Unit.f62964a;
            default:
                C7015c c7015c = (C7015c) obj;
                C5305t c5305t = (C5305t) obj3;
                c5305t.getClass();
                if (c5305t.f63371V) {
                    E1.X x10 = c5305t.f63370U.f34394e;
                    if (x10 != null) {
                        List<? extends InterfaceC1051j> listT = p042bi.o.t(new C1055n(), new C1043b(c7015c, 1));
                        p024b0.U0 u9 = c5305t.f63370U;
                        E1.L lA = u9.f34393d.a(listT);
                        x10.a(null, lA);
                        u9.f34410v.invoke(lA);
                    } else {
                        E1.L l = c5305t.f63369T;
                        String str = l.f3071a.f86347b;
                        int i10 = p507z1.W.f86328c;
                        long j10 = l.f3072b;
                        String string = Gj.A.X(str, (int) (j10 >> 32), (int) (j10 & 4294967295L), c7015c).toString();
                        int length = c7015c.f86347b.length() + ((int) (c5305t.f63369T.f3072b >> 32));
                        c5305t.f63370U.f34410v.invoke(new E1.L(4, C1727u0.d(length, length), string));
                    }
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
        }
    }
}
