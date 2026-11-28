package p341qc;

import E1.C1059s;
import G4.L;
import H0.i;
import J4.l4;
import V.b0;
import X2.C2704f;
import X2.F;
import X2.j;
import X2.s;
import Xa.t;
import Z2.H;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.MediaPlaybackService;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p005a3.r;
import p020ai.n;
import p135g3.B;
import p135g3.C4987a;
import p135g3.D;
import p135g3.f;
import p135g3.z;
import p263mc.O;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements p308oi.q<z, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O.c f74249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f74250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f74251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f74252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f74253e;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f74254a;

        static {
            int[] iArr = new int[O.c.values().length];
            try {
                iArr[O.c.SEEKABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[O.c.LIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[O.c.DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f74254a = iArr;
        }
    }

    public q(O.c cVar, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f74249a = cVar;
        this.f74250b = z10;
        this.f74251c = z11;
        this.f74252d = z12;
        this.f74253e = z13;
    }

    @Override // p308oi.q
    public final Unit invoke(z zVar, InterfaceC6988n interfaceC6988n, Integer num) {
        int i10;
        Y2.a rVar;
        int i11;
        int i12;
        Y2.a rVar2;
        z Row = zVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Row, "$this$Row");
        Context context = (Context) interfaceC6988n2.y(j.f25517b);
        float f10 = s.f74263i;
        C2704f c2704f = new C2704f(new F(((p114f3.a) interfaceC6988n2.y(j.f25520e)).f57849e));
        s.a aVar = s.a.f25535a;
        D.a(Row.a(aVar), interfaceC6988n2, 0);
        int[] iArr = a.f74254a;
        O.c cVar = this.f74249a;
        int i13 = iArr[cVar.ordinal()];
        boolean z10 = this.f74250b;
        if (i13 != 1) {
            i10 = R.drawable.ic_nowplaying_mp_rewind_inactive_widget;
            if (i13 != 2) {
                if (i13 != 3) {
                    throw new n();
                }
                if (z10) {
                    i10 = R.drawable.ic_nowplaying_mp_rewind_widget;
                }
            }
        } else {
            i10 = R.drawable.ic_nowplaying_mp_rewind30_widget;
        }
        boolean z11 = this.f74251c;
        boolean z12 = z11 && (cVar == O.c.SEEKABLE || (cVar == O.c.DEFAULT && z10));
        float f11 = f10 / 2;
        s sVarA = H.a(B.e(aVar, f10), f11);
        interfaceC6988n2.P(1456760530);
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (!z12) {
            z11 = z11;
            rVar = null;
        } else if (cVar == O.c.SEEKABLE) {
            interfaceC6988n2.P(1456763413);
            Object objA = interfaceC6988n2.A();
            if (objA == c0912a) {
                objA = new b0(5);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            rVar = C1059s.c((p308oi.a) objA, interfaceC6988n2);
        } else {
            z11 = z11;
            O.f65263a.getClass();
            l.g(context, "context");
            Intent data = l4.a(context, l4.c(7), null, null, MediaPlaybackService.class).setData(Uri.parse("widget://playback/skip-previous"));
            l.f(data, "setData(...)");
            rVar = new r(data);
        }
        interfaceC6988n2.J();
        if (rVar != null) {
            sVarA = L.b(sVarA, rVar);
        }
        C4987a c4987a = C4987a.f58549f;
        f.a(sVarA, c4987a, i.c(-41756942, true, new n(i10, context, c2704f), interfaceC6988n2), interfaceC6988n2, BR.showDescription, 0);
        D.a(Row.a(aVar), interfaceC6988n2, 0);
        D.a(Row.a(aVar), interfaceC6988n2, 0);
        O.c cVar2 = O.c.LIVE;
        boolean z13 = this.f74252d;
        if (cVar == cVar2 && z13) {
            i11 = R.drawable.ic_nowplaying_mp_stop_widget;
        } else {
            i11 = z13 ? R.drawable.ic_nowplaying_mp_pause_widget : R.drawable.ic_nowplaying_mp_play_widget;
        }
        s sVarA2 = H.a(B.e(aVar, f10), f11);
        if (z11) {
            O.f65263a.getClass();
            l.g(context, "context");
            Intent data2 = l4.a(context, l4.c(1), null, null, MediaPlaybackService.class).setData(Uri.parse("widget://playback/play-pause"));
            l.f(data2, "setData(...)");
            sVarA2 = L.b(sVarA2, new r(data2));
        }
        f.a(sVarA2, c4987a, i.c(1894974683, true, new o(i11, context, z13, c2704f), interfaceC6988n2), interfaceC6988n2, BR.showDescription, 0);
        D.a(Row.a(aVar), interfaceC6988n2, 0);
        D.a(Row.a(aVar), interfaceC6988n2, 0);
        int i14 = iArr[cVar.ordinal()];
        boolean z14 = this.f74253e;
        if (i14 != 1) {
            i12 = R.drawable.ic_nowplaying_mp_fforward_inactive_widget;
            if (i14 != 2) {
                if (i14 != 3) {
                    throw new n();
                }
                if (z14) {
                    i12 = R.drawable.ic_nowplaying_mp_fforward_widget;
                }
            }
        } else {
            i12 = R.drawable.ic_nowplaying_mp_fforward30_widget;
        }
        boolean z15 = z11 && (cVar == O.c.SEEKABLE || (cVar == O.c.DEFAULT && z14));
        s sVarA3 = H.a(B.e(aVar, f10), f11);
        interfaceC6988n2.P(1456851466);
        if (!z15) {
            rVar2 = null;
        } else if (cVar == O.c.SEEKABLE) {
            interfaceC6988n2.P(1456854353);
            Object objA2 = interfaceC6988n2.A();
            if (objA2 == c0912a) {
                objA2 = new t(1);
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            rVar2 = C1059s.c((p308oi.a) objA2, interfaceC6988n2);
        } else {
            O.f65263a.getClass();
            l.g(context, "context");
            Intent data3 = l4.a(context, l4.c(9), null, null, MediaPlaybackService.class).setData(Uri.parse("widget://playback/skip-next"));
            l.f(data3, "setData(...)");
            rVar2 = new r(data3);
        }
        interfaceC6988n2.J();
        if (rVar2 != null) {
            sVarA3 = L.b(sVarA3, rVar2);
        }
        f.a(sVarA3, c4987a, i.c(-688714246, true, new p(i12, context, c2704f), interfaceC6988n2), interfaceC6988n2, BR.showDescription, 0);
        D.a(Row.a(aVar), interfaceC6988n2, 0);
        return Unit.f62964a;
    }
}
