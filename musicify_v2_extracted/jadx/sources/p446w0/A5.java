package p446w0;

import H0.h;
import Q.k;
import S.T0;
import X2.u;
import com.apple.android.music.playback.BR;
import kotlin.jvm.internal.l;
import p213k0.c;
import p213k0.d;
import p213k0.e;
import p466x0.G0;
import p466x0.H0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A5 implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f77959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f77960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ J5.b f77961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f77962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f77963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f77964f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ T0 f77965g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C6510u5 f77966h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h f77967i;

    public A5(e eVar, d dVar, J5.b bVar, h hVar, boolean z10, k kVar, T0 t9, C6510u5 c6510u5, h hVar2) {
        this.f77959a = eVar;
        this.f77960b = dVar;
        this.f77961c = bVar;
        this.f77962d = hVar;
        this.f77963e = z10;
        this.f77964f = kVar;
        this.f77965g = t9;
        this.f77966h = c6510u5;
        this.f77967i = hVar2;
    }

    @Override // p213k0.c
    public final void a(h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-94654579);
        int i11 = (c6994qI.O(this) ? 32 : 16) | i10;
        if (c6994qI.s(i11 & 1, (i11 & 19) != 18)) {
            c6994q = c6994qI;
            G0.a(H0.Filled, this.f77959a.b().f61738c, hVar, this.f77961c, null, this.f77962d, null, null, null, null, l.c(this.f77960b, d.c.f61747b), this.f77963e, false, this.f77964f, this.f77965g, this.f77966h, this.f77967i, c6994q, BR.showMoreOptionsButton, 0);
        } else {
            c6994q = c6994qI;
            c6994q.I();
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new u(i10, 1, this, hVar);
        }
    }
}
