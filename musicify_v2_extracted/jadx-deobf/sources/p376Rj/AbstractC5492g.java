package p376Rj;

import bi.C10083v;
import com.google.android.exoplayer2.util.Log;
import fi.EnumC18475a;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p292Nj.C4040A;
import p292Nj.C4054H;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p334Pj.C4685k;
import p334Pj.C4693s;
import p334Pj.EnumC4675a;
import p334Pj.InterfaceC4694t;
import p334Pj.InterfaceC4696v;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Rj.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5492g<T> implements InterfaceC5503r<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18310e f18715a;

    /* JADX INFO: renamed from: b */
    public final int f18716b;

    /* JADX INFO: renamed from: c */
    public final EnumC4675a f18717c;

    public AbstractC5492g(InterfaceC18310e interfaceC18310e, int i10, EnumC4675a enumC4675a) {
        this.f18715a = interfaceC18310e;
        this.f18716b = i10;
        this.f18717c = enumC4675a;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    @Override // p376Rj.InterfaceC5503r
    /* JADX INFO: renamed from: c */
    public final InterfaceC4864g<T> mo7108c(InterfaceC18310e interfaceC18310e, int i10, EnumC4675a enumC4675a) {
        InterfaceC18310e interfaceC18310e2 = this.f18715a;
        InterfaceC18310e interfaceC18310ePlus = interfaceC18310e.plus(interfaceC18310e2);
        EnumC4675a enumC4675a2 = EnumC4675a.SUSPEND;
        EnumC4675a enumC4675a3 = this.f18717c;
        int i11 = this.f18716b;
        if (enumC4675a == enumC4675a2) {
            if (i11 != -3) {
                if (i10 == -3) {
                    i10 = i11;
                } else if (i11 != -2) {
                    if (i10 == -2) {
                        i10 = i11;
                    } else {
                        i10 += i11;
                        if (i10 < 0) {
                            i10 = Log.LOG_LEVEL_OFF;
                        }
                    }
                }
            }
            enumC4675a = enumC4675a3;
        }
        return (C19981l.m26521c(interfaceC18310ePlus, interfaceC18310e2) && i10 == i11 && enumC4675a == enumC4675a3) ? this : mo7100g(interfaceC18310ePlus, i10, enumC4675a);
    }

    @Override // p355Qj.InterfaceC4864g
    public Object collect(InterfaceC4866h<? super T> interfaceC4866h, Continuation<? super Unit> continuation) {
        Object objM6146e = C4054H.m6146e(new C5490e(interfaceC4866h, this, null), continuation);
        return objM6146e == EnumC18475a.COROUTINE_SUSPENDED ? objM6146e : Unit.f64582a;
    }

    /* JADX INFO: renamed from: e */
    public String mo7101e() {
        return null;
    }

    /* JADX INFO: renamed from: f */
    public abstract Object mo7099f(InterfaceC4694t<? super T> interfaceC4694t, Continuation<? super Unit> continuation);

    /* JADX INFO: renamed from: g */
    public abstract AbstractC5492g<T> mo7100g(InterfaceC18310e interfaceC18310e, int i10, EnumC4675a enumC4675a);

    /* JADX INFO: renamed from: i */
    public InterfaceC4864g<T> mo7102i() {
        return null;
    }

    /* JADX INFO: renamed from: j */
    public InterfaceC4696v<T> mo7103j(InterfaceC4052G interfaceC4052G) {
        int i10 = this.f18716b;
        if (i10 == -3) {
            i10 = -2;
        }
        EnumC4056I enumC4056I = EnumC4056I.ATOMIC;
        InterfaceC21237p c5491f = new C5491f(this, null);
        C4693s c4693s = new C4693s(C4040A.m6119b(interfaceC4052G, this.f18715a), C4685k.m6971a(i10, 4, this.f18717c));
        c4693s.m6201B0(enumC4056I, c4693s, c5491f);
        return c4693s;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strMo7101e = mo7101e();
        if (strMo7101e != null) {
            arrayList.add(strMo7101e);
        }
        C18311f c18311f = C18311f.f58862a;
        InterfaceC18310e interfaceC18310e = this.f18715a;
        if (interfaceC18310e != c18311f) {
            arrayList.add("context=" + interfaceC18310e);
        }
        int i10 = this.f18716b;
        if (i10 != -3) {
            arrayList.add("capacity=" + i10);
        }
        EnumC4675a enumC4675a = EnumC4675a.SUSPEND;
        EnumC4675a enumC4675a2 = this.f18717c;
        if (enumC4675a2 != enumC4675a) {
            arrayList.add("onBufferOverflow=" + enumC4675a2);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append('[');
        return C1787a.m3020f(sb2, C10083v.m14454j0(arrayList, ", ", null, null, null, 62), ']');
    }
}
