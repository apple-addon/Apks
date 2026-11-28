package p139g7;

import Ck.b0;
import D1.v;
import F9.d;
import Oc.c;
import android.content.Context;
import com.apple.android.music.metrics.f;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;
import p075d7.b;
import p104ee.j;
import p243lb.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements b<p243lb.b> {
    @Override // p075d7.b
    public final Object a(Context context, LinkedHashMap linkedHashMap) {
        a aVarH = c.h();
        Context applicationContext = context.getApplicationContext();
        l.f(applicationContext, "getApplicationContext(...)");
        aVarH.f64289a = new b0(applicationContext);
        a aVarH2 = c.h();
        b bVar = new b();
        b.a aVar = b.a.ORGANIC;
        bVar.f58655b = d.a("dialogContext", "ORGANIC");
        aVarH2.f64290b = bVar;
        c.h().f64291c = f.f();
        c.h().f64292d = new p262mb.b();
        d dVar = new d(context);
        j jVar = new j(this, context);
        P8.a.f15321d = dVar;
        P8.a.f15322e = jVar;
        return v.e();
    }
}
