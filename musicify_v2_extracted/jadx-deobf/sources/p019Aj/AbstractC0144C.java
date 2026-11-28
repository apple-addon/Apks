package p019Aj;

import ai.C8541r;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p215K2.C3114c0;
import p292Nj.C4125s;
import p537Zj.C8348c;
import p537Zj.C8349d;
import p537Zj.InterfaceC8346a;
import p804oj.InterfaceC21250f;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: Aj.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0144C implements InterfaceC21250f {

    /* JADX INFO: renamed from: a */
    public Object f471a;

    /* JADX INFO: renamed from: b */
    public Object f472b;

    public AbstractC0144C(AbstractC23607z abstractC23607z, InterfaceC21250f interfaceC21250f) {
        if (abstractC23607z == null) {
            m322c(0);
            throw null;
        }
        this.f471a = abstractC23607z;
        this.f472b = interfaceC21250f == null ? this : interfaceC21250f;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m322c(int i10) {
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

    /* JADX INFO: renamed from: d */
    public abstract Object mo323d(AbstractC18775c abstractC18775c);

    /* JADX INFO: renamed from: e */
    public abstract int[] mo324e(int i10);

    /* JADX INFO: renamed from: f */
    public int[] m325f(int i10, int i11) {
        if (i10 < 0 || i11 < 0 || i10 == i11) {
            return null;
        }
        int[] iArr = (int[]) this.f472b;
        iArr[0] = i10;
        iArr[1] = i11;
        return iArr;
    }

    /* JADX INFO: renamed from: g */
    public String m326g() {
        String str = (String) this.f471a;
        if (str != null) {
            return str;
        }
        C19981l.m26531m(MimeTypes.BASE_TYPE_TEXT);
        throw null;
    }

    @Override // p804oj.InterfaceC21250f
    public AbstractC23607z getType() {
        AbstractC23607z abstractC23607z = (AbstractC23607z) this.f471a;
        if (abstractC23607z != null) {
            return abstractC23607z;
        }
        m322c(1);
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public abstract int[] mo327h(int i10);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public Object m328i(AbstractC18775c abstractC18775c) throws Throwable {
        C3114c0 c3114c0;
        InterfaceC8346a interfaceC8346a;
        Throwable th2;
        InterfaceC8346a interfaceC8346a2;
        AbstractC0144C abstractC0144C;
        if (abstractC18775c instanceof C3114c0) {
            c3114c0 = (C3114c0) abstractC18775c;
            int i10 = c3114c0.f10091e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3114c0.f10091e = i10 - Integer.MIN_VALUE;
            } else {
                c3114c0 = new C3114c0(this, abstractC18775c);
            }
        } else {
            c3114c0 = new C3114c0(this, abstractC18775c);
        }
        Object obj = c3114c0.f10089c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3114c0.f10091e;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                if (((C4125s) this.f472b).mo6136z()) {
                    return Unit.f64582a;
                }
                c3114c0.f10087a = this;
                interfaceC8346a = (C8348c) this.f471a;
                c3114c0.f10088b = interfaceC8346a;
                c3114c0.f10091e = 1;
                if (interfaceC8346a.mo10873a(c3114c0) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC8346a2 = c3114c0.f10088b;
                abstractC0144C = c3114c0.f10087a;
                try {
                    C8541r.m11034b(obj);
                    C4125s c4125s = (C4125s) abstractC0144C.f472b;
                    Unit unit = Unit.f64582a;
                    c4125s.m6292m0(unit);
                    interfaceC8346a2.mo10874b(null);
                    return unit;
                } catch (Throwable th3) {
                    th2 = th3;
                    interfaceC8346a2.mo10874b(null);
                    throw th2;
                }
            }
            InterfaceC8346a interfaceC8346a3 = c3114c0.f10088b;
            AbstractC0144C abstractC0144C2 = c3114c0.f10087a;
            C8541r.m11034b(obj);
            interfaceC8346a = interfaceC8346a3;
            this = abstractC0144C2;
            if (((C4125s) this.f472b).mo6136z()) {
                Unit unit2 = Unit.f64582a;
                interfaceC8346a.mo10874b(null);
                return unit2;
            }
            c3114c0.f10087a = this;
            c3114c0.f10088b = interfaceC8346a;
            c3114c0.f10091e = 2;
            if (this.mo323d(c3114c0) != enumC18475a) {
                abstractC0144C = this;
                interfaceC8346a2 = interfaceC8346a;
                C4125s c4125s2 = (C4125s) abstractC0144C.f472b;
                Unit unit3 = Unit.f64582a;
                c4125s2.m6292m0(unit3);
                interfaceC8346a2.mo10874b(null);
                return unit3;
            }
            return enumC18475a;
        } catch (Throwable th4) {
            InterfaceC8346a interfaceC8346a4 = interfaceC8346a;
            th2 = th4;
            interfaceC8346a2 = interfaceC8346a4;
            interfaceC8346a2.mo10874b(null);
            throw th2;
        }
    }

    public AbstractC0144C(int i10) {
        switch (i10) {
            case 2:
                this.f471a = C8349d.m10877a();
                this.f472b = new C4125s();
                break;
            case 3:
            default:
                this.f471a = new ConcurrentHashMap();
                this.f472b = new AtomicInteger(0);
                break;
            case 4:
                this.f472b = new int[2];
                break;
        }
    }
}
