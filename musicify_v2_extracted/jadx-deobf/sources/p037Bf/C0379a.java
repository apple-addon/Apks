package p037Bf;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: Bf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0379a implements InterfaceC0381c {

    /* JADX INFO: renamed from: a */
    public final float f1285a;

    public C0379a(float f10) {
        this.f1285a = f10;
    }

    @Override // p037Bf.InterfaceC0381c
    /* JADX INFO: renamed from: a */
    public final float mo650a(RectF rectF) {
        return this.f1285a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0379a) && this.f1285a == ((C0379a) obj).f1285a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f1285a)});
    }
}
