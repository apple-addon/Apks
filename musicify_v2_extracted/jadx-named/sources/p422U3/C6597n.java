package p422U3;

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
import androidx.media3.exoplayer.C9201d;
import androidx.media3.exoplayer.InterfaceC9235k;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C16311C;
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
import p047C3.C0519d0;
import p047C3.C0526h;
import p047C3.C0550x;
import p112F3.C1255m;
import p174I3.C2226k;
import p195J3.C2511m;
import p297O3.C4342y;
import p360R3.C4975T;
import p434Uf.AbstractC6765E;
import p434Uf.AbstractC6805j0;
import p434Uf.AbstractC6828v;
import p434Uf.C6801h0;
import p434Uf.C6809l0;
import p434Uf.C6817p0;
import p434Uf.C6826u;
import p461W3.C7407j;
import p512Yf.C7992b;
import p987z3.C25713N;
import p987z3.C25714O;
import p987z3.C25715P;
import p987z3.C25727f;
import p987z3.C25733l;
import p987z3.C25739r;
import p987z3.C25743v;

/* JADX INFO: renamed from: U3.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6597n extends AbstractC6603t implements InterfaceC9235k.a {

    /* JADX INFO: renamed from: k */
    public static final AbstractC6805j0<Integer> f22211k = new C6826u(new C6587d());

    /* JADX INFO: renamed from: c */
    public final Object f22212c;

    /* JADX INFO: renamed from: d */
    public final Context f22213d;

    /* JADX INFO: renamed from: e */
    public final C6584a.b f22214e;

    /* JADX INFO: renamed from: f */
    public d f22215f;

    /* JADX INFO: renamed from: g */
    public Thread f22216g;

    /* JADX INFO: renamed from: h */
    public C7407j f22217h;

    /* JADX INFO: renamed from: i */
    public C25727f f22218i;

    /* JADX INFO: renamed from: j */
    public Boolean f22219j;

    /* JADX INFO: renamed from: U3.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends g<a> implements Comparable<a> {

        /* JADX INFO: renamed from: H */
        public final boolean f22220H;

        /* JADX INFO: renamed from: L */
        public final boolean f22221L;

        /* JADX INFO: renamed from: M */
        public final int f22222M;

        /* JADX INFO: renamed from: Q */
        public final int f22223Q;

        /* JADX INFO: renamed from: T */
        public final boolean f22224T;

        /* JADX INFO: renamed from: U */
        public final int f22225U;

        /* JADX INFO: renamed from: V */
        public final int f22226V;

        /* JADX INFO: renamed from: W */
        public final int f22227W;

        /* JADX INFO: renamed from: X */
        public final int f22228X;

        /* JADX INFO: renamed from: Y */
        public final boolean f22229Y;

        /* JADX INFO: renamed from: Z */
        public final boolean f22230Z;

        /* JADX INFO: renamed from: a0 */
        public final boolean f22231a0;

        /* JADX INFO: renamed from: e */
        public final int f22232e;

        /* JADX INFO: renamed from: f */
        public final boolean f22233f;

        /* JADX INFO: renamed from: g */
        public final String f22234g;

        /* JADX INFO: renamed from: h */
        public final d f22235h;

        /* JADX INFO: renamed from: j */
        public final boolean f22236j;

        /* JADX INFO: renamed from: k */
        public final int f22237k;

        /* JADX INFO: renamed from: l */
        public final int f22238l;

        /* JADX INFO: renamed from: x */
        public final int f22239x;

        /* JADX INFO: renamed from: y */
        public final int f22240y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Code duplicated, block: B:49:0x00ae  */
        /* JADX WARN: Code duplicated, block: B:93:0x0148  */
        public a(int i10, C25713N c25713n, int i11, d dVar, int i12, boolean z10, C6588e c6588e, int i13) {
            int i14;
            int iM8929n;
            boolean z11;
            int iM8929n2;
            boolean z12;
            super(i10, c25713n, i11);
            int i15 = 2;
            this.f22235h = dVar;
            int i16 = dVar.f22273z0 ? 24 : 16;
            this.f22220H = false;
            this.f22234g = C6597n.m8930p(this.f22299d.f88836d);
            this.f22236j = InterfaceC9235k.m13039c(i12, false);
            int i17 = 0;
            while (true) {
                C6809l0 c6809l0 = dVar.f88545q;
                int i18 = c6809l0.f23114d;
                i14 = Log.LOG_LEVEL_OFF;
                if (i17 >= i18) {
                    iM8929n = 0;
                    i17 = Integer.MAX_VALUE;
                    break;
                } else {
                    iM8929n = C6597n.m8929n(this.f22299d, (String) c6809l0.get(i17), false);
                    if (iM8929n > 0) {
                        break;
                    } else {
                        i17++;
                    }
                }
            }
            this.f22238l = i17;
            this.f22237k = iM8929n;
            int i19 = this.f22299d.f88838f;
            int i20 = dVar.f88547s;
            this.f22239x = (i19 == 0 || i19 != i20) ? Integer.bitCount(i19 & i20) : Integer.MAX_VALUE;
            this.f22240y = C6597n.m8923h(this.f22299d, dVar.f88546r);
            C25739r c25739r = this.f22299d;
            int i21 = c25739r.f88838f;
            this.f22221L = i21 == 0 || (i21 & 1) != 0;
            this.f22224T = (c25739r.f88837e & 1) != 0;
            String str = c25739r.f88847o;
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
            this.f22231a0 = z11;
            int i22 = c25739r.f88816G;
            this.f22225U = i22;
            this.f22226V = c25739r.f88817H;
            int i23 = c25739r.f88842j;
            this.f22227W = i23;
            this.f22233f = (i23 == -1 || i23 <= dVar.f88549u) && (i22 == -1 || i22 <= dVar.f88548t) && c6588e.apply(c25739r);
            String[] strArrSplit = Resources.getSystem().getConfiguration().getLocales().toLanguageTags().split(",", -1);
            for (int i24 = 0; i24 < strArrSplit.length; i24++) {
                strArrSplit[i24] = C0519d0.m970O(strArrSplit[i24]);
            }
            int i25 = 0;
            while (true) {
                if (i25 < strArrSplit.length) {
                    iM8929n2 = C6597n.m8929n(this.f22299d, strArrSplit[i25], false);
                    if (iM8929n2 <= 0) {
                        i25++;
                    }
                } else {
                    iM8929n2 = 0;
                    i25 = Integer.MAX_VALUE;
                }
            }
            this.f22222M = i25;
            this.f22223Q = iM8929n2;
            int i26 = 0;
            while (true) {
                C6809l0 c6809l1 = dVar.f88550v;
                if (i26 < c6809l1.f23114d) {
                    String str2 = this.f22299d.f88847o;
                    if (str2 == null || !str2.equals(c6809l1.get(i26))) {
                        i26++;
                    } else {
                        i14 = i26;
                    }
                }
            }
            this.f22228X = i14;
            this.f22229Y = (i12 & C13449BR.showDescription) == 128;
            this.f22230Z = (i12 & 64) == 64;
            if ((dVar.f88544p & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                i15 = 0;
            } else {
                d dVar2 = this.f22235h;
                if (InterfaceC9235k.m13039c(i12, dVar2.f22266B0) && ((z12 = this.f22233f) || dVar2.f22272y0)) {
                    C25715P.a aVar = dVar2.f88551w;
                    int i27 = aVar.f88559a;
                    C25739r c25739r2 = this.f22299d;
                    if (i27 == 2 && !C6597n.m8931q(dVar2, i12, c25739r2)) {
                        i15 = 0;
                    } else if (!InterfaceC9235k.m13039c(i12, false) || !z12 || c25739r2.f88842j == -1 || dVar2.f88526G || dVar2.f88525F || ((!dVar2.f22267C0 && z10) || aVar.f88559a == 2 || (i16 & i12) == 0)) {
                        i15 = 1;
                    }
                } else {
                    i15 = 0;
                }
            }
            this.f22232e = i15;
        }

        @Override // p422U3.C6597n.g
        /* JADX INFO: renamed from: a */
        public final int mo8941a() {
            return this.f22232e;
        }

        @Override // p422U3.C6597n.g
        /* JADX INFO: renamed from: e */
        public final boolean mo8942e(g gVar) {
            int i10;
            String str;
            a aVar = (a) gVar;
            this.f22235h.getClass();
            C25739r c25739r = this.f22299d;
            int i11 = c25739r.f88816G;
            if (i11 == -1) {
                return false;
            }
            C25739r c25739r2 = aVar.f22299d;
            if (i11 != c25739r2.f88816G) {
                return false;
            }
            if ((this.f22220H || ((str = c25739r.f88847o) != null && TextUtils.equals(str, c25739r2.f88847o))) && (i10 = c25739r.f88817H) != -1 && i10 == c25739r2.f88817H) {
                return this.f22229Y == aVar.f22229Y && this.f22230Z == aVar.f22230Z;
            }
            return false;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final int compareTo(a aVar) {
            boolean z10 = this.f22236j;
            boolean z11 = this.f22233f;
            Object objMo9188a = (z11 && z10) ? C6597n.f22211k : C6597n.f22211k.mo9188a();
            AbstractC6828v abstractC6828vMo9228c = AbstractC6828v.f23187a.mo9228c(z10, aVar.f22236j);
            Integer numValueOf = Integer.valueOf(this.f22238l);
            Integer numValueOf2 = Integer.valueOf(aVar.f22238l);
            C6801h0.f23084a.getClass();
            C6817p0 c6817p0 = C6817p0.f23148a;
            AbstractC6828v abstractC6828vMo9227b = abstractC6828vMo9228c.mo9227b(numValueOf, numValueOf2, c6817p0).mo9226a(this.f22237k, aVar.f22237k).mo9226a(this.f22239x, aVar.f22239x).mo9227b(Integer.valueOf(this.f22240y), Integer.valueOf(aVar.f22240y), c6817p0).mo9228c(this.f22224T, aVar.f22224T).mo9228c(this.f22221L, aVar.f22221L).mo9227b(Integer.valueOf(this.f22222M), Integer.valueOf(aVar.f22222M), c6817p0).mo9226a(this.f22223Q, aVar.f22223Q).mo9228c(z11, aVar.f22233f).mo9227b(Integer.valueOf(this.f22228X), Integer.valueOf(aVar.f22228X), c6817p0);
            boolean z12 = this.f22235h.f88525F;
            int i10 = this.f22227W;
            int i11 = aVar.f22227W;
            if (z12) {
                abstractC6828vMo9227b = abstractC6828vMo9227b.mo9227b(Integer.valueOf(i10), Integer.valueOf(i11), C6597n.f22211k.mo9188a());
            }
            AbstractC6828v abstractC6828vMo9227b2 = abstractC6828vMo9227b.mo9228c(this.f22229Y, aVar.f22229Y).mo9228c(this.f22230Z, aVar.f22230Z).mo9228c(this.f22231a0, aVar.f22231a0).mo9227b(Integer.valueOf(this.f22225U), Integer.valueOf(aVar.f22225U), objMo9188a).mo9227b(Integer.valueOf(this.f22226V), Integer.valueOf(aVar.f22226V), objMo9188a);
            if (Objects.equals(this.f22234g, aVar.f22234g)) {
                abstractC6828vMo9227b2 = abstractC6828vMo9227b2.mo9227b(Integer.valueOf(i10), Integer.valueOf(i11), objMo9188a);
            }
            return abstractC6828vMo9227b2.mo9230e();
        }
    }

    /* JADX INFO: renamed from: U3.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends g<b> implements Comparable<b> {

        /* JADX INFO: renamed from: e */
        public final int f22241e;

        /* JADX INFO: renamed from: f */
        public final int f22242f;

        public b(int i10, C25713N c25713n, int i11, d dVar, int i12) {
            int i13;
            super(i10, c25713n, i11);
            this.f22241e = InterfaceC9235k.m13039c(i12, dVar.f22266B0) ? 1 : 0;
            C25739r c25739r = this.f22299d;
            int i14 = c25739r.f88854v;
            int i15 = -1;
            if (i14 != -1 && (i13 = c25739r.f88855w) != -1) {
                i15 = i14 * i13;
            }
            this.f22242f = i15;
        }

        @Override // p422U3.C6597n.g
        /* JADX INFO: renamed from: a */
        public final int mo8941a() {
            return this.f22241e;
        }

        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            return Integer.compare(this.f22242f, bVar.f22242f);
        }

        @Override // p422U3.C6597n.g
        /* JADX INFO: renamed from: e */
        public final /* bridge */ /* synthetic */ boolean mo8942e(g gVar) {
            return false;
        }
    }

    /* JADX INFO: renamed from: U3.n$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Comparable<c> {

        /* JADX INFO: renamed from: a */
        public final boolean f22243a;

        /* JADX INFO: renamed from: b */
        public final boolean f22244b;

        public c(C25739r c25739r, int i10) {
            this.f22243a = (c25739r.f88837e & 1) != 0;
            this.f22244b = InterfaceC9235k.m13039c(i10, false);
        }

        @Override // java.lang.Comparable
        public final int compareTo(c cVar) {
            c cVar2 = cVar;
            return AbstractC6828v.f23187a.mo9228c(this.f22244b, cVar2.f22244b).mo9228c(this.f22243a, cVar2.f22243a).mo9230e();
        }
    }

    /* JADX INFO: renamed from: U3.n$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public static final String f22283a;

        /* JADX INFO: renamed from: b */
        public static final String f22284b;

        /* JADX INFO: renamed from: c */
        public static final String f22285c;

        static {
            int i10 = C0519d0.f1713a;
            f22283a = Integer.toString(0, 36);
            f22284b = Integer.toString(1, 36);
            f22285c = Integer.toString(2, 36);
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

    /* JADX INFO: renamed from: U3.n$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends g<f> implements Comparable<f> {

        /* JADX INFO: renamed from: H */
        public final boolean f22286H;

        /* JADX INFO: renamed from: e */
        public final int f22287e;

        /* JADX INFO: renamed from: f */
        public final boolean f22288f;

        /* JADX INFO: renamed from: g */
        public final boolean f22289g;

        /* JADX INFO: renamed from: h */
        public final boolean f22290h;

        /* JADX INFO: renamed from: j */
        public final int f22291j;

        /* JADX INFO: renamed from: k */
        public final int f22292k;

        /* JADX INFO: renamed from: l */
        public final int f22293l;

        /* JADX INFO: renamed from: x */
        public final int f22294x;

        /* JADX INFO: renamed from: y */
        public final int f22295y;

        public f(int i10, C25713N c25713n, int i11, d dVar, int i12, String str, String str2) {
            int iM8929n;
            super(i10, c25713n, i11);
            int i13 = 0;
            this.f22288f = InterfaceC9235k.m13039c(i12, false);
            int i14 = this.f22299d.f88837e & (~dVar.f88522C);
            boolean z10 = true;
            this.f22289g = (i14 & 1) != 0;
            this.f22290h = (i14 & 2) != 0;
            C6809l0 c6809l0 = dVar.f88553y;
            C6809l0 c6809l0M9119E = str2 != null ? AbstractC6765E.m9119E(str2) : c6809l0.isEmpty() ? AbstractC6765E.m9119E("") : c6809l0;
            int i15 = 0;
            while (true) {
                if (i15 >= c6809l0M9119E.f23114d) {
                    iM8929n = 0;
                    i15 = Integer.MAX_VALUE;
                    break;
                } else {
                    iM8929n = C6597n.m8929n(this.f22299d, (String) c6809l0M9119E.get(i15), dVar.f88523D);
                    if (iM8929n > 0) {
                        break;
                    } else {
                        i15++;
                    }
                }
            }
            this.f22291j = i15;
            this.f22292k = iM8929n;
            int i16 = str2 != null ? 1088 : dVar.f88520A;
            int i17 = this.f22299d.f88838f;
            AbstractC6805j0<Integer> abstractC6805j0 = C6597n.f22211k;
            int iBitCount = (i17 == 0 || i17 != i16) ? Integer.bitCount(i16 & i17) : Integer.MAX_VALUE;
            this.f22293l = iBitCount;
            C25739r c25739r = this.f22299d;
            this.f22286H = (c25739r.f88838f & 5184) != 0;
            int iM8923h = C6597n.m8923h(c25739r, dVar.f88554z);
            this.f22294x = iM8923h;
            int iM8929n2 = C6597n.m8929n(this.f22299d, str, C6597n.m8930p(str) == null);
            this.f22295y = iM8929n2;
            if (iM8929n <= 0 && ((!c6809l0.isEmpty() || iBitCount <= 0) && ((!c6809l0.isEmpty() || iM8923h == Integer.MAX_VALUE) && !this.f22289g && ((!this.f22290h || iM8929n2 <= 0) && !dVar.f88552x)))) {
                z10 = false;
            }
            if (InterfaceC9235k.m13039c(i12, dVar.f22266B0) && z10) {
                i13 = 2;
            }
            this.f22287e = i13;
        }

        @Override // p422U3.C6597n.g
        /* JADX INFO: renamed from: a */
        public final int mo8941a() {
            return this.f22287e;
        }

        @Override // p422U3.C6597n.g
        /* JADX INFO: renamed from: e */
        public final boolean mo8942e(g gVar) {
            f fVar = (f) gVar;
            C25739r c25739r = this.f22299d;
            String str = c25739r.f88847o;
            C25739r c25739r2 = fVar.f22299d;
            if (Objects.equals(str, c25739r2.f88847o)) {
                return Objects.equals(c25739r.f88836d, c25739r2.f88836d) && c25739r.f88838f == c25739r2.f88838f && this.f22290h == fVar.f22290h && this.f22289g == fVar.f22289g;
            }
            return false;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final int compareTo(f fVar) {
            AbstractC6828v abstractC6828vMo9228c = AbstractC6828v.f23187a.mo9228c(this.f22288f, fVar.f22288f);
            Integer numValueOf = Integer.valueOf(this.f22291j);
            Integer numValueOf2 = Integer.valueOf(fVar.f22291j);
            Object obj = C6801h0.f23084a;
            obj.getClass();
            C6817p0 c6817p0 = C6817p0.f23148a;
            AbstractC6828v abstractC6828vMo9227b = abstractC6828vMo9228c.mo9227b(numValueOf, numValueOf2, c6817p0);
            int i10 = this.f22292k;
            AbstractC6828v abstractC6828vMo9226a = abstractC6828vMo9227b.mo9226a(i10, fVar.f22292k);
            int i11 = this.f22293l;
            AbstractC6828v abstractC6828vMo9228c2 = abstractC6828vMo9226a.mo9226a(i11, fVar.f22293l).mo9227b(Integer.valueOf(this.f22294x), Integer.valueOf(fVar.f22294x), c6817p0).mo9228c(this.f22289g, fVar.f22289g);
            Boolean boolValueOf = Boolean.valueOf(this.f22290h);
            Boolean boolValueOf2 = Boolean.valueOf(fVar.f22290h);
            if (i10 != 0) {
                obj = c6817p0;
            }
            AbstractC6828v abstractC6828vMo9226a2 = abstractC6828vMo9228c2.mo9227b(boolValueOf, boolValueOf2, obj).mo9226a(this.f22295y, fVar.f22295y);
            if (i11 == 0) {
                abstractC6828vMo9226a2 = abstractC6828vMo9226a2.mo9229d(this.f22286H, fVar.f22286H);
            }
            return abstractC6828vMo9226a2.mo9230e();
        }
    }

    /* JADX INFO: renamed from: U3.n$g */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class g<T extends g<T>> {

        /* JADX INFO: renamed from: a */
        public final int f22296a;

        /* JADX INFO: renamed from: b */
        public final C25713N f22297b;

        /* JADX INFO: renamed from: c */
        public final int f22298c;

        /* JADX INFO: renamed from: d */
        public final C25739r f22299d;

        /* JADX INFO: renamed from: U3.n$g$a */
        /* JADX INFO: compiled from: MusicApp */
        public interface a<T extends g<T>> {
            /* JADX INFO: renamed from: a */
            C6809l0 mo2431a(int i10, C25713N c25713n, int[] iArr);
        }

        public g(int i10, C25713N c25713n, int i11) {
            this.f22296a = i10;
            this.f22297b = c25713n;
            this.f22298c = i11;
            this.f22299d = c25713n.f88475d[i11];
        }

        /* JADX INFO: renamed from: a */
        public abstract int mo8941a();

        /* JADX INFO: renamed from: e */
        public abstract boolean mo8942e(T t9);
    }

    /* JADX INFO: renamed from: U3.n$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends g<h> {

        /* JADX INFO: renamed from: H */
        public final int f22300H;

        /* JADX INFO: renamed from: L */
        public final int f22301L;

        /* JADX INFO: renamed from: M */
        public final int f22302M;

        /* JADX INFO: renamed from: Q */
        public final boolean f22303Q;

        /* JADX INFO: renamed from: T */
        public final int f22304T;

        /* JADX INFO: renamed from: U */
        public final boolean f22305U;

        /* JADX INFO: renamed from: V */
        public final int f22306V;

        /* JADX INFO: renamed from: W */
        public final boolean f22307W;

        /* JADX INFO: renamed from: X */
        public final boolean f22308X;

        /* JADX INFO: renamed from: Y */
        public final boolean f22309Y;

        /* JADX INFO: renamed from: Z */
        public final int f22310Z;

        /* JADX INFO: renamed from: a0 */
        public final boolean f22311a0;

        /* JADX INFO: renamed from: b0 */
        public final String f22312b0;

        /* JADX INFO: renamed from: e */
        public final boolean f22313e;

        /* JADX INFO: renamed from: f */
        public final d f22314f;

        /* JADX INFO: renamed from: g */
        public final boolean f22315g;

        /* JADX INFO: renamed from: h */
        public final boolean f22316h;

        /* JADX INFO: renamed from: j */
        public final boolean f22317j;

        /* JADX INFO: renamed from: k */
        public final int f22318k;

        /* JADX INFO: renamed from: l */
        public final int f22319l;

        /* JADX INFO: renamed from: x */
        public final int f22320x;

        /* JADX INFO: renamed from: y */
        public final int f22321y;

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
        public h(int i10, C25713N c25713n, int i11, d dVar, int i12, String str, int i13, boolean z10) {
            boolean z11;
            boolean z12;
            int i14;
            int iM8929n;
            boolean z13;
            ?? r10;
            ?? r11;
            boolean z14;
            boolean z15;
            String strM6647c;
            int i15;
            C25739r c25739r;
            int i16;
            int i17;
            int i18;
            C25739r c25739r2;
            int i19;
            int i20;
            int i21;
            super(i10, c25713n, i11);
            boolean z16 = true;
            this.f22314f = dVar;
            int i22 = dVar.f22271x0 ? 24 : 16;
            this.f22305U = false;
            if (!z10 || (((i19 = (c25739r2 = this.f22299d).f88854v) != -1 && i19 > dVar.f88529a) || ((i20 = c25739r2.f88855w) != -1 && i20 > dVar.f88530b))) {
                z11 = false;
            } else {
                float f10 = c25739r2.f88858z;
                if ((f10 == -1.0f || f10 <= dVar.f88531c) && ((i21 = c25739r2.f88842j) == -1 || i21 <= dVar.f88532d)) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            this.f22313e = z11;
            if (!z10 || (((i16 = (c25739r = this.f22299d).f88854v) != -1 && i16 < dVar.f88533e) || ((i17 = c25739r.f88855w) != -1 && i17 < dVar.f88534f))) {
                z12 = false;
            } else {
                float f11 = c25739r.f88858z;
                if ((f11 == -1.0f || f11 >= dVar.f88535g) && ((i18 = c25739r.f88842j) == -1 || i18 >= dVar.f88536h)) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
            this.f22315g = z12;
            this.f22316h = InterfaceC9235k.m13039c(i12, false);
            C25739r c25739r3 = this.f22299d;
            float f12 = c25739r3.f88858z;
            this.f22317j = f12 != -1.0f && f12 >= 10.0f;
            this.f22318k = c25739r3.f88842j;
            int i23 = c25739r3.f88854v;
            this.f22319l = (i23 == -1 || (i15 = c25739r3.f88855w) == -1) ? -1 : i23 * i15;
            int i24 = 0;
            while (true) {
                C6809l0 c6809l0 = dVar.f88543o;
                int i25 = c6809l0.f23114d;
                i14 = Log.LOG_LEVEL_OFF;
                if (i24 >= i25) {
                    iM8929n = 0;
                    i24 = Integer.MAX_VALUE;
                    break;
                } else {
                    iM8929n = C6597n.m8929n(this.f22299d, (String) c6809l0.get(i24), false);
                    if (iM8929n > 0) {
                        break;
                    } else {
                        i24++;
                    }
                }
            }
            this.f22321y = i24;
            this.f22300H = iM8929n;
            int i26 = this.f22299d.f88838f;
            AbstractC6805j0<Integer> abstractC6805j0 = C6597n.f22211k;
            int i27 = dVar.f88544p;
            this.f22301L = (i26 == 0 || i26 != i27) ? Integer.bitCount(i26 & i27) : Integer.MAX_VALUE;
            int i28 = this.f22299d.f88838f;
            this.f22303Q = i28 == 0 || (i28 & 1) != 0;
            this.f22304T = C6597n.m8929n(this.f22299d, str, C6597n.m8930p(str) == null);
            C25739r c25739r4 = this.f22299d;
            String str2 = c25739r4.f88847o;
            int i29 = i12 & C13449BR.showDescription;
            if (i29 == 256 && (strM6647c = C4342y.m6647c(c25739r4)) != null) {
                str2 = strM6647c;
            }
            int i30 = 0;
            while (true) {
                C6809l0 c6809l1 = dVar.f88541m;
                z13 = z16;
                if (i30 >= c6809l1.f23114d) {
                    break;
                }
                if (str2 != null && str2.equals(c6809l1.get(i30))) {
                    i14 = i30;
                    break;
                } else {
                    i30++;
                    z16 = z13;
                }
            }
            this.f22320x = i14;
            this.f22302M = C6597n.m8923h(this.f22299d, dVar.f88542n);
            this.f22307W = (i29 == 128 || i29 == 256) ? z13 : false;
            boolean z17 = i29 == 128 ? z13 : false;
            this.f22308X = z17;
            this.f22309Y = (i12 & 64) == 64 ? z13 : false;
            this.f22312b0 = str2;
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
            this.f22310Z = r11;
            if (z17) {
                C25733l c25733l = this.f22299d.f88814E;
                if (c25733l != null) {
                    int i31 = c25733l.f88709c;
                    z14 = (i31 == 7 || i31 == 6) ? z13 : z14;
                } else {
                    C25733l c25733l2 = C25733l.f88700h;
                }
                z14 = false;
            } else {
                z14 = false;
            }
            this.f22311a0 = z14;
            if ((i27 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                C25739r[] c25739rArr = c25713n.f88475d;
                if ((c25739rArr[i11].f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0) {
                    for (int i32 = 0; i32 < c25713n.f88472a; i32++) {
                        if ((c25739rArr[i32].f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                            this.f22306V = 0;
                            return;
                        }
                    }
                }
            }
            d dVar2 = this.f22314f;
            this.f22306V = (InterfaceC9235k.m13039c(i12, dVar2.f22266B0) && ((z15 = this.f22313e) || dVar2.f22270w0)) ? (!InterfaceC9235k.m13039c(i12, false) || !this.f22315g || !z15 || this.f22299d.f88842j == -1 || dVar2.f88526G || dVar2.f88525F || (i12 & i22) == 0) ? z13 : 2 : 0;
        }

        /* JADX INFO: renamed from: g */
        public static int m8953g(h hVar, h hVar2) {
            AbstractC6828v abstractC6828vMo9228c = AbstractC6828v.f23187a.mo9228c(hVar.f22316h, hVar2.f22316h);
            Integer numValueOf = Integer.valueOf(hVar.f22321y);
            Integer numValueOf2 = Integer.valueOf(hVar2.f22321y);
            C6801h0.f23084a.getClass();
            C6817p0 c6817p0 = C6817p0.f23148a;
            return abstractC6828vMo9228c.mo9227b(numValueOf, numValueOf2, c6817p0).mo9226a(hVar.f22300H, hVar2.f22300H).mo9226a(hVar.f22301L, hVar2.f22301L).mo9227b(Integer.valueOf(hVar.f22302M), Integer.valueOf(hVar2.f22302M), c6817p0).mo9228c(hVar.f22303Q, hVar2.f22303Q).mo9226a(hVar.f22304T, hVar2.f22304T).mo9228c(hVar.f22317j, hVar2.f22317j).mo9228c(hVar.f22313e, hVar2.f22313e).mo9228c(hVar.f22315g, hVar2.f22315g).mo9227b(Integer.valueOf(hVar.f22320x), Integer.valueOf(hVar2.f22320x), c6817p0).mo9228c(hVar.f22307W, hVar2.f22307W).mo9228c(hVar.f22309Y, hVar2.f22309Y).mo9230e();
        }

        @Override // p422U3.C6597n.g
        /* JADX INFO: renamed from: a */
        public final int mo8941a() {
            return this.f22306V;
        }

        @Override // p422U3.C6597n.g
        /* JADX INFO: renamed from: e */
        public final boolean mo8942e(g gVar) {
            h hVar = (h) gVar;
            if (!this.f22305U && !Objects.equals(this.f22312b0, hVar.f22312b0)) {
                return false;
            }
            this.f22314f.getClass();
            return this.f22307W == hVar.f22307W && this.f22309Y == hVar.f22309Y && Objects.equals(this.f22299d.f88826Q, hVar.f22299d.f88826Q);
        }
    }

    public C6597n(Context context) {
        C6584a.b bVar = new C6584a.b();
        d dVar = d.f22245F0;
        this.f22212c = new Object();
        this.f22213d = context != null ? context.getApplicationContext() : null;
        this.f22214e = bVar;
        if (dVar != null) {
            this.f22215f = dVar;
        } else {
            dVar.getClass();
            d.a aVar = new d.a(dVar);
            aVar.m32110d(dVar);
            this.f22215f = new d(aVar);
        }
        this.f22218i = C25727f.f88664i;
        if (this.f22215f.f22265A0 && context == null) {
            C0550x.m1062g("Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static int m8923h(C25739r c25739r, C6809l0 c6809l0) {
        for (int i10 = 0; i10 < c6809l0.f23114d; i10++) {
            for (int i11 = 0; i11 < c25739r.f88835c.size(); i11++) {
                if (((C25743v) c25739r.f88835c.get(i11)).f88917b.equals(c6809l0.get(i10))) {
                    return i10;
                }
            }
        }
        return Log.LOG_LEVEL_OFF;
    }

    /* JADX INFO: renamed from: i */
    public static void m8924i(AbstractC6603t.a aVar, d dVar, InterfaceC6600q.a[] aVarArr) {
        for (int i10 = 0; i10 < aVar.f22326a; i10++) {
            C4975T c4975t = aVar.f22328c[i10];
            Map<C4975T, e> map = dVar.f22268D0.get(i10);
            if (map != null && map.containsKey(c4975t)) {
                Map<C4975T, e> map2 = dVar.f22268D0.get(i10);
                if ((map2 != null ? map2.get(c4975t) : null) != null) {
                    throw null;
                }
                aVarArr[i10] = null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    /* JADX INFO: renamed from: j */
    public static void m8925j(AbstractC6603t.a aVar, d dVar, InterfaceC6600q.a[] aVarArr) {
        for (int i10 = 0; i10 < aVar.f22326a; i10++) {
            int i11 = aVar.f22327b[i10];
            if (dVar.f22269E0.get(i10)) {
                aVarArr[i10] = null;
            } else {
                if (dVar.f88528I.contains(Integer.valueOf(i11))) {
                    aVarArr[i10] = null;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    /* JADX INFO: renamed from: k */
    public static void m8926k(AbstractC6603t.a aVar, d dVar, InterfaceC6600q.a[] aVarArr) {
        C4975T[] c4975tArr;
        int i10;
        InterfaceC6600q.a aVar2;
        HashMap map = new HashMap();
        int i11 = 0;
        while (true) {
            c4975tArr = aVar.f22328c;
            i10 = aVar.f22326a;
            if (i11 >= i10) {
                break;
            }
            m8927l(c4975tArr[i11], dVar, map);
            i11++;
        }
        m8927l(aVar.f22331f, dVar, map);
        for (int i12 = 0; i12 < i10; i12++) {
            C25714O c25714o = (C25714O) map.get(Integer.valueOf(aVar.f22327b[i12]));
            if (c25714o != null) {
                AbstractC6765E<Integer> abstractC6765E = c25714o.f88480b;
                if (abstractC6765E.isEmpty()) {
                    aVar2 = null;
                } else {
                    C4975T c4975t = c4975tArr[i12];
                    C25713N c25713n = c25714o.f88479a;
                    if (c4975t.m7256b(c25713n) != -1) {
                        aVar2 = new InterfaceC6600q.a(c25713n, C7992b.m10454n1(abstractC6765E));
                    } else {
                        aVar2 = null;
                    }
                }
                aVarArr[i12] = aVar2;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m8927l(C4975T c4975t, d dVar, HashMap map) {
        for (int i10 = 0; i10 < c4975t.f16906a; i10++) {
            C25714O c25714o = dVar.f88527H.get(c4975t.m7255a(i10));
            if (c25714o != null) {
                C25713N c25713n = c25714o.f88479a;
                C25714O c25714o2 = (C25714O) map.get(Integer.valueOf(c25713n.f88474c));
                if (c25714o2 == null || (c25714o2.f88480b.isEmpty() && !c25714o.f88480b.isEmpty())) {
                    map.put(Integer.valueOf(c25713n.f88474c), c25714o);
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static Pair<InterfaceC6600q.a, Integer> m8928m(InterfaceC6600q.a[] aVarArr, int i10) {
        for (int i11 = 0; i11 < aVarArr.length; i11++) {
            InterfaceC6600q.a aVar = aVarArr[i11];
            if (aVar != null && aVar.f22323a.f88474c == i10) {
                return Pair.create(aVar, Integer.valueOf(i11));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static int m8929n(C25739r c25739r, String str, boolean z10) {
        if (!TextUtils.isEmpty(str) && str.equals(c25739r.f88836d)) {
            return 4;
        }
        String strM8930p = m8930p(str);
        String strM8930p2 = m8930p(c25739r.f88836d);
        if (strM8930p2 == null || strM8930p == null) {
            return (z10 && strM8930p2 == null) ? 1 : 0;
        }
        if (strM8930p2.startsWith(strM8930p) || strM8930p.startsWith(strM8930p2)) {
            return 3;
        }
        int i10 = C0519d0.f1713a;
        return strM8930p2.split("-", 2)[0].equals(strM8930p.split("-", 2)[0]) ? 2 : 0;
    }

    /* JADX INFO: renamed from: p */
    public static String m8930p(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, C16311C.LANGUAGE_UNDETERMINED)) {
            return null;
        }
        return str;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m8931q(d dVar, int i10, C25739r c25739r) {
        if ((i10 & 3584) == 0) {
            return false;
        }
        C25715P.a aVar = dVar.f88551w;
        if (aVar.f88561c && (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 0) {
            return false;
        }
        if (aVar.f88560b) {
            boolean z10 = (c25739r.f88819J == 0 && c25739r.f88820K == 0) ? false : true;
            boolean z11 = (i10 & 1024) != 0;
            if (z10 && !z11) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    /* JADX INFO: renamed from: r */
    public static InterfaceC6600q.a m8932r(C4975T c4975t, int[][] iArr, d dVar) throws C2226k {
        if (dVar.f88551w.f88559a != 2) {
            int i10 = 0;
            C25713N c25713n = null;
            c cVar = null;
            for (int i11 = 0; i11 < c4975t.f16906a; i11++) {
                C25713N c25713nM7255a = c4975t.m7255a(i11);
                int[] iArr2 = iArr[i11];
                for (int i12 = 0; i12 < c25713nM7255a.f88472a; i12++) {
                    if (InterfaceC9235k.m13039c(iArr2[i12], dVar.f22266B0)) {
                        c cVar2 = new c(c25713nM7255a.f88475d[i12], iArr2[i12]);
                        if (cVar != null) {
                            if (AbstractC6828v.f23187a.mo9228c(cVar2.f22244b, cVar.f22244b).mo9228c(cVar2.f22243a, cVar.f22243a).mo9230e() > 0) {
                                c25713n = c25713nM7255a;
                                i10 = i12;
                                cVar = cVar2;
                            }
                        } else {
                            c25713n = c25713nM7255a;
                            i10 = i12;
                            cVar = cVar2;
                        }
                    }
                }
            }
            if (c25713n != null) {
                return new InterfaceC6600q.a(c25713n, new int[]{i10});
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public static Pair m8933s(int i10, AbstractC6603t.a aVar, int[][][] iArr, g.a aVar2, Comparator comparator) {
        RandomAccess randomAccessM9119E;
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < aVar.f22326a; i11++) {
            if (i10 == aVar.f22327b[i11]) {
                C4975T c4975t = aVar.f22328c[i11];
                for (int i12 = 0; i12 < c4975t.f16906a; i12++) {
                    C25713N c25713nM7255a = c4975t.m7255a(i12);
                    C6809l0 c6809l0Mo2431a = aVar2.mo2431a(i11, c25713nM7255a, iArr[i11][i12]);
                    int i13 = c25713nM7255a.f88472a;
                    boolean[] zArr = new boolean[i13];
                    for (int i14 = 0; i14 < i13; i14++) {
                        g gVar = (g) c6809l0Mo2431a.get(i14);
                        int iMo8941a = gVar.mo8941a();
                        if (!zArr[i14] && iMo8941a != 0) {
                            boolean z10 = true;
                            if (iMo8941a == 1) {
                                randomAccessM9119E = AbstractC6765E.m9119E(gVar);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(gVar);
                                int i15 = i14 + 1;
                                while (i15 < i13) {
                                    boolean z11 = z10;
                                    g gVar2 = (g) c6809l0Mo2431a.get(i15);
                                    if (gVar2.mo8941a() == 2 && gVar.mo8942e(gVar2)) {
                                        arrayList2.add(gVar2);
                                        zArr[i15] = z11;
                                    }
                                    i15++;
                                    z10 = z11;
                                }
                                randomAccessM9119E = arrayList2;
                            }
                            arrayList.add(randomAccessM9119E);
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
            iArr2[i16] = ((g) list.get(i16)).f22298c;
        }
        g gVar3 = (g) list.get(0);
        return Pair.create(new InterfaceC6600q.a(gVar3.f22297b, iArr2), Integer.valueOf(gVar3.f22296a));
    }

    @Override // p422U3.AbstractC6605v
    /* JADX INFO: renamed from: a */
    public final C25715P mo8934a() {
        d dVar;
        synchronized (this.f22212c) {
            dVar = this.f22215f;
        }
        return dVar;
    }

    @Override // p422U3.AbstractC6605v
    /* JADX INFO: renamed from: d */
    public final void mo8936d() {
        C7407j c7407j;
        C7407j.a aVar;
        Handler handler;
        synchronized (this.f22212c) {
            try {
                Thread thread = this.f22216g;
                if (thread != null) {
                    C1255m.m2210x("DefaultTrackSelector is accessed on the wrong thread.", thread == Thread.currentThread());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (Build.VERSION.SDK_INT >= 32 && (c7407j = this.f22217h) != null) {
            Spatializer spatializer = c7407j.f25062a;
            if (spatializer != null && (aVar = c7407j.f25065d) != null && (handler = c7407j.f25064c) != null) {
                spatializer.removeOnSpatializerStateChangedListener(aVar);
                handler.removeCallbacksAndMessages(null);
            }
            this.f22217h = null;
        }
        super.mo8936d();
    }

    @Override // p422U3.AbstractC6605v
    /* JADX INFO: renamed from: f */
    public final void mo8937f(C25727f c25727f) {
        if (this.f22218i.equals(c25727f)) {
            return;
        }
        this.f22218i = c25727f;
        m8939o();
    }

    @Override // p422U3.AbstractC6605v
    /* JADX INFO: renamed from: g */
    public final void mo8938g(C25715P c25715p) {
        d dVar;
        if (c25715p instanceof d) {
            m8940t((d) c25715p);
        }
        synchronized (this.f22212c) {
            dVar = this.f22215f;
        }
        d.a aVar = new d.a(dVar);
        aVar.m32110d(c25715p);
        m8940t(new d(aVar));
    }

    /* JADX INFO: renamed from: o */
    public final void m8939o() {
        boolean z10;
        C9201d c9201d;
        C7407j c7407j;
        synchronized (this.f22212c) {
            try {
                z10 = this.f22215f.f22265A0 && Build.VERSION.SDK_INT >= 32 && (c7407j = this.f22217h) != null && c7407j.f25063b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!z10 || (c9201d = this.f22332a) == null) {
            return;
        }
        c9201d.f32269h.sendEmptyMessage(10);
    }

    /* JADX INFO: renamed from: t */
    public final void m8940t(d dVar) {
        boolean zEquals;
        synchronized (this.f22212c) {
            zEquals = this.f22215f.equals(dVar);
            this.f22215f = dVar;
        }
        if (zEquals) {
            return;
        }
        if (dVar.f22265A0 && this.f22213d == null) {
            C0550x.m1062g("Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        C9201d c9201d = this.f22332a;
        if (c9201d != null) {
            c9201d.f32269h.sendEmptyMessage(10);
        }
    }

    /* JADX INFO: renamed from: U3.n$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends C25715P {

        /* JADX INFO: renamed from: F0 */
        public static final d f22245F0 = new d(new a());

        /* JADX INFO: renamed from: G0 */
        public static final String f22246G0;

        /* JADX INFO: renamed from: H0 */
        public static final String f22247H0;

        /* JADX INFO: renamed from: I0 */
        public static final String f22248I0;

        /* JADX INFO: renamed from: J0 */
        public static final String f22249J0;

        /* JADX INFO: renamed from: K0 */
        public static final String f22250K0;

        /* JADX INFO: renamed from: L0 */
        public static final String f22251L0;

        /* JADX INFO: renamed from: M0 */
        public static final String f22252M0;

        /* JADX INFO: renamed from: N0 */
        public static final String f22253N0;

        /* JADX INFO: renamed from: O0 */
        public static final String f22254O0;

        /* JADX INFO: renamed from: P0 */
        public static final String f22255P0;

        /* JADX INFO: renamed from: Q0 */
        public static final String f22256Q0;

        /* JADX INFO: renamed from: R0 */
        public static final String f22257R0;

        /* JADX INFO: renamed from: S0 */
        public static final String f22258S0;

        /* JADX INFO: renamed from: T0 */
        public static final String f22259T0;

        /* JADX INFO: renamed from: U0 */
        public static final String f22260U0;

        /* JADX INFO: renamed from: V0 */
        public static final String f22261V0;

        /* JADX INFO: renamed from: W0 */
        public static final String f22262W0;

        /* JADX INFO: renamed from: X0 */
        public static final String f22263X0;

        /* JADX INFO: renamed from: Y0 */
        public static final String f22264Y0;

        /* JADX INFO: renamed from: A0 */
        public final boolean f22265A0;

        /* JADX INFO: renamed from: B0 */
        public final boolean f22266B0;

        /* JADX INFO: renamed from: C0 */
        public final boolean f22267C0;

        /* JADX INFO: renamed from: D0 */
        public final SparseArray<Map<C4975T, e>> f22268D0;

        /* JADX INFO: renamed from: E0 */
        public final SparseBooleanArray f22269E0;

        /* JADX INFO: renamed from: w0 */
        public final boolean f22270w0;

        /* JADX INFO: renamed from: x0 */
        public final boolean f22271x0;

        /* JADX INFO: renamed from: y0 */
        public final boolean f22272y0;

        /* JADX INFO: renamed from: z0 */
        public final boolean f22273z0;

        static {
            int i10 = C0519d0.f1713a;
            f22246G0 = Integer.toString(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, 36);
            f22247H0 = Integer.toString(1001, 36);
            f22248I0 = Integer.toString(1002, 36);
            f22249J0 = Integer.toString(1003, 36);
            f22250K0 = Integer.toString(1004, 36);
            f22251L0 = Integer.toString(1005, 36);
            f22252M0 = Integer.toString(1006, 36);
            f22253N0 = Integer.toString(1007, 36);
            f22254O0 = Integer.toString(1008, 36);
            f22255P0 = Integer.toString(1009, 36);
            f22256Q0 = Integer.toString(1010, 36);
            f22257R0 = Integer.toString(1011, 36);
            f22258S0 = Integer.toString(1012, 36);
            f22259T0 = Integer.toString(1013, 36);
            f22260U0 = Integer.toString(1014, 36);
            f22261V0 = Integer.toString(1015, 36);
            f22262W0 = Integer.toString(1016, 36);
            f22263X0 = Integer.toString(1017, 36);
            f22264Y0 = Integer.toString(1018, 36);
        }

        public d(a aVar) {
            super(aVar);
            this.f22270w0 = aVar.f22274J;
            this.f22271x0 = aVar.f22275K;
            this.f22272y0 = aVar.f22276L;
            this.f22273z0 = aVar.f22277M;
            this.f22265A0 = aVar.f22278N;
            this.f22266B0 = aVar.f22279O;
            this.f22267C0 = aVar.f22280P;
            this.f22268D0 = aVar.f22281Q;
            this.f22269E0 = aVar.f22282R;
        }

        @Override // p987z3.C25715P
        /* JADX INFO: renamed from: a */
        public final C25715P.b mo8944a() {
            return new a(this);
        }

        @Override // p987z3.C25715P
        /* JADX INFO: renamed from: c */
        public final Bundle mo8945c() {
            Bundle bundleMo8945c = super.mo8945c();
            bundleMo8945c.putBoolean(f22246G0, this.f22270w0);
            bundleMo8945c.putBoolean(f22247H0, false);
            bundleMo8945c.putBoolean(f22248I0, this.f22271x0);
            bundleMo8945c.putBoolean(f22260U0, false);
            bundleMo8945c.putBoolean(f22249J0, this.f22272y0);
            bundleMo8945c.putBoolean(f22250K0, false);
            bundleMo8945c.putBoolean(f22251L0, false);
            bundleMo8945c.putBoolean(f22252M0, false);
            bundleMo8945c.putBoolean(f22261V0, false);
            bundleMo8945c.putBoolean(f22264Y0, this.f22273z0);
            bundleMo8945c.putBoolean(f22262W0, this.f22265A0);
            bundleMo8945c.putBoolean(f22253N0, this.f22266B0);
            bundleMo8945c.putBoolean(f22254O0, false);
            bundleMo8945c.putBoolean(f22255P0, this.f22267C0);
            bundleMo8945c.putBoolean(f22263X0, false);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray = new SparseArray();
            int i10 = 0;
            while (true) {
                SparseArray<Map<C4975T, e>> sparseArray2 = this.f22268D0;
                if (i10 >= sparseArray2.size()) {
                    break;
                }
                int iKeyAt = sparseArray2.keyAt(i10);
                for (Map.Entry<C4975T, e> entry : sparseArray2.valueAt(i10).entrySet()) {
                    e value = entry.getValue();
                    if (value != null) {
                        sparseArray.put(arrayList2.size(), value);
                    }
                    arrayList2.add(entry.getKey());
                    arrayList.add(Integer.valueOf(iKeyAt));
                }
                bundleMo8945c.putIntArray(f22256Q0, C7992b.m10454n1(arrayList));
                bundleMo8945c.putParcelableArrayList(f22257R0, C0526h.m1020b(arrayList2, new C2511m(2)));
                SparseArray<? extends Parcelable> sparseArray3 = new SparseArray<>(sparseArray.size());
                for (int i11 = 0; i11 < sparseArray.size(); i11++) {
                    int iKeyAt2 = sparseArray.keyAt(i11);
                    ((e) sparseArray.valueAt(i11)).getClass();
                    Bundle bundle = new Bundle();
                    bundle.putInt(e.f22283a, 0);
                    bundle.putIntArray(e.f22284b, null);
                    bundle.putInt(e.f22285c, 0);
                    sparseArray3.put(iKeyAt2, bundle);
                }
                bundleMo8945c.putSparseParcelableArray(f22258S0, sparseArray3);
                i10++;
            }
            SparseBooleanArray sparseBooleanArray = this.f22269E0;
            int[] iArr = new int[sparseBooleanArray.size()];
            for (int i12 = 0; i12 < sparseBooleanArray.size(); i12++) {
                iArr[i12] = sparseBooleanArray.keyAt(i12);
            }
            bundleMo8945c.putIntArray(f22259T0, iArr);
            return bundleMo8945c;
        }

        @Override // p987z3.C25715P
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (super.equals(dVar) && this.f22270w0 == dVar.f22270w0 && this.f22271x0 == dVar.f22271x0 && this.f22272y0 == dVar.f22272y0 && this.f22273z0 == dVar.f22273z0 && this.f22265A0 == dVar.f22265A0 && this.f22266B0 == dVar.f22266B0 && this.f22267C0 == dVar.f22267C0) {
                    SparseBooleanArray sparseBooleanArray = this.f22269E0;
                    int size = sparseBooleanArray.size();
                    SparseBooleanArray sparseBooleanArray2 = dVar.f22269E0;
                    if (sparseBooleanArray2.size() == size) {
                        for (int i10 = 0; i10 < size; i10++) {
                            if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i10)) >= 0) {
                            }
                        }
                        SparseArray<Map<C4975T, e>> sparseArray = this.f22268D0;
                        int size2 = sparseArray.size();
                        SparseArray<Map<C4975T, e>> sparseArray2 = dVar.f22268D0;
                        if (sparseArray2.size() == size2) {
                            for (int i11 = 0; i11 < size2; i11++) {
                                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i11));
                                if (iIndexOfKey >= 0) {
                                    Map<C4975T, e> mapValueAt = sparseArray.valueAt(i11);
                                    Map<C4975T, e> mapValueAt2 = sparseArray2.valueAt(iIndexOfKey);
                                    if (mapValueAt2.size() == mapValueAt.size()) {
                                        for (Map.Entry<C4975T, e> entry : mapValueAt.entrySet()) {
                                            C4975T key = entry.getKey();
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

        @Override // p987z3.C25715P
        public final int hashCode() {
            return (((((((((((((((super.hashCode() + 31) * 31) + (this.f22270w0 ? 1 : 0)) * 961) + (this.f22271x0 ? 1 : 0)) * 961) + (this.f22272y0 ? 1 : 0)) * 28629151) + (this.f22273z0 ? 1 : 0)) * 31) + (this.f22265A0 ? 1 : 0)) * 31) + (this.f22266B0 ? 1 : 0)) * 961) + (this.f22267C0 ? 1 : 0)) * 31;
        }

        /* JADX INFO: renamed from: U3.n$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends C25715P.b {

            /* JADX INFO: renamed from: J */
            public final boolean f22274J;

            /* JADX INFO: renamed from: K */
            public final boolean f22275K;

            /* JADX INFO: renamed from: L */
            public final boolean f22276L;

            /* JADX INFO: renamed from: M */
            public final boolean f22277M;

            /* JADX INFO: renamed from: N */
            public final boolean f22278N;

            /* JADX INFO: renamed from: O */
            public final boolean f22279O;

            /* JADX INFO: renamed from: P */
            public final boolean f22280P;

            /* JADX INFO: renamed from: Q */
            public final SparseArray<Map<C4975T, e>> f22281Q;

            /* JADX INFO: renamed from: R */
            public final SparseBooleanArray f22282R;

            public a(d dVar) {
                m32110d(dVar);
                this.f22274J = dVar.f22270w0;
                this.f22275K = dVar.f22271x0;
                this.f22276L = dVar.f22272y0;
                this.f22277M = dVar.f22273z0;
                this.f22278N = dVar.f22265A0;
                this.f22279O = dVar.f22266B0;
                this.f22280P = dVar.f22267C0;
                SparseArray<Map<C4975T, e>> sparseArray = new SparseArray<>();
                int i10 = 0;
                while (true) {
                    SparseArray<Map<C4975T, e>> sparseArray2 = dVar.f22268D0;
                    if (i10 >= sparseArray2.size()) {
                        this.f22281Q = sparseArray;
                        this.f22282R = dVar.f22269E0.clone();
                        return;
                    } else {
                        sparseArray.put(sparseArray2.keyAt(i10), new HashMap(sparseArray2.valueAt(i10)));
                        i10++;
                    }
                }
            }

            @Override // p987z3.C25715P.b
            /* JADX INFO: renamed from: a */
            public final void mo8946a(C25714O c25714o) {
                this.f88572H.put(c25714o.f88479a, c25714o);
            }

            @Override // p987z3.C25715P.b
            /* JADX INFO: renamed from: b */
            public final C25715P mo8947b() {
                return new d(this);
            }

            @Override // p987z3.C25715P.b
            /* JADX INFO: renamed from: c */
            public final C25715P.b mo8948c() {
                super.mo8948c();
                return this;
            }

            @Override // p987z3.C25715P.b
            /* JADX INFO: renamed from: f */
            public final C25715P.b mo8949f(Set set) {
                super.mo8949f(set);
                return this;
            }

            @Override // p987z3.C25715P.b
            /* JADX INFO: renamed from: g */
            public final C25715P.b mo8950g(int i10, int i11) {
                this.f88574a = i10;
                this.f88575b = i11;
                return this;
            }

            @Override // p987z3.C25715P.b
            /* JADX INFO: renamed from: h */
            public final C25715P.b mo8951h(int i10, boolean z10) {
                super.mo8951h(i10, z10);
                return this;
            }

            public a() {
                this.f22281Q = new SparseArray<>();
                this.f22282R = new SparseBooleanArray();
                this.f22274J = true;
                this.f22275K = true;
                this.f22276L = true;
                this.f22277M = true;
                this.f22278N = true;
                this.f22279O = true;
                this.f22280P = true;
            }
        }
    }

    @Override // p422U3.AbstractC6605v
    /* JADX INFO: renamed from: b */
    public final InterfaceC9235k.a mo8935b() {
        return this;
    }
}
