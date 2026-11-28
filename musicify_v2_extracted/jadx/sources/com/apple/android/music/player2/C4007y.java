package com.apple.android.music.player2;

import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2100x0;
import S.O0;
import S.Y0;
import Sb.C2234l4;
import U.InterfaceC2404d;
import V0.C2558y;
import androidx.lifecycle.InterfaceC2919q;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.List;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p312p1.C5675o0;
import p446w0.R1;
import p446w0.S5;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: renamed from: com.apple.android.music.player2.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4007y implements p308oi.r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<MediaPlayerTrackInfo> f47488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<EnumC3996m, Integer, Unit> f47489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ EnumC3996m f47490c;

    /* JADX WARN: Multi-variable type inference failed */
    public C4007y(List<MediaPlayerTrackInfo> list, p308oi.p<? super EnumC3996m, ? super Integer, Unit> pVar, EnumC3996m enumC3996m) {
        this.f47488a = list;
        this.f47489b = pVar;
        this.f47490c = enumC3996m;
    }

    @Override // p308oi.r
    public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
        InterfaceC2404d items = interfaceC2404d;
        int iIntValue = num.intValue();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue2 = num2.intValue();
        kotlin.jvm.internal.l.g(items, "$this$items");
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
        }
        if ((iIntValue2 & BR.footerAction) == 144 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            androidx.lifecycle.g0 g0VarA = p393t3.a.a(interfaceC6988n2);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            FullScreenVideoViewModel fullScreenVideoViewModel = (FullScreenVideoViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(FullScreenVideoViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, interfaceC6988n2);
            MediaPlayerTrackInfo mediaPlayerTrackInfo = this.f47488a.get(iIntValue);
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarF = C2062f1.f(C2062f1.e(aVar, 1.0f), com.apple.android.music.ui.modal.H.f50681b);
            interfaceC6988n2.P(1597710882);
            p308oi.p<EnumC3996m, Integer, Unit> pVar = this.f47489b;
            boolean zO = interfaceC6988n2.O(pVar);
            EnumC3996m enumC3996m = this.f47490c;
            boolean zO2 = zO | interfaceC6988n2.O(enumC3996m) | interfaceC6988n2.C(mediaPlayerTrackInfo);
            Object objA = interfaceC6988n2.A();
            if (zO2 || objA == InterfaceC6988n.a.f86081a) {
                objA = new C4006x(pVar, enumC3996m, mediaPlayerTrackInfo, 0);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            O0.i iVarC = K.U.c(iVarF, false, null, null, (p308oi.a) objA, 15);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14349k, interfaceC6988n2, 54);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC2 = O0.h.c(iVarC, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            float fY1 = ((O1.c) interfaceC6988n2.y(C5675o0.f67966h)).y1();
            String displayName = mediaPlayerTrackInfo.getDisplayName();
            interfaceC6988n2.P(728121670);
            if (displayName == null) {
                displayName = O1.q.s(interfaceC6988n2, R.string.video_player_unknown_track_name);
            }
            interfaceC6988n2.J();
            O0.i iVarJ = O0.j(C2062f1.f(aVar, com.apple.android.music.ui.modal.H.f50686g * fY1), 0.0f, 0.0f, ((p036bc.l) interfaceC6988n2.y(Rb.n.f17008c)).f35822g, 0.0f, 11);
            p025b1.d dVarB = p411u1.f.b(R.drawable.ic_actionsheet_check, interfaceC6988n2, 54);
            interfaceC6988n2.P(728136495);
            long j10 = mediaPlayerTrackInfo.equals(fullScreenVideoViewModel.getSelectedSubtitleTrack()) ? ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35667z : C2558y.f23310h;
            interfaceC6988n2.J();
            R1.c(dVarB, displayName, iVarJ, j10, interfaceC6988n2, 0, 0);
            String str = displayName;
            boolean z10 = mediaPlayerTrackInfo.getType() == 3;
            boolean zR = ExtensionsKt.r(mediaPlayerTrackInfo);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            S5.b(str, O0.j(new C2100x0(1.0f, false), 0.0f, 0.0f, (z10 || zR) ? C4001s.f47459a : 0, 0.0f, 11), ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).l.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131064);
            InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
            if (z10) {
                interfaceC6988n3.P(1098483091);
                C2234l4.a(null, 0L, null, 0.0f, null, interfaceC6988n3, 0);
                interfaceC6988n3 = interfaceC6988n3;
                interfaceC6988n3.J();
            } else if (zR) {
                interfaceC6988n3.P(1098553895);
                C2234l4.c(null, 0L, null, 0.0f, null, interfaceC6988n3, 0);
                interfaceC6988n3 = interfaceC6988n3;
                interfaceC6988n3.J();
            } else {
                interfaceC6988n3.P(1098617321);
                interfaceC6988n3.J();
            }
            interfaceC6988n3.u();
        }
        return Unit.f62964a;
    }
}
