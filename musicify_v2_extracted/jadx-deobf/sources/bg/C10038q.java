package bg;

import com.google.android.exoplayer2.C16311C;
import java.nio.charset.Charset;
import p696ig.C19177C;
import p696ig.C19178D;
import p696ig.EnumC19183I;
import p696ig.EnumC19212z;

/* JADX INFO: renamed from: bg.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10038q {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f36710a = 0;

    static {
        Charset.forName(C16311C.UTF8_NAME);
    }

    /* JADX INFO: renamed from: a */
    public static C19178D m14304a(C19177C c19177c) {
        C19178D.b bVarM25427t = C19178D.m25427t();
        int iM25412v = c19177c.m25412v();
        bVarM25427t.m23008h();
        C19178D.m25425q((C19178D) bVarM25427t.f57008b, iM25412v);
        for (C19177C.c cVar : c19177c.m25411u()) {
            C19178D.c.a aVarM25434v = C19178D.c.m25434v();
            String strM25591v = cVar.m25419u().m25591v();
            aVarM25434v.m23008h();
            C19178D.c.m25430q((C19178D.c) aVarM25434v.f57008b, strM25591v);
            EnumC19212z enumC19212zM25422x = cVar.m25422x();
            aVarM25434v.m23008h();
            C19178D.c.m25432s((C19178D.c) aVarM25434v.f57008b, enumC19212zM25422x);
            EnumC19183I enumC19183IM25421w = cVar.m25421w();
            aVarM25434v.m23008h();
            C19178D.c.m25431r((C19178D.c) aVarM25434v.f57008b, enumC19183IM25421w);
            int iM25420v = cVar.m25420v();
            aVarM25434v.m23008h();
            C19178D.c.m25433t((C19178D.c) aVarM25434v.f57008b, iM25420v);
            C19178D.c cVarM23006f = aVarM25434v.m23006f();
            bVarM25427t.m23008h();
            C19178D.m25426r((C19178D) bVarM25427t.f57008b, cVarM23006f);
        }
        return bVarM25427t.m23006f();
    }
}
