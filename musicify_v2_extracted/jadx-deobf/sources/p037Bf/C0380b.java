package p037Bf;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: Bf.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0380b implements InterfaceC0381c {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0381c f1286a;

    /* JADX INFO: renamed from: b */
    public final float f1287b;

    public C0380b(float f10, InterfaceC0381c interfaceC0381c) {
        while (interfaceC0381c instanceof C0380b) {
            interfaceC0381c = ((C0380b) interfaceC0381c).f1286a;
            f10 += ((C0380b) interfaceC0381c).f1287b;
        }
        this.f1286a = interfaceC0381c;
        this.f1287b = f10;
    }

    @Override // p037Bf.InterfaceC0381c
    /* JADX INFO: renamed from: a */
    public final float mo650a(RectF rectF) {
        return Math.max(0.0f, this.f1286a.mo650a(rectF) + this.f1287b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0380b)) {
            return false;
        }
        C0380b c0380b = (C0380b) obj;
        return this.f1286a.equals(c0380b.f1286a) && this.f1287b == c0380b.f1287b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f1286a, Float.valueOf(this.f1287b)});
    }
}
