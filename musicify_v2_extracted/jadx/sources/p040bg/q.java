package p040bg;

import com.google.android.exoplayer2.C;
import java.nio.charset.Charset;
import p187ig.D;
import p187ig.I;
import p187ig.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f36149a = 0;

    static {
        Charset.forName(C.UTF8_NAME);
    }

    public static D a(p187ig.C c10) {
        D.b bVarT = D.t();
        int iV = c10.v();
        bVarT.h();
        D.q((D) bVarT.f55534b, iV);
        for (ig.C.c cVar : c10.u()) {
            D.c.a aVarV = D.c.v();
            String strV = cVar.u().v();
            aVarV.h();
            D.c.q((D.c) aVarV.f55534b, strV);
            z zVarX = cVar.x();
            aVarV.h();
            D.c.s((D.c) aVarV.f55534b, zVarX);
            I iW = cVar.w();
            aVarV.h();
            D.c.r((D.c) aVarV.f55534b, iW);
            int iV2 = cVar.v();
            aVarV.h();
            D.c.t((D.c) aVarV.f55534b, iV2);
            D.c cVarF = aVarV.f();
            bVarT.h();
            D.r((D) bVarT.f55534b, cVarF);
        }
        return bVarT.f();
    }
}
