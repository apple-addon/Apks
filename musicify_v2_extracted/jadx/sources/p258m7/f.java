package p258m7;

import F3.m;
import I.W;
import V0.C2558y;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import com.apple.android.music.R;
import com.apple.android.music.U;
import com.apple.android.music.library3.librarypin.p;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.F;
import kotlin.jvm.internal.l;
import p036bc.i;
import p036bc.t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f65148k = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f65149i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f65150j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static void a(boolean z10, int i10, int i11, ImageView... imageViewArr) {
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(F.a(i10, i11, z10));
            l.f(colorStateListValueOf, "valueOf(...)");
            for (ImageView imageView : imageViewArr) {
                imageView.setImageTintList(colorStateListValueOf);
            }
        }

        public static void b(ColorStateList tintList, ImageView... views) {
            l.g(tintList, "tintList");
            l.g(views, "views");
            for (ImageView imageView : views) {
                imageView.setImageTintList(tintList);
            }
        }

        public static f c(Context context, String str, Artwork artwork) {
            int iO = str != null ? F.o(str) : context.getColor(R.color.background_color);
            c.f65114g.getClass();
            boolean zB = c.a.b(iO, artwork);
            F.e eVar = new F.e(Color.red(iO), Color.green(iO), Color.blue(iO));
            F.f51085a.getClass();
            F.d dVarM = F.m(eVar);
            F.d dVarA = F.d.a(dVarM);
            if (dVarM.f51095b > 0.13f) {
                float f10 = dVarA.f51094a;
                float f11 = 1;
                dVarA.f51094a = f10 / ((0.11f * f10) + f11);
                float f12 = dVarA.f51095b;
                dVarA.f51095b = f12 / ((0.9f * f12) + f11);
            }
            if (dVarA.f51094a < 0.18f) {
                dVarA.f51094a = 0.18f;
            }
            F.e eVarK = F.k(dVarA);
            int iRgb = Color.rgb(eVarK.f51097a, eVarK.f51098b, eVarK.f51099c);
            float fB = F.b(iRgb);
            if (fB > 0.15f && zB) {
                iRgb = F.l(fB * 0.25f, iRgb, -16777216);
            }
            int i10 = iRgb;
            F.d dVarA2 = F.d.a(F.m(new F.e(Color.red(iO), Color.green(iO), Color.blue(iO))));
            if (dVarA2.f51094a < 0.18f) {
                dVarA2.f51094a = 0.18f;
            }
            dVarA2.f51094a = Math.min(dVarA2.f51094a, 0.3f);
            dVarA2.f51095b = Math.min(dVarA2.f51095b, 0.125f);
            F.e eVarK2 = F.k(dVarA2);
            int iRgb2 = Color.rgb(eVarK2.f51097a, eVarK2.f51098b, eVarK2.f51099c);
            int i11 = zB ? -1 : -16777216;
            float fL = p.l(F.m(new F.e(Color.red(iO), Color.green(iO), Color.blue(iO))).f51094a, new p425ui.a(0.02f, 0.09f), i.c.f65158a, true);
            if (!zB) {
                fL = Math.max(0.0f, fL - 0.07f);
            }
            int iE = F.e(fL, i11);
            F.b(iO);
            return new f(zB, iO, i10, iRgb2, iE);
        }

        public static f d() {
            int color = U.a().getColor(R.color.background_color);
            c.f65114g.getClass();
            return new f(c.a.b(color, null), color, color, color, 0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f65151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f65152b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final PorterDuff.Mode f65153c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a {
            public static b a(boolean z10) {
                p036bc.a aVar = z10 ? i.f35805a : t.f35860a;
                return !z10 ? new b(m.L(C2558y.b(aVar.f35640a, 0.06f)), m.L(C2558y.b(aVar.f35640a, 0.02f)), PorterDuff.Mode.DARKEN) : new b(m.L(C2558y.b(aVar.l, 0.04f)), m.L(C2558y.b(aVar.l, 0.02f)), PorterDuff.Mode.LIGHTEN);
            }
        }

        public b(int i10, int i11, PorterDuff.Mode blendMode) {
            l.g(blendMode, "blendMode");
            this.f65151a = i10;
            this.f65152b = i11;
            this.f65153c = blendMode;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f65151a == bVar.f65151a && this.f65152b == bVar.f65152b && this.f65153c == bVar.f65153c;
        }

        public final int hashCode() {
            return this.f65153c.hashCode() + W.a(this.f65152b, Integer.hashCode(this.f65151a) * 31, 31);
        }

        public final String toString() {
            return "SearchBarColors(fillColor=" + this.f65151a + ", strokeColor=" + this.f65152b + ", blendMode=" + this.f65153c + ")";
        }
    }

    public f(boolean z10, int i10, int i11, int i12, int i13) {
        super(i10, i11, z10, false);
        this.f65149i = i12;
        this.f65150j = i13;
    }

    @Override // p258m7.c
    public final int b() {
        return ExtensionsKt.o() ? this.f65149i : this.f65117b;
    }
}
