package com.apple.android.music.collection.mediaapi.fragment;

import H.InterfaceC1175m;
import S.C2062f1;
import com.apple.android.music.playback.BR;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3293j1 implements p308oi.r<InterfaceC1175m, String, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.D1<Boolean> f39199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f39200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f39201c;

    public C3293j1(InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, p506z0.D1 d10) {
        this.f39199a = d10;
        this.f39200b = interfaceC7000t0;
        this.f39201c = interfaceC7000t1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.r
    public final Unit invoke(InterfaceC1175m interfaceC1175m, String str, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC1175m AnimatedContent = interfaceC1175m;
        String str2 = str;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(AnimatedContent, "$this$AnimatedContent");
        if (str2 != null && str2.length() != 0) {
            O0.i iVarE = C2062f1.e(O0.i.a.f14365a, 1.0f);
            float f10 = com.apple.android.music.ui.modal.L.f50721j;
            float f11 = com.apple.android.music.ui.modal.L.f50716e;
            HashMap<String, String> map = PlaylistEditFragment.f38861e;
            p378s7.G.a(S.O0.i(iVarE, f10, f11, f10, this.f39199a.getValue().booleanValue() ? f11 : 0), str2, 5, 6, ((Boolean) this.f39200b.getValue()).booleanValue() ? Ub.a.REVEAL : Ub.a.STATIC, false, p042bi.G.o(new Pair("inline_music_sparkle", p378s7.G.b(interfaceC6988n2))), null, interfaceC6988n2, (iIntValue & 112) | 3072, BR.stationSubTitle);
        }
        return Unit.f62964a;
    }
}
