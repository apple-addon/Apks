package p656g8;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10075n;
import com.apple.android.music.R;
import com.apple.android.music.utils.C15566i1;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p067D1.C0747b;
import p067D1.C0759n;
import p067D1.C0764s;
import p118F9.C1362h;
import p118F9.C1364j;
import p170I.C2073Q;
import p195J3.C2446B;
import p295O1.C4302p;
import p295O1.C4303q;
import p295O1.C4304r;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: g8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18688a {

    /* JADX INFO: renamed from: g */
    public static final Set<C0759n> f60217g = C10075n.m14383q0(new C0759n[]{new C0759n(0), new C0759n(1)});

    /* JADX INFO: renamed from: a */
    public final int f60218a;

    /* JADX INFO: renamed from: b */
    public final long f60219b;

    /* JADX INFO: renamed from: c */
    public final boolean f60220c;

    /* JADX INFO: renamed from: d */
    public long f60221d;

    /* JADX INFO: renamed from: e */
    public String f60222e;

    /* JADX INFO: renamed from: f */
    public int f60223f;

    public C18688a(int i10, long j10, boolean z10, long j11, String str) {
        this.f60218a = i10;
        this.f60219b = j10;
        this.f60220c = z10;
        this.f60221d = j11;
        this.f60222e = str;
        if (!C4302p.m6501d(j10)) {
            throw new IllegalArgumentException("fontSize argument must be SP unit type");
        }
        if (!C4302p.m6501d(this.f60221d) && !C4302p.m6498a(this.f60221d, C4302p.f14592c)) {
            throw new IllegalArgumentException("leading argument must be SP unit type");
        }
        this.f60223f = 0;
    }

    /* JADX INFO: renamed from: a */
    public static C18688a m24820a(C18688a c18688a, long j10, long j11, int i10) {
        int i11 = (i10 & 1) != 0 ? c18688a.f60218a : R.font.bold;
        if ((i10 & 2) != 0) {
            j10 = c18688a.f60219b;
        }
        long j12 = j10;
        boolean z10 = c18688a.f60220c;
        if ((i10 & 8) != 0) {
            j11 = c18688a.f60221d;
        }
        String str = c18688a.f60222e;
        c18688a.getClass();
        return new C18688a(i11, j12, z10, j11, str);
    }

    /* JADX INFO: renamed from: b */
    public final Typeface m24821b(Context context) {
        C19981l.m26525g(context, "context");
        C15566i1 c15566i1 = C15566i1.f52682b;
        C2073Q c2073q = new C2073Q(this, 8);
        c15566i1.getClass();
        Typeface typefaceM19446B = C15566i1.m19446B(context, null, this, c2073q);
        if (typefaceM19446B != null) {
            return typefaceM19446B;
        }
        Typeface font = context.getResources().getFont(this.f60218a);
        C19981l.m26524f(font, "getFont(...)");
        return font;
    }

    /* JADX INFO: renamed from: c */
    public final C18688a m24822c(InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(-91973157);
        C18688a c18688aM24820a = m24820a(this, 0L, 0L, 31);
        c18688aM24820a.f60223f = ((Resources) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30410c)).getInteger(R.integer.font_style_tight);
        interfaceC25604n.mo31804J();
        return c18688aM24820a;
    }

    /* JADX INFO: renamed from: d */
    public final C25665X m24823d(InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(746987560);
        C0759n c0759n = f60217g.contains(new C0759n(this.f60223f)) ? new C0759n(this.f60223f) : null;
        interfaceC25604n.mo31810P(1028614067);
        C25519E1 c25519e1 = AndroidCompositionLocals_androidKt.f30409b;
        Typeface typefaceM24821b = m24821b((Context) interfaceC25604n.mo31835y(c25519e1));
        interfaceC25604n.mo31804J();
        C0764s c0764sM1359b = C0747b.m1359b(typefaceM24821b);
        Context context = (Context) interfaceC25604n.mo31835y(c25519e1);
        C25665X c25665x = new C25665X(0L, this.f60219b, null, c0759n, c0764sM1359b, this.f60222e, C4303q.m6517p(8589934592L, C15566i1.m19445A(context, null, this, null, context.getResources().getBoolean(R.bool.should_apply_letter_spacing_sf_font))), 0, 0, this.f60221d, 12451605);
        interfaceC25604n.mo31804J();
        return c25665x;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18688a)) {
            return false;
        }
        C18688a c18688a = (C18688a) obj;
        return this.f60218a == c18688a.f60218a && C4302p.m6498a(this.f60219b, c18688a.f60219b) && this.f60220c == c18688a.f60220c && C4302p.m6498a(this.f60221d, c18688a.f60221d) && C19981l.m26521c(this.f60222e, c18688a.f60222e);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f60218a) * 31;
        C4304r[] c4304rArr = C4302p.f14591b;
        int iM2292b = C1362h.m2292b(C1364j.m2296b(C1362h.m2292b(iHashCode, 31, this.f60219b), 31, this.f60220c), 31, this.f60221d);
        String str = this.f60222e;
        return iM2292b + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String strM6502e = C4302p.m6502e(this.f60219b);
        String strM6502e2 = C4302p.m6502e(this.f60221d);
        String str = this.f60222e;
        StringBuilder sb2 = new StringBuilder("FontInfo(font=");
        sb2.append(this.f60218a);
        sb2.append(", fontSize=");
        sb2.append(strM6502e);
        sb2.append(", isRounded=");
        sb2.append(this.f60220c);
        sb2.append(", leading=");
        sb2.append(strM6502e2);
        sb2.append(", fontFeatureSettings=");
        return C2446B.m3847a(sb2, str, ")");
    }

    public C18688a(long j10, int i10, int i11, long j11) {
        this(i10, j10, (i11 & 4) == 0, (i11 & 8) != 0 ? C4302p.f14592c : j11, null);
    }
}
