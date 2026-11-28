package com.apple.android.music.library3;

import V.C2512c;
import V.InterfaceC2532x;
import java.util.List;

/* JADX INFO: renamed from: com.apple.android.music.library3.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3704p implements p308oi.p<InterfaceC2532x, Integer, C2512c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3692j f44749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f44750b;

    public C3704p(C3692j c3692j, List list) {
        this.f44749a = c3692j;
        this.f44750b = list;
    }

    @Override // p308oi.p
    public final C2512c invoke(InterfaceC2532x interfaceC2532x, Integer num) {
        int iIntValue = num.intValue();
        Integer numValueOf = Integer.valueOf(iIntValue);
        Object obj = this.f44750b.get(iIntValue);
        return new C2512c(((C2512c) this.f44749a.invoke(interfaceC2532x, numValueOf, obj)).f23115a);
    }
}
