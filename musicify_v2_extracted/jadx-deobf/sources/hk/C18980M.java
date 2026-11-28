package hk;

import bi.C10056H;
import bi.C10083v;
import dk.InterfaceC18177e;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p660gk.AbstractC18808c;
import p660gk.AbstractC18817l;
import p660gk.C18818m;
import p660gk.C18830y;

/* JADX INFO: renamed from: hk.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18980M extends C18976I {

    /* JADX INFO: renamed from: H */
    public int f60844H;

    /* JADX INFO: renamed from: l */
    public final C18830y f60845l;

    /* JADX INFO: renamed from: x */
    public final List<String> f60846x;

    /* JADX INFO: renamed from: y */
    public final int f60847y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18980M(AbstractC18808c json, C18830y value) {
        super(json, value, (String) null, 12);
        C19981l.m26525g(json, "json");
        C19981l.m26525g(value, "value");
        this.f60845l = value;
        List<String> listM14426M0 = C10083v.m14426M0(value.f60503a.keySet());
        this.f60846x = listM14426M0;
        this.f60847y = listM14426M0.size() * 2;
        this.f60844H = -1;
    }

    @Override // hk.C18976I
    /* JADX INFO: renamed from: F */
    public final C18830y mo25171z() {
        return this.f60845l;
    }

    @Override // hk.C18976I, hk.AbstractC18995b, p627ek.InterfaceC18338a, p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: c */
    public final void mo3436c(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
    }

    @Override // hk.C18976I, p106Ei.AbstractC1163q0
    /* JADX INFO: renamed from: r */
    public final String mo1956r(InterfaceC18177e descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        return this.f60846x.get(i10 / 2);
    }

    @Override // hk.C18976I, p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: v0 */
    public final int mo24451v0(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        int i10 = this.f60844H;
        if (i10 >= this.f60847y - 1) {
            return -1;
        }
        int i11 = i10 + 1;
        this.f60844H = i11;
        return i11;
    }

    @Override // hk.C18976I, hk.AbstractC18995b
    /* JADX INFO: renamed from: x */
    public final AbstractC18817l mo25170x(String tag) {
        C19981l.m26525g(tag, "tag");
        return this.f60844H % 2 == 0 ? C18818m.m25061c(tag) : (AbstractC18817l) C10056H.m14322q(tag, this.f60845l);
    }

    @Override // hk.C18976I, hk.AbstractC18995b
    /* JADX INFO: renamed from: z */
    public final AbstractC18817l mo25171z() {
        return this.f60845l;
    }
}
