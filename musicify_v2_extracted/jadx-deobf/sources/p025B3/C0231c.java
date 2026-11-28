package p025B3;

import java.util.List;
import p047C3.C0519d0;
import p434Uf.AbstractC6765E;
import p434Uf.C6801h0;
import p434Uf.C6809l0;
import p434Uf.C6812n;

/* JADX INFO: renamed from: B3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0231c {

    /* JADX INFO: renamed from: c */
    public static final C6812n f849c;

    /* JADX INFO: renamed from: d */
    public static final C0231c f850d;

    /* JADX INFO: renamed from: e */
    public static final String f851e;

    /* JADX INFO: renamed from: f */
    public static final String f852f;

    /* JADX INFO: renamed from: a */
    public final C6809l0 f853a;

    /* JADX INFO: renamed from: b */
    public final long f854b;

    static {
        C6801h0 c6801h0 = C6801h0.f23084a;
        C0230b c0230b = new C0230b();
        c6801h0.getClass();
        f849c = new C6812n(c0230b, c6801h0);
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        f850d = new C0231c(0L, C6809l0.f23112e);
        int i10 = C0519d0.f1713a;
        f851e = Integer.toString(0, 36);
        f852f = Integer.toString(1, 36);
    }

    public C0231c(long j10, List list) {
        this.f853a = AbstractC6765E.m9122I(f849c, list);
        this.f854b = j10;
    }
}
