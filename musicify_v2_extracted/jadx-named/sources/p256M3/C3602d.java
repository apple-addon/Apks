package p256M3;

import android.net.Uri;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p112F3.C1255m;
import p371Re.C5173M;
import p434Uf.AbstractC6765E;
import p434Uf.AbstractC6767G;
import p434Uf.C6809l0;
import p987z3.C25735n;
import p987z3.C25737p;

/* JADX INFO: renamed from: M3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3602d extends AbstractC3605g {

    /* JADX INFO: renamed from: d */
    public final int f12158d;

    /* JADX INFO: renamed from: e */
    public final long f12159e;

    /* JADX INFO: renamed from: f */
    public final boolean f12160f;

    /* JADX INFO: renamed from: g */
    public final boolean f12161g;

    /* JADX INFO: renamed from: h */
    public final long f12162h;

    /* JADX INFO: renamed from: i */
    public final boolean f12163i;

    /* JADX INFO: renamed from: j */
    public final int f12164j;

    /* JADX INFO: renamed from: k */
    public final long f12165k;

    /* JADX INFO: renamed from: l */
    public final int f12166l;

    /* JADX INFO: renamed from: m */
    public final long f12167m;

    /* JADX INFO: renamed from: n */
    public final long f12168n;

    /* JADX INFO: renamed from: o */
    public final boolean f12169o;

    /* JADX INFO: renamed from: p */
    public final boolean f12170p;

    /* JADX INFO: renamed from: q */
    public final C25737p f12171q;

    /* JADX INFO: renamed from: r */
    public final AbstractC6765E f12172r;

    /* JADX INFO: renamed from: s */
    public final AbstractC6765E f12173s;

    /* JADX INFO: renamed from: t */
    public final AbstractC6767G f12174t;

    /* JADX INFO: renamed from: u */
    public final long f12175u;

    /* JADX INFO: renamed from: v */
    public final g f12176v;

    /* JADX INFO: renamed from: w */
    public final AbstractC6765E<b> f12177w;

    /* JADX INFO: renamed from: x */
    public final AbstractC6765E<C25735n> f12178x;

    /* JADX INFO: renamed from: y */
    public final e f12179y;

    /* JADX INFO: renamed from: M3.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f12184a;

        /* JADX INFO: renamed from: b */
        public final Uri f12185b;

        /* JADX INFO: renamed from: c */
        public final Uri f12186c;

        /* JADX INFO: renamed from: d */
        public final long f12187d;

        /* JADX INFO: renamed from: e */
        public final long f12188e;

        /* JADX INFO: renamed from: f */
        public final long f12189f;

        /* JADX INFO: renamed from: g */
        public final long f12190g;

        /* JADX INFO: renamed from: h */
        public final ArrayList f12191h;

        /* JADX INFO: renamed from: i */
        public final boolean f12192i;

        /* JADX INFO: renamed from: j */
        public final long f12193j;

        /* JADX INFO: renamed from: k */
        public final long f12194k;

        /* JADX INFO: renamed from: l */
        public final AbstractC6765E<String> f12195l;

        /* JADX INFO: renamed from: m */
        public final AbstractC6765E<String> f12196m;

        /* JADX INFO: renamed from: n */
        public final C6809l0 f12197n;

        /* JADX INFO: renamed from: o */
        public final boolean f12198o;

        /* JADX INFO: renamed from: p */
        public final String f12199p;

        /* JADX INFO: renamed from: q */
        public final String f12200q;

        /* JADX INFO: renamed from: r */
        public final long f12201r;

        /* JADX INFO: renamed from: s */
        public final long f12202s;

        /* JADX INFO: renamed from: t */
        public final String f12203t;

        /* JADX INFO: renamed from: M3.d$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public final String f12204a;

            /* JADX INFO: renamed from: c */
            public Uri f12206c;

            /* JADX INFO: renamed from: d */
            public Uri f12207d;

            /* JADX INFO: renamed from: j */
            public boolean f12213j;

            /* JADX INFO: renamed from: o */
            public Boolean f12218o;

            /* JADX INFO: renamed from: p */
            public String f12219p;

            /* JADX INFO: renamed from: q */
            public String f12220q;

            /* JADX INFO: renamed from: t */
            public String f12223t;

            /* JADX INFO: renamed from: b */
            public final HashMap f12205b = new HashMap();

            /* JADX INFO: renamed from: e */
            public long f12208e = C16311C.TIME_UNSET;

            /* JADX INFO: renamed from: f */
            public long f12209f = C16311C.TIME_UNSET;

            /* JADX INFO: renamed from: g */
            public long f12210g = C16311C.TIME_UNSET;

            /* JADX INFO: renamed from: h */
            public long f12211h = C16311C.TIME_UNSET;

            /* JADX INFO: renamed from: i */
            public ArrayList f12212i = new ArrayList();

            /* JADX INFO: renamed from: k */
            public long f12214k = C16311C.TIME_UNSET;

            /* JADX INFO: renamed from: l */
            public long f12215l = C16311C.TIME_UNSET;

            /* JADX INFO: renamed from: m */
            public ArrayList f12216m = new ArrayList();

            /* JADX INFO: renamed from: n */
            public ArrayList f12217n = new ArrayList();

            /* JADX INFO: renamed from: r */
            public long f12221r = C16311C.TIME_UNSET;

            /* JADX INFO: renamed from: s */
            public long f12222s = C16311C.TIME_UNSET;

            public a(String str) {
                this.f12204a = str;
            }

            /* JADX INFO: renamed from: a */
            public final b m5601a() {
                Uri uri = this.f12207d;
                if ((uri != null || this.f12206c == null) && (uri == null || this.f12206c != null)) {
                    return null;
                }
                long j10 = this.f12208e;
                if (j10 == C16311C.TIME_UNSET) {
                    return null;
                }
                Uri uri2 = this.f12206c;
                long j11 = this.f12209f;
                long j12 = this.f12210g;
                long j13 = this.f12211h;
                ArrayList arrayList = this.f12212i;
                boolean z10 = this.f12213j;
                long j14 = this.f12214k;
                long j15 = this.f12215l;
                ArrayList arrayList2 = this.f12216m;
                ArrayList arrayList3 = this.f12217n;
                ArrayList arrayList4 = new ArrayList(this.f12205b.values());
                Boolean bool = this.f12218o;
                boolean z11 = bool == null || bool.booleanValue();
                String str = this.f12219p;
                if (str == null) {
                    str = "POINT";
                }
                String str2 = str;
                String str3 = this.f12220q;
                if (str3 == null) {
                    str3 = "HIGHLIGHT";
                }
                return new b(this.f12204a, uri2, uri, j10, j11, j12, j13, arrayList, z10, j14, j15, arrayList2, arrayList3, arrayList4, z11, str2, str3, this.f12221r, this.f12222s, this.f12223t);
            }
        }

        public b(String str, Uri uri, Uri uri2, long j10, long j11, long j12, long j13, ArrayList arrayList, boolean z10, long j14, long j15, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, boolean z11, String str2, String str3, long j16, long j17, String str4) {
            C1255m.m2200n((uri == null || uri2 == null) && !(uri == null && uri2 == null));
            this.f12184a = str;
            this.f12185b = uri;
            this.f12186c = uri2;
            this.f12187d = j10;
            this.f12188e = j11;
            this.f12189f = j12;
            this.f12190g = j13;
            this.f12191h = arrayList;
            this.f12192i = z10;
            this.f12193j = j14;
            this.f12194k = j15;
            this.f12195l = AbstractC6765E.m9125y(arrayList2);
            this.f12196m = AbstractC6765E.m9125y(arrayList3);
            this.f12197n = AbstractC6765E.m9122I(new C3603e(), arrayList4);
            this.f12198o = z11;
            this.f12199p = str2;
            this.f12200q = str3;
            this.f12201r = j16;
            this.f12202s = j17;
            this.f12203t = str4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f12187d == bVar.f12187d && this.f12188e == bVar.f12188e && this.f12189f == bVar.f12189f && this.f12190g == bVar.f12190g && this.f12192i == bVar.f12192i && this.f12193j == bVar.f12193j && this.f12194k == bVar.f12194k && this.f12198o == bVar.f12198o && this.f12201r == bVar.f12201r && this.f12202s == bVar.f12202s && Objects.equals(this.f12184a, bVar.f12184a) && Objects.equals(this.f12185b, bVar.f12185b) && Objects.equals(this.f12186c, bVar.f12186c) && Objects.equals(this.f12191h, bVar.f12191h) && Objects.equals(this.f12195l, bVar.f12195l) && Objects.equals(this.f12196m, bVar.f12196m) && Objects.equals(this.f12197n, bVar.f12197n) && Objects.equals(this.f12199p, bVar.f12199p) && Objects.equals(this.f12200q, bVar.f12200q) && Objects.equals(this.f12203t, bVar.f12203t);
        }

        public final int hashCode() {
            Long lValueOf = Long.valueOf(this.f12187d);
            Long lValueOf2 = Long.valueOf(this.f12188e);
            Long lValueOf3 = Long.valueOf(this.f12189f);
            Long lValueOf4 = Long.valueOf(this.f12190g);
            Boolean boolValueOf = Boolean.valueOf(this.f12192i);
            Long lValueOf5 = Long.valueOf(this.f12193j);
            Long lValueOf6 = Long.valueOf(this.f12194k);
            Boolean boolValueOf2 = Boolean.valueOf(this.f12198o);
            Long lValueOf7 = Long.valueOf(this.f12201r);
            Long lValueOf8 = Long.valueOf(this.f12202s);
            return Objects.hash(this.f12184a, this.f12185b, this.f12186c, lValueOf, lValueOf2, lValueOf3, lValueOf4, this.f12191h, boolValueOf, lValueOf5, lValueOf6, this.f12195l, this.f12196m, this.f12197n, boolValueOf2, this.f12199p, this.f12200q, lValueOf7, lValueOf8, this.f12203t);
        }
    }

    /* JADX INFO: renamed from: M3.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends f {

        /* JADX INFO: renamed from: x */
        public final boolean f12224x;

        /* JADX INFO: renamed from: y */
        public final boolean f12225y;

        public c(String str, e eVar, long j10, int i10, long j11, C25737p c25737p, String str2, String str3, long j12, long j13, boolean z10, boolean z11, boolean z12) {
            super(str, eVar, j10, i10, j11, c25737p, str2, str3, j12, j13, z10);
            this.f12224x = z11;
            this.f12225y = z12;
        }
    }

    /* JADX INFO: renamed from: M3.d$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final Uri f12226a;

        /* JADX INFO: renamed from: b */
        public final long f12227b;

        /* JADX INFO: renamed from: c */
        public final int f12228c;

        public d(Uri uri, long j10, int i10) {
            this.f12226a = uri;
            this.f12227b = j10;
            this.f12228c = i10;
        }
    }

    /* JADX INFO: renamed from: M3.d$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f implements Comparable<Long> {

        /* JADX INFO: renamed from: a */
        public final String f12231a;

        /* JADX INFO: renamed from: b */
        public final e f12232b;

        /* JADX INFO: renamed from: c */
        public final long f12233c;

        /* JADX INFO: renamed from: d */
        public final int f12234d;

        /* JADX INFO: renamed from: e */
        public final long f12235e;

        /* JADX INFO: renamed from: f */
        public final C25737p f12236f;

        /* JADX INFO: renamed from: g */
        public final String f12237g;

        /* JADX INFO: renamed from: h */
        public final String f12238h;

        /* JADX INFO: renamed from: j */
        public final long f12239j;

        /* JADX INFO: renamed from: k */
        public final long f12240k;

        /* JADX INFO: renamed from: l */
        public final boolean f12241l;

        public f(String str, e eVar, long j10, int i10, long j11, C25737p c25737p, String str2, String str3, long j12, long j13, boolean z10) {
            this.f12231a = str;
            this.f12232b = eVar;
            this.f12233c = j10;
            this.f12234d = i10;
            this.f12235e = j11;
            this.f12236f = c25737p;
            this.f12237g = str2;
            this.f12238h = str3;
            this.f12239j = j12;
            this.f12240k = j13;
            this.f12241l = z10;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Long l) {
            Long l10 = l;
            long jLongValue = l10.longValue();
            long j10 = this.f12235e;
            if (j10 > jLongValue) {
                return 1;
            }
            return j10 < l10.longValue() ? -1 : 0;
        }
    }

    /* JADX INFO: renamed from: M3.d$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g {

        /* JADX INFO: renamed from: a */
        public final long f12242a;

        /* JADX INFO: renamed from: b */
        public final boolean f12243b;

        /* JADX INFO: renamed from: c */
        public final long f12244c;

        /* JADX INFO: renamed from: d */
        public final long f12245d;

        /* JADX INFO: renamed from: e */
        public final boolean f12246e;

        public g(long j10, boolean z10, long j11, long j12, boolean z11) {
            this.f12242a = j10;
            this.f12243b = z10;
            this.f12244c = j11;
            this.f12245d = j12;
            this.f12246e = z11;
        }
    }

    public C3602d(int i10, String str, List<String> list, long j10, boolean z10, long j11, boolean z11, int i11, long j12, int i12, long j13, long j14, boolean z12, boolean z13, boolean z14, C25737p c25737p, List<e> list2, List<c> list3, g gVar, Map<Uri, d> map, List<b> list4, List<C25735n> list5, e eVar) {
        super(str, list, z12);
        this.f12158d = i10;
        this.f12162h = j11;
        this.f12161g = z10;
        this.f12163i = z11;
        this.f12164j = i11;
        this.f12165k = j12;
        this.f12166l = i12;
        this.f12167m = j13;
        this.f12168n = j14;
        this.f12169o = z13;
        this.f12170p = z14;
        this.f12171q = c25737p;
        this.f12172r = AbstractC6765E.m9125y(list2);
        this.f12173s = AbstractC6765E.m9125y(list3);
        this.f12174t = AbstractC6767G.m9132b(map);
        this.f12177w = AbstractC6765E.m9125y(list4);
        this.f12178x = AbstractC6765E.m9125y(list5);
        this.f12179y = eVar;
        if (!list3.isEmpty()) {
            c cVar = (c) C5173M.m7511d(list3);
            this.f12175u = cVar.f12235e + cVar.f12233c;
        } else if (list2.isEmpty()) {
            this.f12175u = 0L;
        } else {
            e eVar2 = (e) C5173M.m7511d(list2);
            this.f12175u = eVar2.f12235e + eVar2.f12233c;
        }
        this.f12159e = j10 != C16311C.TIME_UNSET ? j10 >= 0 ? Math.min(this.f12175u, j10) : Math.max(0L, this.f12175u + j10) : C16311C.TIME_UNSET;
        this.f12160f = j10 >= 0;
        this.f12176v = gVar;
    }

    /* JADX INFO: renamed from: M3.d$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends f {

        /* JADX INFO: renamed from: x */
        public final String f12229x;

        /* JADX INFO: renamed from: y */
        public final AbstractC6765E f12230y;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public e(String str, long j10, long j11, String str2, String str3) {
            this(str, null, "", 0L, -1, C16311C.TIME_UNSET, null, str2, str3, j10, j11, false, C6809l0.f23112e);
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        }

        public e(String str, e eVar, String str2, long j10, int i10, long j11, C25737p c25737p, String str3, String str4, long j12, long j13, boolean z10, List<c> list) {
            super(str, eVar, j10, i10, j11, c25737p, str3, str4, j12, j13, z10);
            this.f12229x = str2;
            this.f12230y = AbstractC6765E.m9125y(list);
        }
    }

    /* JADX INFO: renamed from: M3.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final String f12180a;

        /* JADX INFO: renamed from: b */
        public final int f12181b;

        /* JADX INFO: renamed from: c */
        public final double f12182c;

        /* JADX INFO: renamed from: d */
        public final String f12183d;

        public a(String str, double d10) {
            this.f12180a = str;
            this.f12181b = 2;
            this.f12182c = d10;
            this.f12183d = null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f12181b == aVar.f12181b && Double.compare(this.f12182c, aVar.f12182c) == 0 && Objects.equals(this.f12180a, aVar.f12180a) && Objects.equals(this.f12183d, aVar.f12183d);
        }

        public final int hashCode() {
            return Objects.hash(this.f12180a, Integer.valueOf(this.f12181b), Double.valueOf(this.f12182c), this.f12183d);
        }

        public a(String str, String str2, int i10) {
            boolean z10 = true;
            if (i10 == 1 && !str2.startsWith("0x") && !str2.startsWith("0X")) {
                z10 = false;
            }
            C1255m.m2211y(z10);
            this.f12180a = str;
            this.f12181b = i10;
            this.f12183d = str2;
            this.f12182c = 0.0d;
        }
    }

    @Override // p339Q3.InterfaceC4725a
    public final AbstractC3605g copy(List list) {
        return this;
    }
}
