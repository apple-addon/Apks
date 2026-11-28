package p096E8;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p052C8.C0567b;
import p083Dh.InterfaceC0873e;
import p159H8.C1909b;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p372Rf.C5405d;
import p402T4.C6339q;
import p452Ve.AbstractC7201k;
import p452Ve.C7202l;
import p452Ve.InterfaceC7195e;
import p603dc.C18088c;
import p870s8.C23119a;

/* JADX INFO: renamed from: E8.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1037h implements InterfaceC0873e, InterfaceC7195e {

    /* JADX INFO: renamed from: a */
    public final Object f3291a;

    /* JADX INFO: renamed from: b */
    public Object f3292b;

    public /* synthetic */ C1037h(Object obj, Object obj2) {
        this.f3291a = obj;
        this.f3292b = obj2;
    }

    /* JADX INFO: renamed from: a */
    public synchronized Map m1757a() {
        try {
            if (((Map) this.f3292b) == null) {
                this.f3292b = Collections.unmodifiableMap(new HashMap((HashMap) this.f3291a));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (Map) this.f3292b;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        Throwable throwable = (Throwable) obj;
        C19981l.m26525g(throwable, "throwable");
        C23119a c23119a = ((C1034e) this.f3291a).f3276d;
        C1038i c1038i = new C1038i(C0001b.m5e("DownloadManagerV3", throwable.getMessage()));
        c23119a.getClass();
        c1038i.getMessage();
        C18088c.m24076c(c1038i);
        ((C1034e) this.f3291a).f3278f.m2686i(new C0567b((C1909b) this.f3292b));
        C1034e c1034e = (C1034e) this.f3291a;
        LinkedHashMap linkedHashMap = c1034e.f3284x;
        C1909b c1909b = (C1909b) this.f3292b;
        synchronized (linkedHashMap) {
            c1034e.f3284x.remove(Long.valueOf(c1909b.f6232a));
            Unit unit = Unit.f64582a;
        }
    }

    @Override // p452Ve.InterfaceC7195e
    /* JADX INFO: renamed from: b */
    public void mo388b(AbstractC7201k abstractC7201k) {
        C5405d c5405d = (C5405d) this.f3291a;
        C7202l c7202l = (C7202l) this.f3292b;
        synchronized (c5405d.f18500f) {
            c5405d.f18499e.remove(c7202l);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m1758c(Object data) {
        C19981l.m26525g(data, "data");
        C4901y0 c4901y0 = (C4901y0) this.f3291a;
        Pair pair = new Pair(Integer.valueOf(((Number) ((Pair) c4901y0.getValue()).getFirst()).intValue() + 1), data);
        c4901y0.getClass();
        c4901y0.m7131j(null, pair);
    }

    public C1037h(int i10) {
        C4901y0 c4901y0M7132a = C4903z0.m7132a(new Pair(Integer.MIN_VALUE, null));
        this.f3291a = c4901y0M7132a;
        this.f3292b = new C6339q(c4901y0M7132a, 0);
    }

    public C1037h() {
        this.f3291a = new HashMap();
    }
}
