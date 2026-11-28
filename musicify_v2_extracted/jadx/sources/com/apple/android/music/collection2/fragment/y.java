package com.apple.android.music.collection2.fragment;

import N5.S;
import Sb.C2189f1;
import Sb.E1;
import U.L;
import com.apple.android.music.R;
import java.util.List;
import kotlin.Unit;
import p268mh.C5525w;
import p506z0.C0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class y implements p308oi.q<O1.f, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f39818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AlbumPageFragment f39819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B7.e f39820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p397t7.e f39821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ L f39822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C5525w f39823f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f39824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f39825h;

    public y(boolean z10, AlbumPageFragment albumPageFragment, B7.e eVar, p397t7.e eVar2, L l, C5525w c5525w, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1) {
        this.f39818a = z10;
        this.f39819b = albumPageFragment;
        this.f39820c = eVar;
        this.f39821d = eVar2;
        this.f39822e = l;
        this.f39823f = c5525w;
        this.f39824g = interfaceC7000t0;
        this.f39825h = interfaceC7000t1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.q
    public final Unit invoke(O1.f fVar, InterfaceC6988n interfaceC6988n, Integer num) {
        int i10 = 2;
        float f10 = fVar.f14397a;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.d(f10) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            AlbumPageFragment albumPageFragment = this.f39819b;
            if (this.f39818a) {
                interfaceC6988n2.P(401798672);
                int i11 = AlbumPageFragment.f39671k;
                A7.a aVar = (A7.a) this.f39824g.getValue();
                A7.a.C0004a c0004a = aVar instanceof A7.a.C0004a ? (A7.a.C0004a) aVar : null;
                albumPageFragment.w1(this.f39820c, c0004a, (List) this.f39825h.getValue(), this.f39821d, this.f39822e, f10, this.f39823f, interfaceC6988n2, (iIntValue << 15) & 458752);
                interfaceC6988n2.J();
            } else {
                C0 c10 = albumPageFragment.f39679h;
                if (((com.apple.android.music.collection.mediaapi.viewmodel.h) c10.getValue()) == com.apple.android.music.collection.mediaapi.viewmodel.h.CONTENT_NOT_AVAILABLE) {
                    interfaceC6988n2.P(402449610);
                    C2189f1.c(O1.q.s(interfaceC6988n2, R.string.store_error_not_available_item_alt), O1.q.s(interfaceC6988n2, R.string.store_error_unavailable_content), null, interfaceC6988n2, 0, 4);
                    interfaceC6988n2.J();
                } else if (((com.apple.android.music.collection.mediaapi.viewmodel.h) c10.getValue()) != null) {
                    interfaceC6988n2.P(402834847);
                    String strS = O1.q.s(interfaceC6988n2, R.string.network_error_title);
                    String strS2 = O1.q.s(interfaceC6988n2, R.string.network_error_description);
                    interfaceC6988n2.P(-1511016528);
                    boolean zC = interfaceC6988n2.C(albumPageFragment);
                    Object objA = interfaceC6988n2.A();
                    if (zC || objA == InterfaceC6988n.a.f86081a) {
                        objA = new S(albumPageFragment, i10);
                        interfaceC6988n2.t(objA);
                    }
                    interfaceC6988n2.J();
                    C2189f1.c(strS, strS2, (p308oi.a) objA, interfaceC6988n2, 0, 0);
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n2.P(403388414);
                    E1.a(null, interfaceC6988n2, 0, 1);
                    interfaceC6988n2.J();
                }
            }
        }
        return Unit.f62964a;
    }
}
