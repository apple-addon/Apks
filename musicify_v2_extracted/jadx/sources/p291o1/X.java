package p291o1;

import B0.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;
import p020ai.n;
import p252m1.InterfaceC5474v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f66662a;

        static {
            int[] iArr = new int[E.d.values().length];
            try {
                iArr[E.d.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[E.d.LookaheadLayingOut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[E.d.Measuring.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[E.d.LayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[E.d.Idle.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f66662a = iArr;
        }
    }

    public static final ArrayList a(InterfaceC5474v interfaceC5474v) {
        l.e(interfaceC5474v, "null cannot be cast to non-null type androidx.compose.ui.node.MeasureScopeWithLayoutNode");
        E eT1 = ((W) interfaceC5474v).T1();
        boolean zB = b(eT1);
        List<E> listB = eT1.B();
        c.a aVar = (c.a) listB;
        ArrayList arrayList = new ArrayList(aVar.f758a.f757c);
        int size = listB.size();
        for (int i10 = 0; i10 < size; i10++) {
            E e10 = (E) aVar.get(i10);
            arrayList.add(zB ? e10.y() : e10.z());
        }
        return arrayList;
    }

    public static final boolean b(E e10) {
        int i10 = a.f66662a[e10.f66496j0.f66532d.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return true;
        }
        if (i10 == 3 || i10 == 4) {
            return false;
        }
        if (i10 != 5) {
            throw new n();
        }
        E eH = e10.H();
        if (eH != null) {
            return b(eH);
        }
        throw new IllegalArgumentException("no parent for idle node");
    }
}
