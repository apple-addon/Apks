package com.apple.android.music.library3;

import V.InterfaceC2530v;
import com.apple.android.music.collection.mediaapi.fragment.C3282g;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U0 implements p308oi.r<InterfaceC2530v, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f44523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ck.c0 f44524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LibraryState f44525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3282g f44526d;

    public U0(List list, Ck.c0 c0Var, LibraryState libraryState, C3282g c3282g) {
        this.f44523a = list;
        this.f44524b = c0Var;
        this.f44525c = libraryState;
        this.f44526d = c3282g;
    }

    @Override // p308oi.r
    public final Unit invoke(InterfaceC2530v interfaceC2530v, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
        int i10;
        InterfaceC2530v interfaceC2530v2 = interfaceC2530v;
        int iIntValue = num.intValue();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue2 = num2.intValue();
        if ((iIntValue2 & 6) == 0) {
            i10 = (interfaceC6988n2.O(interfaceC2530v2) ? 4 : 2) | iIntValue2;
        } else {
            i10 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i10 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
        }
        if (interfaceC6988n2.s(i10 & 1, (i10 & BR.forceLyricsButtonEnabled) != 146)) {
            LibrarySections librarySections = (LibrarySections) this.f44523a.get(iIntValue);
            interfaceC6988n2.P(1360435903);
            Ck.Y.a(interfaceC2530v2, this.f44524b, F9.c.a(librarySections.getTitleResourceId(), "library-section-item-"), null, false, null, H0.i.c(-184039099, true, new W0(librarySections, this.f44525c, this.f44526d), interfaceC6988n2), interfaceC6988n2, (i10 & 14) | 1572864, 28);
            interfaceC6988n2.J();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
