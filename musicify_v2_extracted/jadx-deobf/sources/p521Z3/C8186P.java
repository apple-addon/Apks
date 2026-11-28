package p521Z3;

import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import p047C3.C0497K;
import p047C3.C0519d0;
import p047C3.C0550x;
import p744l4.C20126a;
import p825q4.C21846a;
import p987z3.C25701B;
import p987z3.C25747z;

/* JADX INFO: renamed from: Z3.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8186P {

    /* JADX INFO: renamed from: Z3.P$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String[] f28406a;

        public a(String[] strArr) {
            this.f28406a = strArr;
        }
    }

    /* JADX INFO: renamed from: Z3.P$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final boolean f28407a;

        public b(boolean z10) {
            this.f28407a = z10;
        }
    }

    /* JADX INFO: renamed from: Z3.P$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f28408a;

        /* JADX INFO: renamed from: b */
        public final int f28409b;

        /* JADX INFO: renamed from: c */
        public final int f28410c;

        /* JADX INFO: renamed from: d */
        public final int f28411d;

        /* JADX INFO: renamed from: e */
        public final int f28412e;

        /* JADX INFO: renamed from: f */
        public final int f28413f;

        /* JADX INFO: renamed from: g */
        public final byte[] f28414g;

        public c(int i10, int i11, int i12, int i13, int i14, int i15, byte[] bArr) {
            this.f28408a = i10;
            this.f28409b = i11;
            this.f28410c = i12;
            this.f28411d = i13;
            this.f28412e = i14;
            this.f28413f = i15;
            this.f28414g = bArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m10704a(int i10) {
        int i11 = 0;
        while (i10 > 0) {
            i11++;
            i10 >>>= 1;
        }
        return i11;
    }

    /* JADX INFO: renamed from: b */
    public static C25747z m10705b(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str = list.get(i10);
            int i11 = C0519d0.f1713a;
            String[] strArrSplit = str.split("=", 2);
            if (strArrSplit.length != 2) {
                C0550x.m1062g("Failed to parse Vorbis comment: ".concat(str));
            } else if (strArrSplit[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(C20126a.m26665b(new C0497K(Base64.decode(strArrSplit[1], 0))));
                } catch (RuntimeException e10) {
                    C0550x.m1063h("Failed to parse vorbis picture", e10);
                }
            } else {
                arrayList.add(new C21846a(strArrSplit[0], strArrSplit[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C25747z(arrayList);
    }

    /* JADX INFO: renamed from: c */
    public static a m10706c(C0497K c0497k, boolean z10, boolean z11) throws C25701B {
        if (z10) {
            m10707d(3, c0497k, false);
        }
        c0497k.m906y((int) c0497k.m899r(), StandardCharsets.UTF_8);
        long jM899r = c0497k.m899r();
        String[] strArr = new String[(int) jM899r];
        for (int i10 = 0; i10 < jM899r; i10++) {
            strArr[i10] = c0497k.m906y((int) c0497k.m899r(), StandardCharsets.UTF_8);
        }
        if (z11 && (c0497k.m870A() & 1) == 0) {
            throw C25701B.m32071a(null, "framing bit expected to be set");
        }
        return new a(strArr);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m10707d(int i10, C0497K c0497k, boolean z10) throws C25701B {
        if (c0497k.m885a() < 7) {
            if (z10) {
                return false;
            }
            throw C25701B.m32071a(null, "too short header: " + c0497k.m885a());
        }
        if (c0497k.m870A() != i10) {
            if (z10) {
                return false;
            }
            throw C25701B.m32071a(null, "expected header type " + Integer.toHexString(i10));
        }
        if (c0497k.m870A() == 118 && c0497k.m870A() == 111 && c0497k.m870A() == 114 && c0497k.m870A() == 98 && c0497k.m870A() == 105 && c0497k.m870A() == 115) {
            return true;
        }
        if (z10) {
            return false;
        }
        throw C25701B.m32071a(null, "expected characters 'vorbis'");
    }
}
