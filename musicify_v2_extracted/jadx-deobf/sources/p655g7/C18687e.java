package p655g7;

import android.content.Context;
import com.apple.android.music.metrics.C13335f;
import ee.C18289j;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.C19981l;
import lb.C20306a;
import lb.C20307b;
import p064Ck.C0681b0;
import p067D1.C0767v;
import p118F9.C1358d;
import p306Oc.C4446c;
import p323P8.C4588a;
import p598d7.InterfaceC18064b;
import p766mb.C20602b;

/* JADX INFO: renamed from: g7.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18687e implements InterfaceC18064b<C20307b> {
    @Override // p598d7.InterfaceC18064b
    /* JADX INFO: renamed from: a */
    public final Object mo24071a(Context context, LinkedHashMap linkedHashMap) {
        C20306a c20306aM6770h = C4446c.m6770h();
        Context applicationContext = context.getApplicationContext();
        C19981l.m26524f(applicationContext, "getApplicationContext(...)");
        c20306aM6770h.f65930a = new C0681b0(applicationContext);
        C20306a c20306aM6770h2 = C4446c.m6770h();
        C18684b c18684b = new C18684b();
        C18684b.a aVar = C18684b.a.ORGANIC;
        c18684b.f60210b = C1358d.m2285a("dialogContext", "ORGANIC");
        c20306aM6770h2.f65931b = c18684b;
        C4446c.m6770h().f65932c = C13335f.m16940f();
        C4446c.m6770h().f65933d = new C20602b();
        C18686d c18686d = new C18686d(context);
        C18289j c18289j = new C18289j(this, context);
        C4588a.f15510d = c18686d;
        C4588a.f15511e = c18289j;
        return C0767v.m1394e();
    }
}
