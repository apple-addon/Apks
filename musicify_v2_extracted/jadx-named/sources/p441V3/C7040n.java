package p441V3;

import java.util.ArrayList;
import java.util.Collections;
import p195J3.C2491c;

/* JADX INFO: renamed from: V3.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7040n {

    /* JADX INFO: renamed from: g */
    public static final C7038l f23747g = new C7038l();

    /* JADX INFO: renamed from: h */
    public static final C7039m f23748h = new C7039m(0);

    /* JADX INFO: renamed from: d */
    public int f23752d;

    /* JADX INFO: renamed from: e */
    public int f23753e;

    /* JADX INFO: renamed from: f */
    public int f23754f;

    /* JADX INFO: renamed from: b */
    public final a[] f23750b = new a[5];

    /* JADX INFO: renamed from: a */
    public final ArrayList<a> f23749a = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    public int f23751c = -1;

    /* JADX INFO: renamed from: V3.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f23755a;

        /* JADX INFO: renamed from: b */
        public int f23756b;

        /* JADX INFO: renamed from: c */
        public float f23757c;
    }

    /* JADX INFO: renamed from: a */
    public final void m9542a(int i10, float f10) {
        a aVar;
        int i11 = this.f23751c;
        ArrayList<a> arrayList = this.f23749a;
        if (i11 != 1) {
            Collections.sort(arrayList, f23747g);
            this.f23751c = 1;
        }
        int i12 = this.f23754f;
        a[] aVarArr = this.f23750b;
        if (i12 > 0) {
            int i13 = i12 - 1;
            this.f23754f = i13;
            aVar = aVarArr[i13];
        } else {
            aVar = new a();
        }
        int i14 = this.f23752d;
        this.f23752d = i14 + 1;
        aVar.f23755a = i14;
        aVar.f23756b = i10;
        aVar.f23757c = f10;
        arrayList.add(aVar);
        this.f23753e += i10;
        while (true) {
            int i15 = this.f23753e;
            if (i15 <= 2000) {
                return;
            }
            int i16 = i15 - 2000;
            a aVar2 = arrayList.get(0);
            int i17 = aVar2.f23756b;
            if (i17 <= i16) {
                this.f23753e -= i17;
                arrayList.remove(0);
                int i18 = this.f23754f;
                if (i18 < 5) {
                    this.f23754f = i18 + 1;
                    aVarArr[i18] = aVar2;
                }
            } else {
                aVar2.f23756b = i17 - i16;
                this.f23753e -= i16;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final float m9543b() {
        int i10 = this.f23751c;
        ArrayList<a> arrayList = this.f23749a;
        if (i10 != 0) {
            Collections.sort(arrayList, f23748h);
            this.f23751c = 0;
        }
        float f10 = 0.5f * this.f23753e;
        int i11 = 0;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            a aVar = arrayList.get(i12);
            i11 += aVar.f23756b;
            if (i11 >= f10) {
                return aVar.f23757c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((a) C2491c.m3973b(1, arrayList)).f23757c;
    }
}
