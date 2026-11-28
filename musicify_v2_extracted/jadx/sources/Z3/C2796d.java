package Z3;

import C3.C0994l;
import java.util.ArrayList;

/* JADX INFO: renamed from: Z3.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2796d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f28041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f28045e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f28046f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f28047g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f28048h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f28049i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f28050j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f28051k;
    public final String l;

    public C2796d(ArrayList arrayList, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, float f10, String str) {
        this.f28041a = arrayList;
        this.f28042b = i10;
        this.f28043c = i11;
        this.f28044d = i12;
        this.f28045e = i13;
        this.f28046f = i14;
        this.f28047g = i15;
        this.f28048h = i16;
        this.f28049i = i17;
        this.f28050j = i18;
        this.f28051k = f10;
        this.l = str;
    }

    public static C2796d a(C3.K k10) throws p509z3.B {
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
            k10.O(4);
            int iA = (k10.A() & 3) + 1;
            if (iA == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iA2 = k10.A() & 31;
            for (int i18 = 0; i18 < iA2; i18++) {
                int iH = k10.H();
                int i19 = k10.f1639b;
                k10.O(iH);
                byte[] bArr = k10.f1638a;
                byte[] bArr2 = C0994l.f1775a;
                byte[] bArr3 = new byte[iH + 4];
                System.arraycopy(C0994l.f1775a, 0, bArr3, 0, 4);
                System.arraycopy(bArr, i19, bArr3, 4, iH);
                arrayList.add(bArr3);
            }
            int iA3 = k10.A();
            for (int i20 = 0; i20 < iA3; i20++) {
                int iH2 = k10.H();
                int i21 = k10.f1639b;
                k10.O(iH2);
                byte[] bArr4 = k10.f1638a;
                byte[] bArr5 = C0994l.f1775a;
                byte[] bArr6 = new byte[iH2 + 4];
                System.arraycopy(C0994l.f1775a, 0, bArr6, 0, 4);
                System.arraycopy(bArr4, i21, bArr6, 4, iH2);
                arrayList.add(bArr6);
            }
            if (iA2 > 0) {
                D3.g.m mVarK = D3.g.k((byte[]) arrayList.get(0), 4, ((byte[]) arrayList.get(0)).length);
                int i22 = mVarK.f2609e;
                int i23 = mVarK.f2610f;
                int i24 = mVarK.f2612h + 8;
                int i25 = mVarK.f2613i + 8;
                int i26 = mVarK.f2619p;
                int i27 = mVarK.f2620q;
                int i28 = mVarK.f2621r;
                int i29 = mVarK.f2622s;
                float f11 = mVarK.f2611g;
                int i30 = mVarK.f2605a;
                int i31 = mVarK.f2606b;
                int i32 = mVarK.f2607c;
                byte[] bArr7 = C0994l.f1775a;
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
            return new C2796d(arrayList, iA, i10, i11, i12, i16, i17, i13, i14, i15, f10, str);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw p509z3.B.a(e10, "Error parsing AVC config");
        }
    }
}
