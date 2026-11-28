package p509z3;

import C3.C0990h;
import C3.C1005x;
import C3.d0;
import F3.m;
import T1.a;
import Uf.E;
import Uf.l0;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f86548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f86549g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f86551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r[] f86553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f86554e;

    static {
        int i10 = d0.f1720a;
        f86548f = Integer.toString(0, 36);
        f86549g = Integer.toString(1, 36);
    }

    public N(String str, r... rVarArr) {
        m.n(rVarArr.length > 0);
        this.f86551b = str;
        this.f86553d = rVarArr;
        this.f86550a = rVarArr.length;
        String str2 = rVarArr[0].f86915o;
        this.f86552c = TextUtils.isEmpty(str2) ? A.h(rVarArr[0].f86914n) : A.h(str2);
        String str3 = rVarArr[0].f86905d;
        str3 = (str3 == null || str3.equals(C.LANGUAGE_UNDETERMINED)) ? "" : str3;
        int i10 = rVarArr[0].f86907f | C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        for (int i11 = 1; i11 < rVarArr.length; i11++) {
            String str4 = rVarArr[i11].f86905d;
            if (!str3.equals((str4 == null || str4.equals(C.LANGUAGE_UNDETERMINED)) ? "" : str4)) {
                c("languages", i11, rVarArr[0].f86905d, rVarArr[i11].f86905d);
                return;
            } else {
                if (i10 != (rVarArr[i11].f86907f | C.ROLE_FLAG_HAS_CHAPTER_TRACK)) {
                    c("role flags", i11, Integer.toBinaryString(rVarArr[0].f86907f), Integer.toBinaryString(rVarArr[i11].f86907f));
                    return;
                }
            }
        }
    }

    public static N a(Bundle bundle) {
        l0 l0VarA;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f86548f);
        if (parcelableArrayList == null) {
            E.b bVar = E.f22670b;
            l0VarA = l0.f22820e;
        } else {
            l0VarA = C0990h.a(new a(), parcelableArrayList);
        }
        return new N(bundle.getString(f86549g, ""), (r[]) l0VarA.toArray(new r[0]));
    }

    public static void c(String str, int i10, String str2, String str3) {
        StringBuilder sbB = A6.m.b("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        sbB.append(str3);
        sbB.append("' (track ");
        sbB.append(i10);
        sbB.append(")");
        C1005x.e("", new IllegalStateException(sbB.toString()));
    }

    public final int b(r rVar) {
        int i10 = 0;
        while (true) {
            r[] rVarArr = this.f86553d;
            if (i10 >= rVarArr.length) {
                return -1;
            }
            if (rVar == rVarArr[i10]) {
                return i10;
            }
            i10++;
        }
    }

    public final Bundle d() {
        Bundle bundle = new Bundle();
        r[] rVarArr = this.f86553d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(rVarArr.length);
        for (r rVar : rVarArr) {
            rVar.getClass();
            Bundle bundle2 = new Bundle();
            bundle2.putString(r.f86851Y, rVar.f86902a);
            bundle2.putString(r.f86852Z, rVar.f86903b);
            E<C7058v> e10 = rVar.f86904c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(e10.size());
            for (C7058v c7058v : e10) {
                c7058v.getClass();
                Bundle bundle3 = new Bundle();
                String str = c7058v.f86981a;
                if (str != null) {
                    bundle3.putString(C7058v.f86979c, str);
                }
                bundle3.putString(C7058v.f86980d, c7058v.f86982b);
                arrayList2.add(bundle3);
            }
            bundle2.putParcelableArrayList(r.f86838D0, arrayList2);
            bundle2.putString(r.f86853a0, rVar.f86905d);
            bundle2.putInt(r.f86854b0, rVar.f86906e);
            bundle2.putInt(r.f86855c0, rVar.f86907f);
            int i10 = r.f86850X.f86908g;
            int i11 = rVar.f86908g;
            if (i11 != i10) {
                bundle2.putInt(r.f86839E0, i11);
            }
            bundle2.putInt(r.f86856d0, rVar.f86909h);
            bundle2.putInt(r.f86857e0, rVar.f86910i);
            bundle2.putString(r.f86858f0, rVar.f86912k);
            String str2 = rVar.f86913m;
            if (str2 != null) {
                bundle2.putString(r.f86843I0, str2);
            }
            bundle2.putString(r.f86859g0, rVar.f86914n);
            bundle2.putString(r.f86860h0, rVar.f86915o);
            bundle2.putInt(r.f86861i0, rVar.f86916p);
            int i12 = 0;
            while (true) {
                List<byte[]> list = rVar.f86918r;
                if (i12 >= list.size()) {
                    break;
                }
                bundle2.putByteArray(r.f86862j0 + "_" + Integer.toString(i12, 36), list.get(i12));
                i12++;
            }
            bundle2.putParcelable(r.f86863k0, rVar.f86919s);
            bundle2.putLong(r.f86864l0, rVar.f86920t);
            bundle2.putInt(r.f86865m0, rVar.f86922v);
            bundle2.putInt(r.f86866n0, rVar.w);
            bundle2.putInt(r.f86841G0, rVar.f86923x);
            bundle2.putInt(r.f86842H0, rVar.f86924y);
            bundle2.putFloat(r.f86867o0, rVar.f86925z);
            bundle2.putInt(r.f86868p0, rVar.f86879A);
            bundle2.putFloat(r.f86869q0, rVar.f86880B);
            bundle2.putByteArray(r.f86870r0, rVar.f86881C);
            bundle2.putInt(r.f86871s0, rVar.f86882D);
            C7049l c7049l = rVar.f86883E;
            if (c7049l != null) {
                Bundle bundle4 = new Bundle();
                bundle4.putInt(C7049l.f86772i, c7049l.f86777a);
                bundle4.putInt(C7049l.f86773j, c7049l.f86778b);
                bundle4.putInt(C7049l.f86774k, c7049l.f86779c);
                bundle4.putByteArray(C7049l.l, c7049l.f86780d);
                bundle4.putInt(C7049l.f86775m, c7049l.f86781e);
                bundle4.putInt(C7049l.f86776n, c7049l.f86782f);
                bundle2.putBundle(r.f86872t0, bundle4);
            }
            bundle2.putInt(r.f86840F0, rVar.f86884F);
            bundle2.putInt(r.f86873u0, rVar.f86885G);
            bundle2.putInt(r.f86874v0, rVar.f86886H);
            bundle2.putInt(r.f86875w0, rVar.f86887I);
            bundle2.putInt(r.f86876x0, rVar.f86888J);
            bundle2.putInt(r.f86877y0, rVar.f86889K);
            bundle2.putInt(r.f86878z0, rVar.f86890L);
            bundle2.putInt(r.f86836B0, rVar.f86892N);
            bundle2.putInt(r.f86837C0, rVar.f86893O);
            bundle2.putInt(r.f86835A0, rVar.f86894P);
            bundle2.putString(r.f86845K0, rVar.f86896R);
            bundle2.putString(r.f86844J0, rVar.f86897S);
            bundle2.putString(r.f86846L0, rVar.f86895Q);
            bundle2.putInt(r.f86847M0, rVar.f86898T);
            bundle2.putString(r.f86848N0, rVar.f86899U);
            bundle2.putBoolean(r.f86849O0, rVar.f86900V);
            arrayList.add(bundle2);
        }
        bundle.putParcelableArrayList(f86548f, arrayList);
        bundle.putString(f86549g, this.f86551b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && N.class == obj.getClass()) {
            N n10 = (N) obj;
            if (this.f86551b.equals(n10.f86551b) && Arrays.equals(this.f86553d, n10.f86553d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f86554e == 0) {
            this.f86554e = Arrays.hashCode(this.f86553d) + J3.C.a(527, 31, this.f86551b);
        }
        return this.f86554e;
    }

    public final String toString() {
        return this.f86551b + ": " + Arrays.toString(this.f86553d);
    }
}
