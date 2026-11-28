package p234L0;

import android.os.Bundle;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9134D;
import java.util.List;
import java.util.Map;
import p064Ck.C0656D;
import p170I.C2162x0;
import p728k5.C19677c;
import p728k5.C19678d;
import p728k5.InterfaceC19679e;
import p761m5.C20577b;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: L0.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3425r implements InterfaceC3421n, InterfaceC19679e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3422o f11478a;

    /* JADX INFO: renamed from: b */
    public C9134D f11479b;

    /* JADX INFO: renamed from: c */
    public C19678d f11480c;

    public C3425r(C3422o c3422o) {
        this.f11478a = c3422o;
        Object objMo5330d = c3422o.mo5330d("androidx.savedstate.SavedStateRegistry");
        Bundle bundle = objMo5330d instanceof Bundle ? (Bundle) objMo5330d : null;
        if (bundle != null && this.f11480c == null) {
            C19678d c19678d = new C19678d(new C20577b(this, new C2162x0(this, 9)));
            this.f11480c = c19678d;
            c19678d.m26262a(bundle);
        }
        c3422o.mo5328b("androidx.savedstate.SavedStateRegistry", new C0656D(this, 1));
    }

    @Override // p234L0.InterfaceC3421n
    /* JADX INFO: renamed from: a */
    public final boolean mo5327a(Object obj) {
        return this.f11478a.mo5327a(obj);
    }

    @Override // p234L0.InterfaceC3421n
    /* JADX INFO: renamed from: b */
    public final InterfaceC3421n.a mo5328b(String str, InterfaceC21222a<? extends Object> interfaceC21222a) {
        return this.f11478a.mo5328b(str, interfaceC21222a);
    }

    @Override // p234L0.InterfaceC3421n
    /* JADX INFO: renamed from: c */
    public final Map<String, List<Object>> mo5329c() {
        return this.f11478a.mo5329c();
    }

    @Override // p234L0.InterfaceC3421n
    /* JADX INFO: renamed from: d */
    public final Object mo5330d(String str) {
        return this.f11478a.mo5330d(str);
    }

    @Override // androidx.lifecycle.InterfaceC9131C
    public final AbstractC9187u getLifecycle() {
        C9134D c9134d = this.f11479b;
        if (c9134d != null) {
            return c9134d;
        }
        C9134D c9134d2 = new C9134D(this, false);
        this.f11479b = c9134d2;
        return c9134d2;
    }

    @Override // p728k5.InterfaceC19679e
    public final C19677c getSavedStateRegistry() {
        C19678d c19678d = this.f11480c;
        if (c19678d == null) {
            C19678d c19678d2 = new C19678d(new C20577b(this, new C2162x0(this, 9)));
            this.f11480c = c19678d2;
            c19678d2.m26262a(null);
            c19678d = c19678d2;
        }
        return c19678d.f63481b;
    }
}
