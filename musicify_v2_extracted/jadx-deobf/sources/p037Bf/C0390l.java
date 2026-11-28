package p037Bf;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;
import p015Af.C0132a;

/* JADX INFO: renamed from: Bf.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0390l extends C0391m.g {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ArrayList f1370c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Matrix f1371d;

    public C0390l(ArrayList arrayList, Matrix matrix) {
        this.f1370c = arrayList;
        this.f1371d = matrix;
    }

    @Override // p037Bf.C0391m.g
    /* JADX INFO: renamed from: a */
    public final void mo692a(Matrix matrix, C0132a c0132a, int i10, Canvas canvas) {
        Iterator it = this.f1370c.iterator();
        while (it.hasNext()) {
            ((C0391m.g) it.next()).mo692a(this.f1371d, c0132a, i10, canvas);
        }
    }
}
