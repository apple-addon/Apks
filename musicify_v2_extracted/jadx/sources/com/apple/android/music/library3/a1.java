package com.apple.android.music.library3;

import Sb.C2250o;
import V.InterfaceC2530v;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a1 implements p308oi.r<InterfaceC2530v, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f44561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LibraryViewModel f44562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3690i f44563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2250o f44564d;

    public a1(List list, LibraryViewModel libraryViewModel, C3690i c3690i, C2250o c2250o) {
        this.f44561a = list;
        this.f44562b = libraryViewModel;
        this.f44563c = c3690i;
        this.f44564d = c2250o;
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
            MediaEntity mediaEntity = (MediaEntity) this.f44561a.get(iIntValue);
            interfaceC6988n2.P(-879974452);
            C3716v0.k(mediaEntity, iIntValue, this.f44562b, this.f44563c, this.f44564d, interfaceC6988n2, i10 & 112);
            interfaceC6988n2.J();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
