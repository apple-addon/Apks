package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.Ticket;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import p312p1.InterfaceC5645a1;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3318s0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f39284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f39285e;

    public /* synthetic */ C3318s0(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f39281a = i10;
        this.f39282b = obj;
        this.f39283c = obj2;
        this.f39284d = obj3;
        this.f39285e = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00eb  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        List<String> list;
        Object obj = this.f39285e;
        Object obj2 = this.f39284d;
        Object obj3 = this.f39283c;
        Object obj4 = this.f39282b;
        switch (this.f39281a) {
            case 0:
                InterfaceC5645a1 interfaceC5645a1 = (InterfaceC5645a1) obj4;
                if (interfaceC5645a1 != null) {
                    interfaceC5645a1.b();
                }
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                PlaylistEditCoverFragment playlistEditCoverFragment = (PlaylistEditCoverFragment) obj3;
                if (playlistEditCoverFragment.x1().getCurrentCoverIndex() == 0) {
                    List<p277n7.a.C0776a> value = playlistEditCoverFragment.x1().getArtworkCovers().getValue();
                    if (value == null || value.size() <= 1) {
                        PlaylistEditCoverFragment.w1(playlistEditCoverFragment, null, (String) ((InterfaceC7000t0) obj).getValue(), (InterfaceC7000t0) obj2);
                    } else {
                        p277n7.a.C0776a c0776a = (p277n7.a.C0776a) p042bi.v.e0(0, value);
                        String str = (c0776a == null || (list = c0776a.f65772i) == null) ? null : (String) p042bi.v.e0(0, list);
                        if (str == null || str.length() == 0) {
                            playlistEditCoverFragment.x1().setCoverSelected(1);
                        } else {
                            PlaylistEditCoverFragment.w1(playlistEditCoverFragment, null, (String) ((InterfaceC7000t0) obj).getValue(), (InterfaceC7000t0) obj2);
                        }
                    }
                }
                playlistEditCoverFragment.f38842a.setValue(Boolean.TRUE);
                break;
            case 1:
                com.apple.android.music.library2.J.a aVar = com.apple.android.music.library2.J.f44065t;
                com.apple.android.music.library2.J j10 = (com.apple.android.music.library2.J) obj4;
                j10.showResponseErrorPage((String) obj3, (String) obj2, (String) obj, new Ck.C(j10, 4));
                break;
            default:
                List list2 = (List) obj4;
                N8.q qVar = (N8.q) obj3;
                if (list2.size() > 1) {
                    ((InterfaceC7000t0) obj2).setValue(Boolean.TRUE);
                    ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
                    ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.ACTION_SHEET;
                    Ticket ticket = (Ticket) p042bi.v.d0(list2);
                    com.apple.android.music.metrics.c.h(qVar, clickTargetType, clickActionType, "GetTickets", ticket != null ? ticket.getVendor() : null, null, null, null, null, null, 992);
                } else {
                    Ticket ticket2 = (Ticket) p042bi.v.d0(list2);
                    String url = ticket2 != null ? ticket2.getUrl() : null;
                    if (url != null) {
                        ((p308oi.l) obj).invoke(url);
                    }
                    ClickEvent.ClickTargetType clickTargetType2 = ClickEvent.ClickTargetType.button;
                    ClickEvent.ClickActionType clickActionType2 = ClickEvent.ClickActionType.ACTION_SHEET;
                    Ticket ticket3 = (Ticket) p042bi.v.d0(list2);
                    String vendor = ticket3 != null ? ticket3.getVendor() : null;
                    Ticket ticket4 = (Ticket) p042bi.v.d0(list2);
                    com.apple.android.music.metrics.c.h(qVar, clickTargetType2, clickActionType2, vendor, ticket4 != null ? ticket4.getVendor() : null, null, null, null, null, null, 992);
                }
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C3318s0(List list, InterfaceC7000t0 interfaceC7000t0, N8.q qVar, p308oi.l lVar) {
        this.f39281a = 2;
        this.f39282b = list;
        this.f39284d = interfaceC7000t0;
        this.f39283c = qVar;
        this.f39285e = lVar;
    }
}
