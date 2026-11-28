package p268mh;

import Aa.i;
import U0.f;
import V0.I;
import V0.b0;
import X0.c;
import Y0.e;
import com.apple.android.music.library3.O;
import kotlin.jvm.internal.l;
import p291o1.C5567i;
import p312p1.C5675o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements InterfaceC5504a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5514k f65481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b0 f65482b;

    public F(C5514k node) {
        l.g(node, "node");
        this.f65481a = node;
    }

    @Override // p268mh.InterfaceC5504a
    public final void a(c cVar) {
        O o10 = new O(this);
        C5514k c5514k = this.f65481a;
        float fA = C5516m.a(c5514k);
        boolean zI = C5516m.i(c5514k);
        I i10 = (I) C5567i.a(c5514k, C5675o0.f67965g);
        e eVarA = C5507d.a(cVar, c5514k, fA, c5514k.f65574a0, c5514k.f65575b0);
        if (eVarA != null) {
            eVarA.i(zI);
            C5507d.b(cVar, c5514k.f65575b0 ^ (-9223372034707292160L), f.f(cVar.c(), fA), zI, new i(o10, 5, eVarA));
            i10.a(eVarA);
        }
    }

    @Override // p268mh.InterfaceC5504a
    public final void b() {
    }
}
