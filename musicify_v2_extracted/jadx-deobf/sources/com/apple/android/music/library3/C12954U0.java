package com.apple.android.music.library3;

import com.apple.android.music.collection.mediaapi.fragment.C10979g;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.playback.C13449BR;
import java.util.List;
import kotlin.Unit;
import p064Ck.C0676Y;
import p064Ck.C0683c0;
import p118F9.C1357c;
import p151H0.C1853i;
import p437V.InterfaceC6950v;
import p803oi.InterfaceC21239r;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.library3.U0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12954U0 implements InterfaceC21239r<InterfaceC6950v, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List f45753a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0683c0 f45754b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ LibraryState f45755c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C10979g f45756d;

    public C12954U0(List list, C0683c0 c0683c0, LibraryState libraryState, C10979g c10979g) {
        this.f45753a = list;
        this.f45754b = c0683c0;
        this.f45755c = libraryState;
        this.f45756d = c10979g;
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
            LibrarySections librarySections = (LibrarySections) this.f45753a.get(iIntValue);
            interfaceC25604n2.mo31810P(1360435903);
            C0676Y.m1262a(interfaceC6950v2, this.f45754b, C1357c.m2282a(librarySections.getTitleResourceId(), "library-section-item-"), null, false, null, C1853i.m3073c(-184039099, true, new C12958W0(librarySections, this.f45755c, this.f45756d), interfaceC25604n2), interfaceC25604n2, (i10 & 14) | 1572864, 28);
            interfaceC25604n2.mo31804J();
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
