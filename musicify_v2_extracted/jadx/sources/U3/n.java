package U3;

import C3.C0990h;
import C3.C1005x;
import C3.d0;
import I3.C1290k;
import J3.C1350m;
import O3.y;
import R3.T;
import Uf.AbstractC2495v;
import Uf.C2494u;
import Uf.E;
import Uf.h0;
import Uf.j0;
import Uf.l0;
import Uf.p0;
import android.content.Context;
import android.content.res.Resources;
import android.media.Spatializer;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.apple.android.music.playback.BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import p509z3.C7043f;
import p509z3.C7049l;
import p509z3.C7058v;
import p509z3.N;
import p509z3.O;
import p509z3.P;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n extends t implements androidx.media3.exoplayer.k.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final j0<Integer> f21931k = new C2494u(new U3.d());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f21932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f21933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final U3.a.b f21934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f21935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Thread f21936g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public W3.j f21937h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C7043f f21938i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Boolean f21939j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends g<a> implements Comparable<a> {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public final boolean f21940H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public final boolean f21941L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public final int f21942M;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public final int f21943Q;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public final boolean f21944T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public final int f21945U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public final int f21946V;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public final int f21947W;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public final int f21948X;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public final boolean f21949Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public final boolean f21950Z;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public final boolean f21951a0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f21952e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f21953f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f21954g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final d f21955h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f21956j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f21957k;
        public final int l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final int f21958x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final int f21959y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Code duplicated, block: B:49:0x00ae  */
        /* JADX WARN: Code duplicated, block: B:93:0x0148  */
        public a(int i10, N n10, int i11, d dVar, int i12, boolean z10, U3.e eVar, int i13) {
            int i14;
            int iN;
            boolean z11;
            int iN2;
            boolean z12;
            super(i10, n10, i11);
            int i15 = 2;
            this.f21955h = dVar;
            int i16 = dVar.f21992z0 ? 24 : 16;
            this.f21940H = false;
            this.f21954g = n.p(this.f22017d.f86905d);
            this.f21956j = androidx.media3.exoplayer.k.c(i12, false);
            int i17 = 0;
            while (true) {
                l0 l0Var = dVar.f86622q;
                int i18 = l0Var.f22822d;
                i14 = Log.LOG_LEVEL_OFF;
                if (i17 >= i18) {
                    iN = 0;
                    i17 = Integer.MAX_VALUE;
                    break;
                } else {
                    iN = n.n(this.f22017d, (String) l0Var.get(i17), false);
                    if (iN > 0) {
                        break;
                    } else {
                        i17++;
                    }
                }
            }
            this.l = i17;
            this.f21957k = iN;
            int i19 = this.f22017d.f86907f;
            int i20 = dVar.f86624s;
            this.f21958x = (i19 == 0 || i19 != i20) ? Integer.bitCount(i19 & i20) : Integer.MAX_VALUE;
            this.f21959y = n.h(this.f22017d, dVar.f86623r);
            p509z3.r rVar = this.f22017d;
            int i21 = rVar.f86907f;
            this.f21941L = i21 == 0 || (i21 & 1) != 0;
            this.f21944T = (rVar.f86906e & 1) != 0;
            String str = rVar.f86915o;
            if (str != null) {
                switch (str) {
                    case "audio/eac3-joc":
                    case "audio/ac4":
                    case "audio/iamf":
                        z11 = true;
                        break;
                    default:
                        z11 = false;
                        break;
                }
            } else {
                z11 = false;
            }
            this.f21951a0 = z11;
            int i22 = rVar.f86885G;
            this.f21945U = i22;
            this.f21946V = rVar.f86886H;
            int i23 = rVar.f86911j;
            this.f21947W = i23;
            this.f21953f = (i23 == -1 || i23 <= dVar.f86626u) && (i22 == -1 || i22 <= dVar.f86625t) && eVar.apply(rVar);
            String[] strArrSplit = Resources.getSystem().getConfiguration().getLocales().toLanguageTags().split(",", -1);
            for (int i24 = 0; i24 < strArrSplit.length; i24++) {
                strArrSplit[i24] = d0.O(strArrSplit[i24]);
            }
            int i25 = 0;
            while (true) {
                if (i25 < strArrSplit.length) {
                    iN2 = n.n(this.f22017d, strArrSplit[i25], false);
                    if (iN2 <= 0) {
                        i25++;
                    }
                } else {
                    iN2 = 0;
                    i25 = Integer.MAX_VALUE;
                }
            }
            this.f21942M = i25;
            this.f21943Q = iN2;
            int i26 = 0;
            while (true) {
                l0 l0Var2 = dVar.f86627v;
                if (i26 < l0Var2.f22822d) {
                    String str2 = this.f22017d.f86915o;
                    if (str2 == null || !str2.equals(l0Var2.get(i26))) {
                        i26++;
                    } else {
                        i14 = i26;
                    }
                }
            }
            this.f21948X = i14;
            this.f21949Y = (i12 & BR.showDescription) == 128;
            this.f21950Z = (i12 & 64) == 64;
            if ((dVar.f86621p & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                i15 = 0;
            } else {
                d dVar2 = this.f21955h;
                if (androidx.media3.exoplayer.k.c(i12, dVar2.f21985B0) && ((z12 = this.f21953f) || dVar2.f21991y0)) {
                    P.a aVar = dVar2.w;
                    int i27 = aVar.f86635a;
                    p509z3.r rVar2 = this.f22017d;
                    if (i27 == 2 && !n.q(dVar2, i12, rVar2)) {
                        i15 = 0;
                    } else if (!androidx.media3.exoplayer.k.c(i12, false) || !z12 || rVar2.f86911j == -1 || dVar2.f86604G || dVar2.f86603F || ((!dVar2.f21986C0 && z10) || aVar.f86635a == 2 || (i16 & i12) == 0)) {
                        i15 = 1;
                    }
                } else {
                    i15 = 0;
                }
            }
            this.f21952e = i15;
        }

        @Override // U3.n.g
        public final int a() {
            return this.f21952e;
        }

        @Override // U3.n.g
        public final boolean e(g gVar) {
            int i10;
            String str;
            a aVar = (a) gVar;
            this.f21955h.getClass();
            p509z3.r rVar = this.f22017d;
            int i11 = rVar.f86885G;
            if (i11 == -1) {
                return false;
            }
            p509z3.r rVar2 = aVar.f22017d;
            if (i11 != rVar2.f86885G) {
                return false;
            }
            if ((this.f21940H || ((str = rVar.f86915o) != null && TextUtils.equals(str, rVar2.f86915o))) && (i10 = rVar.f86886H) != -1 && i10 == rVar2.f86886H) {
                return this.f21949Y == aVar.f21949Y && this.f21950Z == aVar.f21950Z;
            }
            return false;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final int compareTo(a aVar) {
            boolean z10 = this.f21956j;
            boolean z11 = this.f21953f;
            Object objA = (z11 && z10) ? n.f21931k : n.f21931k.a();
            AbstractC2495v abstractC2495vC = AbstractC2495v.f22895a.c(z10, aVar.f21956j);
            Integer numValueOf = Integer.valueOf(this.l);
            Integer numValueOf2 = Integer.valueOf(aVar.l);
            h0.f22792a.getClass();
            p0 p0Var = p0.f22856a;
            AbstractC2495v abstractC2495vB = abstractC2495vC.b(numValueOf, numValueOf2, p0Var).a(this.f21957k, aVar.f21957k).a(this.f21958x, aVar.f21958x).b(Integer.valueOf(this.f21959y), Integer.valueOf(aVar.f21959y), p0Var).c(this.f21944T, aVar.f21944T).c(this.f21941L, aVar.f21941L).b(Integer.valueOf(this.f21942M), Integer.valueOf(aVar.f21942M), p0Var).a(this.f21943Q, aVar.f21943Q).c(z11, aVar.f21953f).b(Integer.valueOf(this.f21948X), Integer.valueOf(aVar.f21948X), p0Var);
            boolean z12 = this.f21955h.f86603F;
            int i10 = this.f21947W;
            int i11 = aVar.f21947W;
            if (z12) {
                abstractC2495vB = abstractC2495vB.b(Integer.valueOf(i10), Integer.valueOf(i11), n.f21931k.a());
            }
            AbstractC2495v abstractC2495vB2 = abstractC2495vB.c(this.f21949Y, aVar.f21949Y).c(this.f21950Z, aVar.f21950Z).c(this.f21951a0, aVar.f21951a0).b(Integer.valueOf(this.f21945U), Integer.valueOf(aVar.f21945U), objA).b(Integer.valueOf(this.f21946V), Integer.valueOf(aVar.f21946V), objA);
            if (Objects.equals(this.f21954g, aVar.f21954g)) {
                abstractC2495vB2 = abstractC2495vB2.b(Integer.valueOf(i10), Integer.valueOf(i11), objA);
            }
            return abstractC2495vB2.e();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends g<b> implements Comparable<b> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f21960e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f21961f;

        public b(int i10, N n10, int i11, d dVar, int i12) {
            int i13;
            super(i10, n10, i11);
            this.f21960e = androidx.media3.exoplayer.k.c(i12, dVar.f21985B0) ? 1 : 0;
            p509z3.r rVar = this.f22017d;
            int i14 = rVar.f86922v;
            int i15 = -1;
            if (i14 != -1 && (i13 = rVar.w) != -1) {
                i15 = i14 * i13;
            }
            this.f21961f = i15;
        }

        @Override // U3.n.g
        public final int a() {
            return this.f21960e;
        }

        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            return Integer.compare(this.f21961f, bVar.f21961f);
        }

        @Override // U3.n.g
        public final /* bridge */ /* synthetic */ boolean e(g gVar) {
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Comparable<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f21962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f21963b;

        public c(p509z3.r rVar, int i10) {
            this.f21962a = (rVar.f86906e & 1) != 0;
            this.f21963b = androidx.media3.exoplayer.k.c(i10, false);
        }

        @Override // java.lang.Comparable
        public final int compareTo(c cVar) {
            c cVar2 = cVar;
            return AbstractC2495v.f22895a.c(this.f21963b, cVar2.f21963b).c(this.f21962a, cVar2.f21962a).e();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f22002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String f22003b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f22004c;

        static {
            int i10 = d0.f1720a;
            f22002a = Integer.toString(0, 36);
            f22003b = Integer.toString(1, 36);
            f22004c = Integer.toString(2, 36);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                if (Arrays.equals((int[]) null, (int[]) null)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode((int[]) null) * 31;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends g<f> implements Comparable<f> {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public final boolean f22005H;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f22006e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f22007f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f22008g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f22009h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f22010j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f22011k;
        public final int l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final int f22012x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final int f22013y;

        public f(int i10, N n10, int i11, d dVar, int i12, String str, String str2) {
            int iN;
            super(i10, n10, i11);
            int i13 = 0;
            this.f22007f = androidx.media3.exoplayer.k.c(i12, false);
            int i14 = this.f22017d.f86906e & (~dVar.f86600C);
            boolean z10 = true;
            this.f22008g = (i14 & 1) != 0;
            this.f22009h = (i14 & 2) != 0;
            l0 l0Var = dVar.f86629y;
            l0 l0VarE = str2 != null ? E.E(str2) : l0Var.isEmpty() ? E.E("") : l0Var;
            int i15 = 0;
            while (true) {
                if (i15 >= l0VarE.f22822d) {
                    iN = 0;
                    i15 = Integer.MAX_VALUE;
                    break;
                } else {
                    iN = n.n(this.f22017d, (String) l0VarE.get(i15), dVar.f86601D);
                    if (iN > 0) {
                        break;
                    } else {
                        i15++;
                    }
                }
            }
            this.f22010j = i15;
            this.f22011k = iN;
            int i16 = str2 != null ? 1088 : dVar.f86598A;
            int i17 = this.f22017d.f86907f;
            j0<Integer> j0Var = n.f21931k;
            int iBitCount = (i17 == 0 || i17 != i16) ? Integer.bitCount(i16 & i17) : Integer.MAX_VALUE;
            this.l = iBitCount;
            p509z3.r rVar = this.f22017d;
            this.f22005H = (rVar.f86907f & 5184) != 0;
            int iH = n.h(rVar, dVar.f86630z);
            this.f22012x = iH;
            int iN2 = n.n(this.f22017d, str, n.p(str) == null);
            this.f22013y = iN2;
            if (iN <= 0 && ((!l0Var.isEmpty() || iBitCount <= 0) && ((!l0Var.isEmpty() || iH == Integer.MAX_VALUE) && !this.f22008g && ((!this.f22009h || iN2 <= 0) && !dVar.f86628x)))) {
                z10 = false;
            }
            if (androidx.media3.exoplayer.k.c(i12, dVar.f21985B0) && z10) {
                i13 = 2;
            }
            this.f22006e = i13;
        }

        @Override // U3.n.g
        public final int a() {
            return this.f22006e;
        }

        @Override // U3.n.g
        public final boolean e(g gVar) {
            f fVar = (f) gVar;
            p509z3.r rVar = this.f22017d;
            String str = rVar.f86915o;
            p509z3.r rVar2 = fVar.f22017d;
            if (Objects.equals(str, rVar2.f86915o)) {
                return Objects.equals(rVar.f86905d, rVar2.f86905d) && rVar.f86907f == rVar2.f86907f && this.f22009h == fVar.f22009h && this.f22008g == fVar.f22008g;
            }
            return false;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final int compareTo(f fVar) {
            AbstractC2495v abstractC2495vC = AbstractC2495v.f22895a.c(this.f22007f, fVar.f22007f);
            Integer numValueOf = Integer.valueOf(this.f22010j);
            Integer numValueOf2 = Integer.valueOf(fVar.f22010j);
            Object obj = h0.f22792a;
            obj.getClass();
            p0 p0Var = p0.f22856a;
            AbstractC2495v abstractC2495vB = abstractC2495vC.b(numValueOf, numValueOf2, p0Var);
            int i10 = this.f22011k;
            AbstractC2495v abstractC2495vA = abstractC2495vB.a(i10, fVar.f22011k);
            int i11 = this.l;
            AbstractC2495v abstractC2495vC2 = abstractC2495vA.a(i11, fVar.l).b(Integer.valueOf(this.f22012x), Integer.valueOf(fVar.f22012x), p0Var).c(this.f22008g, fVar.f22008g);
            Boolean boolValueOf = Boolean.valueOf(this.f22009h);
            Boolean boolValueOf2 = Boolean.valueOf(fVar.f22009h);
            if (i10 != 0) {
                obj = p0Var;
            }
            AbstractC2495v abstractC2495vA2 = abstractC2495vC2.b(boolValueOf, boolValueOf2, obj).a(this.f22013y, fVar.f22013y);
            if (i11 == 0) {
                abstractC2495vA2 = abstractC2495vA2.d(this.f22005H, fVar.f22005H);
            }
            return abstractC2495vA2.e();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class g<T extends g<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f22014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final N f22015b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f22016c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p509z3.r f22017d;

        /* JADX INFO: compiled from: MusicApp */
        public interface a<T extends g<T>> {
            l0 a(int i10, N n10, int[] iArr);
        }

        public g(int i10, N n10, int i11) {
            this.f22014a = i10;
            this.f22015b = n10;
            this.f22016c = i11;
            this.f22017d = n10.f86553d[i11];
        }

        public abstract int a();

        public abstract boolean e(T t9);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends g<h> {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public final int f22018H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public final int f22019L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public final int f22020M;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public final boolean f22021Q;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public final int f22022T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public final boolean f22023U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public final int f22024V;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public final boolean f22025W;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public final boolean f22026X;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public final boolean f22027Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public final int f22028Z;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public final boolean f22029a0;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public final String f22030b0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f22031e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final d f22032f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f22033g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f22034h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f22035j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f22036k;
        public final int l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final int f22037x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final int f22038y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Code duplicated, block: B:112:0x015a  */
        /* JADX WARN: Code duplicated, block: B:25:0x004a  */
        /* JADX WARN: Code duplicated, block: B:45:0x0078  */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v14 */
        /* JADX WARN: Type inference failed for: r4v15 */
        /* JADX WARN: Type inference failed for: r4v18 */
        /* JADX WARN: Type inference failed for: r4v19 */
        /* JADX WARN: Type inference failed for: r4v22 */
        /* JADX WARN: Type inference failed for: r4v23 */
        /* JADX WARN: Type inference failed for: r4v26 */
        /* JADX WARN: Type inference failed for: r4v27 */
        /* JADX WARN: Type inference failed for: r4v30 */
        /* JADX WARN: Type inference failed for: r4v31 */
        /* JADX WARN: Type inference failed for: r4v32 */
        /* JADX WARN: Type inference failed for: r4v33 */
        /* JADX WARN: Type inference failed for: r4v34 */
        /* JADX WARN: Type inference failed for: r4v35 */
        /* JADX WARN: Type inference failed for: r4v36 */
        /* JADX WARN: Type inference failed for: r4v37 */
        /* JADX WARN: Type inference failed for: r4v38 */
        /* JADX WARN: Type inference failed for: r4v39, types: [int] */
        /* JADX WARN: Type inference failed for: r4v51 */
        /* JADX WARN: Type inference failed for: r7v1 */
        /* JADX WARN: Type inference failed for: r7v2, types: [int] */
        /* JADX WARN: Type inference failed for: r7v3 */
        /* JADX WARN: Type inference failed for: r7v4 */
        public h(int i10, N n10, int i11, d dVar, int i12, String str, int i13, boolean z10) {
            boolean z11;
            boolean z12;
            int i14;
            int iN;
            boolean z13;
            ?? r10;
            ?? r11;
            boolean z14;
            boolean z15;
            String strC;
            int i15;
            p509z3.r rVar;
            int i16;
            int i17;
            int i18;
            p509z3.r rVar2;
            int i19;
            int i20;
            int i21;
            super(i10, n10, i11);
            boolean z16 = true;
            this.f22032f = dVar;
            int i22 = dVar.f21990x0 ? 24 : 16;
            this.f22023U = false;
            if (!z10 || (((i19 = (rVar2 = this.f22017d).f86922v) != -1 && i19 > dVar.f86607a) || ((i20 = rVar2.w) != -1 && i20 > dVar.f86608b))) {
                z11 = false;
            } else {
                float f10 = rVar2.f86925z;
                if ((f10 == -1.0f || f10 <= dVar.f86609c) && ((i21 = rVar2.f86911j) == -1 || i21 <= dVar.f86610d)) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            this.f22031e = z11;
            if (!z10 || (((i16 = (rVar = this.f22017d).f86922v) != -1 && i16 < dVar.f86611e) || ((i17 = rVar.w) != -1 && i17 < dVar.f86612f))) {
                z12 = false;
            } else {
                float f11 = rVar.f86925z;
                if ((f11 == -1.0f || f11 >= dVar.f86613g) && ((i18 = rVar.f86911j) == -1 || i18 >= dVar.f86614h)) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
            this.f22033g = z12;
            this.f22034h = androidx.media3.exoplayer.k.c(i12, false);
            p509z3.r rVar3 = this.f22017d;
            float f12 = rVar3.f86925z;
            this.f22035j = f12 != -1.0f && f12 >= 10.0f;
            this.f22036k = rVar3.f86911j;
            int i23 = rVar3.f86922v;
            this.l = (i23 == -1 || (i15 = rVar3.w) == -1) ? -1 : i23 * i15;
            int i24 = 0;
            while (true) {
                l0 l0Var = dVar.f86620o;
                int i25 = l0Var.f22822d;
                i14 = Log.LOG_LEVEL_OFF;
                if (i24 >= i25) {
                    iN = 0;
                    i24 = Integer.MAX_VALUE;
                    break;
                } else {
                    iN = n.n(this.f22017d, (String) l0Var.get(i24), false);
                    if (iN > 0) {
                        break;
                    } else {
                        i24++;
                    }
                }
            }
            this.f22038y = i24;
            this.f22018H = iN;
            int i26 = this.f22017d.f86907f;
            j0<Integer> j0Var = n.f21931k;
            int i27 = dVar.f86621p;
            this.f22019L = (i26 == 0 || i26 != i27) ? Integer.bitCount(i26 & i27) : Integer.MAX_VALUE;
            int i28 = this.f22017d.f86907f;
            this.f22021Q = i28 == 0 || (i28 & 1) != 0;
            this.f22022T = n.n(this.f22017d, str, n.p(str) == null);
            p509z3.r rVar4 = this.f22017d;
            String str2 = rVar4.f86915o;
            int i29 = i12 & BR.showDescription;
            if (i29 == 256 && (strC = y.c(rVar4)) != null) {
                str2 = strC;
            }
            int i30 = 0;
            while (true) {
                l0 l0Var2 = dVar.f86618m;
                z13 = z16;
                if (i30 >= l0Var2.f22822d) {
                    break;
                }
                if (str2 != null && str2.equals(l0Var2.get(i30))) {
                    i14 = i30;
                    break;
                } else {
                    i30++;
                    z16 = z13;
                }
            }
            this.f22037x = i14;
            this.f22020M = n.h(this.f22017d, dVar.f86619n);
            this.f22025W = (i29 == 128 || i29 == 256) ? z13 : false;
            boolean z17 = i29 == 128 ? z13 : false;
            this.f22026X = z17;
            this.f22027Y = (i12 & 64) == 64 ? z13 : false;
            this.f22030b0 = str2;
            if (str2 != null) {
                switch (str2.hashCode()) {
                    case -1851077871:
                        r10 = str2.equals(MimeTypes.VIDEO_DOLBY_VISION) ? 0 : -1;
                        break;
                    case -1662735862:
                        r10 = str2.equals(MimeTypes.VIDEO_AV1) ? z13 : -1;
                        break;
                    case -1662541442:
                        r10 = str2.equals(MimeTypes.VIDEO_H265) ? 2 : -1;
                        break;
                    case 1331836730:
                        r10 = str2.equals(MimeTypes.VIDEO_H264) ? 3 : -1;
                        break;
                    case 1599127257:
                        r10 = str2.equals(MimeTypes.VIDEO_VP9) ? 4 : -1;
                        break;
                    default:
                        r10 = -1;
                        break;
                }
                switch (r10) {
                    case 0:
                        r11 = 5;
                        break;
                    case 1:
                        r11 = 4;
                        break;
                    case 2:
                        r11 = 3;
                        break;
                    case 3:
                        r11 = z13;
                        break;
                    case 4:
                        r11 = 2;
                        break;
                    default:
                        r11 = 0;
                        break;
                }
            } else {
                r11 = 0;
            }
            this.f22028Z = r11;
            if (z17) {
                C7049l c7049l = this.f22017d.f86883E;
                if (c7049l != null) {
                    int i31 = c7049l.f86779c;
                    z14 = (i31 == 7 || i31 == 6) ? z13 : z14;
                } else {
                    C7049l c7049l2 = C7049l.f86771h;
                }
                z14 = false;
            } else {
                z14 = false;
            }
            this.f22029a0 = z14;
            if ((i27 & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                p509z3.r[] rVarArr = n10.f86553d;
                if ((rVarArr[i11].f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0) {
                    for (int i32 = 0; i32 < n10.f86550a; i32++) {
                        if ((rVarArr[i32].f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                            this.f22024V = 0;
                            return;
                        }
                    }
                }
            }
            d dVar2 = this.f22032f;
            this.f22024V = (androidx.media3.exoplayer.k.c(i12, dVar2.f21985B0) && ((z15 = this.f22031e) || dVar2.f21989w0)) ? (!androidx.media3.exoplayer.k.c(i12, false) || !this.f22033g || !z15 || this.f22017d.f86911j == -1 || dVar2.f86604G || dVar2.f86603F || (i12 & i22) == 0) ? z13 : 2 : 0;
        }

        public static int g(h hVar, h hVar2) {
            AbstractC2495v abstractC2495vC = AbstractC2495v.f22895a.c(hVar.f22034h, hVar2.f22034h);
            Integer numValueOf = Integer.valueOf(hVar.f22038y);
            Integer numValueOf2 = Integer.valueOf(hVar2.f22038y);
            h0.f22792a.getClass();
            p0 p0Var = p0.f22856a;
            return abstractC2495vC.b(numValueOf, numValueOf2, p0Var).a(hVar.f22018H, hVar2.f22018H).a(hVar.f22019L, hVar2.f22019L).b(Integer.valueOf(hVar.f22020M), Integer.valueOf(hVar2.f22020M), p0Var).c(hVar.f22021Q, hVar2.f22021Q).a(hVar.f22022T, hVar2.f22022T).c(hVar.f22035j, hVar2.f22035j).c(hVar.f22031e, hVar2.f22031e).c(hVar.f22033g, hVar2.f22033g).b(Integer.valueOf(hVar.f22037x), Integer.valueOf(hVar2.f22037x), p0Var).c(hVar.f22025W, hVar2.f22025W).c(hVar.f22027Y, hVar2.f22027Y).e();
        }

        @Override // U3.n.g
        public final int a() {
            return this.f22024V;
        }

        @Override // U3.n.g
        public final boolean e(g gVar) {
            h hVar = (h) gVar;
            if (!this.f22023U && !Objects.equals(this.f22030b0, hVar.f22030b0)) {
                return false;
            }
            this.f22032f.getClass();
            return this.f22025W == hVar.f22025W && this.f22027Y == hVar.f22027Y && Objects.equals(this.f22017d.f86895Q, hVar.f22017d.f86895Q);
        }
    }

    public n(Context context) {
        U3.a.b bVar = new U3.a.b();
        d dVar = d.f21964F0;
        this.f21932c = new Object();
        this.f21933d = context != null ? context.getApplicationContext() : null;
        this.f21934e = bVar;
        if (dVar != null) {
            this.f21935f = dVar;
        } else {
            dVar.getClass();
            d.a aVar = new d.a(dVar);
            aVar.d(dVar);
            this.f21935f = new d(aVar);
        }
        this.f21938i = C7043f.f86736i;
        if (this.f21935f.f21984A0 && context == null) {
            C1005x.g("Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int h(p509z3.r rVar, l0 l0Var) {
        for (int i10 = 0; i10 < l0Var.f22822d; i10++) {
            for (int i11 = 0; i11 < rVar.f86904c.size(); i11++) {
                if (((C7058v) rVar.f86904c.get(i11)).f86982b.equals(l0Var.get(i10))) {
                    return i10;
                }
            }
        }
        return Log.LOG_LEVEL_OFF;
    }

    public static void i(t.a aVar, d dVar, q.a[] aVarArr) {
        for (int i10 = 0; i10 < aVar.f22043a; i10++) {
            T t9 = aVar.f22045c[i10];
            Map<T, e> map = dVar.f21987D0.get(i10);
            if (map != null && map.containsKey(t9)) {
                Map<T, e> map2 = dVar.f21987D0.get(i10);
                if ((map2 != null ? map2.get(t9) : null) != null) {
                    throw null;
                }
                aVarArr[i10] = null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    public static void j(t.a aVar, d dVar, q.a[] aVarArr) {
        for (int i10 = 0; i10 < aVar.f22043a; i10++) {
            int i11 = aVar.f22044b[i10];
            if (dVar.f21988E0.get(i10)) {
                aVarArr[i10] = null;
            } else {
                if (dVar.f86606I.contains(Integer.valueOf(i11))) {
                    aVarArr[i10] = null;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    public static void k(t.a aVar, d dVar, q.a[] aVarArr) {
        T[] tArr;
        int i10;
        q.a aVar2;
        HashMap map = new HashMap();
        int i11 = 0;
        while (true) {
            tArr = aVar.f22045c;
            i10 = aVar.f22043a;
            if (i11 >= i10) {
                break;
            }
            l(tArr[i11], dVar, map);
            i11++;
        }
        l(aVar.f22048f, dVar, map);
        for (int i12 = 0; i12 < i10; i12++) {
            O o10 = (O) map.get(Integer.valueOf(aVar.f22044b[i12]));
            if (o10 != null) {
                E<Integer> e10 = o10.f86558b;
                if (e10.isEmpty()) {
                    aVar2 = null;
                } else {
                    T t9 = tArr[i12];
                    N n10 = o10.f86557a;
                    if (t9.b(n10) != -1) {
                        aVar2 = new q.a(n10, Yf.b.n1(e10));
                    } else {
                        aVar2 = null;
                    }
                }
                aVarArr[i12] = aVar2;
            }
        }
    }

    public static void l(T t9, d dVar, HashMap map) {
        for (int i10 = 0; i10 < t9.f16696a; i10++) {
            O o10 = dVar.f86605H.get(t9.a(i10));
            if (o10 != null) {
                N n10 = o10.f86557a;
                O o11 = (O) map.get(Integer.valueOf(n10.f86552c));
                if (o11 == null || (o11.f86558b.isEmpty() && !o10.f86558b.isEmpty())) {
                    map.put(Integer.valueOf(n10.f86552c), o10);
                }
            }
        }
    }

    public static Pair<q.a, Integer> m(q.a[] aVarArr, int i10) {
        for (int i11 = 0; i11 < aVarArr.length; i11++) {
            q.a aVar = aVarArr[i11];
            if (aVar != null && aVar.f22040a.f86552c == i10) {
                return Pair.create(aVar, Integer.valueOf(i11));
            }
        }
        return null;
    }

    public static int n(p509z3.r rVar, String str, boolean z10) {
        if (!TextUtils.isEmpty(str) && str.equals(rVar.f86905d)) {
            return 4;
        }
        String strP = p(str);
        String strP2 = p(rVar.f86905d);
        if (strP2 == null || strP == null) {
            return (z10 && strP2 == null) ? 1 : 0;
        }
        if (strP2.startsWith(strP) || strP.startsWith(strP2)) {
            return 3;
        }
        int i10 = d0.f1720a;
        return strP2.split("-", 2)[0].equals(strP.split("-", 2)[0]) ? 2 : 0;
    }

    public static String p(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, C.LANGUAGE_UNDETERMINED)) {
            return null;
        }
        return str;
    }

    public static boolean q(d dVar, int i10, p509z3.r rVar) {
        if ((i10 & 3584) == 0) {
            return false;
        }
        P.a aVar = dVar.w;
        if (aVar.f86637c && (i10 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 0) {
            return false;
        }
        if (aVar.f86636b) {
            boolean z10 = (rVar.f86888J == 0 && rVar.f86889K == 0) ? false : true;
            boolean z11 = (i10 & 1024) != 0;
            if (z10 && !z11) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    public static q.a r(T t9, int[][] iArr, d dVar) throws C1290k {
        if (dVar.w.f86635a != 2) {
            int i10 = 0;
            N n10 = null;
            c cVar = null;
            for (int i11 = 0; i11 < t9.f16696a; i11++) {
                N nA = t9.a(i11);
                int[] iArr2 = iArr[i11];
                for (int i12 = 0; i12 < nA.f86550a; i12++) {
                    if (androidx.media3.exoplayer.k.c(iArr2[i12], dVar.f21985B0)) {
                        c cVar2 = new c(nA.f86553d[i12], iArr2[i12]);
                        if (cVar != null) {
                            if (AbstractC2495v.f22895a.c(cVar2.f21963b, cVar.f21963b).c(cVar2.f21962a, cVar.f21962a).e() > 0) {
                                n10 = nA;
                                i10 = i12;
                                cVar = cVar2;
                            }
                        } else {
                            n10 = nA;
                            i10 = i12;
                            cVar = cVar2;
                        }
                    }
                }
            }
            if (n10 != null) {
                return new q.a(n10, new int[]{i10});
            }
        }
        return null;
    }

    public static Pair s(int i10, t.a aVar, int[][][] iArr, g.a aVar2, Comparator comparator) {
        RandomAccess randomAccessE;
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < aVar.f22043a; i11++) {
            if (i10 == aVar.f22044b[i11]) {
                T t9 = aVar.f22045c[i11];
                for (int i12 = 0; i12 < t9.f16696a; i12++) {
                    N nA = t9.a(i12);
                    l0 l0VarA = aVar2.a(i11, nA, iArr[i11][i12]);
                    int i13 = nA.f86550a;
                    boolean[] zArr = new boolean[i13];
                    for (int i14 = 0; i14 < i13; i14++) {
                        g gVar = (g) l0VarA.get(i14);
                        int iA = gVar.a();
                        if (!zArr[i14] && iA != 0) {
                            boolean z10 = true;
                            if (iA == 1) {
                                randomAccessE = E.E(gVar);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(gVar);
                                int i15 = i14 + 1;
                                while (i15 < i13) {
                                    boolean z11 = z10;
                                    g gVar2 = (g) l0VarA.get(i15);
                                    if (gVar2.a() == 2 && gVar.e(gVar2)) {
                                        arrayList2.add(gVar2);
                                        zArr[i15] = z11;
                                    }
                                    i15++;
                                    z10 = z11;
                                }
                                randomAccessE = arrayList2;
                            }
                            arrayList.add(randomAccessE);
                        }
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i16 = 0; i16 < list.size(); i16++) {
            iArr2[i16] = ((g) list.get(i16)).f22016c;
        }
        g gVar3 = (g) list.get(0);
        return Pair.create(new q.a(gVar3.f22015b, iArr2), Integer.valueOf(gVar3.f22014a));
    }

    @Override // U3.v
    public final P a() {
        d dVar;
        synchronized (this.f21932c) {
            dVar = this.f21935f;
        }
        return dVar;
    }

    @Override // U3.v
    public final void d() {
        W3.j jVar;
        W3.j.a aVar;
        Handler handler;
        synchronized (this.f21932c) {
            try {
                Thread thread = this.f21936g;
                if (thread != null) {
                    F3.m.x("DefaultTrackSelector is accessed on the wrong thread.", thread == Thread.currentThread());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (Build.VERSION.SDK_INT >= 32 && (jVar = this.f21937h) != null) {
            Spatializer spatializer = jVar.f24737a;
            if (spatializer != null && (aVar = jVar.f24740d) != null && (handler = jVar.f24739c) != null) {
                spatializer.removeOnSpatializerStateChangedListener(aVar);
                handler.removeCallbacksAndMessages(null);
            }
            this.f21937h = null;
        }
        super.d();
    }

    @Override // U3.v
    public final void f(C7043f c7043f) {
        if (this.f21938i.equals(c7043f)) {
            return;
        }
        this.f21938i = c7043f;
        o();
    }

    @Override // U3.v
    public final void g(P p8) {
        d dVar;
        if (p8 instanceof d) {
            t((d) p8);
        }
        synchronized (this.f21932c) {
            dVar = this.f21935f;
        }
        d.a aVar = new d.a(dVar);
        aVar.d(p8);
        t(new d(aVar));
    }

    public final void o() {
        boolean z10;
        androidx.media3.exoplayer.d dVar;
        W3.j jVar;
        synchronized (this.f21932c) {
            try {
                z10 = this.f21935f.f21984A0 && Build.VERSION.SDK_INT >= 32 && (jVar = this.f21937h) != null && jVar.f24738b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!z10 || (dVar = this.f22049a) == null) {
            return;
        }
        dVar.f31798h.sendEmptyMessage(10);
    }

    public final void t(d dVar) {
        boolean zEquals;
        synchronized (this.f21932c) {
            zEquals = this.f21935f.equals(dVar);
            this.f21935f = dVar;
        }
        if (zEquals) {
            return;
        }
        if (dVar.f21984A0 && this.f21933d == null) {
            C1005x.g("Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        androidx.media3.exoplayer.d dVar2 = this.f22049a;
        if (dVar2 != null) {
            dVar2.f31798h.sendEmptyMessage(10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends P {

        /* JADX INFO: renamed from: F0, reason: collision with root package name */
        public static final d f21964F0 = new d(new a());

        /* JADX INFO: renamed from: G0, reason: collision with root package name */
        public static final String f21965G0;

        /* JADX INFO: renamed from: H0, reason: collision with root package name */
        public static final String f21966H0;

        /* JADX INFO: renamed from: I0, reason: collision with root package name */
        public static final String f21967I0;

        /* JADX INFO: renamed from: J0, reason: collision with root package name */
        public static final String f21968J0;

        /* JADX INFO: renamed from: K0, reason: collision with root package name */
        public static final String f21969K0;

        /* JADX INFO: renamed from: L0, reason: collision with root package name */
        public static final String f21970L0;

        /* JADX INFO: renamed from: M0, reason: collision with root package name */
        public static final String f21971M0;

        /* JADX INFO: renamed from: N0, reason: collision with root package name */
        public static final String f21972N0;

        /* JADX INFO: renamed from: O0, reason: collision with root package name */
        public static final String f21973O0;

        /* JADX INFO: renamed from: P0, reason: collision with root package name */
        public static final String f21974P0;

        /* JADX INFO: renamed from: Q0, reason: collision with root package name */
        public static final String f21975Q0;

        /* JADX INFO: renamed from: R0, reason: collision with root package name */
        public static final String f21976R0;

        /* JADX INFO: renamed from: S0, reason: collision with root package name */
        public static final String f21977S0;

        /* JADX INFO: renamed from: T0, reason: collision with root package name */
        public static final String f21978T0;

        /* JADX INFO: renamed from: U0, reason: collision with root package name */
        public static final String f21979U0;

        /* JADX INFO: renamed from: V0, reason: collision with root package name */
        public static final String f21980V0;

        /* JADX INFO: renamed from: W0, reason: collision with root package name */
        public static final String f21981W0;

        /* JADX INFO: renamed from: X0, reason: collision with root package name */
        public static final String f21982X0;

        /* JADX INFO: renamed from: Y0, reason: collision with root package name */
        public static final String f21983Y0;

        /* JADX INFO: renamed from: A0, reason: collision with root package name */
        public final boolean f21984A0;

        /* JADX INFO: renamed from: B0, reason: collision with root package name */
        public final boolean f21985B0;

        /* JADX INFO: renamed from: C0, reason: collision with root package name */
        public final boolean f21986C0;

        /* JADX INFO: renamed from: D0, reason: collision with root package name */
        public final SparseArray<Map<T, e>> f21987D0;

        /* JADX INFO: renamed from: E0, reason: collision with root package name */
        public final SparseBooleanArray f21988E0;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        public final boolean f21989w0;

        /* JADX INFO: renamed from: x0, reason: collision with root package name */
        public final boolean f21990x0;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        public final boolean f21991y0;

        /* JADX INFO: renamed from: z0, reason: collision with root package name */
        public final boolean f21992z0;

        static {
            int i10 = d0.f1720a;
            f21965G0 = Integer.toString(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, 36);
            f21966H0 = Integer.toString(1001, 36);
            f21967I0 = Integer.toString(1002, 36);
            f21968J0 = Integer.toString(1003, 36);
            f21969K0 = Integer.toString(1004, 36);
            f21970L0 = Integer.toString(1005, 36);
            f21971M0 = Integer.toString(1006, 36);
            f21972N0 = Integer.toString(1007, 36);
            f21973O0 = Integer.toString(1008, 36);
            f21974P0 = Integer.toString(1009, 36);
            f21975Q0 = Integer.toString(1010, 36);
            f21976R0 = Integer.toString(1011, 36);
            f21977S0 = Integer.toString(1012, 36);
            f21978T0 = Integer.toString(1013, 36);
            f21979U0 = Integer.toString(1014, 36);
            f21980V0 = Integer.toString(1015, 36);
            f21981W0 = Integer.toString(1016, 36);
            f21982X0 = Integer.toString(1017, 36);
            f21983Y0 = Integer.toString(1018, 36);
        }

        public d(a aVar) {
            super(aVar);
            this.f21989w0 = aVar.f21993J;
            this.f21990x0 = aVar.f21994K;
            this.f21991y0 = aVar.f21995L;
            this.f21992z0 = aVar.f21996M;
            this.f21984A0 = aVar.f21997N;
            this.f21985B0 = aVar.f21998O;
            this.f21986C0 = aVar.f21999P;
            this.f21987D0 = aVar.f22000Q;
            this.f21988E0 = aVar.f22001R;
        }

        @Override // p509z3.P
        public final P.b a() {
            return new a(this);
        }

        @Override // p509z3.P
        public final Bundle c() {
            Bundle bundleC = super.c();
            bundleC.putBoolean(f21965G0, this.f21989w0);
            bundleC.putBoolean(f21966H0, false);
            bundleC.putBoolean(f21967I0, this.f21990x0);
            bundleC.putBoolean(f21979U0, false);
            bundleC.putBoolean(f21968J0, this.f21991y0);
            bundleC.putBoolean(f21969K0, false);
            bundleC.putBoolean(f21970L0, false);
            bundleC.putBoolean(f21971M0, false);
            bundleC.putBoolean(f21980V0, false);
            bundleC.putBoolean(f21983Y0, this.f21992z0);
            bundleC.putBoolean(f21981W0, this.f21984A0);
            bundleC.putBoolean(f21972N0, this.f21985B0);
            bundleC.putBoolean(f21973O0, false);
            bundleC.putBoolean(f21974P0, this.f21986C0);
            bundleC.putBoolean(f21982X0, false);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray = new SparseArray();
            int i10 = 0;
            while (true) {
                SparseArray<Map<T, e>> sparseArray2 = this.f21987D0;
                if (i10 >= sparseArray2.size()) {
                    break;
                }
                int iKeyAt = sparseArray2.keyAt(i10);
                for (Map.Entry<T, e> entry : sparseArray2.valueAt(i10).entrySet()) {
                    e value = entry.getValue();
                    if (value != null) {
                        sparseArray.put(arrayList2.size(), value);
                    }
                    arrayList2.add(entry.getKey());
                    arrayList.add(Integer.valueOf(iKeyAt));
                }
                bundleC.putIntArray(f21975Q0, Yf.b.n1(arrayList));
                bundleC.putParcelableArrayList(f21976R0, C0990h.b(arrayList2, new C1350m(2)));
                SparseArray<? extends Parcelable> sparseArray3 = new SparseArray<>(sparseArray.size());
                for (int i11 = 0; i11 < sparseArray.size(); i11++) {
                    int iKeyAt2 = sparseArray.keyAt(i11);
                    ((e) sparseArray.valueAt(i11)).getClass();
                    Bundle bundle = new Bundle();
                    bundle.putInt(e.f22002a, 0);
                    bundle.putIntArray(e.f22003b, null);
                    bundle.putInt(e.f22004c, 0);
                    sparseArray3.put(iKeyAt2, bundle);
                }
                bundleC.putSparseParcelableArray(f21977S0, sparseArray3);
                i10++;
            }
            SparseBooleanArray sparseBooleanArray = this.f21988E0;
            int[] iArr = new int[sparseBooleanArray.size()];
            for (int i12 = 0; i12 < sparseBooleanArray.size(); i12++) {
                iArr[i12] = sparseBooleanArray.keyAt(i12);
            }
            bundleC.putIntArray(f21978T0, iArr);
            return bundleC;
        }

        @Override // p509z3.P
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (super.equals(dVar) && this.f21989w0 == dVar.f21989w0 && this.f21990x0 == dVar.f21990x0 && this.f21991y0 == dVar.f21991y0 && this.f21992z0 == dVar.f21992z0 && this.f21984A0 == dVar.f21984A0 && this.f21985B0 == dVar.f21985B0 && this.f21986C0 == dVar.f21986C0) {
                    SparseBooleanArray sparseBooleanArray = this.f21988E0;
                    int size = sparseBooleanArray.size();
                    SparseBooleanArray sparseBooleanArray2 = dVar.f21988E0;
                    if (sparseBooleanArray2.size() == size) {
                        for (int i10 = 0; i10 < size; i10++) {
                            if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i10)) >= 0) {
                            }
                        }
                        SparseArray<Map<T, e>> sparseArray = this.f21987D0;
                        int size2 = sparseArray.size();
                        SparseArray<Map<T, e>> sparseArray2 = dVar.f21987D0;
                        if (sparseArray2.size() == size2) {
                            for (int i11 = 0; i11 < size2; i11++) {
                                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i11));
                                if (iIndexOfKey >= 0) {
                                    Map<T, e> mapValueAt = sparseArray.valueAt(i11);
                                    Map<T, e> mapValueAt2 = sparseArray2.valueAt(iIndexOfKey);
                                    if (mapValueAt2.size() == mapValueAt.size()) {
                                        for (Map.Entry<T, e> entry : mapValueAt.entrySet()) {
                                            T key = entry.getKey();
                                            if (!mapValueAt2.containsKey(key) || !Objects.equals(entry.getValue(), mapValueAt2.get(key))) {
                                            }
                                        }
                                    }
                                }
                            }
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        @Override // p509z3.P
        public final int hashCode() {
            return (((((((((((((((super.hashCode() + 31) * 31) + (this.f21989w0 ? 1 : 0)) * 961) + (this.f21990x0 ? 1 : 0)) * 961) + (this.f21991y0 ? 1 : 0)) * 28629151) + (this.f21992z0 ? 1 : 0)) * 31) + (this.f21984A0 ? 1 : 0)) * 31) + (this.f21985B0 ? 1 : 0)) * 961) + (this.f21986C0 ? 1 : 0)) * 31;
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends P.b {

            /* JADX INFO: renamed from: J, reason: collision with root package name */
            public final boolean f21993J;

            /* JADX INFO: renamed from: K, reason: collision with root package name */
            public final boolean f21994K;

            /* JADX INFO: renamed from: L, reason: collision with root package name */
            public final boolean f21995L;

            /* JADX INFO: renamed from: M, reason: collision with root package name */
            public final boolean f21996M;

            /* JADX INFO: renamed from: N, reason: collision with root package name */
            public final boolean f21997N;

            /* JADX INFO: renamed from: O, reason: collision with root package name */
            public final boolean f21998O;

            /* JADX INFO: renamed from: P, reason: collision with root package name */
            public final boolean f21999P;

            /* JADX INFO: renamed from: Q, reason: collision with root package name */
            public final SparseArray<Map<T, e>> f22000Q;

            /* JADX INFO: renamed from: R, reason: collision with root package name */
            public final SparseBooleanArray f22001R;

            public a(d dVar) {
                d(dVar);
                this.f21993J = dVar.f21989w0;
                this.f21994K = dVar.f21990x0;
                this.f21995L = dVar.f21991y0;
                this.f21996M = dVar.f21992z0;
                this.f21997N = dVar.f21984A0;
                this.f21998O = dVar.f21985B0;
                this.f21999P = dVar.f21986C0;
                SparseArray<Map<T, e>> sparseArray = new SparseArray<>();
                int i10 = 0;
                while (true) {
                    SparseArray<Map<T, e>> sparseArray2 = dVar.f21987D0;
                    if (i10 >= sparseArray2.size()) {
                        this.f22000Q = sparseArray;
                        this.f22001R = dVar.f21988E0.clone();
                        return;
                    } else {
                        sparseArray.put(sparseArray2.keyAt(i10), new HashMap(sparseArray2.valueAt(i10)));
                        i10++;
                    }
                }
            }

            @Override // z3.P.b
            public final void a(O o10) {
                this.f86648H.put(o10.f86557a, o10);
            }

            @Override // z3.P.b
            public final P b() {
                return new d(this);
            }

            @Override // z3.P.b
            public final P.b c() {
                super.c();
                return this;
            }

            @Override // z3.P.b
            public final P.b f(Set set) {
                super.f(set);
                return this;
            }

            @Override // z3.P.b
            public final P.b g(int i10, int i11) {
                this.f86650a = i10;
                this.f86651b = i11;
                return this;
            }

            @Override // z3.P.b
            public final P.b h(int i10, boolean z10) {
                super.h(i10, z10);
                return this;
            }

            public a() {
                this.f22000Q = new SparseArray<>();
                this.f22001R = new SparseBooleanArray();
                this.f21993J = true;
                this.f21994K = true;
                this.f21995L = true;
                this.f21996M = true;
                this.f21997N = true;
                this.f21998O = true;
                this.f21999P = true;
            }
        }
    }

    @Override // U3.v
    public final androidx.media3.exoplayer.k.a b() {
        return this;
    }
}
