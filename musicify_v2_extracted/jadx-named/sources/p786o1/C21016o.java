package p786o1;

import ai.C8537n;
import sa.C23136d;

/* JADX INFO: renamed from: o1.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21016o {

    /* JADX INFO: renamed from: a */
    public final C23136d f68462a = new C23136d(3);

    /* JADX INFO: renamed from: b */
    public final C23136d f68463b = new C23136d(3);

    /* JADX INFO: renamed from: c */
    public final C23136d f68464c = new C23136d(3);

    /* JADX INFO: renamed from: o1.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f68465a;

        static {
            int[] iArr = new int[EnumC21036y.values().length];
            try {
                iArr[EnumC21036y.LookaheadMeasurement.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC21036y.LookaheadPlacement.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC21036y.Measurement.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC21036y.Placement.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f68465a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m27777a(C20956E c20956e, EnumC21036y enumC21036y) {
        int i10 = a.f68465a[enumC21036y.ordinal()];
        C23136d c23136d = this.f68462a;
        C23136d c23136d2 = this.f68464c;
        if (i10 == 1) {
            c23136d.m29438a(c20956e);
            c23136d2.m29438a(c20956e);
            return;
        }
        C23136d c23136d3 = this.f68463b;
        if (i10 == 2) {
            c23136d3.m29438a(c20956e);
            c23136d2.m29438a(c20956e);
            return;
        }
        if (i10 == 3) {
            if (c20956e.f68164j != null) {
                c23136d2.m29438a(c20956e);
                return;
            } else {
                c23136d.m29438a(c20956e);
                return;
            }
        }
        if (i10 != 4) {
            throw new C8537n();
        }
        if (c20956e.f68164j != null) {
            c23136d2.m29438a(c20956e);
        } else {
            c23136d3.m29438a(c20956e);
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m27778b(C20956E c20956e) {
        return !(c20956e.f68164j == null) && (((C20963H0) this.f68462a.f77236b).contains(c20956e) || ((C20963H0) this.f68463b.f77236b).contains(c20956e));
    }

    /* JADX INFO: renamed from: c */
    public final boolean m27779c() {
        return !(((C20963H0) this.f68462a.f77236b).isEmpty() && ((C20963H0) this.f68464c.f77236b).isEmpty() && ((C20963H0) this.f68463b.f77236b).isEmpty());
    }
}
