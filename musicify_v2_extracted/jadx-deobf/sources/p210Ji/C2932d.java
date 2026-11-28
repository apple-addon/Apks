package p210Ji;

import ai.C8541r;
import com.google.android.gms.internal.measurement.EnumC17118a6;
import fi.EnumC18475a;
import java.util.List;
import p149Gj.C1725p;
import p170I.InterfaceC2164y;
import p212K.C2992a;
import p292Nj.C4111l;
import p293O.C4220i1;
import p314P.C4540a;
import p314P.C4547h;
import p314P.C4553n;
import p314P.InterfaceC4541b;
import p371Re.C5144G0;
import p371Re.C5179N0;
import p371Re.C5327o0;
import p452Ve.AbstractC7201k;
import p452Ve.InterfaceC7195e;
import p499Y1.C7890c;
import p499Y1.C7895h;

/* JADX INFO: renamed from: Ji.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2932d implements InterfaceC4541b, InterfaceC7195e {

    /* JADX INFO: renamed from: a */
    public Object f9522a;

    public /* synthetic */ C2932d(Object obj) {
        this.f9522a = obj;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 9241. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: d */
    public static java.util.ArrayList m4752d(p210Ji.C2932d r22, java.lang.String r23) {
        /*
            Method dump skipped, instruction units count: 924
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p210Ji.C2932d.m4752d(Ji.d, java.lang.String):java.util.ArrayList");
    }

    @Override // p314P.InterfaceC4541b
    /* JADX INFO: renamed from: a */
    public Object mo4753a(C4220i1.a aVar, Float f10, Float f11, C2992a c2992a, C4547h c4547h) {
        Object objM6856a = C4553n.m6856a(aVar, f10.floatValue(), C1725p.m2942b(0.0f, f11.floatValue(), 28), (InterfaceC2164y) this.f9522a, c2992a, c4547h);
        return objM6856a == EnumC18475a.COROUTINE_SUSPENDED ? objM6856a : (C4540a) objM6856a;
    }

    @Override // p452Ve.InterfaceC7195e
    /* JADX INFO: renamed from: b */
    public void mo388b(AbstractC7201k abstractC7201k) {
        Exception excMo9670j = abstractC7201k.mo9670j();
        C4111l c4111l = (C4111l) this.f9522a;
        if (excMo9670j != null) {
            c4111l.resumeWith(C8541r.m11033a(excMo9670j));
        } else if (abstractC7201k.mo9673m()) {
            c4111l.mo6231q(null);
        } else {
            c4111l.resumeWith(abstractC7201k.mo9671k());
        }
    }

    /* JADX INFO: renamed from: c */
    public C7890c m4754c() {
        String str = (String) this.f9522a;
        return str != null ? C7895h.m10366s(str) : C7895h.m10366s("wrap");
    }

    /* JADX INFO: renamed from: e */
    public void m4755e(EnumC17118a6 enumC17118a6, String str, List list, boolean z10, boolean z11) {
        C5327o0 c5327o0;
        int i10 = C5179N0.f17708a[enumC17118a6.ordinal()];
        C5144G0 c5144g0 = (C5144G0) this.f9522a;
        if (i10 == 1) {
            c5327o0 = c5144g0.mo7589j().f18231y;
        } else if (i10 != 2) {
            if (i10 != 3) {
                c5327o0 = i10 != 4 ? c5144g0.mo7589j().f18230x : c5144g0.mo7589j().f18220H;
            } else if (z10) {
                c5327o0 = c5144g0.mo7589j().f18228k;
            } else {
                c5327o0 = !z11 ? c5144g0.mo7589j().f18229l : c5144g0.mo7589j().f18227j;
            }
        } else if (z10) {
            c5327o0 = c5144g0.mo7589j().f18225g;
        } else {
            c5327o0 = !z11 ? c5144g0.mo7589j().f18226h : c5144g0.mo7589j().f18224f;
        }
        int size = list.size();
        if (size == 1) {
            c5327o0.m7867a(list.get(0), str);
            return;
        }
        if (size == 2) {
            c5327o0.m7869c(str, list.get(0), list.get(1));
        } else if (size != 3) {
            c5327o0.m7868b(str);
        } else {
            c5327o0.m7870d(str, list.get(0), list.get(1), list.get(2));
        }
    }

    public C2932d(String str, String str2) {
        this.f9522a = str;
    }
}
