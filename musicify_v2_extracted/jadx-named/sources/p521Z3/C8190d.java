package p521Z3;

import java.util.ArrayList;
import p047C3.C0497K;
import p047C3.C0534l;
import p069D3.C0779g;
import p987z3.C25701B;

/* JADX INFO: renamed from: Z3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8190d {

    /* JADX INFO: renamed from: a */
    public final ArrayList f28437a;

    /* JADX INFO: renamed from: b */
    public final int f28438b;

    /* JADX INFO: renamed from: c */
    public final int f28439c;

    /* JADX INFO: renamed from: d */
    public final int f28440d;

    /* JADX INFO: renamed from: e */
    public final int f28441e;

    /* JADX INFO: renamed from: f */
    public final int f28442f;

    /* JADX INFO: renamed from: g */
    public final int f28443g;

    /* JADX INFO: renamed from: h */
    public final int f28444h;

    /* JADX INFO: renamed from: i */
    public final int f28445i;

    /* JADX INFO: renamed from: j */
    public final int f28446j;

    /* JADX INFO: renamed from: k */
    public final float f28447k;

    /* JADX INFO: renamed from: l */
    public final String f28448l;

    public C8190d(ArrayList arrayList, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, float f10, String str) {
        this.f28437a = arrayList;
        this.f28438b = i10;
        this.f28439c = i11;
        this.f28440d = i12;
        this.f28441e = i13;
        this.f28442f = i14;
        this.f28443g = i15;
        this.f28444h = i16;
        this.f28445i = i17;
        this.f28446j = i18;
        this.f28447k = f10;
        this.f28448l = str;
    }

    /* JADX INFO: renamed from: a */
    public static C8190d m10716a(C0497K c0497k) throws C25701B {
        String str;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        float f10;
        int i16;
        int i17;
        try {
            c0497k.m884O(4);
            int iM870A = (c0497k.m870A() & 3) + 1;
            if (iM870A == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iM870A2 = c0497k.m870A() & 31;
            for (int i18 = 0; i18 < iM870A2; i18++) {
                int iM877H = c0497k.m877H();
                int i19 = c0497k.f1632b;
                c0497k.m884O(iM877H);
                byte[] bArr = c0497k.f1631a;
                byte[] bArr2 = C0534l.f1769a;
                byte[] bArr3 = new byte[iM877H + 4];
                System.arraycopy(C0534l.f1769a, 0, bArr3, 0, 4);
                System.arraycopy(bArr, i19, bArr3, 4, iM877H);
                arrayList.add(bArr3);
            }
            int iM870A3 = c0497k.m870A();
            for (int i20 = 0; i20 < iM870A3; i20++) {
                int iM877H2 = c0497k.m877H();
                int i21 = c0497k.f1632b;
                c0497k.m884O(iM877H2);
                byte[] bArr4 = c0497k.f1631a;
                byte[] bArr5 = C0534l.f1769a;
                byte[] bArr6 = new byte[iM877H2 + 4];
                System.arraycopy(C0534l.f1769a, 0, bArr6, 0, 4);
                System.arraycopy(bArr4, i21, bArr6, 4, iM877H2);
                arrayList.add(bArr6);
            }
            if (iM870A2 > 0) {
                C0779g.m mVarM1420k = C0779g.m1420k((byte[]) arrayList.get(0), 4, ((byte[]) arrayList.get(0)).length);
                int i22 = mVarM1420k.f2609e;
                int i23 = mVarM1420k.f2610f;
                int i24 = mVarM1420k.f2612h + 8;
                int i25 = mVarM1420k.f2613i + 8;
                int i26 = mVarM1420k.f2620p;
                int i27 = mVarM1420k.f2621q;
                int i28 = mVarM1420k.f2622r;
                int i29 = mVarM1420k.f2623s;
                float f11 = mVarM1420k.f2611g;
                int i30 = mVarM1420k.f2605a;
                int i31 = mVarM1420k.f2606b;
                int i32 = mVarM1420k.f2607c;
                byte[] bArr7 = C0534l.f1769a;
                str = String.format("avc1.%02X%02X%02X", Integer.valueOf(i30), Integer.valueOf(i31), Integer.valueOf(i32));
                i13 = i27;
                i14 = i28;
                i15 = i29;
                f10 = f11;
                i11 = i23;
                i12 = i24;
                i16 = i25;
                i17 = i26;
                i10 = i22;
            } else {
                str = null;
                i10 = -1;
                i11 = -1;
                i12 = -1;
                i13 = -1;
                i14 = -1;
                i15 = 16;
                f10 = 1.0f;
                i16 = -1;
                i17 = -1;
            }
            return new C8190d(arrayList, iM870A, i10, i11, i12, i16, i17, i13, i14, i15, f10, str);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw C25701B.m32071a(e10, "Error parsing AVC config");
        }
    }
}
