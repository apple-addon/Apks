package androidx.glance.appwidget;

import M5.C1645e;
import M5.C1646f;
import M5.j;
import M5.s;
import M5.u;
import N5.C;
import N5.Z;
import Z2.W;
import android.content.Context;
import android.os.Build;
import androidx.glance.appwidget.protobuf.AbstractC2889l;
import androidx.work.impl.utils.h;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import kotlin.Unit;
import p042bi.v;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final boolean a(Context context, l<? super c3.b.a, Unit> lVar) {
        if (!W.f27690a.get() && (!kotlin.jvm.internal.l.c(Build.MANUFACTURER, "vivo") || Build.VERSION.SDK_INT >= 35)) {
            return false;
        }
        c3.b.a aVarI = p049c3.b.I();
        lVar.invoke(aVarI);
        p049c3.b bVarC = aVarI.c();
        kotlin.jvm.internal.l.g(context, "context");
        Z zF = Z.f(context);
        kotlin.jvm.internal.l.f(zF, "getInstance(...)");
        u.a aVar = new u.a(AsyncRequestWorker.class);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            int iE = bVarC.e(null);
            byte[] bArr = new byte[iE];
            Logger logger = AbstractC2889l.f31335b;
            AbstractC2889l.b bVar = new AbstractC2889l.b(bArr, iE);
            bVarC.b(bVar);
            if (bVar.D() != 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            int i10 = C1646f.f12266a;
            Byte[] bArr2 = new Byte[iE];
            for (int i11 = 0; i11 < iE; i11++) {
                bArr2[i11] = Byte.valueOf(bArr[i11]);
            }
            linkedHashMap.put("request", bArr2);
            androidx.work.b bVar2 = new androidx.work.b(linkedHashMap);
            androidx.work.b.C0407b.c(bVar2);
            aVar.f12244b.f22173e = bVar2;
            List listL = Bd.c.l(aVar.a());
            if (listL.isEmpty()) {
                throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
            }
            j jVar = j.KEEP;
            new C(zF, null, jVar, listL).h1();
            u.a aVarD = new u.a(AsyncRequestWorker.class).d(3650L, TimeUnit.DAYS);
            aVarD.f12244b.f22178j = new C1645e(new h(null), s.NOT_REQUIRED, true, false, false, false, -1L, -1L, v.R0(new LinkedHashSet()));
            zF.a("updateRequestWorkerKeepEnabled", jVar, aVarD.a());
            return true;
        } catch (IOException e10) {
            throw new RuntimeException(bVarC.f("byte array"), e10);
        }
    }
}
