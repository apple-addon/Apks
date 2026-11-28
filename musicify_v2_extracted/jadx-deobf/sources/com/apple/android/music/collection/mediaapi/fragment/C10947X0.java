package com.apple.android.music.collection.mediaapi.fragment;

import java.util.HashMap;
import kotlin.Unit;
import p149Gj.C1708A;
import p803oi.InterfaceC21233l;
import p921w1.C24245D;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import p984z0.InterfaceC25623t0;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.X0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10947X0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40227a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f40228b;

    public /* synthetic */ C10947X0(InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f40227a = i10;
        this.f40228b = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        InterfaceC25623t0 interfaceC25623t0 = this.f40228b;
        switch (this.f40227a) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                interfaceC25623t0.setValue(bool);
                break;
            default:
                InterfaceC24253L interfaceC24253L = (InterfaceC24253L) obj;
                if (!C1708A.m2860Q((CharSequence) interfaceC25623t0.getValue())) {
                    String str = (String) interfaceC25623t0.getValue();
                    InterfaceC23823l<Object>[] interfaceC23823lArr = C24249H.f81936a;
                    interfaceC24253L.mo11527d(C24245D.f81884L, str);
                }
                break;
        }
        return Unit.f64582a;
    }
}
