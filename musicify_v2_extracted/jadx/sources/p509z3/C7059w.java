package p509z3;

import C3.C0990h;
import C3.d0;
import F3.m;
import Uf.E;
import Uf.G;
import Uf.l0;
import Uf.m0;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: renamed from: z3.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7059w {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C7059w f86983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f86984h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f86985i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f86986j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f86987k;
    public static final String l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f86988m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f86989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f86990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f86991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f86992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f86993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f86994f;

    /* JADX INFO: renamed from: z3.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f86995c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final String f86996d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f86997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f86998b;

        /* JADX INFO: renamed from: z3.w$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0918a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Uri f86999a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public String f87000b;
        }

        static {
            int i10 = d0.f1720a;
            f86995c = Integer.toString(0, 36);
            f86996d = Integer.toString(1, 36);
        }

        public a(C0918a c0918a) {
            this.f86997a = c0918a.f86999a;
            this.f86998b = c0918a.f87000b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f86997a.equals(aVar.f86997a) && Objects.equals(this.f86998b, aVar.f86998b);
        }

        public final int hashCode() {
            int iHashCode = this.f86997a.hashCode() * 31;
            String str = this.f86998b;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }
    }

    /* JADX INFO: renamed from: z3.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f87001a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Uri f87002b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f87003c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c.a f87004d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public e.a f87005e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public List<I> f87006f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f87007g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public E<j> f87008h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public a f87009i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f87010j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public y f87011k;
        public f.a l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public h f87012m;

        public final C7059w a() {
            g gVar;
            e.a aVar = this.f87005e;
            m.y(aVar.f87052b == null || aVar.f87051a != null);
            Uri uri = this.f87002b;
            if (uri != null) {
                e.a aVar2 = this.f87005e;
                gVar = new g(uri, this.f87003c, aVar2.f87051a != null ? new e(aVar2) : null, this.f87009i, this.f87006f, this.f87007g, this.f87008h, this.f87010j);
            } else {
                gVar = null;
            }
            String str = this.f87001a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            c.a aVar3 = this.f87004d;
            aVar3.getClass();
            d dVar = new d(aVar3);
            f.a aVar4 = this.l;
            aVar4.getClass();
            f fVar = new f(aVar4);
            y yVar = this.f87011k;
            if (yVar == null) {
                yVar = y.f87122L;
            }
            return new C7059w(str2, dVar, gVar, fVar, yVar, this.f87012m);
        }
    }

    /* JADX INFO: renamed from: z3.w$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final c f87013i = new c(new a());

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final String f87014j = Integer.toString(0, 36);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final String f87015k = Integer.toString(1, 36);
        public static final String l = Integer.toString(2, 36);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final String f87016m = Integer.toString(3, 36);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final String f87017n = Integer.toString(4, 36);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final String f87018o = Integer.toString(5, 36);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final String f87019p = Integer.toString(6, 36);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final String f87020q = Integer.toString(7, 36);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f87021a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f87022b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f87023c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f87024d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f87025e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f87026f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f87027g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f87028h;

        /* JADX INFO: renamed from: z3.w$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public long f87029a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public long f87030b = Long.MIN_VALUE;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f87031c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f87032d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public boolean f87033e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public boolean f87034f;
        }

        public c(a aVar) {
            this.f87021a = d0.e0(aVar.f87029a);
            this.f87023c = d0.e0(aVar.f87030b);
            this.f87022b = aVar.f87029a;
            this.f87024d = aVar.f87030b;
            this.f87025e = aVar.f87031c;
            this.f87026f = aVar.f87032d;
            this.f87027g = aVar.f87033e;
            this.f87028h = aVar.f87034f;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f87022b == cVar.f87022b && this.f87024d == cVar.f87024d && this.f87025e == cVar.f87025e && this.f87026f == cVar.f87026f && this.f87027g == cVar.f87027g && this.f87028h == cVar.f87028h;
        }

        public final int hashCode() {
            long j10 = this.f87022b;
            int i10 = ((int) (j10 ^ (j10 >>> 32))) * 31;
            long j11 = this.f87024d;
            return ((((((((i10 + ((int) ((j11 >>> 32) ^ j11))) * 31) + (this.f87025e ? 1 : 0)) * 31) + (this.f87026f ? 1 : 0)) * 31) + (this.f87027g ? 1 : 0)) * 31) + (this.f87028h ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: z3.w$d */
    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public static final class d extends c {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final d f87035r = new d(new c.a());
    }

    /* JADX INFO: renamed from: z3.w$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final String f87036i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final String f87037j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final String f87038k;
        public static final String l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final String f87039m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final String f87040n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final String f87041o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final String f87042p;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f87043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Uri f87044b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final G<String, String> f87045c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f87046d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f87047e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f87048f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final E<Integer> f87049g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final byte[] f87050h;

        static {
            int i10 = d0.f1720a;
            f87036i = Integer.toString(0, 36);
            f87037j = Integer.toString(1, 36);
            f87038k = Integer.toString(2, 36);
            l = Integer.toString(3, 36);
            f87039m = Integer.toString(4, 36);
            f87040n = Integer.toString(5, 36);
            f87041o = Integer.toString(6, 36);
            f87042p = Integer.toString(7, 36);
        }

        public e(a aVar) {
            m.y((aVar.f87056f && aVar.f87052b == null) ? false : true);
            UUID uuid = aVar.f87051a;
            uuid.getClass();
            this.f87043a = uuid;
            this.f87044b = aVar.f87052b;
            this.f87045c = aVar.f87053c;
            this.f87046d = aVar.f87054d;
            this.f87048f = aVar.f87056f;
            this.f87047e = aVar.f87055e;
            this.f87049g = aVar.f87057g;
            byte[] bArr = aVar.f87058h;
            this.f87050h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        }

        public final a a() {
            a aVar = new a();
            aVar.f87051a = this.f87043a;
            aVar.f87052b = this.f87044b;
            aVar.f87053c = this.f87045c;
            aVar.f87054d = this.f87046d;
            aVar.f87055e = this.f87047e;
            aVar.f87056f = this.f87048f;
            aVar.f87057g = this.f87049g;
            aVar.f87058h = this.f87050h;
            return aVar;
        }

        public final Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putString(f87036i, this.f87043a.toString());
            Uri uri = this.f87044b;
            if (uri != null) {
                bundle.putParcelable(f87037j, uri);
            }
            G<String, String> g10 = this.f87045c;
            if (!g10.isEmpty()) {
                Bundle bundle2 = new Bundle();
                for (Map.Entry entry : g10.entrySet()) {
                    bundle2.putString((String) entry.getKey(), (String) entry.getValue());
                }
                bundle.putBundle(f87038k, bundle2);
            }
            boolean z10 = this.f87046d;
            if (z10) {
                bundle.putBoolean(l, z10);
            }
            boolean z11 = this.f87047e;
            if (z11) {
                bundle.putBoolean(f87039m, z11);
            }
            boolean z12 = this.f87048f;
            if (z12) {
                bundle.putBoolean(f87040n, z12);
            }
            E<Integer> e10 = this.f87049g;
            if (!e10.isEmpty()) {
                bundle.putIntegerArrayList(f87041o, new ArrayList<>(e10));
            }
            byte[] bArr = this.f87050h;
            if (bArr != null) {
                bundle.putByteArray(f87042p, bArr);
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
            return this.f87043a.equals(eVar.f87043a) && Objects.equals(this.f87044b, eVar.f87044b) && Objects.equals(this.f87045c, eVar.f87045c) && this.f87046d == eVar.f87046d && this.f87048f == eVar.f87048f && this.f87047e == eVar.f87047e && this.f87049g.equals(eVar.f87049g) && Arrays.equals(this.f87050h, eVar.f87050h);
        }

        public final int hashCode() {
            int iHashCode = this.f87043a.hashCode() * 31;
            Uri uri = this.f87044b;
            return Arrays.hashCode(this.f87050h) + ((this.f87049g.hashCode() + ((((((((this.f87045c.hashCode() + ((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.f87046d ? 1 : 0)) * 31) + (this.f87048f ? 1 : 0)) * 31) + (this.f87047e ? 1 : 0)) * 31)) * 31);
        }

        /* JADX INFO: renamed from: z3.w$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public UUID f87051a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Uri f87052b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public G<String, String> f87053c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f87054d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public boolean f87055e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public boolean f87056f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public E<Integer> f87057g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public byte[] f87058h;

            public a(UUID uuid) {
                this();
                this.f87051a = uuid;
            }

            @Deprecated
            public a() {
                this.f87053c = m0.f22823g;
                this.f87055e = true;
                E.b bVar = E.f22670b;
                this.f87057g = l0.f22820e;
            }
        }
    }

    /* JADX INFO: renamed from: z3.w$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final f f87059f = new f(new a());

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final String f87060g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final String f87061h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final String f87062i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final String f87063j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final String f87064k;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f87065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f87066b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f87067c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f87068d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f87069e;

        /* JADX INFO: renamed from: z3.w$f$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public long f87070a = C.TIME_UNSET;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public long f87071b = C.TIME_UNSET;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public long f87072c = C.TIME_UNSET;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public float f87073d = -3.4028235E38f;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public float f87074e = -3.4028235E38f;
        }

        static {
            int i10 = d0.f1720a;
            f87060g = Integer.toString(0, 36);
            f87061h = Integer.toString(1, 36);
            f87062i = Integer.toString(2, 36);
            f87063j = Integer.toString(3, 36);
            f87064k = Integer.toString(4, 36);
        }

        public f(a aVar) {
            long j10 = aVar.f87070a;
            long j11 = aVar.f87071b;
            long j12 = aVar.f87072c;
            float f10 = aVar.f87073d;
            float f11 = aVar.f87074e;
            this.f87065a = j10;
            this.f87066b = j11;
            this.f87067c = j12;
            this.f87068d = f10;
            this.f87069e = f11;
        }

        public static f b(Bundle bundle) {
            a aVar = new a();
            f fVar = f87059f;
            aVar.f87070a = bundle.getLong(f87060g, fVar.f87065a);
            aVar.f87071b = bundle.getLong(f87061h, fVar.f87066b);
            aVar.f87072c = bundle.getLong(f87062i, fVar.f87067c);
            aVar.f87073d = bundle.getFloat(f87063j, fVar.f87068d);
            aVar.f87074e = bundle.getFloat(f87064k, fVar.f87069e);
            return new f(aVar);
        }

        public final a a() {
            a aVar = new a();
            aVar.f87070a = this.f87065a;
            aVar.f87071b = this.f87066b;
            aVar.f87072c = this.f87067c;
            aVar.f87073d = this.f87068d;
            aVar.f87074e = this.f87069e;
            return aVar;
        }

        public final Bundle c() {
            Bundle bundle = new Bundle();
            f fVar = f87059f;
            long j10 = fVar.f87065a;
            long j11 = this.f87065a;
            if (j11 != j10) {
                bundle.putLong(f87060g, j11);
            }
            long j12 = fVar.f87066b;
            long j13 = this.f87066b;
            if (j13 != j12) {
                bundle.putLong(f87061h, j13);
            }
            long j14 = fVar.f87067c;
            long j15 = this.f87067c;
            if (j15 != j14) {
                bundle.putLong(f87062i, j15);
            }
            float f10 = fVar.f87068d;
            float f11 = this.f87068d;
            if (f11 != f10) {
                bundle.putFloat(f87063j, f11);
            }
            float f12 = fVar.f87069e;
            float f13 = this.f87069e;
            if (f13 != f12) {
                bundle.putFloat(f87064k, f13);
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
            return this.f87065a == fVar.f87065a && this.f87066b == fVar.f87066b && this.f87067c == fVar.f87067c && this.f87068d == fVar.f87068d && this.f87069e == fVar.f87069e;
        }

        public final int hashCode() {
            long j10 = this.f87065a;
            long j11 = this.f87066b;
            int i10 = ((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f87067c;
            int i11 = (i10 + ((int) ((j12 >>> 32) ^ j12))) * 31;
            float f10 = this.f87068d;
            int iFloatToIntBits = (i11 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
            float f11 = this.f87069e;
            return iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0);
        }
    }

    /* JADX INFO: renamed from: z3.w$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final String f87075i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final String f87076j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final String f87077k;
        public static final String l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final String f87078m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final String f87079n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final String f87080o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final String f87081p;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f87082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f87083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final e f87084c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final a f87085d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List<I> f87086e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f87087f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final E<j> f87088g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f87089h;

        static {
            int i10 = d0.f1720a;
            f87075i = Integer.toString(0, 36);
            f87076j = Integer.toString(1, 36);
            f87077k = Integer.toString(2, 36);
            l = Integer.toString(3, 36);
            f87078m = Integer.toString(4, 36);
            f87079n = Integer.toString(5, 36);
            f87080o = Integer.toString(6, 36);
            f87081p = Integer.toString(7, 36);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public g(Uri uri, String str, e eVar, a aVar, List list, String str2, E e10, long j10) {
            this.f87082a = uri;
            this.f87083b = A.n(str);
            this.f87084c = eVar;
            this.f87085d = aVar;
            this.f87086e = list;
            this.f87087f = str2;
            this.f87088g = e10;
            E.b bVar = E.f22670b;
            E.a aVar2 = new E.a();
            for (int i10 = 0; i10 < e10.size(); i10++) {
                j jVar = (j) e10.get(i10);
                j.a aVar3 = new j.a();
                aVar3.f87113a = jVar.f87106a;
                aVar3.f87114b = jVar.f87107b;
                aVar3.f87115c = jVar.f87108c;
                aVar3.f87116d = jVar.f87109d;
                aVar3.f87117e = jVar.f87110e;
                aVar3.f87118f = jVar.f87111f;
                aVar3.f87119g = jVar.f87112g;
                aVar2.c(new i(aVar3));
            }
            aVar2.g();
            this.f87089h = j10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return this.f87082a.equals(gVar.f87082a) && Objects.equals(this.f87083b, gVar.f87083b) && Objects.equals(this.f87084c, gVar.f87084c) && Objects.equals(this.f87085d, gVar.f87085d) && this.f87086e.equals(gVar.f87086e) && Objects.equals(this.f87087f, gVar.f87087f) && this.f87088g.equals(gVar.f87088g) && this.f87089h == gVar.f87089h;
        }

        public final int hashCode() {
            int iHashCode = this.f87082a.hashCode() * 31;
            String str = this.f87083b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            e eVar = this.f87084c;
            int iHashCode3 = (iHashCode2 + (eVar == null ? 0 : eVar.hashCode())) * 31;
            a aVar = this.f87085d;
            int iHashCode4 = (this.f87086e.hashCode() + ((iHashCode3 + (aVar == null ? 0 : aVar.hashCode())) * 31)) * 31;
            String str2 = this.f87087f;
            return (int) ((((long) ((this.f87088g.hashCode() + ((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31)) * 31) + this.f87089h);
        }
    }

    /* JADX INFO: renamed from: z3.w$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final h f87090d = new h(new a());

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final String f87091e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final String f87092f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final String f87093g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f87094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f87095b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bundle f87096c;

        /* JADX INFO: renamed from: z3.w$h$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Uri f87097a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public String f87098b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public Bundle f87099c;
        }

        static {
            int i10 = d0.f1720a;
            f87091e = Integer.toString(0, 36);
            f87092f = Integer.toString(1, 36);
            f87093g = Integer.toString(2, 36);
        }

        public h(a aVar) {
            this.f87094a = aVar.f87097a;
            this.f87095b = aVar.f87098b;
            this.f87096c = aVar.f87099c;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            if (Objects.equals(this.f87094a, hVar.f87094a) && Objects.equals(this.f87095b, hVar.f87095b)) {
                if ((this.f87096c == null) == (hVar.f87096c == null)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            Uri uri = this.f87094a;
            int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            String str = this.f87095b;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.f87096c != null ? 1 : 0);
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

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final String f87100h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final String f87101i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final String f87102j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final String f87103k;
        public static final String l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final String f87104m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final String f87105n;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f87106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f87107b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f87108c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f87109d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f87110e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f87111f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f87112g;

        /* JADX INFO: renamed from: z3.w$j$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Uri f87113a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public String f87114b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public String f87115c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f87116d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f87117e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public String f87118f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public String f87119g;
        }

        static {
            int i10 = d0.f1720a;
            f87100h = Integer.toString(0, 36);
            f87101i = Integer.toString(1, 36);
            f87102j = Integer.toString(2, 36);
            f87103k = Integer.toString(3, 36);
            l = Integer.toString(4, 36);
            f87104m = Integer.toString(5, 36);
            f87105n = Integer.toString(6, 36);
        }

        public j(a aVar) {
            this.f87106a = aVar.f87113a;
            this.f87107b = aVar.f87114b;
            this.f87108c = aVar.f87115c;
            this.f87109d = aVar.f87116d;
            this.f87110e = aVar.f87117e;
            this.f87111f = aVar.f87118f;
            this.f87112g = aVar.f87119g;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return this.f87106a.equals(jVar.f87106a) && Objects.equals(this.f87107b, jVar.f87107b) && Objects.equals(this.f87108c, jVar.f87108c) && this.f87109d == jVar.f87109d && this.f87110e == jVar.f87110e && Objects.equals(this.f87111f, jVar.f87111f) && Objects.equals(this.f87112g, jVar.f87112g);
        }

        public final int hashCode() {
            int iHashCode = this.f87106a.hashCode() * 31;
            String str = this.f87107b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f87108c;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f87109d) * 31) + this.f87110e) * 31;
            String str3 = this.f87111f;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f87112g;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }
    }

    static {
        c.a aVar = new c.a();
        m0 m0Var = m0.f22823g;
        E.b bVar = E.f22670b;
        l0 l0Var = l0.f22820e;
        List list = Collections.EMPTY_LIST;
        l0 l0Var2 = l0.f22820e;
        f.a aVar2 = new f.a();
        f86983g = new C7059w("", new d(aVar), null, new f(aVar2), y.f87122L, h.f87090d);
        f86984h = Integer.toString(0, 36);
        f86985i = Integer.toString(1, 36);
        f86986j = Integer.toString(2, 36);
        f86987k = Integer.toString(3, 36);
        l = Integer.toString(4, 36);
        f86988m = Integer.toString(5, 36);
    }

    public C7059w(String str, d dVar, g gVar, f fVar, y yVar, h hVar) {
        this.f86989a = str;
        this.f86990b = gVar;
        this.f86991c = fVar;
        this.f86992d = yVar;
        this.f86993e = dVar;
        this.f86994f = hVar;
    }

    public static C7059w b(int i10, Bundle bundle) {
        d dVar;
        h hVar;
        Map mapB;
        e eVar;
        a aVar;
        l0 l0VarG;
        l0 l0VarA;
        g gVar;
        String string = bundle.getString(f86984h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(f86985i);
        f fVarB = bundle2 == null ? f.f87059f : f.b(bundle2);
        Bundle bundle3 = bundle.getBundle(f86986j);
        y yVarB = bundle3 == null ? y.f87122L : y.b(i10, bundle3);
        Bundle bundle4 = bundle.getBundle(f86987k);
        if (bundle4 == null) {
            dVar = d.f87035r;
        } else {
            c.a aVar2 = new c.a();
            c cVar = c.f87013i;
            long jN = d0.N(bundle4.getLong(c.f87014j, cVar.f87021a));
            m.n(jN >= 0);
            aVar2.f87029a = jN;
            long jN2 = d0.N(bundle4.getLong(c.f87015k, cVar.f87023c));
            m.n(jN2 == Long.MIN_VALUE || jN2 >= 0);
            aVar2.f87030b = jN2;
            aVar2.f87031c = bundle4.getBoolean(c.l, cVar.f87025e);
            aVar2.f87032d = bundle4.getBoolean(c.f87016m, cVar.f87026f);
            aVar2.f87033e = bundle4.getBoolean(c.f87017n, cVar.f87027g);
            aVar2.f87034f = bundle4.getBoolean(c.f87020q, cVar.f87028h);
            String str = c.f87018o;
            long j10 = cVar.f87022b;
            long j11 = bundle4.getLong(str, j10);
            if (j11 != j10) {
                m.n(j11 >= 0);
                aVar2.f87029a = j11;
            }
            String str2 = c.f87019p;
            long j12 = cVar.f87024d;
            long j13 = bundle4.getLong(str2, j12);
            if (j13 != j12) {
                m.n(j13 == Long.MIN_VALUE || j13 >= 0);
                aVar2.f87030b = j13;
            }
            dVar = new d(aVar2);
        }
        d dVar2 = dVar;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            hVar = h.f87090d;
        } else {
            h.a aVar3 = new h.a();
            aVar3.f87097a = (Uri) bundle5.getParcelable(h.f87091e);
            aVar3.f87098b = bundle5.getString(h.f87092f);
            aVar3.f87099c = d0.n(bundle5.getBundle(h.f87093g));
            hVar = new h(aVar3);
        }
        h hVar2 = hVar;
        Bundle bundle6 = bundle.getBundle(f86988m);
        if (bundle6 == null) {
            gVar = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(g.f87077k);
            if (bundle7 == null) {
                eVar = null;
            } else {
                String string2 = bundle7.getString(e.f87036i);
                string2.getClass();
                UUID uuidFromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(e.f87037j);
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(e.f87038k);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    mapB = m0.f22823g;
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
                    mapB = G.b(map);
                }
                boolean z10 = bundle7.getBoolean(e.l, false);
                boolean z11 = bundle7.getBoolean(e.f87039m, false);
                boolean z12 = bundle7.getBoolean(e.f87040n, false);
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(e.f87041o);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                E eY = E.y(arrayList);
                byte[] byteArray = bundle7.getByteArray(e.f87042p);
                e.a aVar4 = new e.a(uuidFromString);
                aVar4.f87052b = uri;
                aVar4.f87053c = G.b(mapB);
                aVar4.f87054d = z10;
                aVar4.f87056f = z12;
                aVar4.f87055e = z11;
                aVar4.f87057g = E.y(eY);
                aVar4.f87058h = byteArray != null ? Arrays.copyOf(byteArray, byteArray.length) : null;
                eVar = new e(aVar4);
            }
            Bundle bundle10 = bundle6.getBundle(g.l);
            if (bundle10 == null) {
                aVar = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(a.f86995c);
                uri2.getClass();
                String string4 = bundle10.getString(a.f86996d);
                a.C0918a c0918a = new a.C0918a();
                c0918a.f86999a = uri2;
                c0918a.f87000b = string4;
                aVar = new a(c0918a);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(g.f87078m);
            if (parcelableArrayList == null) {
                E.b bVar = E.f22670b;
                l0VarG = l0.f22820e;
            } else {
                E.b bVar2 = E.f22670b;
                E.a aVar5 = new E.a();
                for (int i11 = 0; i11 < parcelableArrayList.size(); i11++) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i11);
                    bundle11.getClass();
                    aVar5.c(new I(bundle11.getInt(I.f86483d, 0), bundle11.getInt(I.f86484e, 0), bundle11.getInt(I.f86485f, 0)));
                }
                l0VarG = aVar5.g();
            }
            l0 l0Var = l0VarG;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(g.f87080o);
            if (parcelableArrayList2 == null) {
                E.b bVar3 = E.f22670b;
                l0VarA = l0.f22820e;
            } else {
                l0VarA = C0990h.a(new A.e(9), parcelableArrayList2);
            }
            l0 l0Var2 = l0VarA;
            long j14 = bundle6.getLong(g.f87081p, C.TIME_UNSET);
            Uri uri3 = (Uri) bundle6.getParcelable(g.f87075i);
            uri3.getClass();
            gVar = new g(uri3, bundle6.getString(g.f87076j), eVar, aVar, l0Var, bundle6.getString(g.f87079n), l0Var2, j14);
        }
        return new C7059w(string, dVar2, gVar, fVarB, yVarB, hVar2);
    }

    public static C7059w c(String str) {
        g gVar;
        c.a aVar = new c.a();
        e.a aVar2 = new e.a();
        List list = Collections.EMPTY_LIST;
        l0 l0Var = l0.f22820e;
        f.a aVar3 = new f.a();
        h hVar = h.f87090d;
        Uri uri = str == null ? null : Uri.parse(str);
        m.y(aVar2.f87052b == null || aVar2.f87051a != null);
        e eVar = null;
        if (uri != null) {
            if (aVar2.f87051a != null) {
                eVar = new e(aVar2);
            }
            gVar = new g(uri, null, eVar, null, list, null, l0Var, C.TIME_UNSET);
        } else {
            gVar = null;
        }
        return new C7059w("", new d(aVar), gVar, new f(aVar3), y.f87122L, hVar);
    }

    public final b a() {
        b bVar = new b();
        bVar.f87004d = new c.a();
        bVar.f87005e = new e.a();
        bVar.f87006f = Collections.EMPTY_LIST;
        bVar.f87008h = l0.f22820e;
        bVar.l = new f.a();
        bVar.f87012m = h.f87090d;
        bVar.f87010j = C.TIME_UNSET;
        c.a aVar = new c.a();
        d dVar = this.f86993e;
        aVar.f87029a = dVar.f87022b;
        aVar.f87030b = dVar.f87024d;
        aVar.f87031c = dVar.f87025e;
        aVar.f87032d = dVar.f87026f;
        aVar.f87033e = dVar.f87027g;
        aVar.f87034f = dVar.f87028h;
        bVar.f87004d = aVar;
        bVar.f87001a = this.f86989a;
        bVar.f87011k = this.f86992d;
        bVar.l = this.f86991c.a();
        bVar.f87012m = this.f86994f;
        g gVar = this.f86990b;
        if (gVar != null) {
            bVar.f87007g = gVar.f87087f;
            bVar.f87003c = gVar.f87083b;
            bVar.f87002b = gVar.f87082a;
            bVar.f87006f = gVar.f87086e;
            bVar.f87008h = gVar.f87088g;
            e eVar = gVar.f87084c;
            bVar.f87005e = eVar != null ? eVar.a() : new e.a();
            bVar.f87009i = gVar.f87085d;
            bVar.f87010j = gVar.f87089h;
        }
        return bVar;
    }

    public final Bundle d(int i10, boolean z10) {
        g gVar;
        Bundle bundle = new Bundle();
        String str = this.f86989a;
        if (!str.equals("")) {
            bundle.putString(f86984h, str);
        }
        f fVar = f.f87059f;
        f fVar2 = this.f86991c;
        if (!fVar2.equals(fVar)) {
            bundle.putBundle(f86985i, fVar2.c());
        }
        y yVar = y.f87122L;
        y yVar2 = this.f86992d;
        if (!yVar2.equals(yVar)) {
            bundle.putBundle(f86986j, yVar2.c(i10));
        }
        c cVar = c.f87013i;
        d dVar = this.f86993e;
        if (!dVar.equals(cVar)) {
            Bundle bundle2 = new Bundle();
            long j10 = cVar.f87021a;
            long j11 = dVar.f87021a;
            if (j11 != j10) {
                bundle2.putLong(c.f87014j, j11);
            }
            long j12 = cVar.f87023c;
            long j13 = dVar.f87023c;
            if (j13 != j12) {
                bundle2.putLong(c.f87015k, j13);
            }
            long j14 = cVar.f87022b;
            long j15 = dVar.f87022b;
            if (j15 != j14) {
                bundle2.putLong(c.f87018o, j15);
            }
            long j16 = cVar.f87024d;
            long j17 = dVar.f87024d;
            if (j17 != j16) {
                bundle2.putLong(c.f87019p, j17);
            }
            boolean z11 = cVar.f87025e;
            boolean z12 = dVar.f87025e;
            if (z12 != z11) {
                bundle2.putBoolean(c.l, z12);
            }
            boolean z13 = cVar.f87026f;
            boolean z14 = dVar.f87026f;
            if (z14 != z13) {
                bundle2.putBoolean(c.f87016m, z14);
            }
            boolean z15 = cVar.f87027g;
            boolean z16 = dVar.f87027g;
            if (z16 != z15) {
                bundle2.putBoolean(c.f87017n, z16);
            }
            boolean z17 = cVar.f87028h;
            boolean z18 = dVar.f87028h;
            if (z18 != z17) {
                bundle2.putBoolean(c.f87020q, z18);
            }
            bundle.putBundle(f86987k, bundle2);
        }
        h hVar = h.f87090d;
        h hVar2 = this.f86994f;
        if (!hVar2.equals(hVar)) {
            Bundle bundle3 = new Bundle();
            Uri uri = hVar2.f87094a;
            if (uri != null) {
                bundle3.putParcelable(h.f87091e, uri);
            }
            String str2 = hVar2.f87095b;
            if (str2 != null) {
                bundle3.putString(h.f87092f, str2);
            }
            Bundle bundle4 = hVar2.f87096c;
            if (bundle4 != null) {
                bundle3.putBundle(h.f87093g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z10 && (gVar = this.f86990b) != null) {
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(g.f87075i, gVar.f87082a);
            String str3 = gVar.f87083b;
            if (str3 != null) {
                bundle5.putString(g.f87076j, str3);
            }
            e eVar = gVar.f87084c;
            if (eVar != null) {
                bundle5.putBundle(g.f87077k, eVar.b());
            }
            a aVar = gVar.f87085d;
            if (aVar != null) {
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(a.f86995c, aVar.f86997a);
                String str4 = aVar.f86998b;
                if (str4 != null) {
                    bundle6.putString(a.f86996d, str4);
                }
                bundle5.putBundle(g.l, bundle6);
            }
            List<I> list = gVar.f87086e;
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(g.f87078m, C0990h.b(list, new A.b()));
            }
            String str5 = gVar.f87087f;
            if (str5 != null) {
                bundle5.putString(g.f87079n, str5);
            }
            E<j> e10 = gVar.f87088g;
            if (!e10.isEmpty()) {
                bundle5.putParcelableArrayList(g.f87080o, C0990h.b(e10, new A.c()));
            }
            long j18 = gVar.f87089h;
            if (j18 != C.TIME_UNSET) {
                bundle5.putLong(g.f87081p, j18);
            }
            bundle.putBundle(f86988m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7059w)) {
            return false;
        }
        C7059w c7059w = (C7059w) obj;
        return Objects.equals(this.f86989a, c7059w.f86989a) && this.f86993e.equals(c7059w.f86993e) && Objects.equals(this.f86990b, c7059w.f86990b) && Objects.equals(this.f86991c, c7059w.f86991c) && Objects.equals(this.f86992d, c7059w.f86992d) && Objects.equals(this.f86994f, c7059w.f86994f);
    }

    public final int hashCode() {
        int iHashCode = this.f86989a.hashCode() * 31;
        g gVar = this.f86990b;
        return this.f86994f.hashCode() + ((this.f86992d.hashCode() + ((this.f86993e.hashCode() + ((this.f86991c.hashCode() + ((iHashCode + (gVar != null ? gVar.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }
}
