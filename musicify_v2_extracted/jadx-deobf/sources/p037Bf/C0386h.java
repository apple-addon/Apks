package p037Bf;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: Bf.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0386h implements InterfaceC0381c {

    /* JADX INFO: renamed from: a */
    public final float f1331a;

    public C0386h(float f10) {
        this.f1331a = f10;
    }

    @Override // p037Bf.InterfaceC0381c
    /* JADX INFO: renamed from: a */
    public final float mo650a(RectF rectF) {
        return Math.min(rectF.width(), rectF.height()) * this.f1331a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0386h) && this.f1331a == ((C0386h) obj).f1331a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f1331a)});
    }
}
