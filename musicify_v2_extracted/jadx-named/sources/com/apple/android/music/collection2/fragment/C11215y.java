package com.apple.android.music.collection2.fragment;

import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11154h;
import java.util.List;
import kotlin.Unit;
import mh.C20704w;
import p007A7.InterfaceC0088a;
import p029B7.C0260e;
import p279N5.C3863S;
import p295O1.C4292f;
import p295O1.C4303q;
import p389Sb.C5852E1;
import p389Sb.C6045f1;
import p418U.C6509L;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p880t7.C23295e;
import p984z0.C25512C0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11215y implements InterfaceC21238q<C4292f, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f40998a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AlbumPageFragment f40999b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0260e f41000c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C23295e f41001d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C6509L f41002e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C20704w f41003f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC25623t0 f41004g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC25623t0 f41005h;

    public C11215y(boolean z10, AlbumPageFragment albumPageFragment, C0260e c0260e, C23295e c23295e, C6509L c6509l, C20704w c20704w, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1) {
        this.f40998a = z10;
        this.f40999b = albumPageFragment;
        this.f41000c = c0260e;
        this.f41001d = c23295e;
        this.f41002e = c6509l;
        this.f41003f = c20704w;
        this.f41004g = interfaceC25623t0;
        this.f41005h = interfaceC25623t1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(C4292f c4292f, InterfaceC25604n interfaceC25604n, Integer num) {
        int i10 = 2;
        float f10 = c4292f.f14580a;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31814d(f10) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            AlbumPageFragment albumPageFragment = this.f40999b;
            if (this.f40998a) {
                interfaceC25604n2.mo31810P(401798672);
                int i11 = AlbumPageFragment.f40849k;
                InterfaceC0088a interfaceC0088a = (InterfaceC0088a) this.f41004g.getValue();
                InterfaceC0088a.a aVar = interfaceC0088a instanceof InterfaceC0088a.a ? (InterfaceC0088a.a) interfaceC0088a : null;
                albumPageFragment.m15605w1(this.f41000c, aVar, (List) this.f41005h.getValue(), this.f41001d, this.f41002e, f10, this.f41003f, interfaceC25604n2, (iIntValue << 15) & 458752);
                interfaceC25604n2.mo31804J();
            } else {
                C25512C0 c25512c0 = albumPageFragment.f40857h;
                if (((EnumC11154h) c25512c0.getValue()) == EnumC11154h.CONTENT_NOT_AVAILABLE) {
                    interfaceC25604n2.mo31810P(402449610);
                    C6045f1.m8397c(C4303q.m6520s(interfaceC25604n2, R.string.store_error_not_available_item_alt), C4303q.m6520s(interfaceC25604n2, R.string.store_error_unavailable_content), null, interfaceC25604n2, 0, 4);
                    interfaceC25604n2.mo31804J();
                } else if (((EnumC11154h) c25512c0.getValue()) != null) {
                    interfaceC25604n2.mo31810P(402834847);
                    String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.network_error_title);
                    String strM6520s2 = C4303q.m6520s(interfaceC25604n2, R.string.network_error_description);
                    interfaceC25604n2.mo31810P(-1511016528);
                    boolean zMo31797C = interfaceC25604n2.mo31797C(albumPageFragment);
                    Object objMo31795A = interfaceC25604n2.mo31795A();
                    if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                        objMo31795A = new C3863S(albumPageFragment, i10);
                        interfaceC25604n2.mo31830t(objMo31795A);
                    }
                    interfaceC25604n2.mo31804J();
                    C6045f1.m8397c(strM6520s, strM6520s2, (InterfaceC21222a) objMo31795A, interfaceC25604n2, 0, 0);
                    interfaceC25604n2.mo31804J();
                } else {
                    interfaceC25604n2.mo31810P(403388414);
                    C5852E1.m8325a(null, interfaceC25604n2, 0, 1);
                    interfaceC25604n2.mo31804J();
                }
            }
        }
        return Unit.f64582a;
    }
}
