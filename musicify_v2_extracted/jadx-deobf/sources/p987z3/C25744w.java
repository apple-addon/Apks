package p987z3;

import android.net.Uri;
import android.os.Bundle;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import p000A.C0001b;
import p000A.C0002c;
import p000A.C0004e;
import p047C3.C0519d0;
import p047C3.C0526h;
import p112F3.C1255m;
import p434Uf.AbstractC6765E;
import p434Uf.AbstractC6767G;
import p434Uf.C6809l0;
import p434Uf.C6811m0;

/* JADX INFO: renamed from: z3.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25744w {

    /* JADX INFO: renamed from: g */
    public static final C25744w f88918g;

    /* JADX INFO: renamed from: h */
    public static final String f88919h;

    /* JADX INFO: renamed from: i */
    public static final String f88920i;

    /* JADX INFO: renamed from: j */
    public static final String f88921j;

    /* JADX INFO: renamed from: k */
    public static final String f88922k;

    /* JADX INFO: renamed from: l */
    public static final String f88923l;

    /* JADX INFO: renamed from: m */
    public static final String f88924m;

    /* JADX INFO: renamed from: a */
    public final String f88925a;

    /* JADX INFO: renamed from: b */
    public final g f88926b;

    /* JADX INFO: renamed from: c */
    public final f f88927c;

    /* JADX INFO: renamed from: d */
    public final C25746y f88928d;

    /* JADX INFO: renamed from: e */
    public final d f88929e;

    /* JADX INFO: renamed from: f */
    public final h f88930f;

    /* JADX INFO: renamed from: z3.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: c */
        public static final String f88931c;

        /* JADX INFO: renamed from: d */
        public static final String f88932d;

        /* JADX INFO: renamed from: a */
        public final Uri f88933a;

        /* JADX INFO: renamed from: b */
        public final String f88934b;

        /* JADX INFO: renamed from: z3.w$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26308a {

            /* JADX INFO: renamed from: a */
            public Uri f88935a;

            /* JADX INFO: renamed from: b */
            public String f88936b;
        }

        static {
            int i10 = C0519d0.f1713a;
            f88931c = Integer.toString(0, 36);
            f88932d = Integer.toString(1, 36);
        }

        public a(C26308a c26308a) {
            this.f88933a = c26308a.f88935a;
            this.f88934b = c26308a.f88936b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f88933a.equals(aVar.f88933a) && Objects.equals(this.f88934b, aVar.f88934b);
        }

        public final int hashCode() {
            int iHashCode = this.f88933a.hashCode() * 31;
            String str = this.f88934b;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }
    }

    /* JADX INFO: renamed from: z3.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public String f88937a;

        /* JADX INFO: renamed from: b */
        public Uri f88938b;

        /* JADX INFO: renamed from: c */
        public String f88939c;

        /* JADX INFO: renamed from: d */
        public c.a f88940d;

        /* JADX INFO: renamed from: e */
        public e.a f88941e;

        /* JADX INFO: renamed from: f */
        public List<C25708I> f88942f;

        /* JADX INFO: renamed from: g */
        public String f88943g;

        /* JADX INFO: renamed from: h */
        public AbstractC6765E<j> f88944h;

        /* JADX INFO: renamed from: i */
        public a f88945i;

        /* JADX INFO: renamed from: j */
        public long f88946j;

        /* JADX INFO: renamed from: k */
        public C25746y f88947k;

        /* JADX INFO: renamed from: l */
        public f.a f88948l;

        /* JADX INFO: renamed from: m */
        public h f88949m;

        /* JADX INFO: renamed from: a */
        public final C25744w m32163a() {
            g gVar;
            e.a aVar = this.f88941e;
            C1255m.m2211y(aVar.f88991b == null || aVar.f88990a != null);
            Uri uri = this.f88938b;
            if (uri != null) {
                e.a aVar2 = this.f88941e;
                gVar = new g(uri, this.f88939c, aVar2.f88990a != null ? new e(aVar2) : null, this.f88945i, this.f88942f, this.f88943g, this.f88944h, this.f88946j);
            } else {
                gVar = null;
            }
            String str = this.f88937a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            c.a aVar3 = this.f88940d;
            aVar3.getClass();
            d dVar = new d(aVar3);
            f.a aVar4 = this.f88948l;
            aVar4.getClass();
            f fVar = new f(aVar4);
            C25746y c25746y = this.f88947k;
            if (c25746y == null) {
                c25746y = C25746y.f89063L;
            }
            return new C25744w(str2, dVar, gVar, fVar, c25746y, this.f88949m);
        }
    }

    /* JADX INFO: renamed from: z3.w$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: i */
        public static final c f88950i = new c(new a());

        /* JADX INFO: renamed from: j */
        public static final String f88951j = Integer.toString(0, 36);

        /* JADX INFO: renamed from: k */
        public static final String f88952k = Integer.toString(1, 36);

        /* JADX INFO: renamed from: l */
        public static final String f88953l = Integer.toString(2, 36);

        /* JADX INFO: renamed from: m */
        public static final String f88954m = Integer.toString(3, 36);

        /* JADX INFO: renamed from: n */
        public static final String f88955n = Integer.toString(4, 36);

        /* JADX INFO: renamed from: o */
        public static final String f88956o = Integer.toString(5, 36);

        /* JADX INFO: renamed from: p */
        public static final String f88957p = Integer.toString(6, 36);

        /* JADX INFO: renamed from: q */
        public static final String f88958q = Integer.toString(7, 36);

        /* JADX INFO: renamed from: a */
        public final long f88959a;

        /* JADX INFO: renamed from: b */
        public final long f88960b;

        /* JADX INFO: renamed from: c */
        public final long f88961c;

        /* JADX INFO: renamed from: d */
        public final long f88962d;

        /* JADX INFO: renamed from: e */
        public final boolean f88963e;

        /* JADX INFO: renamed from: f */
        public final boolean f88964f;

        /* JADX INFO: renamed from: g */
        public final boolean f88965g;

        /* JADX INFO: renamed from: h */
        public final boolean f88966h;

        /* JADX INFO: renamed from: z3.w$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public long f88967a;

            /* JADX INFO: renamed from: b */
            public long f88968b = Long.MIN_VALUE;

            /* JADX INFO: renamed from: c */
            public boolean f88969c;

            /* JADX INFO: renamed from: d */
            public boolean f88970d;

            /* JADX INFO: renamed from: e */
            public boolean f88971e;

            /* JADX INFO: renamed from: f */
            public boolean f88972f;
        }

        public c(a aVar) {
            this.f88959a = C0519d0.m991e0(aVar.f88967a);
            this.f88961c = C0519d0.m991e0(aVar.f88968b);
            this.f88960b = aVar.f88967a;
            this.f88962d = aVar.f88968b;
            this.f88963e = aVar.f88969c;
            this.f88964f = aVar.f88970d;
            this.f88965g = aVar.f88971e;
            this.f88966h = aVar.f88972f;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f88960b == cVar.f88960b && this.f88962d == cVar.f88962d && this.f88963e == cVar.f88963e && this.f88964f == cVar.f88964f && this.f88965g == cVar.f88965g && this.f88966h == cVar.f88966h;
        }

        public final int hashCode() {
            long j10 = this.f88960b;
            int i10 = ((int) (j10 ^ (j10 >>> 32))) * 31;
            long j11 = this.f88962d;
            return ((((((((i10 + ((int) ((j11 >>> 32) ^ j11))) * 31) + (this.f88963e ? 1 : 0)) * 31) + (this.f88964f ? 1 : 0)) * 31) + (this.f88965g ? 1 : 0)) * 31) + (this.f88966h ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: z3.w$d */
    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public static final class d extends c {

        /* JADX INFO: renamed from: r */
        public static final d f88973r = new d(new c.a());
    }

    /* JADX INFO: renamed from: z3.w$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: i */
        public static final String f88974i;

        /* JADX INFO: renamed from: j */
        public static final String f88975j;

        /* JADX INFO: renamed from: k */
        public static final String f88976k;

        /* JADX INFO: renamed from: l */
        public static final String f88977l;

        /* JADX INFO: renamed from: m */
        public static final String f88978m;

        /* JADX INFO: renamed from: n */
        public static final String f88979n;

        /* JADX INFO: renamed from: o */
        public static final String f88980o;

        /* JADX INFO: renamed from: p */
        public static final String f88981p;

        /* JADX INFO: renamed from: a */
        public final UUID f88982a;

        /* JADX INFO: renamed from: b */
        public final Uri f88983b;

        /* JADX INFO: renamed from: c */
        public final AbstractC6767G<String, String> f88984c;

        /* JADX INFO: renamed from: d */
        public final boolean f88985d;

        /* JADX INFO: renamed from: e */
        public final boolean f88986e;

        /* JADX INFO: renamed from: f */
        public final boolean f88987f;

        /* JADX INFO: renamed from: g */
        public final AbstractC6765E<Integer> f88988g;

        /* JADX INFO: renamed from: h */
        public final byte[] f88989h;

        static {
            int i10 = C0519d0.f1713a;
            f88974i = Integer.toString(0, 36);
            f88975j = Integer.toString(1, 36);
            f88976k = Integer.toString(2, 36);
            f88977l = Integer.toString(3, 36);
            f88978m = Integer.toString(4, 36);
            f88979n = Integer.toString(5, 36);
            f88980o = Integer.toString(6, 36);
            f88981p = Integer.toString(7, 36);
        }

        public e(a aVar) {
            C1255m.m2211y((aVar.f88995f && aVar.f88991b == null) ? false : true);
            UUID uuid = aVar.f88990a;
            uuid.getClass();
            this.f88982a = uuid;
            this.f88983b = aVar.f88991b;
            this.f88984c = aVar.f88992c;
            this.f88985d = aVar.f88993d;
            this.f88987f = aVar.f88995f;
            this.f88986e = aVar.f88994e;
            this.f88988g = aVar.f88996g;
            byte[] bArr = aVar.f88997h;
            this.f88989h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        }

        /* JADX INFO: renamed from: a */
        public final a m32164a() {
            a aVar = new a();
            aVar.f88990a = this.f88982a;
            aVar.f88991b = this.f88983b;
            aVar.f88992c = this.f88984c;
            aVar.f88993d = this.f88985d;
            aVar.f88994e = this.f88986e;
            aVar.f88995f = this.f88987f;
            aVar.f88996g = this.f88988g;
            aVar.f88997h = this.f88989h;
            return aVar;
        }

        /* JADX INFO: renamed from: b */
        public final Bundle m32165b() {
            Bundle bundle = new Bundle();
            bundle.putString(f88974i, this.f88982a.toString());
            Uri uri = this.f88983b;
            if (uri != null) {
                bundle.putParcelable(f88975j, uri);
            }
            AbstractC6767G<String, String> abstractC6767G = this.f88984c;
            if (!abstractC6767G.isEmpty()) {
                Bundle bundle2 = new Bundle();
                for (Map.Entry entry : abstractC6767G.entrySet()) {
                    bundle2.putString((String) entry.getKey(), (String) entry.getValue());
                }
                bundle.putBundle(f88976k, bundle2);
            }
            boolean z10 = this.f88985d;
            if (z10) {
                bundle.putBoolean(f88977l, z10);
            }
            boolean z11 = this.f88986e;
            if (z11) {
                bundle.putBoolean(f88978m, z11);
            }
            boolean z12 = this.f88987f;
            if (z12) {
                bundle.putBoolean(f88979n, z12);
            }
            AbstractC6765E<Integer> abstractC6765E = this.f88988g;
            if (!abstractC6765E.isEmpty()) {
                bundle.putIntegerArrayList(f88980o, new ArrayList<>(abstractC6765E));
            }
            byte[] bArr = this.f88989h;
            if (bArr != null) {
                bundle.putByteArray(f88981p, bArr);
            }
            return bundle;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.f88982a.equals(eVar.f88982a) && Objects.equals(this.f88983b, eVar.f88983b) && Objects.equals(this.f88984c, eVar.f88984c) && this.f88985d == eVar.f88985d && this.f88987f == eVar.f88987f && this.f88986e == eVar.f88986e && this.f88988g.equals(eVar.f88988g) && Arrays.equals(this.f88989h, eVar.f88989h);
        }

        public final int hashCode() {
            int iHashCode = this.f88982a.hashCode() * 31;
            Uri uri = this.f88983b;
            return Arrays.hashCode(this.f88989h) + ((this.f88988g.hashCode() + ((((((((this.f88984c.hashCode() + ((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.f88985d ? 1 : 0)) * 31) + (this.f88987f ? 1 : 0)) * 31) + (this.f88986e ? 1 : 0)) * 31)) * 31);
        }

        /* JADX INFO: renamed from: z3.w$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public UUID f88990a;

            /* JADX INFO: renamed from: b */
            public Uri f88991b;

            /* JADX INFO: renamed from: c */
            public AbstractC6767G<String, String> f88992c;

            /* JADX INFO: renamed from: d */
            public boolean f88993d;

            /* JADX INFO: renamed from: e */
            public boolean f88994e;

            /* JADX INFO: renamed from: f */
            public boolean f88995f;

            /* JADX INFO: renamed from: g */
            public AbstractC6765E<Integer> f88996g;

            /* JADX INFO: renamed from: h */
            public byte[] f88997h;

            public a(UUID uuid) {
                this();
                this.f88990a = uuid;
            }

            @Deprecated
            public a() {
                this.f88992c = C6811m0.f23115g;
                this.f88994e = true;
                AbstractC6765E.b bVar = AbstractC6765E.f22962b;
                this.f88996g = C6809l0.f23112e;
            }
        }
    }

    /* JADX INFO: renamed from: z3.w$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: f */
        public static final f f88998f = new f(new a());

        /* JADX INFO: renamed from: g */
        public static final String f88999g;

        /* JADX INFO: renamed from: h */
        public static final String f89000h;

        /* JADX INFO: renamed from: i */
        public static final String f89001i;

        /* JADX INFO: renamed from: j */
        public static final String f89002j;

        /* JADX INFO: renamed from: k */
        public static final String f89003k;

        /* JADX INFO: renamed from: a */
        public final long f89004a;

        /* JADX INFO: renamed from: b */
        public final long f89005b;

        /* JADX INFO: renamed from: c */
        public final long f89006c;

        /* JADX INFO: renamed from: d */
        public final float f89007d;

        /* JADX INFO: renamed from: e */
        public final float f89008e;

        /* JADX INFO: renamed from: z3.w$f$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public long f89009a = C16311C.TIME_UNSET;

            /* JADX INFO: renamed from: b */
            public long f89010b = C16311C.TIME_UNSET;

            /* JADX INFO: renamed from: c */
            public long f89011c = C16311C.TIME_UNSET;

            /* JADX INFO: renamed from: d */
            public float f89012d = -3.4028235E38f;

            /* JADX INFO: renamed from: e */
            public float f89013e = -3.4028235E38f;
        }

        static {
            int i10 = C0519d0.f1713a;
            f88999g = Integer.toString(0, 36);
            f89000h = Integer.toString(1, 36);
            f89001i = Integer.toString(2, 36);
            f89002j = Integer.toString(3, 36);
            f89003k = Integer.toString(4, 36);
        }

        public f(a aVar) {
            long j10 = aVar.f89009a;
            long j11 = aVar.f89010b;
            long j12 = aVar.f89011c;
            float f10 = aVar.f89012d;
            float f11 = aVar.f89013e;
            this.f89004a = j10;
            this.f89005b = j11;
            this.f89006c = j12;
            this.f89007d = f10;
            this.f89008e = f11;
        }

        /* JADX INFO: renamed from: b */
        public static f m32166b(Bundle bundle) {
            a aVar = new a();
            f fVar = f88998f;
            aVar.f89009a = bundle.getLong(f88999g, fVar.f89004a);
            aVar.f89010b = bundle.getLong(f89000h, fVar.f89005b);
            aVar.f89011c = bundle.getLong(f89001i, fVar.f89006c);
            aVar.f89012d = bundle.getFloat(f89002j, fVar.f89007d);
            aVar.f89013e = bundle.getFloat(f89003k, fVar.f89008e);
            return new f(aVar);
        }

        /* JADX INFO: renamed from: a */
        public final a m32167a() {
            a aVar = new a();
            aVar.f89009a = this.f89004a;
            aVar.f89010b = this.f89005b;
            aVar.f89011c = this.f89006c;
            aVar.f89012d = this.f89007d;
            aVar.f89013e = this.f89008e;
            return aVar;
        }

        /* JADX INFO: renamed from: c */
        public final Bundle m32168c() {
            Bundle bundle = new Bundle();
            f fVar = f88998f;
            long j10 = fVar.f89004a;
            long j11 = this.f89004a;
            if (j11 != j10) {
                bundle.putLong(f88999g, j11);
            }
            long j12 = fVar.f89005b;
            long j13 = this.f89005b;
            if (j13 != j12) {
                bundle.putLong(f89000h, j13);
            }
            long j14 = fVar.f89006c;
            long j15 = this.f89006c;
            if (j15 != j14) {
                bundle.putLong(f89001i, j15);
            }
            float f10 = fVar.f89007d;
            float f11 = this.f89007d;
            if (f11 != f10) {
                bundle.putFloat(f89002j, f11);
            }
            float f12 = fVar.f89008e;
            float f13 = this.f89008e;
            if (f13 != f12) {
                bundle.putFloat(f89003k, f13);
            }
            return bundle;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.f89004a == fVar.f89004a && this.f89005b == fVar.f89005b && this.f89006c == fVar.f89006c && this.f89007d == fVar.f89007d && this.f89008e == fVar.f89008e;
        }

        public final int hashCode() {
            long j10 = this.f89004a;
            long j11 = this.f89005b;
            int i10 = ((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f89006c;
            int i11 = (i10 + ((int) ((j12 >>> 32) ^ j12))) * 31;
            float f10 = this.f89007d;
            int iFloatToIntBits = (i11 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
            float f11 = this.f89008e;
            return iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0);
        }
    }

    /* JADX INFO: renamed from: z3.w$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g {

        /* JADX INFO: renamed from: i */
        public static final String f89014i;

        /* JADX INFO: renamed from: j */
        public static final String f89015j;

        /* JADX INFO: renamed from: k */
        public static final String f89016k;

        /* JADX INFO: renamed from: l */
        public static final String f89017l;

        /* JADX INFO: renamed from: m */
        public static final String f89018m;

        /* JADX INFO: renamed from: n */
        public static final String f89019n;

        /* JADX INFO: renamed from: o */
        public static final String f89020o;

        /* JADX INFO: renamed from: p */
        public static final String f89021p;

        /* JADX INFO: renamed from: a */
        public final Uri f89022a;

        /* JADX INFO: renamed from: b */
        public final String f89023b;

        /* JADX INFO: renamed from: c */
        public final e f89024c;

        /* JADX INFO: renamed from: d */
        public final a f89025d;

        /* JADX INFO: renamed from: e */
        public final List<C25708I> f89026e;

        /* JADX INFO: renamed from: f */
        public final String f89027f;

        /* JADX INFO: renamed from: g */
        public final AbstractC6765E<j> f89028g;

        /* JADX INFO: renamed from: h */
        public final long f89029h;

        static {
            int i10 = C0519d0.f1713a;
            f89014i = Integer.toString(0, 36);
            f89015j = Integer.toString(1, 36);
            f89016k = Integer.toString(2, 36);
            f89017l = Integer.toString(3, 36);
            f89018m = Integer.toString(4, 36);
            f89019n = Integer.toString(5, 36);
            f89020o = Integer.toString(6, 36);
            f89021p = Integer.toString(7, 36);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public g(Uri uri, String str, e eVar, a aVar, List list, String str2, AbstractC6765E abstractC6765E, long j10) {
            this.f89022a = uri;
            this.f89023b = C25700A.m32069n(str);
            this.f89024c = eVar;
            this.f89025d = aVar;
            this.f89026e = list;
            this.f89027f = str2;
            this.f89028g = abstractC6765E;
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            AbstractC6765E.a aVar2 = new AbstractC6765E.a();
            for (int i10 = 0; i10 < abstractC6765E.size(); i10++) {
                j jVar = (j) abstractC6765E.get(i10);
                j.a aVar3 = new j.a();
                aVar3.f89054a = jVar.f89047a;
                aVar3.f89055b = jVar.f89048b;
                aVar3.f89056c = jVar.f89049c;
                aVar3.f89057d = jVar.f89050d;
                aVar3.f89058e = jVar.f89051e;
                aVar3.f89059f = jVar.f89052f;
                aVar3.f89060g = jVar.f89053g;
                aVar2.m9111c(new i(aVar3));
            }
            aVar2.m9128g();
            this.f89029h = j10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return this.f89022a.equals(gVar.f89022a) && Objects.equals(this.f89023b, gVar.f89023b) && Objects.equals(this.f89024c, gVar.f89024c) && Objects.equals(this.f89025d, gVar.f89025d) && this.f89026e.equals(gVar.f89026e) && Objects.equals(this.f89027f, gVar.f89027f) && this.f89028g.equals(gVar.f89028g) && this.f89029h == gVar.f89029h;
        }

        public final int hashCode() {
            int iHashCode = this.f89022a.hashCode() * 31;
            String str = this.f89023b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            e eVar = this.f89024c;
            int iHashCode3 = (iHashCode2 + (eVar == null ? 0 : eVar.hashCode())) * 31;
            a aVar = this.f89025d;
            int iHashCode4 = (this.f89026e.hashCode() + ((iHashCode3 + (aVar == null ? 0 : aVar.hashCode())) * 31)) * 31;
            String str2 = this.f89027f;
            return (int) ((((long) ((this.f89028g.hashCode() + ((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31)) * 31) + this.f89029h);
        }
    }

    /* JADX INFO: renamed from: z3.w$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h {

        /* JADX INFO: renamed from: d */
        public static final h f89030d = new h(new a());

        /* JADX INFO: renamed from: e */
        public static final String f89031e;

        /* JADX INFO: renamed from: f */
        public static final String f89032f;

        /* JADX INFO: renamed from: g */
        public static final String f89033g;

        /* JADX INFO: renamed from: a */
        public final Uri f89034a;

        /* JADX INFO: renamed from: b */
        public final String f89035b;

        /* JADX INFO: renamed from: c */
        public final Bundle f89036c;

        /* JADX INFO: renamed from: z3.w$h$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public Uri f89037a;

            /* JADX INFO: renamed from: b */
            public String f89038b;

            /* JADX INFO: renamed from: c */
            public Bundle f89039c;
        }

        static {
            int i10 = C0519d0.f1713a;
            f89031e = Integer.toString(0, 36);
            f89032f = Integer.toString(1, 36);
            f89033g = Integer.toString(2, 36);
        }

        public h(a aVar) {
            this.f89034a = aVar.f89037a;
            this.f89035b = aVar.f89038b;
            this.f89036c = aVar.f89039c;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            if (Objects.equals(this.f89034a, hVar.f89034a) && Objects.equals(this.f89035b, hVar.f89035b)) {
                if ((this.f89036c == null) == (hVar.f89036c == null)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            Uri uri = this.f89034a;
            int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            String str = this.f89035b;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.f89036c != null ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: z3.w$i */
    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public static final class i extends j {
    }

    /* JADX INFO: renamed from: z3.w$j */
    /* JADX INFO: compiled from: MusicApp */
    public static class j {

        /* JADX INFO: renamed from: h */
        public static final String f89040h;

        /* JADX INFO: renamed from: i */
        public static final String f89041i;

        /* JADX INFO: renamed from: j */
        public static final String f89042j;

        /* JADX INFO: renamed from: k */
        public static final String f89043k;

        /* JADX INFO: renamed from: l */
        public static final String f89044l;

        /* JADX INFO: renamed from: m */
        public static final String f89045m;

        /* JADX INFO: renamed from: n */
        public static final String f89046n;

        /* JADX INFO: renamed from: a */
        public final Uri f89047a;

        /* JADX INFO: renamed from: b */
        public final String f89048b;

        /* JADX INFO: renamed from: c */
        public final String f89049c;

        /* JADX INFO: renamed from: d */
        public final int f89050d;

        /* JADX INFO: renamed from: e */
        public final int f89051e;

        /* JADX INFO: renamed from: f */
        public final String f89052f;

        /* JADX INFO: renamed from: g */
        public final String f89053g;

        /* JADX INFO: renamed from: z3.w$j$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public Uri f89054a;

            /* JADX INFO: renamed from: b */
            public String f89055b;

            /* JADX INFO: renamed from: c */
            public String f89056c;

            /* JADX INFO: renamed from: d */
            public int f89057d;

            /* JADX INFO: renamed from: e */
            public int f89058e;

            /* JADX INFO: renamed from: f */
            public String f89059f;

            /* JADX INFO: renamed from: g */
            public String f89060g;
        }

        static {
            int i10 = C0519d0.f1713a;
            f89040h = Integer.toString(0, 36);
            f89041i = Integer.toString(1, 36);
            f89042j = Integer.toString(2, 36);
            f89043k = Integer.toString(3, 36);
            f89044l = Integer.toString(4, 36);
            f89045m = Integer.toString(5, 36);
            f89046n = Integer.toString(6, 36);
        }

        public j(a aVar) {
            this.f89047a = aVar.f89054a;
            this.f89048b = aVar.f89055b;
            this.f89049c = aVar.f89056c;
            this.f89050d = aVar.f89057d;
            this.f89051e = aVar.f89058e;
            this.f89052f = aVar.f89059f;
            this.f89053g = aVar.f89060g;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return this.f89047a.equals(jVar.f89047a) && Objects.equals(this.f89048b, jVar.f89048b) && Objects.equals(this.f89049c, jVar.f89049c) && this.f89050d == jVar.f89050d && this.f89051e == jVar.f89051e && Objects.equals(this.f89052f, jVar.f89052f) && Objects.equals(this.f89053g, jVar.f89053g);
        }

        public final int hashCode() {
            int iHashCode = this.f89047a.hashCode() * 31;
            String str = this.f89048b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f89049c;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f89050d) * 31) + this.f89051e) * 31;
            String str3 = this.f89052f;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f89053g;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }
    }

    static {
        c.a aVar = new c.a();
        C6811m0 c6811m0 = C6811m0.f23115g;
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        C6809l0 c6809l0 = C6809l0.f23112e;
        List list = Collections.EMPTY_LIST;
        C6809l0 c6809l1 = C6809l0.f23112e;
        f.a aVar2 = new f.a();
        f88918g = new C25744w("", new d(aVar), null, new f(aVar2), C25746y.f89063L, h.f89030d);
        f88919h = Integer.toString(0, 36);
        f88920i = Integer.toString(1, 36);
        f88921j = Integer.toString(2, 36);
        f88922k = Integer.toString(3, 36);
        f88923l = Integer.toString(4, 36);
        f88924m = Integer.toString(5, 36);
    }

    public C25744w(String str, d dVar, g gVar, f fVar, C25746y c25746y, h hVar) {
        this.f88925a = str;
        this.f88926b = gVar;
        this.f88927c = fVar;
        this.f88928d = c25746y;
        this.f88929e = dVar;
        this.f88930f = hVar;
    }

    /* JADX INFO: renamed from: b */
    public static C25744w m32159b(int i10, Bundle bundle) {
        d dVar;
        h hVar;
        Map mapM9132b;
        e eVar;
        a aVar;
        C6809l0 c6809l0M9128g;
        C6809l0 c6809l0M1019a;
        g gVar;
        String string = bundle.getString(f88919h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(f88920i);
        f fVarM32166b = bundle2 == null ? f.f88998f : f.m32166b(bundle2);
        Bundle bundle3 = bundle.getBundle(f88921j);
        C25746y c25746yM32170b = bundle3 == null ? C25746y.f89063L : C25746y.m32170b(i10, bundle3);
        Bundle bundle4 = bundle.getBundle(f88922k);
        if (bundle4 == null) {
            dVar = d.f88973r;
        } else {
            c.a aVar2 = new c.a();
            c cVar = c.f88950i;
            long jM969N = C0519d0.m969N(bundle4.getLong(c.f88951j, cVar.f88959a));
            C1255m.m2200n(jM969N >= 0);
            aVar2.f88967a = jM969N;
            long jM969N2 = C0519d0.m969N(bundle4.getLong(c.f88952k, cVar.f88961c));
            C1255m.m2200n(jM969N2 == Long.MIN_VALUE || jM969N2 >= 0);
            aVar2.f88968b = jM969N2;
            aVar2.f88969c = bundle4.getBoolean(c.f88953l, cVar.f88963e);
            aVar2.f88970d = bundle4.getBoolean(c.f88954m, cVar.f88964f);
            aVar2.f88971e = bundle4.getBoolean(c.f88955n, cVar.f88965g);
            aVar2.f88972f = bundle4.getBoolean(c.f88958q, cVar.f88966h);
            String str = c.f88956o;
            long j10 = cVar.f88960b;
            long j11 = bundle4.getLong(str, j10);
            if (j11 != j10) {
                C1255m.m2200n(j11 >= 0);
                aVar2.f88967a = j11;
            }
            String str2 = c.f88957p;
            long j12 = cVar.f88962d;
            long j13 = bundle4.getLong(str2, j12);
            if (j13 != j12) {
                C1255m.m2200n(j13 == Long.MIN_VALUE || j13 >= 0);
                aVar2.f88968b = j13;
            }
            dVar = new d(aVar2);
        }
        d dVar2 = dVar;
        Bundle bundle5 = bundle.getBundle(f88923l);
        if (bundle5 == null) {
            hVar = h.f89030d;
        } else {
            h.a aVar3 = new h.a();
            aVar3.f89037a = (Uri) bundle5.getParcelable(h.f89031e);
            aVar3.f89038b = bundle5.getString(h.f89032f);
            aVar3.f89039c = C0519d0.m1000n(bundle5.getBundle(h.f89033g));
            hVar = new h(aVar3);
        }
        h hVar2 = hVar;
        Bundle bundle6 = bundle.getBundle(f88924m);
        if (bundle6 == null) {
            gVar = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(g.f89016k);
            if (bundle7 == null) {
                eVar = null;
            } else {
                String string2 = bundle7.getString(e.f88974i);
                string2.getClass();
                UUID uuidFromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(e.f88975j);
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(e.f88976k);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    mapM9132b = C6811m0.f23115g;
                } else {
                    HashMap map = new HashMap();
                    if (bundle9 != bundle8) {
                        for (String str3 : bundle9.keySet()) {
                            String string3 = bundle9.getString(str3);
                            if (string3 != null) {
                                map.put(str3, string3);
                            }
                        }
                    }
                    mapM9132b = AbstractC6767G.m9132b(map);
                }
                boolean z10 = bundle7.getBoolean(e.f88977l, false);
                boolean z11 = bundle7.getBoolean(e.f88978m, false);
                boolean z12 = bundle7.getBoolean(e.f88979n, false);
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(e.f88980o);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                AbstractC6765E abstractC6765EM9125y = AbstractC6765E.m9125y(arrayList);
                byte[] byteArray = bundle7.getByteArray(e.f88981p);
                e.a aVar4 = new e.a(uuidFromString);
                aVar4.f88991b = uri;
                aVar4.f88992c = AbstractC6767G.m9132b(mapM9132b);
                aVar4.f88993d = z10;
                aVar4.f88995f = z12;
                aVar4.f88994e = z11;
                aVar4.f88996g = AbstractC6765E.m9125y(abstractC6765EM9125y);
                aVar4.f88997h = byteArray != null ? Arrays.copyOf(byteArray, byteArray.length) : null;
                eVar = new e(aVar4);
            }
            Bundle bundle10 = bundle6.getBundle(g.f89017l);
            if (bundle10 == null) {
                aVar = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(a.f88931c);
                uri2.getClass();
                String string4 = bundle10.getString(a.f88932d);
                a.C26308a c26308a = new a.C26308a();
                c26308a.f88935a = uri2;
                c26308a.f88936b = string4;
                aVar = new a(c26308a);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(g.f89018m);
            if (parcelableArrayList == null) {
                AbstractC6765E.b bVar = AbstractC6765E.f22962b;
                c6809l0M9128g = C6809l0.f23112e;
            } else {
                AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
                AbstractC6765E.a aVar5 = new AbstractC6765E.a();
                for (int i11 = 0; i11 < parcelableArrayList.size(); i11++) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i11);
                    bundle11.getClass();
                    aVar5.m9111c(new C25708I(bundle11.getInt(C25708I.f88402d, 0), bundle11.getInt(C25708I.f88403e, 0), bundle11.getInt(C25708I.f88404f, 0)));
                }
                c6809l0M9128g = aVar5.m9128g();
            }
            C6809l0 c6809l0 = c6809l0M9128g;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(g.f89020o);
            if (parcelableArrayList2 == null) {
                AbstractC6765E.b bVar3 = AbstractC6765E.f22962b;
                c6809l0M1019a = C6809l0.f23112e;
            } else {
                c6809l0M1019a = C0526h.m1019a(new C0004e(9), parcelableArrayList2);
            }
            C6809l0 c6809l1 = c6809l0M1019a;
            long j14 = bundle6.getLong(g.f89021p, C16311C.TIME_UNSET);
            Uri uri3 = (Uri) bundle6.getParcelable(g.f89014i);
            uri3.getClass();
            gVar = new g(uri3, bundle6.getString(g.f89015j), eVar, aVar, c6809l0, bundle6.getString(g.f89019n), c6809l1, j14);
        }
        return new C25744w(string, dVar2, gVar, fVarM32166b, c25746yM32170b, hVar2);
    }

    /* JADX INFO: renamed from: c */
    public static C25744w m32160c(String str) {
        g gVar;
        c.a aVar = new c.a();
        e.a aVar2 = new e.a();
        List list = Collections.EMPTY_LIST;
        C6809l0 c6809l0 = C6809l0.f23112e;
        f.a aVar3 = new f.a();
        h hVar = h.f89030d;
        Uri uri = str == null ? null : Uri.parse(str);
        C1255m.m2211y(aVar2.f88991b == null || aVar2.f88990a != null);
        e eVar = null;
        if (uri != null) {
            if (aVar2.f88990a != null) {
                eVar = new e(aVar2);
            }
            gVar = new g(uri, null, eVar, null, list, null, c6809l0, C16311C.TIME_UNSET);
        } else {
            gVar = null;
        }
        return new C25744w("", new d(aVar), gVar, new f(aVar3), C25746y.f89063L, hVar);
    }

    /* JADX INFO: renamed from: a */
    public final b m32161a() {
        b bVar = new b();
        bVar.f88940d = new c.a();
        bVar.f88941e = new e.a();
        bVar.f88942f = Collections.EMPTY_LIST;
        bVar.f88944h = C6809l0.f23112e;
        bVar.f88948l = new f.a();
        bVar.f88949m = h.f89030d;
        bVar.f88946j = C16311C.TIME_UNSET;
        c.a aVar = new c.a();
        d dVar = this.f88929e;
        aVar.f88967a = dVar.f88960b;
        aVar.f88968b = dVar.f88962d;
        aVar.f88969c = dVar.f88963e;
        aVar.f88970d = dVar.f88964f;
        aVar.f88971e = dVar.f88965g;
        aVar.f88972f = dVar.f88966h;
        bVar.f88940d = aVar;
        bVar.f88937a = this.f88925a;
        bVar.f88947k = this.f88928d;
        bVar.f88948l = this.f88927c.m32167a();
        bVar.f88949m = this.f88930f;
        g gVar = this.f88926b;
        if (gVar != null) {
            bVar.f88943g = gVar.f89027f;
            bVar.f88939c = gVar.f89023b;
            bVar.f88938b = gVar.f89022a;
            bVar.f88942f = gVar.f89026e;
            bVar.f88944h = gVar.f89028g;
            e eVar = gVar.f89024c;
            bVar.f88941e = eVar != null ? eVar.m32164a() : new e.a();
            bVar.f88945i = gVar.f89025d;
            bVar.f88946j = gVar.f89029h;
        }
        return bVar;
    }

    /* JADX INFO: renamed from: d */
    public final Bundle m32162d(int i10, boolean z10) {
        g gVar;
        Bundle bundle = new Bundle();
        String str = this.f88925a;
        if (!str.equals("")) {
            bundle.putString(f88919h, str);
        }
        f fVar = f.f88998f;
        f fVar2 = this.f88927c;
        if (!fVar2.equals(fVar)) {
            bundle.putBundle(f88920i, fVar2.m32168c());
        }
        C25746y c25746y = C25746y.f89063L;
        C25746y c25746y2 = this.f88928d;
        if (!c25746y2.equals(c25746y)) {
            bundle.putBundle(f88921j, c25746y2.m32172c(i10));
        }
        c cVar = c.f88950i;
        d dVar = this.f88929e;
        if (!dVar.equals(cVar)) {
            Bundle bundle2 = new Bundle();
            long j10 = cVar.f88959a;
            long j11 = dVar.f88959a;
            if (j11 != j10) {
                bundle2.putLong(c.f88951j, j11);
            }
            long j12 = cVar.f88961c;
            long j13 = dVar.f88961c;
            if (j13 != j12) {
                bundle2.putLong(c.f88952k, j13);
            }
            long j14 = cVar.f88960b;
            long j15 = dVar.f88960b;
            if (j15 != j14) {
                bundle2.putLong(c.f88956o, j15);
            }
            long j16 = cVar.f88962d;
            long j17 = dVar.f88962d;
            if (j17 != j16) {
                bundle2.putLong(c.f88957p, j17);
            }
            boolean z11 = cVar.f88963e;
            boolean z12 = dVar.f88963e;
            if (z12 != z11) {
                bundle2.putBoolean(c.f88953l, z12);
            }
            boolean z13 = cVar.f88964f;
            boolean z14 = dVar.f88964f;
            if (z14 != z13) {
                bundle2.putBoolean(c.f88954m, z14);
            }
            boolean z15 = cVar.f88965g;
            boolean z16 = dVar.f88965g;
            if (z16 != z15) {
                bundle2.putBoolean(c.f88955n, z16);
            }
            boolean z17 = cVar.f88966h;
            boolean z18 = dVar.f88966h;
            if (z18 != z17) {
                bundle2.putBoolean(c.f88958q, z18);
            }
            bundle.putBundle(f88922k, bundle2);
        }
        h hVar = h.f89030d;
        h hVar2 = this.f88930f;
        if (!hVar2.equals(hVar)) {
            Bundle bundle3 = new Bundle();
            Uri uri = hVar2.f89034a;
            if (uri != null) {
                bundle3.putParcelable(h.f89031e, uri);
            }
            String str2 = hVar2.f89035b;
            if (str2 != null) {
                bundle3.putString(h.f89032f, str2);
            }
            Bundle bundle4 = hVar2.f89036c;
            if (bundle4 != null) {
                bundle3.putBundle(h.f89033g, bundle4);
            }
            bundle.putBundle(f88923l, bundle3);
        }
        if (z10 && (gVar = this.f88926b) != null) {
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(g.f89014i, gVar.f89022a);
            String str3 = gVar.f89023b;
            if (str3 != null) {
                bundle5.putString(g.f89015j, str3);
            }
            e eVar = gVar.f89024c;
            if (eVar != null) {
                bundle5.putBundle(g.f89016k, eVar.m32165b());
            }
            a aVar = gVar.f89025d;
            if (aVar != null) {
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(a.f88931c, aVar.f88933a);
                String str4 = aVar.f88934b;
                if (str4 != null) {
                    bundle6.putString(a.f88932d, str4);
                }
                bundle5.putBundle(g.f89017l, bundle6);
            }
            List<C25708I> list = gVar.f89026e;
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(g.f89018m, C0526h.m1020b(list, new C0001b()));
            }
            String str5 = gVar.f89027f;
            if (str5 != null) {
                bundle5.putString(g.f89019n, str5);
            }
            AbstractC6765E<j> abstractC6765E = gVar.f89028g;
            if (!abstractC6765E.isEmpty()) {
                bundle5.putParcelableArrayList(g.f89020o, C0526h.m1020b(abstractC6765E, new C0002c()));
            }
            long j18 = gVar.f89029h;
            if (j18 != C16311C.TIME_UNSET) {
                bundle5.putLong(g.f89021p, j18);
            }
            bundle.putBundle(f88924m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25744w)) {
            return false;
        }
        C25744w c25744w = (C25744w) obj;
        return Objects.equals(this.f88925a, c25744w.f88925a) && this.f88929e.equals(c25744w.f88929e) && Objects.equals(this.f88926b, c25744w.f88926b) && Objects.equals(this.f88927c, c25744w.f88927c) && Objects.equals(this.f88928d, c25744w.f88928d) && Objects.equals(this.f88930f, c25744w.f88930f);
    }

    public final int hashCode() {
        int iHashCode = this.f88925a.hashCode() * 31;
        g gVar = this.f88926b;
        return this.f88930f.hashCode() + ((this.f88928d.hashCode() + ((this.f88929e.hashCode() + ((this.f88927c.hashCode() + ((iHashCode + (gVar != null ? gVar.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }
}
