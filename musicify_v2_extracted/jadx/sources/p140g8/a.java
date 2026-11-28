package p140g8;

import D1.b;
import D1.n;
import D1.s;
import F9.h;
import F9.j;
import I.Q;
import J3.B;
import O1.p;
import O1.q;
import O1.r;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.utils.i1;
import java.util.Set;
import kotlin.jvm.internal.l;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Set<n> f58662g = p042bi.n.q0(new n[]{new n(0), new n(1)});

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f58663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f58664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f58665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f58666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f58667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f58668f;

    public a(int i10, long j10, boolean z10, long j11, String str) {
        this.f58663a = i10;
        this.f58664b = j10;
        this.f58665c = z10;
        this.f58666d = j11;
        this.f58667e = str;
        if (!p.d(j10)) {
            throw new IllegalArgumentException("fontSize argument must be SP unit type");
        }
        if (!p.d(this.f58666d) && !p.a(this.f58666d, p.f14409c)) {
            throw new IllegalArgumentException("leading argument must be SP unit type");
        }
        this.f58668f = 0;
    }

    public static a a(a aVar, long j10, long j11, int i10) {
        int i11 = (i10 & 1) != 0 ? aVar.f58663a : R.font.bold;
        if ((i10 & 2) != 0) {
            j10 = aVar.f58664b;
        }
        long j12 = j10;
        boolean z10 = aVar.f58665c;
        if ((i10 & 8) != 0) {
            j11 = aVar.f58666d;
        }
        String str = aVar.f58667e;
        aVar.getClass();
        return new a(i11, j12, z10, j11, str);
    }

    public final Typeface b(Context context) {
        l.g(context, "context");
        i1 i1Var = i1.f51301b;
        Q q2 = new Q(this, 8);
        i1Var.getClass();
        Typeface typefaceB = i1.B(context, null, this, q2);
        if (typefaceB != null) {
            return typefaceB;
        }
        Typeface font = context.getResources().getFont(this.f58663a);
        l.f(font, "getFont(...)");
        return font;
    }

    public final a c(InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(-91973157);
        a aVarA = a(this, 0L, 0L, 31);
        aVarA.f58668f = ((Resources) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29973c)).getInteger(R.integer.font_style_tight);
        interfaceC6988n.J();
        return aVarA;
    }

    public final X d(InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(746987560);
        n nVar = f58662g.contains(new n(this.f58668f)) ? new n(this.f58668f) : null;
        interfaceC6988n.P(1028614067);
        E1 e10 = AndroidCompositionLocals_androidKt.f29972b;
        Typeface typefaceB = b((Context) interfaceC6988n.y(e10));
        interfaceC6988n.J();
        s sVarB = b.b(typefaceB);
        Context context = (Context) interfaceC6988n.y(e10);
        X x10 = new X(0L, this.f58664b, null, nVar, sVarB, this.f58667e, q.p(8589934592L, i1.A(context, null, this, null, context.getResources().getBoolean(R.bool.should_apply_letter_spacing_sf_font))), 0, 0, this.f58666d, 12451605);
        interfaceC6988n.J();
        return x10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f58663a == aVar.f58663a && p.a(this.f58664b, aVar.f58664b) && this.f58665c == aVar.f58665c && p.a(this.f58666d, aVar.f58666d) && l.c(this.f58667e, aVar.f58667e);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f58663a) * 31;
        r[] rVarArr = p.f14408b;
        int iB = h.b(j.b(h.b(iHashCode, 31, this.f58664b), 31, this.f58665c), 31, this.f58666d);
        String str = this.f58667e;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String strE = p.e(this.f58664b);
        String strE2 = p.e(this.f58666d);
        String str = this.f58667e;
        StringBuilder sb2 = new StringBuilder("FontInfo(font=");
        sb2.append(this.f58663a);
        sb2.append(", fontSize=");
        sb2.append(strE);
        sb2.append(", isRounded=");
        sb2.append(this.f58665c);
        sb2.append(", leading=");
        sb2.append(strE2);
        sb2.append(", fontFeatureSettings=");
        return B.a(sb2, str, ")");
    }

    public a(long j10, int i10, int i11, long j11) {
        this(i10, j10, (i11 & 4) == 0, (i11 & 8) != 0 ? p.f14409c : j11, null);
    }
}
