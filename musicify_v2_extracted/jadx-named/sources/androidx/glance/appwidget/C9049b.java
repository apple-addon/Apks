package androidx.glance.appwidget;

import android.content.Context;
import android.os.Build;
import androidx.glance.appwidget.protobuf.AbstractC9100l;
import androidx.work.C9553b;
import androidx.work.impl.utils.C9564h;
import bi.C10083v;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p258M5.C3626e;
import p258M5.C3627f;
import p258M5.C3642u;
import p258M5.EnumC3631j;
import p258M5.EnumC3640s;
import p279N5.C3848C;
import p279N5.C3870Z;
import p520Z2.C8092W;
import p574c3.C10122b;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: androidx.glance.appwidget.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9049b {
    /* JADX INFO: renamed from: a */
    public static final boolean m12374a(Context context, InterfaceC21233l<? super C10122b.a, Unit> interfaceC21233l) {
        if (!C8092W.f28082a.get() && (!C19981l.m26521c(Build.MANUFACTURER, "vivo") || Build.VERSION.SDK_INT >= 35)) {
            return false;
        }
        C10122b.a aVarM14581I = C10122b.m14581I();
        interfaceC21233l.invoke(aVarM14581I);
        C10122b c10122bM12758c = aVarM14581I.m12758c();
        C19981l.m26525g(context, "context");
        C3870Z c3870zM5949f = C3870Z.m5949f(context);
        C19981l.m26524f(c3870zM5949f, "getInstance(...)");
        C3642u.a aVar = new C3642u.a(AsyncRequestWorker.class);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            int iMo12469e = c10122bM12758c.mo12469e(null);
            byte[] bArr = new byte[iMo12469e];
            Logger logger = AbstractC9100l.f31800b;
            AbstractC9100l.b bVar = new AbstractC9100l.b(bArr, iMo12469e);
            c10122bM12758c.mo12410b(bVar);
            if (bVar.m12648D() != 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            int i10 = C3627f.f12418a;
            Byte[] bArr2 = new Byte[iMo12469e];
            for (int i11 = 0; i11 < iMo12469e; i11++) {
                bArr2[i11] = Byte.valueOf(bArr[i11]);
            }
            linkedHashMap.put("request", bArr2);
            C9553b c9553b = new C9553b(linkedHashMap);
            C9553b.b.m13932c(c9553b);
            aVar.f12396b.f22456e = c9553b;
            List listM568l = C0354c.m568l(aVar.m5630a());
            if (listM568l.isEmpty()) {
                throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
            }
            EnumC3631j enumC3631j = EnumC3631j.KEEP;
            new C3848C(c3870zM5949f, null, enumC3631j, listM568l).m5943h1();
            C3642u.a aVarM5631d = new C3642u.a(AsyncRequestWorker.class).m5631d(3650L, TimeUnit.DAYS);
            aVarM5631d.f12396b.f22461j = new C3626e(new C9564h(null), EnumC3640s.NOT_REQUIRED, true, false, false, false, -1L, -1L, C10083v.m14433R0(new LinkedHashSet()));
            c3870zM5949f.m5628a("updateRequestWorkerKeepEnabled", enumC3631j, aVarM5631d.m5630a());
            return true;
        } catch (IOException e10) {
            throw new RuntimeException(c10122bM12758c.m12470f("byte array"), e10);
        }
    }
}
