package p831qc;

import ai.C8537n;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.MediaPlaybackService;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.C20618O;
import p089E1.C0984s;
import p134G4.C1516L;
import p151H0.C1853i;
import p196J4.C2739l4;
import p437V.C6928b0;
import p480X2.C7595F;
import p480X2.C7603f;
import p480X2.C7607j;
import p480X2.InterfaceC7616s;
import p487Xa.C7771t;
import p500Y2.InterfaceC7896a;
import p520Z2.C8063H;
import p542a3.C8405r;
import p632f3.AbstractC18383a;
import p651g3.C18637B;
import p651g3.C18639D;
import p651g3.C18641a;
import p651g3.C18646f;
import p651g3.InterfaceC18666z;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: qc.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C22793q implements InterfaceC21238q<InterfaceC18666z, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20618O.c f75960a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f75961b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f75962c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f75963d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f75964e;

    /* JADX INFO: renamed from: qc.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f75965a;

        static {
            int[] iArr = new int[C20618O.c.values().length];
            try {
                iArr[C20618O.c.SEEKABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C20618O.c.LIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C20618O.c.DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f75965a = iArr;
        }
    }

    public C22793q(C20618O.c cVar, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f75960a = cVar;
        this.f75961b = z10;
        this.f75962c = z11;
        this.f75963d = z12;
        this.f75964e = z13;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC18666z interfaceC18666z, InterfaceC25604n interfaceC25604n, Integer num) {
        int i10;
        InterfaceC7896a c8405r;
        int i11;
        int i12;
        InterfaceC7896a c8405r2;
        InterfaceC18666z Row = interfaceC18666z;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(Row, "$this$Row");
        Context context = (Context) interfaceC25604n2.mo31835y(C7607j.f25862b);
        float f10 = C22795s.f75974i;
        C7603f c7603f = new C7603f(new C7595F(((AbstractC18383a) interfaceC25604n2.mo31835y(C7607j.f25865e)).f59389e));
        InterfaceC7616s.a aVar = InterfaceC7616s.a.f25880a;
        C18639D.m24776a(Row.mo24767a(aVar), interfaceC25604n2, 0);
        int[] iArr = a.f75965a;
        C20618O.c cVar = this.f75960a;
        int i13 = iArr[cVar.ordinal()];
        boolean z10 = this.f75961b;
        if (i13 != 1) {
            i10 = R.drawable.ic_nowplaying_mp_rewind_inactive_widget;
            if (i13 != 2) {
                if (i13 != 3) {
                    throw new C8537n();
                }
                if (z10) {
                    i10 = R.drawable.ic_nowplaying_mp_rewind_widget;
                }
            }
        } else {
            i10 = R.drawable.ic_nowplaying_mp_rewind30_widget;
        }
        boolean z11 = this.f75962c;
        boolean z12 = z11 && (cVar == C20618O.c.SEEKABLE || (cVar == C20618O.c.DEFAULT && z10));
        float f11 = f10 / 2;
        InterfaceC7616s interfaceC7616sM10616a = C8063H.m10616a(C18637B.m24772e(aVar, f10), f11);
        interfaceC25604n2.mo31810P(1456760530);
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (!z12) {
            z11 = z11;
            c8405r = null;
        } else if (cVar == C20618O.c.SEEKABLE) {
            interfaceC25604n2.mo31810P(1456763413);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (objMo31795A == c26305a) {
                objMo31795A = new C6928b0(5);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            c8405r = C0984s.m1701c((InterfaceC21222a) objMo31795A, interfaceC25604n2);
        } else {
            z11 = z11;
            C20618O.f66915a.getClass();
            C19981l.m26525g(context, "context");
            Intent data = C2739l4.m4494a(context, C2739l4.m4496c(7), null, null, MediaPlaybackService.class).setData(Uri.parse("widget://playback/skip-previous"));
            C19981l.m26524f(data, "setData(...)");
            c8405r = new C8405r(data);
        }
        interfaceC25604n2.mo31804J();
        if (c8405r != null) {
            interfaceC7616sM10616a = C1516L.m2613b(interfaceC7616sM10616a, c8405r);
        }
        C18641a c18641a = C18641a.f60104f;
        C18646f.m24781a(interfaceC7616sM10616a, c18641a, C1853i.m3073c(-41756942, true, new C22790n(i10, context, c7603f), interfaceC25604n2), interfaceC25604n2, C13449BR.showDescription, 0);
        C18639D.m24776a(Row.mo24767a(aVar), interfaceC25604n2, 0);
        C18639D.m24776a(Row.mo24767a(aVar), interfaceC25604n2, 0);
        C20618O.c cVar2 = C20618O.c.LIVE;
        boolean z13 = this.f75963d;
        if (cVar == cVar2 && z13) {
            i11 = R.drawable.ic_nowplaying_mp_stop_widget;
        } else {
            i11 = z13 ? R.drawable.ic_nowplaying_mp_pause_widget : R.drawable.ic_nowplaying_mp_play_widget;
        }
        InterfaceC7616s interfaceC7616sM10616a2 = C8063H.m10616a(C18637B.m24772e(aVar, f10), f11);
        if (z11) {
            C20618O.f66915a.getClass();
            C19981l.m26525g(context, "context");
            Intent data2 = C2739l4.m4494a(context, C2739l4.m4496c(1), null, null, MediaPlaybackService.class).setData(Uri.parse("widget://playback/play-pause"));
            C19981l.m26524f(data2, "setData(...)");
            interfaceC7616sM10616a2 = C1516L.m2613b(interfaceC7616sM10616a2, new C8405r(data2));
        }
        C18646f.m24781a(interfaceC7616sM10616a2, c18641a, C1853i.m3073c(1894974683, true, new C22791o(i11, context, z13, c7603f), interfaceC25604n2), interfaceC25604n2, C13449BR.showDescription, 0);
        C18639D.m24776a(Row.mo24767a(aVar), interfaceC25604n2, 0);
        C18639D.m24776a(Row.mo24767a(aVar), interfaceC25604n2, 0);
        int i14 = iArr[cVar.ordinal()];
        boolean z14 = this.f75964e;
        if (i14 != 1) {
            i12 = R.drawable.ic_nowplaying_mp_fforward_inactive_widget;
            if (i14 != 2) {
                if (i14 != 3) {
                    throw new C8537n();
                }
                if (z14) {
                    i12 = R.drawable.ic_nowplaying_mp_fforward_widget;
                }
            }
        } else {
            i12 = R.drawable.ic_nowplaying_mp_fforward30_widget;
        }
        boolean z15 = z11 && (cVar == C20618O.c.SEEKABLE || (cVar == C20618O.c.DEFAULT && z14));
        InterfaceC7616s interfaceC7616sM10616a3 = C8063H.m10616a(C18637B.m24772e(aVar, f10), f11);
        interfaceC25604n2.mo31810P(1456851466);
        if (!z15) {
            c8405r2 = null;
        } else if (cVar == C20618O.c.SEEKABLE) {
            interfaceC25604n2.mo31810P(1456854353);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C7771t(1);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            c8405r2 = C0984s.m1701c((InterfaceC21222a) objMo31795A2, interfaceC25604n2);
        } else {
            C20618O.f66915a.getClass();
            C19981l.m26525g(context, "context");
            Intent data3 = C2739l4.m4494a(context, C2739l4.m4496c(9), null, null, MediaPlaybackService.class).setData(Uri.parse("widget://playback/skip-next"));
            C19981l.m26524f(data3, "setData(...)");
            c8405r2 = new C8405r(data3);
        }
        interfaceC25604n2.mo31804J();
        if (c8405r2 != null) {
            interfaceC7616sM10616a3 = C1516L.m2613b(interfaceC7616sM10616a3, c8405r2);
        }
        C18646f.m24781a(interfaceC7616sM10616a3, c18641a, C1853i.m3073c(-688714246, true, new C22792p(i12, context, c7603f), interfaceC25604n2), interfaceC25604n2, C13449BR.showDescription, 0);
        C18639D.m24776a(Row.mo24767a(aVar), interfaceC25604n2, 0);
        return Unit.f64582a;
    }
}
