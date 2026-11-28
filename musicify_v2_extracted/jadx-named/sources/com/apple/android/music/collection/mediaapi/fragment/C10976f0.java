package com.apple.android.music.collection.mediaapi.fragment;

import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10976f0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40312a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f40313b;

    public /* synthetic */ C10976f0(String str, int i10) {
        this.f40312a = i10;
        this.f40313b = str;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        String str = this.f40313b;
        InterfaceC24253L clearAndSetSemantics = (InterfaceC24253L) obj;
        switch (this.f40312a) {
            case 0:
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                C19981l.m26525g(clearAndSetSemantics, "$this$clearAndSetSemantics");
                if (str != null) {
                    C24249H.m30468h(str, clearAndSetSemantics);
                }
                break;
            default:
                C24249H.m30472l(str, clearAndSetSemantics);
                break;
        }
        return Unit.f64582a;
    }
}
