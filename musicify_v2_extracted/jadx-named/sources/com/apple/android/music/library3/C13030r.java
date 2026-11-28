package com.apple.android.music.library3;

import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.C13449BR;
import java.util.List;
import kotlin.Unit;
import p064Ck.C0676Y;
import p064Ck.C0683c0;
import p089E1.C0953M;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p389Sb.C5863F5;
import p437V.InterfaceC6950v;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21239r;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.library3.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13030r implements InterfaceC21239r<InterfaceC6950v, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List f45993a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0683c0 f45994b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ LibraryComposeContentFragment f45995c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C5863F5 f45996d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21222a f45997e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f45998f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ List f45999g;

    public C13030r(List list, C0683c0 c0683c0, LibraryComposeContentFragment libraryComposeContentFragment, C5863F5 c5863f5, InterfaceC21222a interfaceC21222a, boolean z10, List list2) {
        this.f45993a = list;
        this.f45994b = c0683c0;
        this.f45995c = libraryComposeContentFragment;
        this.f45996d = c5863f5;
        this.f45997e = interfaceC21222a;
        this.f45998f = z10;
        this.f45999g = list2;
    }

    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC6950v interfaceC6950v, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
        int i10;
        InterfaceC6950v interfaceC6950v2 = interfaceC6950v;
        int iIntValue = num.intValue();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue2 = num2.intValue();
        if ((iIntValue2 & 6) == 0) {
            i10 = (interfaceC25604n2.mo31809O(interfaceC6950v2) ? 4 : 2) | iIntValue2;
        } else {
            i10 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i10 |= interfaceC25604n2.mo31815e(iIntValue) ? 32 : 16;
        }
        if (interfaceC25604n2.mo31829s(i10 & 1, (i10 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            MediaEntity mediaEntity = (MediaEntity) this.f45993a.get(iIntValue);
            interfaceC25604n2.mo31810P(-2116801539);
            C0676Y.m1262a(interfaceC6950v2, this.f45994b, "library-pin_item-key-type:" + mediaEntity.getContentType() + "-pid:" + mediaEntity.getPersistentId(), C5550O0.m8150h(InterfaceC4280i.a.f14547a, 0.0f, C0953M.m1665f(interfaceC25604n2, R.dimen.default_padding) / 2, 1), false, null, C1853i.m3073c(-2098474082, true, new C13038v(mediaEntity, this.f45995c, this.f45996d, this.f45997e, this.f45998f, iIntValue, this.f45999g), interfaceC25604n2), interfaceC25604n2, (i10 & 14) | 1572864, 24);
            interfaceC25604n2.mo31804J();
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
