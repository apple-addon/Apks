package p032Ba;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController;
import com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment;
import com.apple.android.music.model.Song;
import com.apple.android.music.player.C13641a;
import com.apple.android.music.profiles2.ArtistFragment;
import com.apple.android.music.room.BaseMediaApiRoomFragment;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p150H.C1791b0;
import p150H.InterfaceC1825q;
import p210Ji.C2933e;
import p293O.C4220i1;
import p293O.EnumC4150D0;
import p356R.C4907d;
import p437V.C6907H;
import p437V.C6921W;
import p437V.C6924Z;
import p437V.C6925a;
import p437V.InterfaceC6904E;
import p437V.InterfaceC6942n;
import p438V0.InterfaceC6967M;
import p457W.C7279B0;
import p457W.C7325f0;
import p477X.C7537Z;
import p477X.C7541d;
import p503Y5.C7919b;
import p617e7.C18245a;
import p617e7.C18249e;
import p660gk.AbstractC18817l;
import p660gk.C18809d;
import p740l0.C20101t;
import p757m1.InterfaceC20458A;
import p786o1.C20956E;
import p803oi.InterfaceC21233l;
import p837qi.C22829a;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import p973ya.InterfaceC25360l;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25614q0;
import p984z0.InterfaceC25623t0;
import p985z1.C25672c;
import sc.C23170k;

/* JADX INFO: renamed from: Ba.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0299W implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1040a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1041b;

    public /* synthetic */ C0299W(C7537Z c7537z, C4220i1.a aVar) {
        this.f1040a = 4;
        this.f1041b = c7537z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C6907H c6907h;
        boolean z10;
        float f10 = 0.0f;
        long j10 = 4294967295L;
        C6907H c6907h2 = null;
        Object obj2 = this.f1041b;
        switch (this.f1040a) {
            case 0:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9354r(((Number) ((InterfaceC25516D1) obj2).getValue()).floatValue());
                return Unit.f64582a;
            case 1:
                C7919b.b.C26068b it = (C7919b.b.C26068b) obj;
                C19981l.m26525g(it, "it");
                ((InterfaceC25623t0) obj2).setValue(Boolean.TRUE);
                return Unit.f64582a;
            case 2:
                InterfaceC1825q AnimatedContent = (InterfaceC1825q) obj;
                C19981l.m26525g(AnimatedContent, "$this$AnimatedContent");
                return (C1791b0) obj2;
            case 3:
                float f11 = -((Float) obj).floatValue();
                C6924Z c6924z = (C6924Z) obj2;
                if ((f11 >= 0.0f || c6924z.mo4866d()) && (f11 <= 0.0f || c6924z.mo4865c())) {
                    if (Math.abs(c6924z.f23382g) > 0.5f) {
                        C4907d.m7141c("entered drag with non-zero pending scroll");
                    }
                    float f12 = c6924z.f23382g + f11;
                    c6924z.f23382g = f12;
                    if (Math.abs(f12) > 0.5f) {
                        float f13 = c6924z.f23382g;
                        int iM29134b = C22829a.m29134b(f13);
                        C6907H c6907hM9290p = ((C6907H) c6924z.f23380e.getValue()).m9290p(iM29134b, !c6924z.f23377b);
                        if (c6907hM9290p == null || (c6907h = c6924z.f23378c) == null) {
                            c6907h2 = c6907hM9290p;
                        } else {
                            C6907H c6907hM9290p2 = c6907h.m9290p(iM29134b, true);
                            if (c6907hM9290p2 != null) {
                                c6924z.f23378c = c6907hM9290p2;
                                c6907h2 = c6907hM9290p;
                            }
                        }
                        C6921W c6921w = c6924z.f23391p;
                        C6925a c6925a = c6924z.f23376a;
                        if (c6907h2 != null) {
                            c6924z.m9315f(c6907h2, c6924z.f23377b, true);
                            C7279B0.m9740b(c6924z.f23393r);
                            float f14 = f13 - c6924z.f23382g;
                            if (c6924z.f23384i) {
                                c6925a.getClass();
                                if (!c6907h2.mo9285h().isEmpty()) {
                                    boolean z11 = f14 < 0.0f;
                                    int iM9321b = C6925a.m9321b(c6907h2, z11);
                                    int iM9320a = C6925a.m9320a(c6907h2, z11);
                                    if (iM9320a >= 0 && iM9320a < c6907h2.mo9287k()) {
                                        int i10 = c6925a.f23403a;
                                        C0212c<C7325f0.b> c0212c = c6925a.f23404b;
                                        if (iM9321b == i10 || iM9321b < 0) {
                                            j10 = 4294967295L;
                                        } else {
                                            if (c6925a.f23405c != z11) {
                                                C7325f0.b[] bVarArr = c0212c.f732a;
                                                int i11 = c0212c.f734c;
                                                for (int i12 = 0; i12 < i11; i12++) {
                                                    bVarArr[i12].cancel();
                                                }
                                            }
                                            c6925a.f23405c = z11;
                                            c6925a.f23403a = iM9321b;
                                            c0212c.m408o();
                                            c0212c.m405g(c0212c.f734c, c6921w.m9314a(iM9321b));
                                        }
                                        if (z11) {
                                            InterfaceC6942n interfaceC6942n = (InterfaceC6942n) C10083v.m14456l0(c6907h2.mo9285h());
                                            if (((C2933e.m4760f(interfaceC6942n, c6907h2.mo9280a()) + ((int) (c6907h2.mo9280a() == EnumC4150D0.Vertical ? interfaceC6942n.mo9291a() & j10 : interfaceC6942n.mo9291a() >> 32))) + c6907h2.mo9288l()) - c6907h2.mo9286i() < (-f14)) {
                                                C7325f0.b[] bVarArr2 = c0212c.f732a;
                                                int i13 = c0212c.f734c;
                                                for (int i14 = 0; i14 < i13; i14++) {
                                                    bVarArr2[i14].mo9743c();
                                                }
                                            }
                                        } else if (c6907h2.mo9289m() - C2933e.m4760f((InterfaceC6942n) C10083v.m14446b0(c6907h2.mo9285h()), c6907h2.mo9280a()) < f14) {
                                            C7325f0.b[] bVarArr3 = c0212c.f732a;
                                            int i15 = c0212c.f734c;
                                            for (int i16 = 0; i16 < i15; i16++) {
                                                bVarArr3[i16].mo9743c();
                                            }
                                        }
                                    }
                                }
                                c6925a.f23407e = f14;
                            }
                        } else {
                            C20956E c20956e = c6924z.f23385j;
                            if (c20956e != null) {
                                c20956e.mo27009f();
                            }
                            float f15 = f13 - c6924z.f23382g;
                            InterfaceC6904E interfaceC6904EM9318i = c6924z.m9318i();
                            if (c6924z.f23384i) {
                                c6925a.getClass();
                                if (!interfaceC6904EM9318i.mo9285h().isEmpty()) {
                                    boolean z12 = f15 < 0.0f;
                                    int iM9321b2 = C6925a.m9321b(interfaceC6904EM9318i, z12);
                                    int iM9320a2 = C6925a.m9320a(interfaceC6904EM9318i, z12);
                                    if (iM9320a2 >= 0 && iM9320a2 < interfaceC6904EM9318i.mo9287k()) {
                                        int i17 = c6925a.f23403a;
                                        C0212c<C7325f0.b> c0212c2 = c6925a.f23404b;
                                        if (iM9321b2 != i17 && iM9321b2 >= 0) {
                                            if (c6925a.f23405c != z12) {
                                                C7325f0.b[] bVarArr4 = c0212c2.f732a;
                                                int i18 = c0212c2.f734c;
                                                for (int i19 = 0; i19 < i18; i19++) {
                                                    bVarArr4[i19].cancel();
                                                }
                                            }
                                            c6925a.f23405c = z12;
                                            c6925a.f23403a = iM9321b2;
                                            c0212c2.m408o();
                                            c0212c2.m405g(c0212c2.f734c, c6921w.m9314a(iM9321b2));
                                        }
                                        if (z12) {
                                            InterfaceC6942n interfaceC6942n2 = (InterfaceC6942n) C10083v.m14456l0(interfaceC6904EM9318i.mo9285h());
                                            if (((C2933e.m4760f(interfaceC6942n2, interfaceC6904EM9318i.mo9280a()) + ((int) (interfaceC6904EM9318i.mo9280a() == EnumC4150D0.Vertical ? interfaceC6942n2.mo9291a() & 4294967295L : interfaceC6942n2.mo9291a() >> 32))) + interfaceC6904EM9318i.mo9288l()) - interfaceC6904EM9318i.mo9286i() < (-f15)) {
                                                C7325f0.b[] bVarArr5 = c0212c2.f732a;
                                                int i20 = c0212c2.f734c;
                                                for (int i21 = 0; i21 < i20; i21++) {
                                                    bVarArr5[i21].mo9743c();
                                                }
                                            }
                                        } else if (interfaceC6904EM9318i.mo9289m() - C2933e.m4760f((InterfaceC6942n) C10083v.m14446b0(interfaceC6904EM9318i.mo9285h()), interfaceC6904EM9318i.mo9280a()) < f15) {
                                            C7325f0.b[] bVarArr6 = c0212c2.f732a;
                                            int i22 = c0212c2.f734c;
                                            for (int i23 = 0; i23 < i22; i23++) {
                                                bVarArr6[i23].mo9743c();
                                            }
                                        }
                                    }
                                }
                                c6925a.f23407e = f15;
                            }
                        }
                    }
                    if (Math.abs(c6924z.f23382g) > 0.5f) {
                        f11 -= c6924z.f23382g;
                        c6924z.f23382g = 0.0f;
                    }
                    f10 = f11;
                }
                return Float.valueOf(-f10);
            case 4:
                float fFloatValue = ((Float) obj).floatValue();
                C7537Z c7537z = (C7537Z) obj2;
                int iM9988q = c7537z.f25614b.m9988q();
                C7541d c7541d = c7537z.f25614b;
                c7541d.f25588s.mo31949f(c7541d.m9982k(c7541d.m9983l() + C22829a.m29134b(iM9988q != 0 ? fFloatValue / c7541d.m9988q() : 0.0f)));
                return Unit.f64582a;
            case 5:
                List list = (List) obj;
                if (list != null) {
                    HashMap<String, String> map = SelectPlaylistFragment.f40174x;
                    list.size();
                }
                SelectPlaylistFragment selectPlaylistFragment = (SelectPlaylistFragment) obj2;
                SelectPlaylistPageController selectPlaylistPageController = selectPlaylistFragment.f40176b;
                if (selectPlaylistPageController != null) {
                    selectPlaylistPageController.setData(null, null, list, selectPlaylistFragment.m15552s1().getLibraryUserPlaylistWithAddToPlaylistItem().getValue());
                }
                return Unit.f64582a;
            case 6:
                Throwable th2 = (Throwable) obj;
                if (th2 != null) {
                    th2.toString();
                } else {
                    ((Song) obj2).getTitle();
                }
                return Unit.f64582a;
            case 7:
                C13641a c13641a = (C13641a) obj;
                U u9 = ((BaseMediaApiRoomFragment) obj2).f49913c;
                InterfaceC25360l interfaceC25360l = u9 instanceof InterfaceC25360l ? (InterfaceC25360l) u9 : null;
                if (interfaceC25360l != null) {
                    C19981l.m26522d(c13641a);
                    interfaceC25360l.setPlaybackState(c13641a);
                }
                return Unit.f64582a;
            case 8:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                C24249H.m30468h((String) obj2, semantics);
                return Unit.f64582a;
            case 9:
                AbstractC18817l it2 = (AbstractC18817l) obj;
                C19981l.m26525g(it2, "it");
                AbstractC18817l abstractC18817l = (AbstractC18817l) ((Map.Entry) obj2).getValue();
                C18809d c18809d = abstractC18817l instanceof C18809d ? (C18809d) abstractC18817l : null;
                if (c18809d == null) {
                    return null;
                }
                List<AbstractC18817l> list2 = c18809d.f60463a;
                if (list2.isEmpty()) {
                    z10 = false;
                } else {
                    Iterator<AbstractC18817l> it3 = list2.iterator();
                    while (it3.hasNext()) {
                        String strM24257a = C18249e.m24257a(it3.next());
                        if (strM24257a != null) {
                            String accountClientIdentifier = C18245a.f58638b.getAccountClientIdentifier();
                            C19981l.m26524f(accountClientIdentifier, "getAccountClientIdentifier(...)");
                            if (strM24257a.compareTo(accountClientIdentifier) == 0) {
                                z10 = true;
                            }
                        }
                    }
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case 10:
                InterfaceC20458A it4 = (InterfaceC20458A) obj;
                C19981l.m26525g(it4, "it");
                ((InterfaceC25614q0) obj2).mo31896o((int) (it4.mo26997a() & 4294967295L));
                return Unit.f64582a;
            case 11:
                C20101t c20101t = (C20101t) obj2;
                C20101t.m26643u2(c20101t.f64993U, ((C25672c) obj).f88265b, c20101t.f64994V);
                return Boolean.TRUE;
            case 12:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i24 = ArtistFragment.f49161f;
                ((ArtistFragment) obj2).setToolbarCollapseViewVisible(zBooleanValue);
                return Unit.f64582a;
            default:
                Context context = (Context) obj;
                C19981l.m26525g(context, "context");
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.appwidget_pins_action_icon, (ViewGroup) null);
                ((ImageView) viewInflate.findViewById(R.id.appwidget_pins_action_icon)).setImageResource(((C23170k) obj2).f77355f.intValue());
                return viewInflate;
        }
    }

    public /* synthetic */ C0299W(Object obj, int i10) {
        this.f1040a = i10;
        this.f1041b = obj;
    }

    public /* synthetic */ C0299W(Object obj, int i10, Object obj2) {
        this.f1040a = i10;
        this.f1041b = obj2;
    }
}
