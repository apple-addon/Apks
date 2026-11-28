package com.apple.android.music.library3;

import Sb.F5;
import V.InterfaceC2530v;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements p308oi.r<InterfaceC2530v, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f44762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ck.c0 f44763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LibraryComposeContentFragment f44764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ F5 f44765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f44766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f44767f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f44768g;

    public r(List list, Ck.c0 c0Var, LibraryComposeContentFragment libraryComposeContentFragment, F5 f10, p308oi.a aVar, boolean z10, List list2) {
        this.f44762a = list;
        this.f44763b = c0Var;
        this.f44764c = libraryComposeContentFragment;
        this.f44765d = f10;
        this.f44766e = aVar;
        this.f44767f = z10;
        this.f44768g = list2;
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
            MediaEntity mediaEntity = (MediaEntity) this.f44762a.get(iIntValue);
            interfaceC6988n2.P(-2116801539);
            Ck.Y.a(interfaceC2530v2, this.f44763b, "library-pin_item-key-type:" + mediaEntity.getContentType() + "-pid:" + mediaEntity.getPersistentId(), S.O0.h(O0.i.a.f14365a, 0.0f, E1.M.f(interfaceC6988n2, R.dimen.default_padding) / 2, 1), false, null, H0.i.c(-2098474082, true, new C3715v(mediaEntity, this.f44764c, this.f44765d, this.f44766e, this.f44767f, iIntValue, this.f44768g), interfaceC6988n2), interfaceC6988n2, (i10 & 14) | 1572864, 24);
            interfaceC6988n2.J();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
