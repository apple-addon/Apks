package p437V;

import com.google.android.exoplayer2.util.Log;
import java.util.List;
import kotlin.Unit;
import p295O1.C4288b;
import p295O1.C4295i;

/* JADX INFO: renamed from: V.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6910K {

    /* JADX INFO: renamed from: a */
    public final C6915P f23332a;

    /* JADX INFO: renamed from: b */
    public final int f23333b;

    /* JADX INFO: renamed from: c */
    public final int f23334c;

    /* JADX INFO: renamed from: d */
    public final C6900A f23335d;

    /* JADX INFO: renamed from: e */
    public final C6917S f23336e;

    public AbstractC6910K(C6915P c6915p, int i10, int i11, C6900A c6900a, C6917S c6917s) {
        this.f23332a = c6915p;
        this.f23333b = i10;
        this.f23334c = i11;
        this.f23335d = c6900a;
        this.f23336e = c6917s;
    }

    /* JADX INFO: renamed from: a */
    public final long m9299a(int i10, int i11) {
        int i12;
        C6915P c6915p = this.f23332a;
        int[] iArr = (int[]) c6915p.f23345a;
        if (i11 == 1) {
            i12 = iArr[i10];
        } else {
            int i13 = (i11 + i10) - 1;
            int[] iArr2 = (int[]) c6915p.f23346b;
            i12 = (iArr2[i13] + iArr[i13]) - iArr2[i10];
        }
        if (i12 < 0) {
            i12 = 0;
        }
        if (i12 < 0) {
            C4295i.m6479a("width must be >= 0");
        }
        return C4288b.m6466h(i12, i12, 0, Log.LOG_LEVEL_OFF);
    }

    /* JADX INFO: renamed from: b */
    public abstract C6909J mo9278b(int i10, C6908I[] c6908iArr, List<C6929c> list, int i11);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: c */
    public final C6909J m9300c(int i10) {
        C6917S.c cVarM9309b = this.f23336e.m9309b(i10);
        ?? r10 = cVarM9309b.f23361b;
        int size = r10.size();
        int i11 = cVarM9309b.f23360a;
        int i12 = (size == 0 || i11 + size == this.f23333b) ? 0 : this.f23334c;
        C6908I[] c6908iArr = new C6908I[size];
        int i13 = 0;
        for (int i14 = 0; i14 < size; i14++) {
            int i15 = (int) ((C6929c) r10.get(i14)).f23412a;
            C6908I c6908iM9277C = this.f23335d.m9277C(i11 + i14, i13, i15, i12, m9299a(i13, i15));
            i13 += i15;
            Unit unit = Unit.f64582a;
            c6908iArr[i14] = c6908iM9277C;
        }
        return mo9278b(i10, c6908iArr, r10, i12);
    }
}
