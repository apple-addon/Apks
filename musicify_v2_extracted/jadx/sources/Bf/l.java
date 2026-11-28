package Bf;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends m.g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Matrix f1383d;

    public l(ArrayList arrayList, Matrix matrix) {
        this.f1382c = arrayList;
        this.f1383d = matrix;
    }

    @Override // Bf.m.g
    public final void a(Matrix matrix, Af.a aVar, int i10, Canvas canvas) {
        Iterator it = this.f1382c.iterator();
        while (it.hasNext()) {
            ((m.g) it.next()).a(this.f1383d, aVar, i10, canvas);
        }
    }
}
