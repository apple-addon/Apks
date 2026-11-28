package V3;

import J3.C1330c;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final l f23443g = new l();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final m f23444h = new m(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f23450f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a[] f23446b = new a[5];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<a> f23445a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23447c = -1;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f23451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f23452b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f23453c;
    }

    public final void a(int i10, float f10) {
        a aVar;
        int i11 = this.f23447c;
        ArrayList<a> arrayList = this.f23445a;
        if (i11 != 1) {
            Collections.sort(arrayList, f23443g);
            this.f23447c = 1;
        }
        int i12 = this.f23450f;
        a[] aVarArr = this.f23446b;
        if (i12 > 0) {
            int i13 = i12 - 1;
            this.f23450f = i13;
            aVar = aVarArr[i13];
        } else {
            aVar = new a();
        }
        int i14 = this.f23448d;
        this.f23448d = i14 + 1;
        aVar.f23451a = i14;
        aVar.f23452b = i10;
        aVar.f23453c = f10;
        arrayList.add(aVar);
        this.f23449e += i10;
        while (true) {
            int i15 = this.f23449e;
            if (i15 <= 2000) {
                return;
            }
            int i16 = i15 - 2000;
            a aVar2 = arrayList.get(0);
            int i17 = aVar2.f23452b;
            if (i17 <= i16) {
                this.f23449e -= i17;
                arrayList.remove(0);
                int i18 = this.f23450f;
                if (i18 < 5) {
                    this.f23450f = i18 + 1;
                    aVarArr[i18] = aVar2;
                }
            } else {
                aVar2.f23452b = i17 - i16;
                this.f23449e -= i16;
            }
        }
    }

    public final float b() {
        int i10 = this.f23447c;
        ArrayList<a> arrayList = this.f23445a;
        if (i10 != 0) {
            Collections.sort(arrayList, f23444h);
            this.f23447c = 0;
        }
        float f10 = 0.5f * this.f23449e;
        int i11 = 0;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            a aVar = arrayList.get(i12);
            i11 += aVar.f23452b;
            if (i11 >= f10) {
                return aVar.f23453c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((a) C1330c.b(1, arrayList)).f23453c;
    }
}
