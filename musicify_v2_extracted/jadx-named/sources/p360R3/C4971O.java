package p360R3;

import android.net.Uri;
import com.google.android.exoplayer2.C16311C;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p112F3.C1255m;
import p112F3.C1256n;
import p112F3.InterfaceC1241C;
import p112F3.InterfaceC1248f;
import p413Tf.C6465g;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p441V3.InterfaceC7028b;
import p441V3.InterfaceC7035i;
import p987z3.C25700A;
import p987z3.C25739r;
import p987z3.C25744w;
import p987z3.C25746y;

/* JADX INFO: renamed from: R3.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C4971O extends AbstractC4978a {

    /* JADX INFO: renamed from: h */
    public final C1256n f16885h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC1248f.a f16886i;

    /* JADX INFO: renamed from: j */
    public final C25739r f16887j;

    /* JADX INFO: renamed from: l */
    public final InterfaceC7035i f16889l;

    /* JADX INFO: renamed from: n */
    public final C4969M f16891n;

    /* JADX INFO: renamed from: o */
    public final C25744w f16892o;

    /* JADX INFO: renamed from: p */
    public InterfaceC1241C f16893p;

    /* JADX INFO: renamed from: k */
    public final long f16888k = C16311C.TIME_UNSET;

    /* JADX INFO: renamed from: m */
    public final boolean f16890m = true;

    public C4971O(C25744w.j jVar, InterfaceC1248f.a aVar, InterfaceC7035i interfaceC7035i) {
        C25744w.f.a aVar2;
        C25744w.g gVar;
        this.f16886i = aVar;
        this.f16889l = interfaceC7035i;
        boolean z10 = true;
        C25744w.c.a aVar3 = new C25744w.c.a();
        C25744w.e.a aVar4 = new C25744w.e.a();
        List list = Collections.EMPTY_LIST;
        C6809l0 c6809l0 = C6809l0.f23112e;
        C25744w.f.a aVar5 = new C25744w.f.a();
        C25744w.h hVar = C25744w.h.f89030d;
        Uri uri = Uri.EMPTY;
        String string = jVar.f89047a.toString();
        string.getClass();
        AbstractC6765E abstractC6765EM9125y = AbstractC6765E.m9125y(AbstractC6765E.m9119E(jVar));
        if (aVar4.f88991b != null && aVar4.f88990a == null) {
            z10 = false;
        }
        C1255m.m2211y(z10);
        if (uri != null) {
            C25744w.e eVar = aVar4.f88990a != null ? new C25744w.e(aVar4) : null;
            aVar2 = aVar5;
            gVar = new C25744w.g(uri, null, eVar, null, list, null, abstractC6765EM9125y, C16311C.TIME_UNSET);
        } else {
            aVar2 = aVar5;
            gVar = null;
        }
        C25744w c25744w = new C25744w(string, new C25744w.d(aVar3), gVar, new C25744w.f(aVar2), C25746y.f89063L, hVar);
        this.f16892o = c25744w;
        C25739r.a aVar6 = new C25739r.a();
        aVar6.f88893n = C25700A.m32069n((String) C6465g.m8699a(jVar.f89048b, "text/x-unknown"));
        aVar6.f88883d = jVar.f89049c;
        aVar6.f88884e = jVar.f89050d;
        aVar6.f88885f = jVar.f89051e;
        aVar6.f88881b = jVar.f89052f;
        String str = jVar.f89053g;
        aVar6.f88880a = str != null ? str : null;
        this.f16887j = new C25739r(aVar6);
        Map map = Collections.EMPTY_MAP;
        Uri uri2 = jVar.f89047a;
        C1255m.m2207u(uri2, "The uri must be set.");
        this.f16885h = new C1256n(uri2, 1, null, 0L, 0L, -1L, null, 1, map);
        this.f16891n = new C4969M(C16311C.TIME_UNSET, true, false, c25744w);
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: b */
    public final C25744w mo7198b() {
        return this.f16892o;
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: h */
    public final InterfaceC4998u mo7200h(InterfaceC4999v.b bVar, InterfaceC7028b interfaceC7028b, long j10) {
        InterfaceC1241C interfaceC1241C = this.f16893p;
        InterfaceC5003z.a aVar = new InterfaceC5003z.a(this.f16913c.f17057c, 0, bVar);
        return new C4970N(this.f16885h, this.f16886i, interfaceC1241C, this.f16887j, this.f16888k, this.f16889l, aVar, this.f16890m, null);
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: j */
    public final void mo7202j(InterfaceC4998u interfaceC4998u) {
        ((C4970N) interfaceC4998u).f16874j.m9538c(null);
    }

    @Override // p360R3.AbstractC4978a
    /* JADX INFO: renamed from: r */
    public final void mo7203r(InterfaceC1241C interfaceC1241C) {
        this.f16893p = interfaceC1241C;
        m7275s(this.f16891n);
    }

    @Override // p360R3.InterfaceC4999v
    public final void maybeThrowSourceInfoRefreshError() {
    }

    @Override // p360R3.AbstractC4978a
    /* JADX INFO: renamed from: t */
    public final void mo7204t() {
    }
}
