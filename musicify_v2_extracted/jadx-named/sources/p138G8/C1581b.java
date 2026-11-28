package p138G8;

import android.content.res.Resources;
import p183Ic.C2364i;
import p225Kc.InterfaceC3281v;
import p369Rc.C5107v;
import p470Wc.InterfaceC7466c;

/* JADX INFO: renamed from: G8.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1581b implements InterfaceC7466c {

    /* JADX INFO: renamed from: a */
    public final Object f5124a;

    public C1581b() {
        this.f5124a = "download_queue.sqlitedb";
    }

    @Override // p470Wc.InterfaceC7466c
    /* JADX INFO: renamed from: b */
    public InterfaceC3281v mo2675b(InterfaceC3281v interfaceC3281v, C2364i c2364i) {
        if (interfaceC3281v == null) {
            return null;
        }
        return new C5107v((Resources) this.f5124a, interfaceC3281v);
    }

    public C1581b(Resources resources) {
        this.f5124a = resources;
    }
}
