package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H implements Comparator<InterfaceC4671q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC4643m f53444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4646m2 f53445b;

    public H(AbstractC4643m abstractC4643m, C4646m2 c4646m2) {
        this.f53444a = abstractC4643m;
        this.f53445b = c4646m2;
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(InterfaceC4671q interfaceC4671q, InterfaceC4671q interfaceC4671q2) {
        InterfaceC4671q interfaceC4671q3 = interfaceC4671q;
        InterfaceC4671q interfaceC4671q4 = interfaceC4671q2;
        if (interfaceC4671q3 instanceof C4719x) {
            return !(interfaceC4671q4 instanceof C4719x) ? 1 : 0;
        }
        if (interfaceC4671q4 instanceof C4719x) {
            return -1;
        }
        AbstractC4643m abstractC4643m = this.f53444a;
        return abstractC4643m == null ? interfaceC4671q3.e().compareTo(interfaceC4671q4.e()) : (int) C4735z1.a(abstractC4643m.a(this.f53445b, Arrays.asList(interfaceC4671q3, interfaceC4671q4)).d().doubleValue());
    }
}
