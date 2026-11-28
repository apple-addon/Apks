package com.apple.android.music.library3;

import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.C13449BR;
import java.util.List;
import kotlin.Unit;
import p389Sb.C6108o;
import p437V.InterfaceC6950v;
import p803oi.InterfaceC21239r;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.library3.a1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12967a1 implements InterfaceC21239r<InterfaceC6950v, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List f45791a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LibraryViewModel f45792b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C12989i f45793c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C6108o f45794d;

    public C12967a1(List list, LibraryViewModel libraryViewModel, C12989i c12989i, C6108o c6108o) {
        this.f45791a = list;
        this.f45792b = libraryViewModel;
        this.f45793c = c12989i;
        this.f45794d = c6108o;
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
            MediaEntity mediaEntity = (MediaEntity) this.f45791a.get(iIntValue);
            interfaceC25604n2.mo31810P(-879974452);
            C13039v0.m16782k(mediaEntity, iIntValue, this.f45792b, this.f45793c, this.f45794d, interfaceC25604n2, i10 & 112);
            interfaceC25604n2.mo31804J();
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
