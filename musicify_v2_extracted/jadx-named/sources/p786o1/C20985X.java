package p786o1;

import ai.C8537n;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p757m1.InterfaceC20549v;

/* JADX INFO: renamed from: o1.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20985X {

    /* JADX INFO: renamed from: o1.X$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f68336a;

        static {
            int[] iArr = new int[C20956E.d.values().length];
            try {
                iArr[C20956E.d.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C20956E.d.LookaheadLayingOut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C20956E.d.Measuring.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C20956E.d.LayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C20956E.d.Idle.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f68336a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final ArrayList m27696a(InterfaceC20549v interfaceC20549v) {
        C19981l.m26523e(interfaceC20549v, "null cannot be cast to non-null type androidx.compose.ui.node.MeasureScopeWithLayoutNode");
        C20956E c20956eMo27638T1 = ((InterfaceC20984W) interfaceC20549v).mo27638T1();
        boolean zM27697b = m27697b(c20956eMo27638T1);
        List<C20956E> listM27557B = c20956eMo27638T1.m27557B();
        C0212c.a aVar = (C0212c.a) listM27557B;
        ArrayList arrayList = new ArrayList(aVar.f735a.f734c);
        int size = listM27557B.size();
        for (int i10 = 0; i10 < size; i10++) {
            C20956E c20956e = (C20956E) aVar.get(i10);
            arrayList.add(zM27697b ? c20956e.m27608y() : c20956e.m27609z());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m27697b(C20956E c20956e) {
        int i10 = a.f68336a[c20956e.f68165j0.f68202d.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return true;
        }
        if (i10 == 3 || i10 == 4) {
            return false;
        }
        if (i10 != 5) {
            throw new C8537n();
        }
        C20956E c20956eM27563H = c20956e.m27563H();
        if (c20956eM27563H != null) {
            return m27697b(c20956eM27563H);
        }
        throw new IllegalArgumentException("no parent for idle node");
    }
}
