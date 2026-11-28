package Mf;

import Ck.b0;
import I.k1;
import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.internal.cast.C4360b;
import com.google.android.gms.internal.cast.C4441l0;
import com.google.android.gms.internal.cast.C4449m0;
import com.google.android.gms.internal.cast.G6;
import p060ce.AbstractC3209i;
import p060ce.C3205e;
import p060ce.InterfaceC3211k;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements InterfaceC3211k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f12486a;

    public /* synthetic */ c(Object obj) {
        this.f12486a = obj;
    }

    public int a() {
        return 31 - ((int) (Math.log(((Enum[]) this.f12486a).length) / Math.log(2.0d)));
    }

    @Override // p060ce.InterfaceC3211k
    public void onSessionEnded(AbstractC3209i abstractC3209i, int i10) {
        C4441l0 c4441l0 = new C4441l0(9);
        c4441l0.f53185a = Integer.valueOf(i10);
        G6 g10 = (G6) this.f12486a;
        c4441l0.f53186b = Boolean.valueOf(g10.f52915b.f52899g == 2);
        g10.a(new C4449m0(c4441l0));
        g10.c();
    }

    @Override // p060ce.InterfaceC3211k
    public /* bridge */ /* synthetic */ void onSessionEnding(AbstractC3209i abstractC3209i) {
    }

    @Override // p060ce.InterfaceC3211k
    public void onSessionResumeFailed(AbstractC3209i abstractC3209i, int i10) {
        C4441l0 c4441l0 = new C4441l0(8);
        c4441l0.f53185a = Integer.valueOf(i10);
        C4449m0 c4449m0 = new C4449m0(c4441l0);
        G6 g10 = (G6) this.f12486a;
        g10.a(c4449m0);
        g10.c();
    }

    @Override // p060ce.InterfaceC3211k
    public /* synthetic */ void onSessionResumed(AbstractC3209i abstractC3209i, boolean z10) {
        C4449m0 c4449m0 = new C4449m0(new C4441l0(4));
        G6 g10 = (G6) this.f12486a;
        g10.a(c4449m0);
        C4360b c4360b = g10.f52917d;
        C5538m.h(c4360b);
        c4360b.a((C3205e) abstractC3209i);
    }

    @Override // p060ce.InterfaceC3211k
    public void onSessionResuming(AbstractC3209i abstractC3209i, String str) {
        C4449m0 c4449m0 = new C4449m0(new C4441l0(7));
        G6 g10 = (G6) this.f12486a;
        g10.a(c4449m0);
        C4360b c4360b = g10.f52917d;
        C5538m.h(c4360b);
        c4360b.a((C3205e) abstractC3209i);
        C4360b c4360b2 = g10.f52917d;
        C5538m.h(c4360b2);
        String str2 = c4360b2.f53075k;
        if (str2 == null) {
            c4360b2.f53075k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            c4360b2.b(4);
        }
    }

    @Override // p060ce.InterfaceC3211k
    public void onSessionStartFailed(AbstractC3209i abstractC3209i, int i10) {
        C4441l0 c4441l0 = new C4441l0(5);
        c4441l0.f53185a = Integer.valueOf(i10);
        C4449m0 c4449m0 = new C4449m0(c4441l0);
        G6 g10 = (G6) this.f12486a;
        g10.a(c4449m0);
        g10.c();
    }

    @Override // p060ce.InterfaceC3211k
    public void onSessionStarted(AbstractC3209i abstractC3209i, String str) {
        C4449m0 c4449m0 = new C4449m0(new C4441l0(4));
        G6 g10 = (G6) this.f12486a;
        g10.a(c4449m0);
        C4360b c4360b = g10.f52917d;
        C5538m.h(c4360b);
        c4360b.a((C3205e) abstractC3209i);
        C4360b c4360b2 = g10.f52917d;
        C5538m.h(c4360b2);
        String str2 = c4360b2.f53075k;
        if (str2 == null) {
            c4360b2.f53075k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            c4360b2.b(4);
        }
    }

    @Override // p060ce.InterfaceC3211k
    public void onSessionStarting(AbstractC3209i abstractC3209i) {
        C3205e c3205e = (C3205e) abstractC3209i;
        C4441l0 c4441l0 = new C4441l0(2);
        G6 g10 = (G6) this.f12486a;
        c4441l0.f53186b = Boolean.valueOf(g10.f52915b.f52899g == 2);
        g10.a(new C4449m0(c4441l0));
        C4360b c4360b = g10.f52917d;
        C5538m.h(c4360b);
        c4360b.a(c3205e);
        c3205e.f37267m = g10.f52918e;
    }

    @Override // p060ce.InterfaceC3211k
    public void onSessionSuspended(AbstractC3209i abstractC3209i, int i10) {
        C4441l0 c4441l0 = new C4441l0(6);
        c4441l0.f53185a = Integer.valueOf(i10);
        C4449m0 c4449m0 = new C4449m0(c4441l0);
        G6 g10 = (G6) this.f12486a;
        g10.a(c4449m0);
        C4360b c4360b = g10.f52917d;
        C5538m.h(c4360b);
        c4360b.a((C3205e) abstractC3209i);
    }

    public c(Context context) {
        p248lh.f fVar = new p248lh.f(context);
        Rf.p pVarA = Rf.p.a(new Kc.s(fVar, Rf.p.a(h.f12493a), new k1(fVar)));
        this.f12486a = Rf.p.a(new L0.u(pVarA, Rf.p.a(new b0(pVarA))));
    }
}
