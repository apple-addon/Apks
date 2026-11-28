package com.apple.android.music.collection.mediaapi.fragment;

import kotlin.Pair;
import kotlin.Unit;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Z0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39073a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39074b;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f39073a) {
            case 0:
                Integer num = (Integer) obj;
                num.getClass();
                Integer num2 = (Integer) obj2;
                num2.getClass();
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) this.f39074b;
                if (((Number) ((Pair) interfaceC7000t0.getValue()).getFirst()).intValue() == -1) {
                    interfaceC7000t0.setValue(Pair.copy$default((Pair) interfaceC7000t0.getValue(), num, null, 2, null));
                }
                interfaceC7000t0.setValue(Pair.copy$default((Pair) interfaceC7000t0.getValue(), null, num2, 1, null));
                break;
            default:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(1);
                com.apple.android.music.profiles.e0.b((com.apple.android.music.profiles.d0) this.f39074b, (InterfaceC6988n) obj, iM);
                break;
        }
        return Unit.f62964a;
    }
}
