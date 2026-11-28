package p312p1;

import android.view.View;
import android.view.ViewParent;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f67786a = a.f67787a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements l<E1.E, E1.E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f67787a = new a(1);

        @Override // p308oi.l
        public final E1.E invoke(E1.E e10) {
            return e10;
        }
    }

    public static final boolean a(View view, View view2) {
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

    public static final float b(int i10, float[] fArr, float[] fArr2, int i11) {
        int i12 = i10 * 4;
        return (fArr[i12 + 3] * fArr2[12 + i11]) + (fArr[i12 + 2] * fArr2[8 + i11]) + (fArr[i12 + 1] * fArr2[4 + i11]) + (fArr[i12] * fArr2[i11]);
    }
}
