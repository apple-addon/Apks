package p987z3;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p006A6.C0087m;
import p047C3.C0519d0;
import p047C3.C0526h;
import p047C3.C0550x;
import p112F3.C1255m;
import p195J3.C2448C;
import p399T1.C6263a;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;

/* JADX INFO: renamed from: z3.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25713N {

    /* JADX INFO: renamed from: f */
    public static final String f88470f;

    /* JADX INFO: renamed from: g */
    public static final String f88471g;

    /* JADX INFO: renamed from: a */
    public final int f88472a;

    /* JADX INFO: renamed from: b */
    public final String f88473b;

    /* JADX INFO: renamed from: c */
    public final int f88474c;

    /* JADX INFO: renamed from: d */
    public final C25739r[] f88475d;

    /* JADX INFO: renamed from: e */
    public int f88476e;

    static {
        int i10 = C0519d0.f1713a;
        f88470f = Integer.toString(0, 36);
        f88471g = Integer.toString(1, 36);
    }

    public C25713N(String str, C25739r... c25739rArr) {
        C1255m.m2200n(c25739rArr.length > 0);
        this.f88473b = str;
        this.f88475d = c25739rArr;
        this.f88472a = c25739rArr.length;
        String str2 = c25739rArr[0].f88847o;
        this.f88474c = TextUtils.isEmpty(str2) ? C25700A.m32063h(c25739rArr[0].f88846n) : C25700A.m32063h(str2);
        String str3 = c25739rArr[0].f88836d;
        str3 = (str3 == null || str3.equals(C16311C.LANGUAGE_UNDETERMINED)) ? "" : str3;
        int i10 = c25739rArr[0].f88838f | C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        for (int i11 = 1; i11 < c25739rArr.length; i11++) {
            String str4 = c25739rArr[i11].f88836d;
            if (!str3.equals((str4 == null || str4.equals(C16311C.LANGUAGE_UNDETERMINED)) ? "" : str4)) {
                m32105c("languages", i11, c25739rArr[0].f88836d, c25739rArr[i11].f88836d);
                return;
            } else {
                if (i10 != (c25739rArr[i11].f88838f | C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK)) {
                    m32105c("role flags", i11, Integer.toBinaryString(c25739rArr[0].f88838f), Integer.toBinaryString(c25739rArr[i11].f88838f));
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C25713N m32104a(Bundle bundle) {
        C6809l0 c6809l0M1019a;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f88470f);
        if (parcelableArrayList == null) {
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            c6809l0M1019a = C6809l0.f23112e;
        } else {
            c6809l0M1019a = C0526h.m1019a(new C6263a(), parcelableArrayList);
        }
        return new C25713N(bundle.getString(f88471g, ""), (C25739r[]) c6809l0M1019a.toArray(new C25739r[0]));
    }

    /* JADX INFO: renamed from: c */
    public static void m32105c(String str, int i10, String str2, String str3) {
        StringBuilder sbM226b = C0087m.m226b("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        sbM226b.append(str3);
        sbM226b.append("' (track ");
        sbM226b.append(i10);
        sbM226b.append(")");
        C0550x.m1060e("", new IllegalStateException(sbM226b.toString()));
    }

    /* JADX INFO: renamed from: b */
    public final int m32106b(C25739r c25739r) {
        int i10 = 0;
        while (true) {
            C25739r[] c25739rArr = this.f88475d;
            if (i10 >= c25739rArr.length) {
                return -1;
            }
            if (c25739r == c25739rArr[i10]) {
                return i10;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: d */
    public final Bundle m32107d() {
        Bundle bundle = new Bundle();
        C25739r[] c25739rArr = this.f88475d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(c25739rArr.length);
        for (C25739r c25739r : c25739rArr) {
            c25739r.getClass();
            Bundle bundle2 = new Bundle();
            bundle2.putString(C25739r.f88782Y, c25739r.f88833a);
            bundle2.putString(C25739r.f88783Z, c25739r.f88834b);
            AbstractC6765E<C25743v> abstractC6765E = c25739r.f88835c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(abstractC6765E.size());
            for (C25743v c25743v : abstractC6765E) {
                c25743v.getClass();
                Bundle bundle3 = new Bundle();
                String str = c25743v.f88916a;
                if (str != null) {
                    bundle3.putString(C25743v.f88914c, str);
                }
                bundle3.putString(C25743v.f88915d, c25743v.f88917b);
                arrayList2.add(bundle3);
            }
            bundle2.putParcelableArrayList(C25739r.f88769D0, arrayList2);
            bundle2.putString(C25739r.f88784a0, c25739r.f88836d);
            bundle2.putInt(C25739r.f88785b0, c25739r.f88837e);
            bundle2.putInt(C25739r.f88786c0, c25739r.f88838f);
            int i10 = C25739r.f88781X.f88839g;
            int i11 = c25739r.f88839g;
            if (i11 != i10) {
                bundle2.putInt(C25739r.f88770E0, i11);
            }
            bundle2.putInt(C25739r.f88787d0, c25739r.f88840h);
            bundle2.putInt(C25739r.f88788e0, c25739r.f88841i);
            bundle2.putString(C25739r.f88789f0, c25739r.f88843k);
            String str2 = c25739r.f88845m;
            if (str2 != null) {
                bundle2.putString(C25739r.f88774I0, str2);
            }
            bundle2.putString(C25739r.f88790g0, c25739r.f88846n);
            bundle2.putString(C25739r.f88791h0, c25739r.f88847o);
            bundle2.putInt(C25739r.f88792i0, c25739r.f88848p);
            int i12 = 0;
            while (true) {
                List<byte[]> list = c25739r.f88850r;
                if (i12 >= list.size()) {
                    break;
                }
                bundle2.putByteArray(C25739r.f88793j0 + "_" + Integer.toString(i12, 36), list.get(i12));
                i12++;
            }
            bundle2.putParcelable(C25739r.f88794k0, c25739r.f88851s);
            bundle2.putLong(C25739r.f88795l0, c25739r.f88852t);
            bundle2.putInt(C25739r.f88796m0, c25739r.f88854v);
            bundle2.putInt(C25739r.f88797n0, c25739r.f88855w);
            bundle2.putInt(C25739r.f88772G0, c25739r.f88856x);
            bundle2.putInt(C25739r.f88773H0, c25739r.f88857y);
            bundle2.putFloat(C25739r.f88798o0, c25739r.f88858z);
            bundle2.putInt(C25739r.f88799p0, c25739r.f88810A);
            bundle2.putFloat(C25739r.f88800q0, c25739r.f88811B);
            bundle2.putByteArray(C25739r.f88801r0, c25739r.f88812C);
            bundle2.putInt(C25739r.f88802s0, c25739r.f88813D);
            C25733l c25733l = c25739r.f88814E;
            if (c25733l != null) {
                Bundle bundle4 = new Bundle();
                bundle4.putInt(C25733l.f88701i, c25733l.f88707a);
                bundle4.putInt(C25733l.f88702j, c25733l.f88708b);
                bundle4.putInt(C25733l.f88703k, c25733l.f88709c);
                bundle4.putByteArray(C25733l.f88704l, c25733l.f88710d);
                bundle4.putInt(C25733l.f88705m, c25733l.f88711e);
                bundle4.putInt(C25733l.f88706n, c25733l.f88712f);
                bundle2.putBundle(C25739r.f88803t0, bundle4);
            }
            bundle2.putInt(C25739r.f88771F0, c25739r.f88815F);
            bundle2.putInt(C25739r.f88804u0, c25739r.f88816G);
            bundle2.putInt(C25739r.f88805v0, c25739r.f88817H);
            bundle2.putInt(C25739r.f88806w0, c25739r.f88818I);
            bundle2.putInt(C25739r.f88807x0, c25739r.f88819J);
            bundle2.putInt(C25739r.f88808y0, c25739r.f88820K);
            bundle2.putInt(C25739r.f88809z0, c25739r.f88821L);
            bundle2.putInt(C25739r.f88767B0, c25739r.f88823N);
            bundle2.putInt(C25739r.f88768C0, c25739r.f88824O);
            bundle2.putInt(C25739r.f88766A0, c25739r.f88825P);
            bundle2.putString(C25739r.f88776K0, c25739r.f88827R);
            bundle2.putString(C25739r.f88775J0, c25739r.f88828S);
            bundle2.putString(C25739r.f88777L0, c25739r.f88826Q);
            bundle2.putInt(C25739r.f88778M0, c25739r.f88829T);
            bundle2.putString(C25739r.f88779N0, c25739r.f88830U);
            bundle2.putBoolean(C25739r.f88780O0, c25739r.f88831V);
            arrayList.add(bundle2);
        }
        bundle.putParcelableArrayList(f88470f, arrayList);
        bundle.putString(f88471g, this.f88473b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C25713N.class == obj.getClass()) {
            C25713N c25713n = (C25713N) obj;
            if (this.f88473b.equals(c25713n.f88473b) && Arrays.equals(this.f88475d, c25713n.f88475d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f88476e == 0) {
            this.f88476e = Arrays.hashCode(this.f88475d) + C2448C.m3853a(527, 31, this.f88473b);
        }
        return this.f88476e;
    }

    public final String toString() {
        return this.f88473b + ": " + Arrays.toString(this.f88475d);
    }
}
