package p418U;

import com.google.android.exoplayer2.util.Log;
import java.util.List;
import p170I.AbstractC2074Q0;
import p295O1.C4287a;
import p295O1.C4288b;
import p457W.C7311X;
import p457W.InterfaceC7312Y;
import p757m1.AbstractC20556y0;

/* JADX INFO: renamed from: U.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6499B extends AbstractC2074Q0 {

    /* JADX INFO: renamed from: b */
    public final InterfaceC6527m f21851b;

    /* JADX INFO: renamed from: c */
    public final C7311X f21852c;

    /* JADX INFO: renamed from: d */
    public final long f21853d;

    public AbstractC6499B(long j10, boolean z10, InterfaceC6527m interfaceC6527m, C7311X c7311x) {
        super(2);
        this.f21851b = interfaceC6527m;
        this.f21852c = c7311x;
        this.f21853d = C4288b.m6460b(z10 ? C4287a.m6453h(j10) : Integer.MAX_VALUE, z10 ? Log.LOG_LEVEL_OFF : C4287a.m6452g(j10), 5);
    }

    /* JADX INFO: renamed from: F */
    public static C6498A m8741F(C6534t c6534t, int i10) {
        InterfaceC6527m interfaceC6527m = c6534t.f21851b;
        Object objMo8790f = interfaceC6527m.mo8790f(i10);
        Object objMo8789d = interfaceC6527m.mo8789d(i10);
        C7311X c7311x = c6534t.f21852c;
        long j10 = c6534t.f21853d;
        return c6534t.mo8742C(i10, objMo8790f, objMo8789d, c6534t.m3457u(c7311x, i10, j10), j10);
    }

    /* JADX INFO: renamed from: C */
    public abstract C6498A mo8742C(int i10, Object obj, Object obj2, List<? extends AbstractC20556y0> list, long j10);

    @Override // p170I.AbstractC2074Q0
    /* JADX INFO: renamed from: s */
    public final InterfaceC7312Y mo3456s(int i10, int i11, long j10, int i12) {
        InterfaceC6527m interfaceC6527m = this.f21851b;
        return mo8742C(i10, interfaceC6527m.mo8790f(i10), interfaceC6527m.mo8789d(i10), m3457u(this.f21852c, i10, j10), j10);
    }
}
