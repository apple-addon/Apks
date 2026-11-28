package p566b8;

import kotlin.jvm.internal.C19981l;
import p196J4.C2806x;
import p692ia.C19132a;
import p987z3.C25703D;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: b8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C9846a implements InterfaceC25705F.c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9848c f35933a;

    public C9846a(C9848c c9848c) {
        this.f35933a = c9848c;
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onPlaybackStateChanged(int i10) {
        if (i10 != 3) {
            if (i10 != 4) {
                return;
            }
            this.f35933a.m14167c();
            return;
        }
        C9848c c9848c = this.f35933a;
        c9848c.getClass();
        C2806x c2806x = C19132a.f61314f;
        if (c2806x != null && c2806x.getPlayWhenReady()) {
            c2806x.pause();
            c9848c.f35940e = true;
        }
        C9848c c9848c2 = this.f35933a;
        c9848c2.f35937b.play();
        if (c9848c2.f35936a != null) {
            c9848c2.f35939d.sendEmptyMessage(0);
        }
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onPlayerError(C25703D error) {
        C19981l.m26525g(error, "error");
    }
}
