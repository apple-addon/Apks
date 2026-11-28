package la;

import ai.C8535l;
import ai.C8543t;
import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.utils.C15493F;
import com.google.android.exoplayer2.util.Log;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0287J;
import p195J3.C2446B;
import p763m7.C20584c;
import p763m7.C20585d;

/* JADX INFO: renamed from: la.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20215a extends C20584c {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f65477k = 0;

    /* JADX INFO: renamed from: i */
    public final int f65478i;

    /* JADX INFO: renamed from: j */
    public final C8543t f65479j;

    /* JADX INFO: renamed from: la.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static C20215a m26708a(Context context, String str, Integer num) {
            C19981l.m26525g(context, "context");
            int iM19335o = str != null ? C15493F.m19335o(str) : context.getColor(R.color.background_color);
            C15493F.f52463a.getClass();
            float fM19322b = C15493F.m19322b(iM19335o);
            int iM19332l = fM19322b <= 0.1f ? iM19335o : C15493F.m19332l(fM19322b * 0.6f, iM19335o, -16777216);
            C20584c.f66765g.getClass();
            boolean zM27130b = C20584c.a.m27130b(iM19332l, null);
            int iIntValue = num.intValue();
            String str2 = C20584c.f66766h;
            float fM19322b2 = C15493F.m19322b(iM19335o);
            StringBuilder sb2 = new StringBuilder("fromArtistArtwork(): isDark: ");
            sb2.append(zM27130b);
            sb2.append(", luminance: ");
            sb2.append(fM19322b2);
            sb2.append(", color string: ");
            C2446B.m3850e(sb2, str, ", color: ", iM19335o, ", adjustedBgColor: ");
            sb2.append(iM19332l);
            sb2.append(", keyColor: ");
            sb2.append(iIntValue);
            Log.m20250d(str2, sb2.toString());
            return new C20215a(iM19335o, iM19332l, iIntValue, zM27130b);
        }
    }

    public C20215a(int i10, int i11, int i12, boolean z10) {
        super(i10, i11, z10, true);
        this.f65478i = i12;
        this.f65479j = C8535l.m11031b(new C0287J(this, 11));
    }

    /* JADX INFO: renamed from: e */
    public static C20585d m26706e(C20215a c20215a) {
        C20585d c20585dMo26707a = super.mo26707a();
        return new C20585d(c20585dMo26707a.f66776a, c20585dMo26707a.f66777b, c20585dMo26707a.f66778c, c20585dMo26707a.f66779d, c20585dMo26707a.f66780e, c20585dMo26707a.f66781f, c20585dMo26707a.f66782g, c20585dMo26707a.f66783h, c20215a.f65478i, c20585dMo26707a.f66785j, c20585dMo26707a.f66786k);
    }

    @Override // p763m7.C20584c
    /* JADX INFO: renamed from: a */
    public final C20585d mo26707a() {
        return (C20585d) this.f65479j.getValue();
    }
}
