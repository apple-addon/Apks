package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4656n5 extends AbstractC4643m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Re.L0 f53828c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4656n5(Re.L0 l10) {
        super("getValue");
        this.f53828c = l10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4643m
    public final InterfaceC4671q a(C4646m2 c4646m2, List<InterfaceC4671q> list) {
        C4735z1.e(2, "getValue", list);
        InterfaceC4671q interfaceC4671qA = c4646m2.f53817b.a(c4646m2, list.get(0));
        InterfaceC4671q interfaceC4671qA2 = c4646m2.f53817b.a(c4646m2, list.get(1));
        String strE = interfaceC4671qA.e();
        Re.L0 l10 = this.f53828c;
        Map map = (Map) l10.f17470b.f17264d.get(l10.f17469a);
        String str = (map == null || !map.containsKey(strE)) ? null : (String) map.get(strE);
        return str != null ? new C4684s(str) : interfaceC4671qA2;
    }
}
