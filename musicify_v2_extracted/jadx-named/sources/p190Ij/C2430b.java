package p190Ij;

import ai.C8541r;
import bi.C10075n;
import bi.C10077p;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1143g0;
import p149Gj.C1713d;
import p150H.C1808h0;
import p195J3.C2495e;
import p234L0.C3408a;
import p292Nj.C4040A;
import p292Nj.C4080U0;
import p292Nj.C4101g;
import p292Nj.C4111l;
import p334Pj.C4686l;
import p334Pj.C4688n;
import p334Pj.InterfaceC4696v;
import p334Pj.InterfaceC4697w;
import p371Re.InterfaceC5193Q;
import p436Uj.C6868C;
import p436Uj.C6880g;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;
import p680hj.C18964a;
import p680hj.C18966c;
import p680hj.C18967d;
import p723k0.C19632b;
import p903uj.AbstractC23578g0;
import p903uj.C23544E;
import p903uj.C23561W;
import p903uj.C23576f0;
import p903uj.C23604w;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23572d0;
import tj.C23360c;

/* JADX INFO: renamed from: Ij.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C2430b implements InterfaceC5193Q {
    /* JADX INFO: renamed from: b */
    public static final long m3828b(float f10, boolean z10, boolean z11) {
        return (((z10 ? 1L : 0L) | (z11 ? 2L : 0L)) & 4294967295L) | (((long) Float.floatToRawIntBits(f10)) << 32);
    }

    /* JADX INFO: renamed from: c */
    public static final void m3829c(InterfaceC4696v interfaceC4696v, Throwable th2) {
        CancellationException cancellationExceptionM5298c = th2 instanceof CancellationException ? (CancellationException) th2 : null;
        if (cancellationExceptionM5298c == null) {
            cancellationExceptionM5298c = C3408a.m5298c("Channel was consumed, consumer had failed", th2);
        }
        interfaceC4696v.mo6949a(cancellationExceptionM5298c);
    }

    /* JADX INFO: renamed from: d */
    public static final void m3830d(int i10, String str) {
        if (str.charAt(i10) == '-') {
            return;
        }
        StringBuilder sbM3981c = C2495e.m3981c(i10, "Expected '-' (hyphen) at index ", ", but was '");
        sbM3981c.append(str.charAt(i10));
        sbM3981c.append('\'');
        throw new IllegalArgumentException(sbM3981c.toString().toString());
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC23572d0 m3831e(InterfaceC23572d0 interfaceC23572d0, InterfaceC1143g0 interfaceC1143g0) {
        if (interfaceC1143g0 == null || interfaceC23572d0.mo29883c() == EnumC23596p0.INVARIANT) {
            return interfaceC23572d0;
        }
        if (interfaceC1143g0.mo1861B() != interfaceC23572d0.mo29883c()) {
            C18966c c18966c = new C18966c(interfaceC23572d0);
            C23561W.f78775b.getClass();
            return new C23576f0(new C18964a(interfaceC23572d0, c18966c, false, C23561W.f78776c));
        }
        if (!interfaceC23572d0.mo29882b()) {
            return new C23576f0(interfaceC23572d0.getType());
        }
        C23360c.a NO_LOCKS = C23360c.f78045e;
        C19981l.m26524f(NO_LOCKS, "NO_LOCKS");
        return new C23576f0(new C23544E(NO_LOCKS, new C1808h0(interfaceC23572d0, 2)));
    }

    /* JADX INFO: renamed from: f */
    public static final void m3832f(long j10, byte[] bArr, int i10, int i11, int i12) {
        int i13 = 7 - i11;
        int i14 = 8 - i12;
        if (i14 > i13) {
            return;
        }
        while (true) {
            int i15 = C1713d.f5575a[(int) ((j10 >> (i13 << 3)) & 255)];
            int i16 = i10 + 1;
            bArr[i10] = (byte) (i15 >> 8);
            i10 += 2;
            bArr[i16] = (byte) i15;
            if (i13 == i14) {
                return;
            } else {
                i13--;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m3833g(C4111l c4111l, Continuation continuation, boolean z10) {
        Object obj = C4111l.f13812g.get(c4111l);
        Throwable thMo6195e = c4111l.mo6195e(obj);
        Object objM11033a = thMo6195e != null ? C8541r.m11033a(thMo6195e) : c4111l.mo6196h(obj);
        if (!z10) {
            continuation.resumeWith(objM11033a);
            return;
        }
        C19981l.m26523e(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        C6880g c6880g = (C6880g) continuation;
        AbstractC18775c abstractC18775c = c6880g.f23220e;
        InterfaceC18310e context = abstractC18775c.getContext();
        Object objM9239c = C6868C.m9239c(context, c6880g.f23222g);
        C4080U0<?> c4080u0M6120c = objM9239c != C6868C.f23197a ? C4040A.m6120c(abstractC18775c, context, objM9239c) : null;
        try {
            abstractC18775c.resumeWith(objM11033a);
            Unit unit = Unit.f64582a;
        } finally {
            if (c4080u0M6120c == null || c4080u0M6120c.m6188D0()) {
                C6868C.m9237a(context, objM9239c);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m3834h(CharSequence charSequence, char[] cArr, int i10, int i11, int i12) {
        if (charSequence instanceof C19632b) {
            m3834h(((C19632b) charSequence).f63340c, cArr, i10, i11, i12);
            return;
        }
        while (i11 < i12) {
            cArr[i10] = charSequence.charAt(i11);
            i11++;
            i10++;
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m3835i(InterfaceC4697w interfaceC4697w, Object obj) {
        Object objMo6950e = interfaceC4697w.mo6950e(obj);
        if (objMo6950e instanceof C4686l.b) {
            Object obj2 = ((C4686l) C4101g.m6222d(C18311f.f58862a, new C4688n(interfaceC4697w, obj, null))).f15739a;
        } else {
            Unit unit = Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC23578g0 m3836j(AbstractC23578g0 abstractC23578g0) {
        if (!(abstractC23578g0 instanceof C23604w)) {
            return new C18967d(abstractC23578g0);
        }
        C23604w c23604w = (C23604w) abstractC23578g0;
        InterfaceC23572d0[] interfaceC23572d0Arr = c23604w.f78838c;
        InterfaceC1143g0[] interfaceC1143g0Arr = c23604w.f78837b;
        ArrayList<Pair> arrayListM14385s0 = C10075n.m14385s0(interfaceC23572d0Arr, interfaceC1143g0Arr);
        ArrayList arrayList = new ArrayList(C10077p.m14397A(arrayListM14385s0, 10));
        for (Pair pair : arrayListM14385s0) {
            arrayList.add(m3831e((InterfaceC23572d0) pair.getFirst(), (InterfaceC1143g0) pair.getSecond()));
        }
        return new C23604w(interfaceC1143g0Arr, (InterfaceC23572d0[]) arrayList.toArray(new InterfaceC23572d0[0]), true);
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20893G());
    }
}
