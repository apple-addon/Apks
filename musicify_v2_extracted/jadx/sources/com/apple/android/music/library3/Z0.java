package com.apple.android.music.library3;

import V.C2512c;
import V.InterfaceC2532x;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z0 implements p308oi.p<InterfaceC2532x, Integer, C2512c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U f44547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f44548b;

    public Z0(U u9, List list) {
        this.f44547a = u9;
        this.f44548b = list;
    }

    @Override // p308oi.p
    public final C2512c invoke(InterfaceC2532x interfaceC2532x, Integer num) {
        int iIntValue = num.intValue();
        Integer numValueOf = Integer.valueOf(iIntValue);
        Object obj = this.f44548b.get(iIntValue);
        return new C2512c(((C2512c) this.f44547a.invoke(interfaceC2532x, numValueOf, obj)).f23115a);
    }
}
