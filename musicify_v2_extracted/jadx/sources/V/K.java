package V;

import com.google.android.exoplayer2.util.Log;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P f23037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A f23040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final S f23041e;

    public K(P p8, int i10, int i11, A a10, S s10) {
        this.f23037a = p8;
        this.f23038b = i10;
        this.f23039c = i11;
        this.f23040d = a10;
        this.f23041e = s10;
    }

    public final long a(int i10, int i11) {
        int i12;
        P p8 = this.f23037a;
        int[] iArr = (int[]) p8.f23050a;
        if (i11 == 1) {
            i12 = iArr[i10];
        } else {
            int i13 = (i11 + i10) - 1;
            int[] iArr2 = (int[]) p8.f23051b;
            i12 = (iArr2[i13] + iArr[i13]) - iArr2[i10];
        }
        if (i12 < 0) {
            i12 = 0;
        }
        if (i12 < 0) {
            O1.i.a("width must be >= 0");
        }
        return O1.b.h(i12, i12, 0, Log.LOG_LEVEL_OFF);
    }

    public abstract J b(int i10, I[] iArr, List<C2512c> list, int i11);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    public final J c(int i10) {
        S.c cVarB = this.f23041e.b(i10);
        ?? r10 = cVarB.f23066b;
        int size = r10.size();
        int i11 = cVarB.f23065a;
        int i12 = (size == 0 || i11 + size == this.f23038b) ? 0 : this.f23039c;
        I[] iArr = new I[size];
        int i13 = 0;
        for (int i14 = 0; i14 < size; i14++) {
            int i15 = (int) ((C2512c) r10.get(i14)).f23115a;
            I iC = this.f23040d.C(i11 + i14, i13, i15, i12, a(i13, i15));
            i13 += i15;
            Unit unit = Unit.f62964a;
            iArr[i14] = iC;
        }
        return b(i10, iArr, r10, i12);
    }
}
