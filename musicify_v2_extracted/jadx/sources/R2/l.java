package R2;

import android.graphics.Typeface;
import android.util.SparseArray;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S2.b f16463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char[] f16464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f16465c = new a(1024);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Typeface f16466d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SparseArray<a> f16467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public n f16468b;

        public a() {
            this(1);
        }

        public final void a(n nVar, int i10, int i11) {
            int iA = nVar.a(i10);
            SparseArray<a> sparseArray = this.f16467a;
            a aVar = sparseArray == null ? null : sparseArray.get(iA);
            if (aVar == null) {
                aVar = new a();
                sparseArray.put(nVar.a(i10), aVar);
            }
            if (i11 > i10) {
                aVar.a(nVar, i10 + 1, i11);
            } else {
                aVar.f16468b = nVar;
            }
        }

        public a(int i10) {
            this.f16467a = new SparseArray<>(i10);
        }
    }

    public l(Typeface typeface, S2.b bVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        this.f16466d = typeface;
        this.f16463a = bVar;
        int iA = bVar.a(6);
        if (iA != 0) {
            int i14 = iA + bVar.f19098a;
            i10 = bVar.f19099b.getInt(bVar.f19099b.getInt(i14) + i14);
        } else {
            i10 = 0;
        }
        this.f16464b = new char[i10 * 2];
        int iA2 = bVar.a(6);
        if (iA2 != 0) {
            int i15 = iA2 + bVar.f19098a;
            i11 = bVar.f19099b.getInt(bVar.f19099b.getInt(i15) + i15);
        } else {
            i11 = 0;
        }
        for (int i16 = 0; i16 < i11; i16++) {
            n nVar = new n(this, i16);
            S2.a aVarB = nVar.b();
            int iA3 = aVarB.a(4);
            Character.toChars(iA3 != 0 ? aVarB.f19099b.getInt(iA3 + aVarB.f19098a) : 0, this.f16464b, i16 * 2);
            S2.a aVarB2 = nVar.b();
            int iA4 = aVarB2.a(16);
            if (iA4 != 0) {
                int i17 = iA4 + aVarB2.f19098a;
                i12 = aVarB2.f19099b.getInt(aVarB2.f19099b.getInt(i17) + i17);
            } else {
                i12 = 0;
            }
            p133g1.c.d("invalid metadata codepoint length", i12 > 0);
            S2.a aVarB3 = nVar.b();
            int iA5 = aVarB3.a(16);
            if (iA5 != 0) {
                int i18 = iA5 + aVarB3.f19098a;
                i13 = aVarB3.f19099b.getInt(aVarB3.f19099b.getInt(i18) + i18);
            } else {
                i13 = 0;
            }
            this.f16465c.a(nVar, 0, i13 - 1);
        }
    }
}
