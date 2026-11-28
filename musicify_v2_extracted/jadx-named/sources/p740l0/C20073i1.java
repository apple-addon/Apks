package p740l0;

import android.icu.text.DecimalFormatSymbols;
import bi.C10085x;
import ci.C10359b;
import com.google.android.exoplayer2.util.Log;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p067D1.AbstractC0751f;
import p131G1.C1482b;
import p131G1.C1483c;
import p131G1.C1484d;
import p149Gj.C1732w;
import p179I8.C2316a;
import p253M0.AbstractC3574g;
import p253M0.AbstractC3592y;
import p253M0.C3581n;
import p253M0.InterfaceC3590w;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.EnumC4300n;
import p723k0.C19632b;
import p757m1.InterfaceC20514d0;
import p984z0.C25512C0;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25624t1;
import p985z1.C25658P;
import p985z1.C25659Q;
import p985z1.C25661T;
import p985z1.C25664W;
import p985z1.C25665X;
import p985z1.C25672c;

/* JADX INFO: renamed from: l0.i1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20073i1 implements InterfaceC25516D1<C25659Q>, InterfaceC3590w {

    /* JADX INFO: renamed from: c */
    public C25661T f64897c;

    /* JADX INFO: renamed from: a */
    public final C25512C0 f64895a = new C25512C0(null, c.f64918f);

    /* JADX INFO: renamed from: b */
    public final C25512C0 f64896b = new C25512C0(null, b.f64911g);

    /* JADX INFO: renamed from: d */
    public a f64898d = new a();

    /* JADX INFO: renamed from: l0.i1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC3592y {

        /* JADX INFO: renamed from: c */
        public C19632b f64899c;

        /* JADX INFO: renamed from: d */
        public List<C25672c.d<C25672c.a>> f64900d;

        /* JADX INFO: renamed from: e */
        public C25664W f64901e;

        /* JADX INFO: renamed from: f */
        public C25665X f64902f;

        /* JADX INFO: renamed from: g */
        public boolean f64903g;

        /* JADX INFO: renamed from: h */
        public boolean f64904h;

        /* JADX INFO: renamed from: k */
        public EnumC4300n f64907k;

        /* JADX INFO: renamed from: l */
        public AbstractC0751f.a f64908l;

        /* JADX INFO: renamed from: n */
        public C25659Q f64910n;

        /* JADX INFO: renamed from: i */
        public float f64905i = Float.NaN;

        /* JADX INFO: renamed from: j */
        public float f64906j = Float.NaN;

        /* JADX INFO: renamed from: m */
        public long f64909m = C4288b.m6460b(0, 0, 15);

        @Override // p253M0.AbstractC3592y
        /* JADX INFO: renamed from: a */
        public final void mo5571a(AbstractC3592y abstractC3592y) {
            C19981l.m26523e(abstractC3592y, "null cannot be cast to non-null type androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.CacheRecord");
            a aVar = (a) abstractC3592y;
            this.f64899c = aVar.f64899c;
            this.f64900d = aVar.f64900d;
            this.f64901e = aVar.f64901e;
            this.f64902f = aVar.f64902f;
            this.f64903g = aVar.f64903g;
            this.f64904h = aVar.f64904h;
            this.f64905i = aVar.f64905i;
            this.f64906j = aVar.f64906j;
            this.f64907k = aVar.f64907k;
            this.f64908l = aVar.f64908l;
            this.f64909m = aVar.f64909m;
            this.f64910n = aVar.f64910n;
        }

        @Override // p253M0.AbstractC3592y
        /* JADX INFO: renamed from: b */
        public final AbstractC3592y mo5572b() {
            return new a();
        }

        public final String toString() {
            return "CacheRecord(visualText=" + ((Object) this.f64899c) + ", annotations=" + this.f64900d + ", composition=" + this.f64901e + ", textStyle=" + this.f64902f + ", singleLine=" + this.f64903g + ", softWrap=" + this.f64904h + ", densityValue=" + this.f64905i + ", fontScale=" + this.f64906j + ", layoutDirection=" + this.f64907k + ", fontFamilyResolver=" + this.f64908l + ", constraints=" + ((Object) C4287a.m6456k(this.f64909m)) + ", layoutResult=" + this.f64910n + ')';
        }
    }

    /* JADX INFO: renamed from: l0.i1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: g */
        public static final a f64911g = new a();

        /* JADX INFO: renamed from: a */
        public final InterfaceC20514d0 f64912a;

        /* JADX INFO: renamed from: b */
        public final EnumC4300n f64913b;

        /* JADX INFO: renamed from: c */
        public final AbstractC0751f.a f64914c;

        /* JADX INFO: renamed from: d */
        public final long f64915d;

        /* JADX INFO: renamed from: e */
        public final float f64916e;

        /* JADX INFO: renamed from: f */
        public final float f64917f;

        /* JADX INFO: renamed from: l0.i1$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements InterfaceC25624t1<b> {
            /* JADX WARN: Code duplicated, block: B:24:0x0042 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:25:0x0043 A[RETURN] */
            @Override // p984z0.InterfaceC25624t1
            /* JADX INFO: renamed from: a */
            public final boolean mo26594a(b bVar, b bVar2) {
                b bVar3 = bVar;
                b bVar4 = bVar2;
                if (bVar3 == null || bVar4 == null) {
                    if ((bVar3 == null) ^ (bVar4 == null)) {
                        return false;
                    }
                    return true;
                }
                if (bVar3.f64916e == bVar4.f64916e && bVar3.f64917f == bVar4.f64917f && bVar3.f64913b == bVar4.f64913b && C19981l.m26521c(bVar3.f64914c, bVar4.f64914c) && C4287a.m6447b(bVar3.f64915d, bVar4.f64915d)) {
                    return true;
                }
                return false;
            }
        }

        public b(InterfaceC20514d0 interfaceC20514d0, EnumC4300n enumC4300n, AbstractC0751f.a aVar, long j10) {
            this.f64912a = interfaceC20514d0;
            this.f64913b = enumC4300n;
            this.f64914c = aVar;
            this.f64915d = j10;
            this.f64916e = interfaceC20514d0.getDensity();
            this.f64917f = interfaceC20514d0.mo6325y1();
        }

        public final String toString() {
            return "MeasureInputs(density=" + this.f64912a + ", densityValue=" + this.f64916e + ", fontScale=" + this.f64917f + ", layoutDirection=" + this.f64913b + ", fontFamilyResolver=" + this.f64914c + ", constraints=" + ((Object) C4287a.m6456k(this.f64915d)) + ')';
        }
    }

    /* JADX INFO: renamed from: l0.i1$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: f */
        public static final a f64918f = new a();

        /* JADX INFO: renamed from: a */
        public final C20085m1 f64919a;

        /* JADX INFO: renamed from: b */
        public final C25665X f64920b;

        /* JADX INFO: renamed from: c */
        public final boolean f64921c;

        /* JADX INFO: renamed from: d */
        public final boolean f64922d;

        /* JADX INFO: renamed from: e */
        public final boolean f64923e;

        /* JADX INFO: renamed from: l0.i1$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements InterfaceC25624t1<c> {
            /* JADX WARN: Code duplicated, block: B:24:0x003a A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:25:0x003b A[RETURN] */
            @Override // p984z0.InterfaceC25624t1
            /* JADX INFO: renamed from: a */
            public final boolean mo26594a(c cVar, c cVar2) {
                c cVar3 = cVar;
                c cVar4 = cVar2;
                if (cVar3 == null || cVar4 == null) {
                    if ((cVar3 == null) ^ (cVar4 == null)) {
                        return false;
                    }
                    return true;
                }
                if (cVar3.f64919a == cVar4.f64919a && C19981l.m26521c(cVar3.f64920b, cVar4.f64920b) && cVar3.f64921c == cVar4.f64921c && cVar3.f64922d == cVar4.f64922d && cVar3.f64923e == cVar4.f64923e) {
                    return true;
                }
                return false;
            }
        }

        public c(C20085m1 c20085m1, C25665X c25665x, boolean z10, boolean z11, boolean z12) {
            this.f64919a = c20085m1;
            this.f64920b = c25665x;
            this.f64921c = z10;
            this.f64922d = z11;
            this.f64923e = z12;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("NonMeasureInputs(textFieldState=");
            sb2.append(this.f64919a);
            sb2.append(", textStyle=");
            sb2.append(this.f64920b);
            sb2.append(", singleLine=");
            sb2.append(this.f64921c);
            sb2.append(", softWrap=");
            sb2.append(this.f64922d);
            sb2.append(", isKeyboardTypePhone=");
            return C2316a.m3648a(sb2, this.f64923e, ')');
        }
    }

    @Override // p253M0.InterfaceC3590w
    /* JADX INFO: renamed from: L */
    public final AbstractC3592y mo5552L() {
        return this.f64898d;
    }

    @Override // p253M0.InterfaceC3590w
    /* JADX INFO: renamed from: d */
    public final void mo5553d(AbstractC3592y abstractC3592y) {
        this.f64898d = (a) abstractC3592y;
    }

    /* JADX INFO: renamed from: e */
    public final C25659Q m26593e(c cVar, b bVar) {
        List<C25672c.d<C25672c.a>> list;
        C1482b c1482b;
        C19632b c19632b;
        C25665X c25665x;
        C19632b c19632bM26627d = cVar.f64919a.m26627d();
        List<C25672c.d<C25672c.a>> listM560d = c19632bM26627d.f63338a;
        List<C25672c.d<C25672c.a>> list2 = c19632bM26627d.f63339b;
        List<C25672c.d<C25672c.a>> list3 = listM560d;
        if ((list3 == null || list3.isEmpty()) && ((list = list2) == null || list.isEmpty())) {
            listM560d = null;
        } else if (list3 == null || list3.isEmpty()) {
            listM560d = list2;
        } else {
            List<C25672c.d<C25672c.a>> list4 = list2;
            if (list4 != null && !list4.isEmpty()) {
                C10359b c10359bM565i = C0354c.m565i();
                c10359bM565i.addAll(list3);
                c10359bM565i.addAll(list4);
                listM560d = C0354c.m560d(c10359bM565i);
            }
        }
        a aVar = (a) C3581n.m5535h(this.f64898d);
        C25659Q c25659q = aVar.f64910n;
        if (c25659q != null && (c19632b = aVar.f64899c) != null && C1732w.m2977v(c19632b, c19632bM26627d) && C19981l.m26521c(aVar.f64900d, listM560d) && C19981l.m26521c(aVar.f64901e, c19632bM26627d.f63342e) && aVar.f64903g == cVar.f64921c && aVar.f64904h == cVar.f64922d && aVar.f64907k == bVar.f64913b && aVar.f64905i == bVar.f64912a.getDensity() && aVar.f64906j == bVar.f64912a.mo6325y1() && C4287a.m6447b(aVar.f64909m, bVar.f64915d) && C19981l.m26521c(aVar.f64908l, bVar.f64914c) && !c25659q.f88232b.f88315a.mo3106a()) {
            C25665X c25665x2 = aVar.f64902f;
            boolean zM31997c = c25665x2 != null ? c25665x2.m31997c(cVar.f64920b) : false;
            C25665X c25665x3 = aVar.f64902f;
            boolean z10 = c25665x3 != null && (c25665x3 == (c25665x = cVar.f64920b) || c25665x3.f88249a.m31965b(c25665x.f88249a));
            if (zM31997c && z10) {
                return c25659q;
            }
            if (zM31997c) {
                C25658P c25658p = c25659q.f88231a;
                return new C25659Q(new C25658P(c25658p.f88221a, cVar.f64920b, c25658p.f88223c, c25658p.f88224d, c25658p.f88225e, c25658p.f88226f, c25658p.f88227g, c25658p.f88228h, c25658p.f88229i, c25658p.f88230j), c25659q.f88232b, c25659q.f88233c);
            }
        }
        C25661T c25661t = this.f64897c;
        if (c25661t == null) {
            c25661t = new C25661T(bVar.f64914c, bVar.f64912a, bVar.f64913b, 1);
            this.f64897c = c25661t;
        }
        C25661T c25661t2 = c25661t;
        boolean z11 = cVar.f64923e;
        C25665X c25665xM31998d = cVar.f64920b;
        if (z11) {
            C1483c c1483c = c25665xM31998d.f88249a.f88208k;
            if (c1483c == null || (c1482b = c1483c.f4558a.get(0)) == null) {
                c1482b = C1484d.f4560a.m2543a().f4558a.get(0);
            }
            byte directionality = Character.getDirectionality(Character.codePointAt(DecimalFormatSymbols.getInstance(c1482b.f4556a).getDigitStrings()[0], 0));
            c25665xM31998d = c25665xM31998d.m31998d(new C25665X(0L, 0L, null, null, null, null, 0L, 0, (directionality == 1 || directionality == 2) ? 2 : 1, 0L, 16711679));
        }
        C25659Q c25659qM31982b = C25661T.m31982b(c25661t2, new C25672c(c19632bM26627d.f63340c.toString(), listM560d == null ? C10085x.f36819a : listM560d), c25665xM31998d, 0, cVar.f64922d, cVar.f64921c ? 1 : Log.LOG_LEVEL_OFF, bVar.f64915d, bVar.f64913b, bVar.f64912a, bVar.f64914c, 1060);
        if (!c25659qM31982b.equals(c25659q)) {
            AbstractC3574g abstractC3574gM5537j = C3581n.m5537j();
            if (!abstractC3574gM5537j.mo5486f()) {
                a aVar2 = this.f64898d;
                synchronized (C3581n.f12048c) {
                    a aVar3 = (a) C3581n.m5550w(aVar2, this, abstractC3574gM5537j);
                    aVar3.f64899c = c19632bM26627d;
                    aVar3.f64900d = listM560d;
                    aVar3.f64901e = c19632bM26627d.f63342e;
                    aVar3.f64903g = cVar.f64921c;
                    aVar3.f64904h = cVar.f64922d;
                    aVar3.f64902f = cVar.f64920b;
                    aVar3.f64907k = bVar.f64913b;
                    aVar3.f64905i = bVar.f64916e;
                    aVar3.f64906j = bVar.f64917f;
                    aVar3.f64909m = bVar.f64915d;
                    aVar3.f64908l = bVar.f64914c;
                    aVar3.f64910n = c25659qM31982b;
                    Unit unit = Unit.f64582a;
                }
                C3581n.m5541n(abstractC3574gM5537j, this);
                return c25659qM31982b;
            }
        }
        return c25659qM31982b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p984z0.InterfaceC25516D1
    public final C25659Q getValue() {
        b bVar;
        c cVar = (c) this.f64895a.getValue();
        if (cVar == null || (bVar = (b) this.f64896b.getValue()) == null) {
            return null;
        }
        return m26593e(cVar, bVar);
    }

    @Override // p253M0.InterfaceC3590w
    /* JADX INFO: renamed from: u */
    public final AbstractC3592y mo5574u(AbstractC3592y abstractC3592y, AbstractC3592y abstractC3592y2, AbstractC3592y abstractC3592y3) {
        return abstractC3592y3;
    }
}
