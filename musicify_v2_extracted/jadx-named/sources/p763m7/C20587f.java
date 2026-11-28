package p763m7;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import com.apple.android.music.C10595U;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13018p;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p170I.C2084W;
import p438V0.C7017y;
import p568bc.C9916a;
import p568bc.C9924i;
import p568bc.C9935t;
import p902ui.C23530a;

/* JADX INFO: renamed from: m7.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20587f extends C20584c {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f66800k = 0;

    /* JADX INFO: renamed from: i */
    public final int f66801i;

    /* JADX INFO: renamed from: j */
    public final int f66802j;

    /* JADX INFO: renamed from: m7.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static void m27132a(boolean z10, int i10, int i11, ImageView... imageViewArr) {
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(C15493F.m19321a(i10, i11, z10));
            C19981l.m26524f(colorStateListValueOf, "valueOf(...)");
            for (ImageView imageView : imageViewArr) {
                imageView.setImageTintList(colorStateListValueOf);
            }
        }

        /* JADX INFO: renamed from: b */
        public static void m27133b(ColorStateList tintList, ImageView... views) {
            C19981l.m26525g(tintList, "tintList");
            C19981l.m26525g(views, "views");
            for (ImageView imageView : views) {
                imageView.setImageTintList(tintList);
            }
        }

        /* JADX INFO: renamed from: c */
        public static C20587f m27134c(Context context, String str, Artwork artwork) {
            int iM19335o = str != null ? C15493F.m19335o(str) : context.getColor(R.color.background_color);
            C20584c.f66765g.getClass();
            boolean zM27130b = C20584c.a.m27130b(iM19335o, artwork);
            C15493F.e eVar = new C15493F.e(Color.red(iM19335o), Color.green(iM19335o), Color.blue(iM19335o));
            C15493F.f52463a.getClass();
            C15493F.d dVarM19333m = C15493F.m19333m(eVar);
            C15493F.d dVarM19336a = C15493F.d.m19336a(dVarM19333m);
            if (dVarM19333m.f52473b > 0.13f) {
                float f10 = dVarM19336a.f52472a;
                float f11 = 1;
                dVarM19336a.f52472a = f10 / ((0.11f * f10) + f11);
                float f12 = dVarM19336a.f52473b;
                dVarM19336a.f52473b = f12 / ((0.9f * f12) + f11);
            }
            if (dVarM19336a.f52472a < 0.18f) {
                dVarM19336a.f52472a = 0.18f;
            }
            C15493F.e eVarM19331k = C15493F.m19331k(dVarM19336a);
            int iRgb = Color.rgb(eVarM19331k.f52475a, eVarM19331k.f52476b, eVarM19331k.f52477c);
            float fM19322b = C15493F.m19322b(iRgb);
            if (fM19322b > 0.15f && zM27130b) {
                iRgb = C15493F.m19332l(fM19322b * 0.25f, iRgb, -16777216);
            }
            int i10 = iRgb;
            C15493F.d dVarM19336a2 = C15493F.d.m19336a(C15493F.m19333m(new C15493F.e(Color.red(iM19335o), Color.green(iM19335o), Color.blue(iM19335o))));
            if (dVarM19336a2.f52472a < 0.18f) {
                dVarM19336a2.f52472a = 0.18f;
            }
            dVarM19336a2.f52472a = Math.min(dVarM19336a2.f52472a, 0.3f);
            dVarM19336a2.f52473b = Math.min(dVarM19336a2.f52473b, 0.125f);
            C15493F.e eVarM19331k2 = C15493F.m19331k(dVarM19336a2);
            int iRgb2 = Color.rgb(eVarM19331k2.f52475a, eVarM19331k2.f52476b, eVarM19331k2.f52477c);
            int i11 = zM27130b ? -1 : -16777216;
            float fM16749l = C13018p.m16749l(C15493F.m19333m(new C15493F.e(Color.red(iM19335o), Color.green(iM19335o), Color.blue(iM19335o))).f52472a, new C23530a(0.02f, 0.09f), AbstractC20590i.c.f66810a, true);
            if (!zM27130b) {
                fM16749l = Math.max(0.0f, fM16749l - 0.07f);
            }
            int iM19325e = C15493F.m19325e(fM16749l, i11);
            C15493F.m19322b(iM19335o);
            return new C20587f(zM27130b, iM19335o, i10, iRgb2, iM19325e);
        }

        /* JADX INFO: renamed from: d */
        public static C20587f m27135d() {
            int color = C10595U.m15213a().getColor(R.color.background_color);
            C20584c.f66765g.getClass();
            return new C20587f(C20584c.a.m27130b(color, null), color, color, color, 0);
        }
    }

    /* JADX INFO: renamed from: m7.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f66803a;

        /* JADX INFO: renamed from: b */
        public final int f66804b;

        /* JADX INFO: renamed from: c */
        public final PorterDuff.Mode f66805c;

        /* JADX INFO: renamed from: m7.f$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {
            /* JADX INFO: renamed from: a */
            public static b m27136a(boolean z10) {
                C9916a c9916a = z10 ? C9924i.f36358a : C9935t.f36415a;
                return !z10 ? new b(C1255m.m2187L(C7017y.m9469b(c9916a.f36187a, 0.06f)), C1255m.m2187L(C7017y.m9469b(c9916a.f36187a, 0.02f)), PorterDuff.Mode.DARKEN) : new b(C1255m.m2187L(C7017y.m9469b(c9916a.f36202l, 0.04f)), C1255m.m2187L(C7017y.m9469b(c9916a.f36202l, 0.02f)), PorterDuff.Mode.LIGHTEN);
            }
        }

        public b(int i10, int i11, PorterDuff.Mode blendMode) {
            C19981l.m26525g(blendMode, "blendMode");
            this.f66803a = i10;
            this.f66804b = i11;
            this.f66805c = blendMode;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f66803a == bVar.f66803a && this.f66804b == bVar.f66804b && this.f66805c == bVar.f66805c;
        }

        public final int hashCode() {
            return this.f66805c.hashCode() + C2084W.m3470a(this.f66804b, Integer.hashCode(this.f66803a) * 31, 31);
        }

        public final String toString() {
            return "SearchBarColors(fillColor=" + this.f66803a + ", strokeColor=" + this.f66804b + ", blendMode=" + this.f66805c + ")";
        }
    }

    public C20587f(boolean z10, int i10, int i11, int i12, int i13) {
        super(i10, i11, z10, false);
        this.f66801i = i12;
        this.f66802j = i13;
    }

    @Override // p763m7.C20584c
    /* JADX INFO: renamed from: b */
    public final int mo27126b() {
        return ExtensionsKt.m19309o() ? this.f66801i : this.f66768b;
    }
}
