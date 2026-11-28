package p437V;

import com.apple.android.music.playback.C13449BR;
import kotlin.jvm.internal.C19981l;
import p088E0.C0938x;
import p108F.C1174A;
import p108F.C1215j;
import p151H0.C1853i;
import p457W.C7326g;
import p457W.C7365z0;
import p457W.InterfaceC7302N;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: V.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6946r implements InterfaceC6943o {

    /* JADX INFO: renamed from: a */
    public final C6924Z f23453a;

    /* JADX INFO: renamed from: b */
    public final C6941m f23454b;

    /* JADX INFO: renamed from: c */
    public final C7365z0 f23455c;

    public C6946r(C6924Z c6924z, C6941m c6941m, C7365z0 c7365z0) {
        this.f23453a = c6924z;
        this.f23454b = c6941m;
        this.f23455c = c7365z0;
    }

    @Override // p437V.InterfaceC6943o
    /* JADX INFO: renamed from: a */
    public final InterfaceC7302N mo9325a() {
        return this.f23455c;
    }

    @Override // p457W.InterfaceC7298L
    /* JADX INFO: renamed from: b */
    public final int mo8788b(Object obj) {
        return this.f23455c.mo9768b(obj);
    }

    @Override // p437V.InterfaceC6943o
    /* JADX INFO: renamed from: c */
    public final C1174A mo9326c() {
        this.f23454b.getClass();
        return C1215j.f3648a;
    }

    @Override // p457W.InterfaceC7298L
    /* JADX INFO: renamed from: d */
    public final Object mo8789d(int i10) {
        C7326g c7326gM9806b = this.f23454b.mo8784i().m9806b(i10);
        return c7326gM9806b.f24825c.getType().invoke(Integer.valueOf(i10 - c7326gM9806b.f24823a));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6946r)) {
            return false;
        }
        return C19981l.m26521c(this.f23454b, ((C6946r) obj).f23454b);
    }

    @Override // p457W.InterfaceC7298L
    /* JADX INFO: renamed from: f */
    public final Object mo8790f(int i10) {
        Object objM9807a = this.f23455c.m9807a(i10);
        return objM9807a == null ? this.f23454b.m9796j(i10) : objM9807a;
    }

    @Override // p437V.InterfaceC6943o
    /* JADX INFO: renamed from: g */
    public final C6917S mo9327g() {
        return this.f23454b.f23443a;
    }

    @Override // p457W.InterfaceC7298L
    public final int getItemCount() {
        return this.f23454b.mo8784i().f24968b;
    }

    @Override // p457W.InterfaceC7298L
    /* JADX INFO: renamed from: h */
    public final void mo8791h(int i10, Object obj, InterfaceC25604n interfaceC25604n, int i11) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1493551140);
        int i12 = (c25613qMo31819i.mo31815e(i10) ? 4 : 2) | i11 | (c25613qMo31819i.mo31797C(obj) ? 32 : 16) | (c25613qMo31819i.mo31809O(this) ? 256 : 128);
        if (c25613qMo31819i.mo31829s(i12 & 1, (i12 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            C0938x.m1633g(obj, i10, this.f23453a.f23392q, C1853i.m3073c(726189336, true, new C6944p(i10, 0, this), c25613qMo31819i), c25613qMo31819i, ((i12 >> 3) & 14) | 3072 | ((i12 << 3) & 112));
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6945q(this, i10, obj, i11, 0);
        }
    }

    public final int hashCode() {
        return this.f23454b.hashCode();
    }
}
