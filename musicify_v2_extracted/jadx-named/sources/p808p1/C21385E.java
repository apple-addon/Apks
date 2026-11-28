package p808p1;

import android.view.View;
import android.view.ViewParent;
import kotlin.jvm.internal.AbstractC19983n;
import p089E1.InterfaceC0945E;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: p1.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21385E {

    /* JADX INFO: renamed from: a */
    public static final a f69470a = a.f69471a;

    /* JADX INFO: renamed from: p1.E$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<InterfaceC0945E, InterfaceC0945E> {

        /* JADX INFO: renamed from: a */
        public static final a f69471a = new a(1);

        @Override // p803oi.InterfaceC21233l
        public final InterfaceC0945E invoke(InterfaceC0945E interfaceC0945E) {
            return interfaceC0945E;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m28148a(View view, View view2) {
        if (view2.equals(view)) {
            return false;
        }
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static final float m28149b(int i10, float[] fArr, float[] fArr2, int i11) {
        int i12 = i10 * 4;
        return (fArr[i12 + 3] * fArr2[12 + i11]) + (fArr[i12 + 2] * fArr2[8 + i11]) + (fArr[i12 + 1] * fArr2[4 + i11]) + (fArr[i12] * fArr2[i11]);
    }
}
