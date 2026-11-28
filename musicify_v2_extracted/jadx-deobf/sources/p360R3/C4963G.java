package p360R3;

import android.os.Looper;
import androidx.media3.exoplayer.drm.C9205d;
import androidx.media3.exoplayer.drm.InterfaceC9207f;
import androidx.media3.exoplayer.drm.InterfaceC9211j;
import androidx.media3.exoplayer.drm.InterfaceC9212k;
import com.google.android.exoplayer2.C16311C;
import java.util.Objects;
import p006A6.C0085k;
import p047C3.C0519d0;
import p112F3.InterfaceC1241C;
import p112F3.InterfaceC1248f;
import p195J3.C2478R0;
import p441V3.C7034h;
import p441V3.InterfaceC7028b;
import p441V3.InterfaceC7035i;
import p521Z3.C8197k;
import p521Z3.InterfaceC8176F;
import p521Z3.InterfaceC8204r;
import p987z3.AbstractC25712M;
import p987z3.C25739r;
import p987z3.C25744w;

/* JADX INFO: renamed from: R3.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4963G extends AbstractC4978a {

    /* JADX INFO: renamed from: h */
    public final InterfaceC1248f.a f16778h;

    /* JADX INFO: renamed from: i */
    public final C0085k f16779i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC9212k f16780j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC7035i f16781k;

    /* JADX INFO: renamed from: l */
    public final int f16782l;

    /* JADX INFO: renamed from: m */
    public final C25739r f16783m;

    /* JADX INFO: renamed from: n */
    public boolean f16784n = true;

    /* JADX INFO: renamed from: o */
    public long f16785o = C16311C.TIME_UNSET;

    /* JADX INFO: renamed from: p */
    public boolean f16786p;

    /* JADX INFO: renamed from: q */
    public boolean f16787q;

    /* JADX INFO: renamed from: r */
    public boolean f16788r;

    /* JADX INFO: renamed from: s */
    public InterfaceC1241C f16789s;

    /* JADX INFO: renamed from: t */
    public C25744w f16790t;

    /* JADX INFO: renamed from: R3.G$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC4992o {
        @Override // p360R3.AbstractC4992o, p987z3.AbstractC25712M
        /* JADX INFO: renamed from: f */
        public final AbstractC25712M.b mo3567f(int i10, AbstractC25712M.b bVar, boolean z10) {
            super.mo3567f(i10, bVar, z10);
            bVar.f88429f = true;
            return bVar;
        }

        @Override // p360R3.AbstractC4992o, p987z3.AbstractC25712M
        /* JADX INFO: renamed from: m */
        public final AbstractC25712M.d mo3571m(int i10, AbstractC25712M.d dVar, long j10) {
            super.mo3571m(i10, dVar, j10);
            dVar.f88464l = true;
            return dVar;
        }
    }

    /* JADX INFO: renamed from: R3.G$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC4999v.a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC1248f.a f16791a;

        /* JADX INFO: renamed from: b */
        public final C0085k f16792b;

        /* JADX INFO: renamed from: c */
        public final C9205d f16793c;

        /* JADX INFO: renamed from: d */
        public final C7034h f16794d;

        /* JADX INFO: renamed from: e */
        public final int f16795e;

        public b(InterfaceC1248f.a aVar, C8197k c8197k) {
            C0085k c0085k = new C0085k(c8197k);
            C9205d c9205d = new C9205d();
            C7034h c7034h = new C7034h(-1);
            this.f16791a = aVar;
            this.f16792b = c0085k;
            this.f16793c = c9205d;
            this.f16794d = c7034h;
            this.f16795e = 1048576;
        }

        @Override // p360R3.InterfaceC4999v.a
        /* JADX INFO: renamed from: b */
        public final InterfaceC4999v mo7224b(C25744w c25744w) {
            c25744w.f88926b.getClass();
            InterfaceC9212k interfaceC9212k = this.f16793c.get(c25744w);
            C7034h c7034h = this.f16794d;
            return new C4963G(c25744w, this.f16791a, this.f16792b, interfaceC9212k, c7034h, this.f16795e, null);
        }
    }

    public C4963G(C25744w c25744w, InterfaceC1248f.a aVar, C0085k c0085k, InterfaceC9212k interfaceC9212k, InterfaceC7035i interfaceC7035i, int i10, C25739r c25739r) {
        this.f16790t = c25744w;
        this.f16778h = aVar;
        this.f16779i = c0085k;
        this.f16780j = interfaceC9212k;
        this.f16781k = interfaceC7035i;
        this.f16782l = i10;
        this.f16783m = c25739r;
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: b */
    public final synchronized C25744w mo7198b() {
        return this.f16790t;
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: g */
    public final boolean mo7199g(C25744w c25744w) {
        C25744w.g gVar = mo7198b().f88926b;
        gVar.getClass();
        C25744w.g gVar2 = c25744w.f88926b;
        return gVar2 != null && gVar2.f89022a.equals(gVar.f89022a) && gVar2.f89029h == gVar.f89029h && Objects.equals(gVar2.f89027f, gVar.f89027f);
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: h */
    public final InterfaceC4998u mo7200h(InterfaceC4999v.b bVar, InterfaceC7028b interfaceC7028b, long j10) {
        InterfaceC1248f interfaceC1248fCreateDataSource = this.f16778h.createDataSource();
        InterfaceC1241C interfaceC1241C = this.f16789s;
        if (interfaceC1241C != null) {
            interfaceC1248fCreateDataSource.mo2165a(interfaceC1241C);
        }
        C25744w.g gVar = mo7198b().f88926b;
        gVar.getClass();
        this.f16917g.getClass();
        C4980c c4980c = new C4980c((InterfaceC8204r) this.f16779i.f307a);
        InterfaceC9211j.a aVar = new InterfaceC9211j.a(this.f16914d.f32419c, 0, bVar);
        InterfaceC5003z.a aVar2 = new InterfaceC5003z.a(this.f16913c.f17057c, 0, bVar);
        long jM969N = C0519d0.m969N(gVar.f89029h);
        return new C4962F(gVar.f89022a, interfaceC1248fCreateDataSource, c4980c, this.f16780j, aVar, this.f16781k, aVar2, this, interfaceC7028b, gVar.f89027f, this.f16782l, this.f16783m, jM969N, null);
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: i */
    public final synchronized void mo7201i(C25744w c25744w) {
        this.f16790t = c25744w;
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: j */
    public final void mo7202j(InterfaceC4998u interfaceC4998u) {
        C4962F c4962f = (C4962F) interfaceC4998u;
        if (c4962f.f16722a0) {
            for (C4965I c4965i : c4962f.f16718X) {
                c4965i.m7235j();
                InterfaceC9207f interfaceC9207f = c4965i.f16823h;
                if (interfaceC9207f != null) {
                    interfaceC9207f.mo12962d(c4965i.f16820e);
                    c4965i.f16823h = null;
                    c4965i.f16822g = null;
                }
            }
        }
        c4962f.f16753y.m9538c(c4962f);
        c4962f.f16714T.removeCallbacksAndMessages(null);
        c4962f.f16715U = null;
        c4962f.f16751t0 = true;
    }

    @Override // p360R3.AbstractC4978a
    /* JADX INFO: renamed from: r */
    public final void mo7203r(InterfaceC1241C interfaceC1241C) {
        this.f16789s = interfaceC1241C;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        C2478R0 c2478r0 = this.f16917g;
        c2478r0.getClass();
        InterfaceC9212k interfaceC9212k = this.f16780j;
        interfaceC9212k.mo12977d(looperMyLooper, c2478r0);
        interfaceC9212k.prepare();
        m7222u();
    }

    @Override // p360R3.AbstractC4978a
    /* JADX INFO: renamed from: t */
    public final void mo7204t() {
        this.f16780j.release();
    }

    /* JADX INFO: renamed from: u */
    public final void m7222u() {
        AbstractC25712M c4969m = new C4969M(this.f16785o, this.f16786p, this.f16787q, mo7198b());
        if (this.f16784n) {
            c4969m = new a(c4969m);
        }
        m7275s(c4969m);
    }

    /* JADX INFO: renamed from: v */
    public final void m7223v(long j10, InterfaceC8176F interfaceC8176F, boolean z10) {
        if (this.f16788r && interfaceC8176F.mo10696a()) {
            return;
        }
        this.f16788r = !interfaceC8176F.mo10696a();
        if (j10 == C16311C.TIME_UNSET) {
            j10 = this.f16785o;
        }
        boolean zIsSeekable = interfaceC8176F.isSeekable();
        if (!this.f16784n && this.f16785o == j10 && this.f16786p == zIsSeekable && this.f16787q == z10) {
            return;
        }
        this.f16785o = j10;
        this.f16786p = zIsSeekable;
        this.f16787q = z10;
        this.f16784n = false;
        m7222u();
    }

    @Override // p360R3.InterfaceC4999v
    public final void maybeThrowSourceInfoRefreshError() {
    }
}
