package p457W;

import kotlin.Unit;
import p628f.C18342a;
import p661h.C18839h;
import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: W.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7288G implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24720a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f24721b;

    public /* synthetic */ C7288G(Object obj, int i10) {
        this.f24720a = i10;
        this.f24721b = obj;
    }

    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        Unit unit;
        switch (this.f24720a) {
            case 0:
                ((C7290H.a) this.f24721b).f24728d = null;
                return;
            default:
                C18839h c18839h = ((C18342a) this.f24721b).f58960a;
                if (c18839h != null) {
                    c18839h.m25086b();
                    unit = Unit.f64582a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    throw new IllegalStateException("Launcher has not been initialized");
                }
                return;
        }
    }
}
