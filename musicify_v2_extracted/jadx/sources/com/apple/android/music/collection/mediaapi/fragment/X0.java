package com.apple.android.music.collection.mediaapi.fragment;

import java.util.HashMap;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class X0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f39052b;

    public /* synthetic */ X0(InterfaceC7000t0 interfaceC7000t0, int i10) {
        this.f39051a = i10;
        this.f39052b = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        InterfaceC7000t0 interfaceC7000t0 = this.f39052b;
        switch (this.f39051a) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                interfaceC7000t0.setValue(bool);
                break;
            default:
                p447w1.L l = (p447w1.L) obj;
                if (!Gj.A.Q((CharSequence) interfaceC7000t0.getValue())) {
                    String str = (String) interfaceC7000t0.getValue();
                    p445vi.l<Object>[] lVarArr = p447w1.H.f80111a;
                    l.d(p447w1.D.f80061L, str);
                }
                break;
        }
        return Unit.f62964a;
    }
}
