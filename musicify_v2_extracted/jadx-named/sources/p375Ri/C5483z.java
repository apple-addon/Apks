package p375Ri;

import dj.C18164c;
import java.util.List;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p037Bf.C0382d;
import p067D1.C0748c;
import p067D1.C0767v;
import p106Ei.InterfaceC1133b0;
import p127Fi.InterfaceC1441g;
import p155H4.C1893a;
import p168Hi.AbstractC1992P;
import p354Qi.C4813c;
import p354Qi.C4819i;
import p435Ui.InterfaceC6859t;
import p476Wi.C7508v;
import p495Xi.C7849a;
import p583cj.C10371e;
import p782nj.InterfaceC20897l;
import tj.C23360c;
import tj.C23361d;
import tj.InterfaceC23366i;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: Ri.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5483z extends AbstractC1992P {

    /* JADX INFO: renamed from: H */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f18687H;

    /* JADX INFO: renamed from: g */
    public final InterfaceC6859t f18688g;

    /* JADX INFO: renamed from: h */
    public final C4819i f18689h;

    /* JADX INFO: renamed from: j */
    public final C10371e f18690j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC23366i f18691k;

    /* JADX INFO: renamed from: l */
    public final C5462e f18692l;

    /* JADX INFO: renamed from: x */
    public final InterfaceC23366i<List<C18164c>> f18693x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC1441g f18694y;

    /* JADX INFO: renamed from: Ri.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f18695a;

        static {
            int[] iArr = new int[C7849a.a.values().length];
            try {
                iArr[C7849a.a.MULTIFILE_CLASS_PART.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C7849a.a.FILE_FACADE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f18695a = iArr;
        }
    }

    static {
        C19993x c19993x = new C19993x(C5483z.class, "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;", 0);
        C19966H c19966h = C19965G.f64588a;
        f18687H = new InterfaceC23823l[]{c19966h.mo26499g(c19993x), C1893a.m3195c(C5483z.class, "partToFacade", "getPartToFacade()Ljava/util/HashMap;", 0, c19966h)};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5483z(C4819i outerContext, InterfaceC6859t interfaceC6859t) {
        C19981l.m26525g(outerContext, "outerContext");
        C4813c c4813c = outerContext.f16106a;
        super(c4813c.f16085o, interfaceC6859t.mo5229c());
        this.f18688g = interfaceC6859t;
        C4819i c4819iM1364e = C0748c.m1364e(outerContext, this, null, 6);
        this.f18689h = c4819iM1364e;
        this.f18690j = C0382d.m653d(c4813c.f16074d.m9948c().f76157c);
        C4813c c4813c2 = c4819iM1364e.f16106a;
        C23360c c23360c = c4813c2.f16071a;
        C5480w c5480w = new C5480w(this, 0);
        c23360c.getClass();
        this.f18691k = new C23360c.h(c23360c, c5480w);
        this.f18692l = new C5462e(c4819iM1364e, interfaceC6859t, this);
        C5481x c5481x = new C5481x(this, 0);
        c23360c.getClass();
        this.f18693x = new C23361d(c23360c, c5481x);
        this.f18694y = c4813c2.f16092v.f13722c ? InterfaceC1441g.a.f4468a : C0767v.m1397i(c4819iM1364e, interfaceC6859t);
        c23360c.mo29656c(new C5482y(this, 0));
    }

    @Override // p064Ck.C0681b0, p127Fi.InterfaceC1435a
    public final InterfaceC1441g getAnnotations() {
        return this.f18694y;
    }

    @Override // p168Hi.AbstractC1992P, p168Hi.AbstractC2028t, p106Ei.InterfaceC1156n
    /* JADX INFO: renamed from: h */
    public final InterfaceC1133b0 mo1225h() {
        return new C7508v(this);
    }

    @Override // p106Ei.InterfaceC1113I
    /* JADX INFO: renamed from: l */
    public final InterfaceC20897l mo1554l() {
        return this.f18692l;
    }

    @Override // p168Hi.AbstractC1992P, p168Hi.AbstractC2027s
    public final String toString() {
        return "Lazy Java package fragment: " + this.f6477e + " of module " + this.f18689h.f16106a.f16085o;
    }
}
