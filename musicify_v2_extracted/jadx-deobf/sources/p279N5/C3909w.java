package p279N5;

import com.android.billingclient.api.C10476d;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p094E6.C1002a;
import p424U5.C6657r;
import p452Ve.AbstractC7201k;
import p452Ve.C7202l;
import p452Ve.InterfaceC7195e;
import p750le.C20378r;

/* JADX INFO: renamed from: N5.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3909w implements InterfaceC7195e {

    /* JADX INFO: renamed from: a */
    public final Object f13287a;

    /* JADX INFO: renamed from: b */
    public final Object f13288b;

    public C3909w(C10476d c10476d, ArrayList arrayList) {
        this.f13287a = arrayList;
        this.f13288b = c10476d;
    }

    /* JADX INFO: renamed from: a */
    public boolean m5985a(C6657r c6657r) {
        boolean zContainsKey;
        synchronized (this.f13288b) {
            zContainsKey = ((LinkedHashMap) ((C1002a) this.f13287a).f3203a).containsKey(c6657r);
        }
        return zContainsKey;
    }

    @Override // p452Ve.InterfaceC7195e
    /* JADX INFO: renamed from: b */
    public void mo388b(AbstractC7201k abstractC7201k) {
        ((C20378r) this.f13288b).f66096b.remove((C7202l) this.f13287a);
    }

    /* JADX INFO: renamed from: c */
    public C3908v m5986c(C6657r id2) {
        C3908v c3908vM1724a;
        C19981l.m26525g(id2, "id");
        synchronized (this.f13288b) {
            c3908vM1724a = ((C1002a) this.f13287a).m1724a(id2);
        }
        return c3908vM1724a;
    }

    /* JADX INFO: renamed from: d */
    public C3908v m5987d(C6657r c6657r) {
        C3908v c3908vM1726d;
        synchronized (this.f13288b) {
            c3908vM1726d = ((C1002a) this.f13287a).m1726d(c6657r);
        }
        return c3908vM1726d;
    }

    public C3909w(C20378r c20378r, C7202l c7202l) {
        this.f13287a = c7202l;
        Objects.requireNonNull(c20378r);
        this.f13288b = c20378r;
    }

    public C3909w(C1002a c1002a) {
        this.f13287a = c1002a;
        this.f13288b = new Object();
    }
}
