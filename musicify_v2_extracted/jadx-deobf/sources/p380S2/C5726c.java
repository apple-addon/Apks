package p380S2;

import com.google.android.gms.internal.measurement.C17167h0;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: S2.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C5726c {

    /* JADX INFO: renamed from: a */
    public int f19343a;

    /* JADX INFO: renamed from: b */
    public ByteBuffer f19344b;

    /* JADX INFO: renamed from: c */
    public int f19345c;

    /* JADX INFO: renamed from: d */
    public int f19346d;

    public C5726c() {
        if (C17167h0.f55210b == null) {
            C17167h0.f55210b = new C17167h0();
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m8292a(int i10) {
        if (i10 < this.f19346d) {
            return this.f19344b.getShort(this.f19345c + i10);
        }
        return 0;
    }
}
