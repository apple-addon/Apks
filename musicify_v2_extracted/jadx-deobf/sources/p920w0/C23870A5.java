package p920w0;

import com.apple.android.music.playback.C13449BR;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p335Q.InterfaceC4709k;
import p377S.C5559T0;
import p480X2.C7618u;
import p723k0.C19635e;
import p723k0.InterfaceC19633c;
import p723k0.InterfaceC19634d;
import p941x0.C24777G0;
import p941x0.EnumC24779H0;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.A5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23870A5 implements InterfaceC19633c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19635e f79725a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC19634d f79726b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC23933J5.b f79727c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1852h f79728d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f79729e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC4709k f79730f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C5559T0 f79731g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C24206u5 f79732h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C1852h f79733i;

    public C23870A5(C19635e c19635e, InterfaceC19634d interfaceC19634d, AbstractC23933J5.b bVar, C1852h c1852h, boolean z10, InterfaceC4709k interfaceC4709k, C5559T0 c5559t0, C24206u5 c24206u5, C1852h c1852h2) {
        this.f79725a = c19635e;
        this.f79726b = interfaceC19634d;
        this.f79727c = bVar;
        this.f79728d = c1852h;
        this.f79729e = z10;
        this.f79730f = interfaceC4709k;
        this.f79731g = c5559t0;
        this.f79732h = c24206u5;
        this.f79733i = c1852h2;
    }

    @Override // p723k0.InterfaceC19633c
    /* JADX INFO: renamed from: a */
    public final void mo13977a(C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-94654579);
        int i11 = (c25613qMo31819i.mo31809O(this) ? 32 : 16) | i10;
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 19) != 18)) {
            c25613q = c25613qMo31819i;
            C24777G0.m30850a(EnumC24779H0.Filled, this.f79725a.m26202b().f63340c, c1852h, this.f79727c, null, this.f79728d, null, null, null, null, C19981l.m26521c(this.f79726b, InterfaceC19634d.c.f63349b), this.f79729e, false, this.f79730f, this.f79731g, this.f79732h, this.f79733i, c25613q, C13449BR.showMoreOptionsButton, 0);
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C7618u(i10, 1, this, c1852h);
        }
    }
}
