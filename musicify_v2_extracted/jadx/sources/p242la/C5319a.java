package p242la;

import Ba.J;
import J3.B;
import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.utils.F;
import com.google.android.exoplayer2.util.Log;
import kotlin.jvm.internal.l;
import p020ai.t;
import p258m7.c;
import p258m7.d;

/* JADX INFO: renamed from: la.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5319a extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f63843k = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f63844i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t f63845j;

    /* JADX INFO: renamed from: la.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0757a {
        public static C5319a a(Context context, String str, Integer num) {
            l.g(context, "context");
            int iO = str != null ? F.o(str) : context.getColor(R.color.background_color);
            F.f51085a.getClass();
            float fB = F.b(iO);
            int iL = fB <= 0.1f ? iO : F.l(fB * 0.6f, iO, -16777216);
            c.f65114g.getClass();
            boolean zB = c.a.b(iL, null);
            int iIntValue = num.intValue();
            String str2 = c.f65115h;
            float fB2 = F.b(iO);
            StringBuilder sb2 = new StringBuilder("fromArtistArtwork(): isDark: ");
            sb2.append(zB);
            sb2.append(", luminance: ");
            sb2.append(fB2);
            sb2.append(", color string: ");
            B.e(sb2, str, ", color: ", iO, ", adjustedBgColor: ");
            sb2.append(iL);
            sb2.append(", keyColor: ");
            sb2.append(iIntValue);
            Log.d(str2, sb2.toString());
            return new C5319a(iO, iL, iIntValue, zB);
        }
    }

    public C5319a(int i10, int i11, int i12, boolean z10) {
        super(i10, i11, z10, true);
        this.f63844i = i12;
        this.f63845j = p020ai.l.b(new J(this, 11));
    }

    public static d e(C5319a c5319a) {
        d dVarA = super.a();
        return new d(dVarA.f65124a, dVarA.f65125b, dVarA.f65126c, dVarA.f65127d, dVarA.f65128e, dVarA.f65129f, dVarA.f65130g, dVarA.f65131h, c5319a.f63844i, dVarA.f65133j, dVarA.f65134k);
    }

    @Override // p258m7.c
    public final d a() {
        return (d) this.f63845j.getValue();
    }
}
