package Bf;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1346a;

    public h(float f10) {
        this.f1346a = f10;
    }

    @Override // Bf.c
    public final float a(RectF rectF) {
        return Math.min(rectF.width(), rectF.height()) * this.f1346a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.f1346a == ((h) obj).f1346a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f1346a)});
    }
}
