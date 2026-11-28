package p495y9;

import java.io.IOException;
import java.util.TreeMap;
import jk.D;
import jk.F;
import jk.v;
import jk.w;
import ok.f;
import p476xb.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements v {
    @Override // jk.v
    public final D a(f fVar) throws IOException {
        String string;
        w wVarC;
        D dB = fVar.b(fVar.f67438e);
        TreeMap treeMapG = dB.f61298f.g();
        F f10 = dB.f61299g;
        String str = "";
        if (Gj.w.y((f10 == null || (wVarC = f10.c()) == null) ? null : wVarC.f61474c, "xml", true) && f10 != null && (string = f10.toString()) != null) {
            str = string;
        }
        c.b(D1.v.e(), treeMapG, str, null);
        return dB;
    }
}
