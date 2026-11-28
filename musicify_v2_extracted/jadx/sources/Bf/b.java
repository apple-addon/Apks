package Bf;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f1303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1304b;

    public b(float f10, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f1303a;
            f10 += ((b) cVar).f1304b;
        }
        this.f1303a = cVar;
        this.f1304b = f10;
    }

    @Override // Bf.c
    public final float a(RectF rectF) {
        return Math.max(0.0f, this.f1303a.a(rectF) + this.f1304b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f1303a.equals(bVar.f1303a) && this.f1304b == bVar.f1304b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f1303a, Float.valueOf(this.f1304b)});
    }
}
