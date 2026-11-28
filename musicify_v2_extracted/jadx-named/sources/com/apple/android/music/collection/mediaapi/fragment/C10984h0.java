package com.apple.android.music.collection.mediaapi.fragment;

import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p196J4.C2806x;
import p503Y5.C7919b;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10984h0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40325a;

    public /* synthetic */ C10984h0(int i10) {
        this.f40325a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f40325a) {
            case 0:
                InterfaceC24253L clearAndSetSemantics = (InterfaceC24253L) obj;
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                C19981l.m26525g(clearAndSetSemantics, "$this$clearAndSetSemantics");
                return Unit.f64582a;
            case 1:
                return String.valueOf(((Integer) obj).intValue());
            case 2:
                ((Long) obj).longValue();
                return Unit.f64582a;
            case 3:
                C2806x it = (C2806x) obj;
                C19981l.m26525g(it, "it");
                it.mo4078I();
                return Unit.f64582a;
            case 4:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT SUM(dataSize) FROM cached_entity");
                try {
                    Long lValueOf = null;
                    if (interfaceC21052cMo24558J0.mo13839H0() && !interfaceC21052cMo24558J0.mo13841N(0)) {
                        lValueOf = Long.valueOf(interfaceC21052cMo24558J0.mo13845n0(0));
                        break;
                    }
                    return lValueOf;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            default:
                C7919b.b.C26068b state = (C7919b.b.C26068b) obj;
                C19981l.m26525g(state, "state");
                return Unit.f64582a;
        }
    }
}
