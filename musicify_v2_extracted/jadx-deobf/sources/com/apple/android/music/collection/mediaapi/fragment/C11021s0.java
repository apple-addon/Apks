package com.apple.android.music.collection.mediaapi.fragment;

import bi.C10083v;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library2.InterfaceC12784J;
import com.apple.android.music.mediaapi.models.Ticket;
import com.apple.android.music.metrics.C13332c;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import p064Ck.C0655C;
import p282N8.InterfaceC3945q;
import p776n7.C20765a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p808p1.InterfaceC21430a1;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11021s0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40459a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40460b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f40461c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f40462d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f40463e;

    public /* synthetic */ C11021s0(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f40459a = i10;
        this.f40460b = obj;
        this.f40461c = obj2;
        this.f40462d = obj3;
        this.f40463e = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00eb  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        List<String> list;
        Object obj = this.f40463e;
        Object obj2 = this.f40462d;
        Object obj3 = this.f40461c;
        Object obj4 = this.f40460b;
        switch (this.f40459a) {
            case 0:
                InterfaceC21430a1 interfaceC21430a1 = (InterfaceC21430a1) obj4;
                if (interfaceC21430a1 != null) {
                    interfaceC21430a1.mo28178b();
                }
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                PlaylistEditCoverFragment playlistEditCoverFragment = (PlaylistEditCoverFragment) obj3;
                if (playlistEditCoverFragment.m15511x1().getCurrentCoverIndex() == 0) {
                    List<C20765a.a> value = playlistEditCoverFragment.m15511x1().getArtworkCovers().getValue();
                    if (value == null || value.size() <= 1) {
                        PlaylistEditCoverFragment.m15506w1(playlistEditCoverFragment, null, (String) ((InterfaceC25623t0) obj).getValue(), (InterfaceC25623t0) obj2);
                    } else {
                        C20765a.a aVar = (C20765a.a) C10083v.m14449e0(0, value);
                        String str = (aVar == null || (list = aVar.f67428i) == null) ? null : (String) C10083v.m14449e0(0, list);
                        if (str == null || str.length() == 0) {
                            playlistEditCoverFragment.m15511x1().setCoverSelected(1);
                        } else {
                            PlaylistEditCoverFragment.m15506w1(playlistEditCoverFragment, null, (String) ((InterfaceC25623t0) obj).getValue(), (InterfaceC25623t0) obj2);
                        }
                    }
                }
                playlistEditCoverFragment.f40013a.setValue(Boolean.TRUE);
                break;
            case 1:
                InterfaceC12784J.a aVar2 = InterfaceC12784J.f45292t;
                InterfaceC12784J interfaceC12784J = (InterfaceC12784J) obj4;
                interfaceC12784J.showResponseErrorPage((String) obj3, (String) obj2, (String) obj, new C0655C(interfaceC12784J, 4));
                break;
            default:
                List list2 = (List) obj4;
                InterfaceC3945q interfaceC3945q = (InterfaceC3945q) obj3;
                if (list2.size() > 1) {
                    ((InterfaceC25623t0) obj2).setValue(Boolean.TRUE);
                    ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
                    ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.ACTION_SHEET;
                    Ticket ticket = (Ticket) C10083v.m14448d0(list2);
                    C13332c.m16937h(interfaceC3945q, clickTargetType, clickActionType, "GetTickets", ticket != null ? ticket.getVendor() : null, null, null, null, null, null, 992);
                } else {
                    Ticket ticket2 = (Ticket) C10083v.m14448d0(list2);
                    String url = ticket2 != null ? ticket2.getUrl() : null;
                    if (url != null) {
                        ((InterfaceC21233l) obj).invoke(url);
                    }
                    ClickEvent.ClickTargetType clickTargetType2 = ClickEvent.ClickTargetType.button;
                    ClickEvent.ClickActionType clickActionType2 = ClickEvent.ClickActionType.ACTION_SHEET;
                    Ticket ticket3 = (Ticket) C10083v.m14448d0(list2);
                    String vendor = ticket3 != null ? ticket3.getVendor() : null;
                    Ticket ticket4 = (Ticket) C10083v.m14448d0(list2);
                    C13332c.m16937h(interfaceC3945q, clickTargetType2, clickActionType2, vendor, ticket4 != null ? ticket4.getVendor() : null, null, null, null, null, null, 992);
                }
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C11021s0(List list, InterfaceC25623t0 interfaceC25623t0, InterfaceC3945q interfaceC3945q, InterfaceC21233l interfaceC21233l) {
        this.f40459a = 2;
        this.f40460b = list;
        this.f40462d = interfaceC25623t0;
        this.f40461c = interfaceC3945q;
        this.f40463e = interfaceC21233l;
    }
}
