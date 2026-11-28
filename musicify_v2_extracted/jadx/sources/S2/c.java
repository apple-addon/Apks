package S2;

import com.google.android.gms.internal.measurement.C4609h0;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f19099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19101d;

    public c() {
        if (C4609h0.f53766b == null) {
            C4609h0.f53766b = new C4609h0();
        }
    }

    public final int a(int i10) {
        if (i10 < this.f19101d) {
            return this.f19099b.getShort(this.f19100c + i10);
        }
        return 0;
    }
}
