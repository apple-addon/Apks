package Bf;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1302a;

    public a(float f10) {
        this.f1302a = f10;
    }

    @Override // Bf.c
    public final float a(RectF rectF) {
        return this.f1302a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f1302a == ((a) obj).f1302a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f1302a)});
    }
}
