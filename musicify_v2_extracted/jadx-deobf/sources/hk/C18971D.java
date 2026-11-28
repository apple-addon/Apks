package hk;

import dk.InterfaceC18177e;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p660gk.AbstractC18808c;
import p660gk.AbstractC18817l;

/* JADX INFO: renamed from: hk.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18971D extends AbstractC18995b {

    /* JADX INFO: renamed from: g */
    public final AbstractC18817l f60830g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18971D(AbstractC18808c json, AbstractC18817l value, String str) {
        super(json, value, str);
        C19981l.m26525g(json, "json");
        C19981l.m26525g(value, "value");
        this.f60830g = value;
        ((ArrayList) this.f3479c).add("primitive");
    }

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: v0 */
    public final int mo24451v0(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        return 0;
    }

    @Override // hk.AbstractC18995b
    /* JADX INFO: renamed from: x */
    public final AbstractC18817l mo25170x(String tag) {
        C19981l.m26525g(tag, "tag");
        if (tag == "primitive") {
            return this.f60830g;
        }
        throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag");
    }

    @Override // hk.AbstractC18995b
    /* JADX INFO: renamed from: z */
    public final AbstractC18817l mo25171z() {
        return this.f60830g;
    }
}
