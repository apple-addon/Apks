package p233l0;

import D1.f;
import G1.d;
import M0.g;
import M0.w;
import M0.y;
import O1.n;
import android.icu.text.DecimalFormatSymbols;
import com.google.android.exoplayer2.util.Log;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.x;
import p252m1.InterfaceC5440d0;
import p506z0.C0;
import p506z0.D1;
import p506z0.t1;
import p507z1.C7015c;
import p507z1.P;
import p507z1.Q;
import p507z1.T;
import p507z1.W;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i1 implements D1<Q>, w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f63275c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0 f63273a = new C0(null, c.f63295f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0 f63274b = new C0(null, b.f63288g);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f63276d = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends y {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p213k0.b f63277c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public List<C7015c.d<C7015c.a>> f63278d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public W f63279e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public X f63280f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f63281g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f63282h;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public n f63285k;
        public f.a l;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Q f63287n;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f63283i = Float.NaN;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f63284j = Float.NaN;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public long f63286m = O1.b.b(0, 0, 15);

        @Override // M0.y
        public final void a(y yVar) {
            l.e(yVar, "null cannot be cast to non-null type androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.CacheRecord");
            a aVar = (a) yVar;
            this.f63277c = aVar.f63277c;
            this.f63278d = aVar.f63278d;
            this.f63279e = aVar.f63279e;
            this.f63280f = aVar.f63280f;
            this.f63281g = aVar.f63281g;
            this.f63282h = aVar.f63282h;
            this.f63283i = aVar.f63283i;
            this.f63284j = aVar.f63284j;
            this.f63285k = aVar.f63285k;
            this.l = aVar.l;
            this.f63286m = aVar.f63286m;
            this.f63287n = aVar.f63287n;
        }

        @Override // M0.y
        public final y b() {
            return new a();
        }

        public final String toString() {
            return "CacheRecord(visualText=" + ((Object) this.f63277c) + ", annotations=" + this.f63278d + ", composition=" + this.f63279e + ", textStyle=" + this.f63280f + ", singleLine=" + this.f63281g + ", softWrap=" + this.f63282h + ", densityValue=" + this.f63283i + ", fontScale=" + this.f63284j + ", layoutDirection=" + this.f63285k + ", fontFamilyResolver=" + this.l + ", constraints=" + ((Object) O1.a.k(this.f63286m)) + ", layoutResult=" + this.f63287n + ')';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f63288g = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC5440d0 f63289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final n f63290b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final f.a f63291c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f63292d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f63293e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f63294f;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements t1<b> {
            /* JADX WARN: Code duplicated, block: B:24:0x0042 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:25:0x0043 A[RETURN] */
            @Override // p506z0.t1
            public final boolean a(b bVar, b bVar2) {
                b bVar3 = bVar;
                b bVar4 = bVar2;
                if (bVar3 == null || bVar4 == null) {
                    if ((bVar3 == null) ^ (bVar4 == null)) {
                        return false;
                    }
                    return true;
                }
                if (bVar3.f63293e == bVar4.f63293e && bVar3.f63294f == bVar4.f63294f && bVar3.f63290b == bVar4.f63290b && l.c(bVar3.f63291c, bVar4.f63291c) && O1.a.b(bVar3.f63292d, bVar4.f63292d)) {
                    return true;
                }
                return false;
            }
        }

        public b(InterfaceC5440d0 interfaceC5440d0, n nVar, f.a aVar, long j10) {
            this.f63289a = interfaceC5440d0;
            this.f63290b = nVar;
            this.f63291c = aVar;
            this.f63292d = j10;
            this.f63293e = interfaceC5440d0.getDensity();
            this.f63294f = interfaceC5440d0.y1();
        }

        public final String toString() {
            return "MeasureInputs(density=" + this.f63289a + ", densityValue=" + this.f63293e + ", fontScale=" + this.f63294f + ", layoutDirection=" + this.f63290b + ", fontFamilyResolver=" + this.f63291c + ", constraints=" + ((Object) O1.a.k(this.f63292d)) + ')';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f63295f = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m1 f63296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final X f63297b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f63298c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f63299d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f63300e;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements t1<c> {
            /* JADX WARN: Code duplicated, block: B:24:0x003a A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:25:0x003b A[RETURN] */
            @Override // p506z0.t1
            public final boolean a(c cVar, c cVar2) {
                c cVar3 = cVar;
                c cVar4 = cVar2;
                if (cVar3 == null || cVar4 == null) {
                    if ((cVar3 == null) ^ (cVar4 == null)) {
                        return false;
                    }
                    return true;
                }
                if (cVar3.f63296a == cVar4.f63296a && l.c(cVar3.f63297b, cVar4.f63297b) && cVar3.f63298c == cVar4.f63298c && cVar3.f63299d == cVar4.f63299d && cVar3.f63300e == cVar4.f63300e) {
                    return true;
                }
                return false;
            }
        }

        public c(m1 m1Var, X x10, boolean z10, boolean z11, boolean z12) {
            this.f63296a = m1Var;
            this.f63297b = x10;
            this.f63298c = z10;
            this.f63299d = z11;
            this.f63300e = z12;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("NonMeasureInputs(textFieldState=");
            sb2.append(this.f63296a);
            sb2.append(", textStyle=");
            sb2.append(this.f63297b);
            sb2.append(", singleLine=");
            sb2.append(this.f63298c);
            sb2.append(", softWrap=");
            sb2.append(this.f63299d);
            sb2.append(", isKeyboardTypePhone=");
            return I8.a.a(sb2, this.f63300e, ')');
        }
    }

    @Override // M0.w
    public final y L() {
        return this.f63276d;
    }

    @Override // M0.w
    public final void d(y yVar) {
        this.f63276d = (a) yVar;
    }

    public final Q e(c cVar, b bVar) {
        List<C7015c.d<C7015c.a>> list;
        G1.b bVar2;
        p213k0.b bVar3;
        X x10;
        p213k0.b bVarD = cVar.f63296a.d();
        List<C7015c.d<C7015c.a>> listD = bVarD.f61736a;
        List<C7015c.d<C7015c.a>> list2 = bVarD.f61737b;
        List<C7015c.d<C7015c.a>> list3 = listD;
        if ((list3 == null || list3.isEmpty()) && ((list = list2) == null || list.isEmpty())) {
            listD = null;
        } else if (list3 == null || list3.isEmpty()) {
            listD = list2;
        } else {
            List<C7015c.d<C7015c.a>> list4 = list2;
            if (list4 != null && !list4.isEmpty()) {
                p064ci.b bVarI = Bd.c.i();
                bVarI.addAll(list3);
                bVarI.addAll(list4);
                listD = Bd.c.d(bVarI);
            }
        }
        a aVar = (a) M0.n.h(this.f63276d);
        Q q2 = aVar.f63287n;
        if (q2 != null && (bVar3 = aVar.f63277c) != null && Gj.w.v(bVar3, bVarD) && l.c(aVar.f63278d, listD) && l.c(aVar.f63279e, bVarD.f61740e) && aVar.f63281g == cVar.f63298c && aVar.f63282h == cVar.f63299d && aVar.f63285k == bVar.f63290b && aVar.f63283i == bVar.f63289a.getDensity() && aVar.f63284j == bVar.f63289a.y1() && O1.a.b(aVar.f63286m, bVar.f63292d) && l.c(aVar.l, bVar.f63291c) && !q2.f86314b.f86397a.a()) {
            X x11 = aVar.f63280f;
            boolean zC = x11 != null ? x11.c(cVar.f63297b) : false;
            X x12 = aVar.f63280f;
            boolean z10 = x12 != null && (x12 == (x10 = cVar.f63297b) || x12.f86331a.b(x10.f86331a));
            if (zC && z10) {
                return q2;
            }
            if (zC) {
                P p8 = q2.f86313a;
                return new Q(new P(p8.f86303a, cVar.f63297b, p8.f86305c, p8.f86306d, p8.f86307e, p8.f86308f, p8.f86309g, p8.f86310h, p8.f86311i, p8.f86312j), q2.f86314b, q2.f86315c);
            }
        }
        T t9 = this.f63275c;
        if (t9 == null) {
            t9 = new T(bVar.f63291c, bVar.f63289a, bVar.f63290b, 1);
            this.f63275c = t9;
        }
        T t10 = t9;
        boolean z11 = cVar.f63300e;
        X xD = cVar.f63297b;
        if (z11) {
            G1.c cVar2 = xD.f86331a.f86291k;
            if (cVar2 == null || (bVar2 = cVar2.f4538a.get(0)) == null) {
                bVar2 = d.f4540a.a().f4538a.get(0);
            }
            byte directionality = Character.getDirectionality(Character.codePointAt(DecimalFormatSymbols.getInstance(bVar2.f4536a).getDigitStrings()[0], 0));
            xD = xD.d(new X(0L, 0L, null, null, null, null, 0L, 0, (directionality == 1 || directionality == 2) ? 2 : 1, 0L, 16711679));
        }
        Q qB = T.b(t10, new C7015c(bVarD.f61738c.toString(), listD == null ? x.f36258a : listD), xD, 0, cVar.f63299d, cVar.f63298c ? 1 : Log.LOG_LEVEL_OFF, bVar.f63292d, bVar.f63290b, bVar.f63289a, bVar.f63291c, 1060);
        if (!qB.equals(q2)) {
            g gVarJ = M0.n.j();
            if (!gVarJ.f()) {
                a aVar2 = this.f63276d;
                synchronized (M0.n.f11908c) {
                    a aVar3 = (a) M0.n.w(aVar2, this, gVarJ);
                    aVar3.f63277c = bVarD;
                    aVar3.f63278d = listD;
                    aVar3.f63279e = bVarD.f61740e;
                    aVar3.f63281g = cVar.f63298c;
                    aVar3.f63282h = cVar.f63299d;
                    aVar3.f63280f = cVar.f63297b;
                    aVar3.f63285k = bVar.f63290b;
                    aVar3.f63283i = bVar.f63293e;
                    aVar3.f63284j = bVar.f63294f;
                    aVar3.f63286m = bVar.f63292d;
                    aVar3.l = bVar.f63291c;
                    aVar3.f63287n = qB;
                    Unit unit = Unit.f62964a;
                }
                M0.n.n(gVarJ, this);
                return qB;
            }
        }
        return qB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p506z0.D1
    public final Q getValue() {
        b bVar;
        c cVar = (c) this.f63273a.getValue();
        if (cVar == null || (bVar = (b) this.f63274b.getValue()) == null) {
            return null;
        }
        return e(cVar, bVar);
    }

    @Override // M0.w
    public final y u(y yVar, y yVar2, y yVar3) {
        return yVar3;
    }
}
