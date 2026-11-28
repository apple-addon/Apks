package hk;

import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p660gk.AbstractC18808c;
import p660gk.AbstractC18817l;
import p660gk.C18809d;

/* JADX INFO: renamed from: hk.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18978K extends AbstractC18995b {

    /* JADX INFO: renamed from: g */
    public final C18809d f60840g;

    /* JADX INFO: renamed from: h */
    public final int f60841h;

    /* JADX INFO: renamed from: j */
    public int f60842j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18978K(AbstractC18808c json, C18809d value) {
        super(json, value, null);
        C19981l.m26525g(json, "json");
        C19981l.m26525g(value, "value");
        this.f60840g = value;
        this.f60841h = value.f60463a.size();
        this.f60842j = -1;
    }

    @Override // p106Ei.AbstractC1163q0
    /* JADX INFO: renamed from: r */
    public final String mo1956r(InterfaceC18177e descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        return String.valueOf(i10);
    }

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: v0 */
    public final int mo24451v0(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        int i10 = this.f60842j;
        if (i10 >= this.f60841h - 1) {
            return -1;
        }
        int i11 = i10 + 1;
        this.f60842j = i11;
        return i11;
    }

    @Override // hk.AbstractC18995b
    /* JADX INFO: renamed from: x */
    public final AbstractC18817l mo25170x(String tag) {
        C19981l.m26525g(tag, "tag");
        return this.f60840g.f60463a.get(Integer.parseInt(tag));
    }

    @Override // hk.AbstractC18995b
    /* JADX INFO: renamed from: z */
    public final AbstractC18817l mo25171z() {
        return this.f60840g;
    }
}
