package com.google.android.gms.internal.measurement;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.List;
import java.util.TreeMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c6 extends AbstractC4643m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C4566b f53706c;

    @Override // com.google.android.gms.internal.measurement.AbstractC4643m
    public final InterfaceC4671q a(C4646m2 c4646m2, List<InterfaceC4671q> list) {
        TreeMap<Integer, r> treeMap;
        C4735z1.e(3, this.f53814a, list);
        c4646m2.f53817b.a(c4646m2, list.get(0)).e();
        InterfaceC4671q interfaceC4671qA = c4646m2.f53817b.a(c4646m2, list.get(1));
        if (!(interfaceC4671qA instanceof r)) {
            throw new IllegalArgumentException("Invalid callback type");
        }
        InterfaceC4671q interfaceC4671qA2 = c4646m2.f53817b.a(c4646m2, list.get(2));
        if (!(interfaceC4671qA2 instanceof C4664p)) {
            throw new IllegalArgumentException("Invalid callback params");
        }
        C4664p c4664p = (C4664p) interfaceC4671qA2;
        if (!c4664p.f53839a.containsKey("type")) {
            throw new IllegalArgumentException("Undefined rule type");
        }
        String strE = c4664p.n("type").e();
        int i10 = c4664p.f53839a.containsKey("priority") ? C4735z1.i(c4664p.n("priority").d().doubleValue()) : ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
        r rVar = (r) interfaceC4671qA;
        C4566b c4566b = this.f53706c;
        c4566b.getClass();
        if ("create".equals(strE)) {
            treeMap = c4566b.f53687b;
        } else {
            if (!"edit".equals(strE)) {
                throw new IllegalStateException(A.b.e("Unknown callback type: ", strE));
            }
            treeMap = c4566b.f53686a;
        }
        if (treeMap.containsKey(Integer.valueOf(i10))) {
            i10 = treeMap.lastKey().intValue() + 1;
        }
        treeMap.put(Integer.valueOf(i10), rVar);
        return InterfaceC4671q.f53848v;
    }
}
