package Ba;

import H.C1154b0;
import H.InterfaceC1183q;
import O.D0;
import O.i1;
import V.C2510a;
import V.InterfaceC2523n;
import W.B0;
import W.C2640f0;
import X.C2677d;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController;
import com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment;
import com.apple.android.music.model.Song;
import com.apple.android.music.player.C3882a;
import com.apple.android.music.profiles2.ArtistFragment;
import com.apple.android.music.room.BaseMediaApiRoomFragment;
import gk.C5006d;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p233l0.C5305t;
import p506z0.D1;
import p506z0.InterfaceC6995q0;
import p506z0.InterfaceC7000t0;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class W implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1059b;

    public /* synthetic */ W(X.Z z10, i1.a aVar) {
        this.f1058a = 4;
        this.f1059b = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        V.H h3;
        boolean z10;
        float f10 = 0.0f;
        long j10 = 4294967295L;
        V.H h10 = null;
        Object obj2 = this.f1059b;
        switch (this.f1058a) {
            case 0:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.r(((Number) ((D1) obj2).getValue()).floatValue());
                return Unit.f62964a;
            case 1:
                Y5.b.AbstractC0289b.C0290b it = (Y5.b.AbstractC0289b.C0290b) obj;
                kotlin.jvm.internal.l.g(it, "it");
                ((InterfaceC7000t0) obj2).setValue(Boolean.TRUE);
                return Unit.f62964a;
            case 2:
                InterfaceC1183q AnimatedContent = (InterfaceC1183q) obj;
                kotlin.jvm.internal.l.g(AnimatedContent, "$this$AnimatedContent");
                return (C1154b0) obj2;
            case 3:
                float f11 = -((Float) obj).floatValue();
                V.Z z11 = (V.Z) obj2;
                if ((f11 >= 0.0f || z11.d()) && (f11 <= 0.0f || z11.c())) {
                    if (Math.abs(z11.f23086g) > 0.5f) {
                        R.d.c("entered drag with non-zero pending scroll");
                    }
                    float f12 = z11.f23086g + f11;
                    z11.f23086g = f12;
                    if (Math.abs(f12) > 0.5f) {
                        float f13 = z11.f23086g;
                        int iB = p347qi.a.b(f13);
                        V.H hP = ((V.H) z11.f23084e.getValue()).p(iB, !z11.f23081b);
                        if (hP == null || (h3 = z11.f23082c) == null) {
                            h10 = hP;
                        } else {
                            V.H hP2 = h3.p(iB, true);
                            if (hP2 != null) {
                                z11.f23082c = hP2;
                                h10 = hP;
                            }
                        }
                        V.W w = z11.f23094p;
                        C2510a c2510a = z11.f23080a;
                        if (h10 != null) {
                            z11.f(h10, z11.f23081b, true);
                            B0.b(z11.f23096r);
                            float f14 = f13 - z11.f23086g;
                            if (z11.f23088i) {
                                c2510a.getClass();
                                if (!h10.h().isEmpty()) {
                                    boolean z12 = f14 < 0.0f;
                                    int iB2 = C2510a.b(h10, z12);
                                    int iA = C2510a.a(h10, z12);
                                    if (iA >= 0 && iA < h10.k()) {
                                        int i10 = c2510a.f23106a;
                                        B0.c<C2640f0.b> cVar = c2510a.f23107b;
                                        if (iB2 == i10 || iB2 < 0) {
                                            j10 = 4294967295L;
                                        } else {
                                            if (c2510a.f23108c != z12) {
                                                C2640f0.b[] bVarArr = cVar.f755a;
                                                int i11 = cVar.f757c;
                                                for (int i12 = 0; i12 < i11; i12++) {
                                                    bVarArr[i12].cancel();
                                                }
                                            }
                                            c2510a.f23108c = z12;
                                            c2510a.f23106a = iB2;
                                            cVar.o();
                                            cVar.g(cVar.f757c, w.a(iB2));
                                        }
                                        if (z12) {
                                            InterfaceC2523n interfaceC2523n = (InterfaceC2523n) p042bi.v.l0(h10.h());
                                            if (((Ji.e.f(interfaceC2523n, h10.a()) + ((int) (h10.a() == D0.Vertical ? interfaceC2523n.a() & j10 : interfaceC2523n.a() >> 32))) + h10.l()) - h10.i() < (-f14)) {
                                                C2640f0.b[] bVarArr2 = cVar.f755a;
                                                int i13 = cVar.f757c;
                                                for (int i14 = 0; i14 < i13; i14++) {
                                                    bVarArr2[i14].c();
                                                }
                                            }
                                        } else if (h10.m() - Ji.e.f((InterfaceC2523n) p042bi.v.b0(h10.h()), h10.a()) < f14) {
                                            C2640f0.b[] bVarArr3 = cVar.f755a;
                                            int i15 = cVar.f757c;
                                            for (int i16 = 0; i16 < i15; i16++) {
                                                bVarArr3[i16].c();
                                            }
                                        }
                                    }
                                }
                                c2510a.f23110e = f14;
                            }
                        } else {
                            p291o1.E e10 = z11.f23089j;
                            if (e10 != null) {
                                e10.f();
                            }
                            float f15 = f13 - z11.f23086g;
                            V.E eI = z11.i();
                            if (z11.f23088i) {
                                c2510a.getClass();
                                if (!eI.h().isEmpty()) {
                                    boolean z13 = f15 < 0.0f;
                                    int iB3 = C2510a.b(eI, z13);
                                    int iA2 = C2510a.a(eI, z13);
                                    if (iA2 >= 0 && iA2 < eI.k()) {
                                        int i17 = c2510a.f23106a;
                                        B0.c<C2640f0.b> cVar2 = c2510a.f23107b;
                                        if (iB3 != i17 && iB3 >= 0) {
                                            if (c2510a.f23108c != z13) {
                                                C2640f0.b[] bVarArr4 = cVar2.f755a;
                                                int i18 = cVar2.f757c;
                                                for (int i19 = 0; i19 < i18; i19++) {
                                                    bVarArr4[i19].cancel();
                                                }
                                            }
                                            c2510a.f23108c = z13;
                                            c2510a.f23106a = iB3;
                                            cVar2.o();
                                            cVar2.g(cVar2.f757c, w.a(iB3));
                                        }
                                        if (z13) {
                                            InterfaceC2523n interfaceC2523n2 = (InterfaceC2523n) p042bi.v.l0(eI.h());
                                            if (((Ji.e.f(interfaceC2523n2, eI.a()) + ((int) (eI.a() == D0.Vertical ? interfaceC2523n2.a() & 4294967295L : interfaceC2523n2.a() >> 32))) + eI.l()) - eI.i() < (-f15)) {
                                                C2640f0.b[] bVarArr5 = cVar2.f755a;
                                                int i20 = cVar2.f757c;
                                                for (int i21 = 0; i21 < i20; i21++) {
                                                    bVarArr5[i21].c();
                                                }
                                            }
                                        } else if (eI.m() - Ji.e.f((InterfaceC2523n) p042bi.v.b0(eI.h()), eI.a()) < f15) {
                                            C2640f0.b[] bVarArr6 = cVar2.f755a;
                                            int i22 = cVar2.f757c;
                                            for (int i23 = 0; i23 < i22; i23++) {
                                                bVarArr6[i23].c();
                                            }
                                        }
                                    }
                                }
                                c2510a.f23110e = f15;
                            }
                        }
                    }
                    if (Math.abs(z11.f23086g) > 0.5f) {
                        f11 -= z11.f23086g;
                        z11.f23086g = 0.0f;
                    }
                    f10 = f11;
                }
                return Float.valueOf(-f10);
            case 4:
                float fFloatValue = ((Float) obj).floatValue();
                X.Z z14 = (X.Z) obj2;
                int iQ = z14.f25274b.q();
                C2677d c2677d = z14.f25274b;
                c2677d.f25249s.f(c2677d.k(c2677d.l() + p347qi.a.b(iQ != 0 ? fFloatValue / c2677d.q() : 0.0f)));
                return Unit.f62964a;
            case 5:
                List list = (List) obj;
                if (list != null) {
                    HashMap<String, String> map = SelectPlaylistFragment.f38999x;
                    list.size();
                }
                SelectPlaylistFragment selectPlaylistFragment = (SelectPlaylistFragment) obj2;
                SelectPlaylistPageController selectPlaylistPageController = selectPlaylistFragment.f39001b;
                if (selectPlaylistPageController != null) {
                    selectPlaylistPageController.setData(null, null, list, selectPlaylistFragment.s1().getLibraryUserPlaylistWithAddToPlaylistItem().getValue());
                }
                return Unit.f62964a;
            case 6:
                Throwable th2 = (Throwable) obj;
                if (th2 != null) {
                    th2.toString();
                } else {
                    ((Song) obj2).getTitle();
                }
                return Unit.f62964a;
            case 7:
                C3882a c3882a = (C3882a) obj;
                U u9 = ((BaseMediaApiRoomFragment) obj2).f48555c;
                ya.l lVar = u9 instanceof ya.l ? (ya.l) u9 : null;
                if (lVar != null) {
                    kotlin.jvm.internal.l.d(c3882a);
                    lVar.setPlaybackState(c3882a);
                }
                return Unit.f62964a;
            case 8:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p447w1.H.h((String) obj2, semantics);
                return Unit.f62964a;
            case 9:
                gk.l it2 = (gk.l) obj;
                kotlin.jvm.internal.l.g(it2, "it");
                gk.l lVar2 = (gk.l) ((Map.Entry) obj2).getValue();
                C5006d c5006d = lVar2 instanceof C5006d ? (C5006d) lVar2 : null;
                if (c5006d == null) {
                    return null;
                }
                List<gk.l> list2 = c5006d.f58903a;
                if (list2.isEmpty()) {
                    z10 = false;
                } else {
                    Iterator<gk.l> it3 = list2.iterator();
                    while (it3.hasNext()) {
                        String strA = p097e7.e.a(it3.next());
                        if (strA != null) {
                            String accountClientIdentifier = p097e7.a.f57123b.getAccountClientIdentifier();
                            kotlin.jvm.internal.l.f(accountClientIdentifier, "getAccountClientIdentifier(...)");
                            if (strA.compareTo(accountClientIdentifier) == 0) {
                                z10 = true;
                            }
                        }
                    }
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case 10:
                p252m1.A it4 = (p252m1.A) obj;
                kotlin.jvm.internal.l.g(it4, "it");
                ((InterfaceC6995q0) obj2).o((int) (it4.a() & 4294967295L));
                return Unit.f62964a;
            case 11:
                C5305t c5305t = (C5305t) obj2;
                C5305t.u2(c5305t.f63370U, ((C7015c) obj).f86347b, c5305t.f63371V);
                return Boolean.TRUE;
            case 12:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i24 = ArtistFragment.f47871f;
                ((ArtistFragment) obj2).setToolbarCollapseViewVisible(zBooleanValue);
                return Unit.f62964a;
            default:
                Context context = (Context) obj;
                kotlin.jvm.internal.l.g(context, "context");
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.appwidget_pins_action_icon, (ViewGroup) null);
                ((ImageView) viewInflate.findViewById(R.id.appwidget_pins_action_icon)).setImageResource(((p383sc.k) obj2).f75621f.intValue());
                return viewInflate;
        }
    }

    public /* synthetic */ W(Object obj, int i10) {
        this.f1058a = i10;
        this.f1059b = obj;
    }

    public /* synthetic */ W(Object obj, int i10, Object obj2) {
        this.f1058a = i10;
        this.f1059b = obj2;
    }
}
