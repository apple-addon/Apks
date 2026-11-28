package Aj;

import K2.c0;
import Nj.C1722s;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class C implements p309oj.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f500b;

    public C(AbstractC6333z abstractC6333z, p309oj.f fVar) {
        if (abstractC6333z == null) {
            c(0);
            throw null;
        }
        this.f499a = abstractC6333z;
        this.f500b = fVar == null ? this : fVar;
    }

    public static /* synthetic */ void c(int i10) {
        String str = (i10 == 1 || i10 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 2) ? 2 : 3];
        if (i10 == 1 || i10 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[0] = "receiverType";
        }
        if (i10 == 1) {
            objArr[1] = "getType";
        } else if (i10 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i10 != 1 && i10 != 2) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public abstract Object d(p150gi.c cVar);

    public abstract int[] e(int i10);

    public int[] f(int i10, int i11) {
        if (i10 < 0 || i11 < 0 || i10 == i11) {
            return null;
        }
        int[] iArr = (int[]) this.f500b;
        iArr[0] = i10;
        iArr[1] = i11;
        return iArr;
    }

    public String g() {
        String str = (String) this.f499a;
        if (str != null) {
            return str;
        }
        kotlin.jvm.internal.l.m(MimeTypes.BASE_TYPE_TEXT);
        throw null;
    }

    @Override // p309oj.f
    public AbstractC6333z getType() {
        AbstractC6333z abstractC6333z = (AbstractC6333z) this.f499a;
        if (abstractC6333z != null) {
            return abstractC6333z;
        }
        c(1);
        throw null;
    }

    public abstract int[] h(int i10);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object i(p150gi.c cVar) throws Throwable {
        c0 c0Var;
        Zj.a aVar;
        Throwable th2;
        Zj.a aVar2;
        C c10;
        if (cVar instanceof c0) {
            c0Var = (c0) cVar;
            int i10 = c0Var.f9979e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0Var.f9979e = i10 - Integer.MIN_VALUE;
            } else {
                c0Var = new c0(this, cVar);
            }
        } else {
            c0Var = new c0(this, cVar);
        }
        Object obj = c0Var.f9977c;
        p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c0Var.f9979e;
        try {
            if (i11 == 0) {
                p020ai.r.b(obj);
                if (((C1722s) this.f500b).z()) {
                    return Unit.f62964a;
                }
                c0Var.f9975a = this;
                aVar = (Zj.c) this.f499a;
                c0Var.f9976b = aVar;
                c0Var.f9979e = 1;
                if (aVar.a(c0Var) != aVar3) {
                }
                return aVar3;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = c0Var.f9976b;
                c10 = c0Var.f9975a;
                try {
                    p020ai.r.b(obj);
                    C1722s c1722s = (C1722s) c10.f500b;
                    Unit unit = Unit.f62964a;
                    c1722s.m0(unit);
                    aVar2.b(null);
                    return unit;
                } catch (Throwable th3) {
                    th2 = th3;
                    aVar2.b(null);
                    throw th2;
                }
            }
            Zj.a aVar4 = c0Var.f9976b;
            C c11 = c0Var.f9975a;
            p020ai.r.b(obj);
            aVar = aVar4;
            this = c11;
            if (((C1722s) this.f500b).z()) {
                Unit unit2 = Unit.f62964a;
                aVar.b(null);
                return unit2;
            }
            c0Var.f9975a = this;
            c0Var.f9976b = aVar;
            c0Var.f9979e = 2;
            if (this.d(c0Var) != aVar3) {
                c10 = this;
                aVar2 = aVar;
                C1722s c1722s2 = (C1722s) c10.f500b;
                Unit unit3 = Unit.f62964a;
                c1722s2.m0(unit3);
                aVar2.b(null);
                return unit3;
            }
            return aVar3;
        } catch (Throwable th4) {
            Zj.a aVar5 = aVar;
            th2 = th4;
            aVar2 = aVar5;
            aVar2.b(null);
            throw th2;
        }
    }

    public C(int i10) {
        switch (i10) {
            case 2:
                this.f499a = Zj.d.a();
                this.f500b = new C1722s();
                break;
            case 3:
            default:
                this.f499a = new ConcurrentHashMap();
                this.f500b = new AtomicInteger(0);
                break;
            case 4:
                this.f500b = new int[2];
                break;
        }
    }
}
