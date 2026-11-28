package com.google.android.gms.internal.measurement;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.List;
import java.util.TreeMap;
import p000A.C0001b;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17134c6 extends AbstractC17201m {

    /* JADX INFO: renamed from: c */
    public C17119b f55150c;

    @Override // com.google.android.gms.internal.measurement.AbstractC17201m
    /* JADX INFO: renamed from: a */
    public final InterfaceC17229q mo21220a(C17204m2 c17204m2, List<InterfaceC17229q> list) {
        TreeMap<Integer, C17236r> treeMap;
        C17294z1.m21759e(3, this.f55258a, list);
        c17204m2.f55261b.m20744a(c17204m2, list.get(0)).mo21456e();
        InterfaceC17229q interfaceC17229qM20744a = c17204m2.f55261b.m20744a(c17204m2, list.get(1));
        if (!(interfaceC17229qM20744a instanceof C17236r)) {
            throw new IllegalArgumentException("Invalid callback type");
        }
        InterfaceC17229q interfaceC17229qM20744a2 = c17204m2.f55261b.m20744a(c17204m2, list.get(2));
        if (!(interfaceC17229qM20744a2 instanceof C17222p)) {
            throw new IllegalArgumentException("Invalid callback params");
        }
        C17222p c17222p = (C17222p) interfaceC17229qM20744a2;
        if (!c17222p.f55283a.containsKey("type")) {
            throw new IllegalArgumentException("Undefined rule type");
        }
        String strMo21456e = c17222p.mo21459n("type").mo21456e();
        int iM21763i = c17222p.f55283a.containsKey("priority") ? C17294z1.m21763i(c17222p.mo21459n("priority").mo21455d().doubleValue()) : ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
        C17236r c17236r = (C17236r) interfaceC17229qM20744a;
        C17119b c17119b = this.f55150c;
        c17119b.getClass();
        if ("create".equals(strMo21456e)) {
            treeMap = c17119b.f55131b;
        } else {
            if (!"edit".equals(strMo21456e)) {
                throw new IllegalStateException(C0001b.m5e("Unknown callback type: ", strMo21456e));
            }
            treeMap = c17119b.f55130a;
        }
        if (treeMap.containsKey(Integer.valueOf(iM21763i))) {
            iM21763i = treeMap.lastKey().intValue() + 1;
        }
        treeMap.put(Integer.valueOf(iM21763i), c17236r);
        return InterfaceC17229q.f55292v;
    }
}
