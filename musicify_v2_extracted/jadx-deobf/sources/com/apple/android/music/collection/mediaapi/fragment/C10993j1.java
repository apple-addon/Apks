package com.apple.android.music.collection.mediaapi.fragment;

import bi.C10055G;
import com.apple.android.music.p586ui.modal.C15383L;
import com.apple.android.music.playback.C13449BR;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p150H.InterfaceC1817m;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p377S.C5589f1;
import p430Ub.EnumC6730a;
import p803oi.InterfaceC21239r;
import p869s7.C23089G;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.j1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10993j1 implements InterfaceC21239r<InterfaceC1817m, String, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25516D1<Boolean> f40377a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f40378b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0 f40379c;

    public C10993j1(InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, InterfaceC25516D1 interfaceC25516D1) {
        this.f40377a = interfaceC25516D1;
        this.f40378b = interfaceC25623t0;
        this.f40379c = interfaceC25623t1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC1817m interfaceC1817m, String str, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC1817m AnimatedContent = interfaceC1817m;
        String str2 = str;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(AnimatedContent, "$this$AnimatedContent");
        if (str2 != null && str2.length() != 0) {
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f);
            float f10 = C15383L.f52095j;
            float f11 = C15383L.f52090e;
            HashMap<String, String> map = PlaylistEditFragment.f40032e;
            C23089G.m29394a(C5550O0.m8151i(interfaceC4280iM8194e, f10, f11, f10, this.f40377a.getValue().booleanValue() ? f11 : 0), str2, 5, 6, ((Boolean) this.f40378b.getValue()).booleanValue() ? EnumC6730a.REVEAL : EnumC6730a.STATIC, false, C10055G.m14318o(new Pair("inline_music_sparkle", C23089G.m29395b(interfaceC25604n2))), null, interfaceC25604n2, (iIntValue & 112) | 3072, C13449BR.stationSubTitle);
        }
        return Unit.f64582a;
    }
}
