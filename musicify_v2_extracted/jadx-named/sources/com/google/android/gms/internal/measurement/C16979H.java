package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16979H implements Comparator<InterfaceC17229q> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC17201m f54885a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17204m2 f54886b;

    public C16979H(AbstractC17201m abstractC17201m, C17204m2 c17204m2) {
        this.f54885a = abstractC17201m;
        this.f54886b = c17204m2;
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(InterfaceC17229q interfaceC17229q, InterfaceC17229q interfaceC17229q2) {
        InterfaceC17229q interfaceC17229q3 = interfaceC17229q;
        InterfaceC17229q interfaceC17229q4 = interfaceC17229q2;
        if (interfaceC17229q3 instanceof C17278x) {
            return !(interfaceC17229q4 instanceof C17278x) ? 1 : 0;
        }
        if (interfaceC17229q4 instanceof C17278x) {
            return -1;
        }
        AbstractC17201m abstractC17201m = this.f54885a;
        return abstractC17201m == null ? interfaceC17229q3.mo21456e().compareTo(interfaceC17229q4.mo21456e()) : (int) C17294z1.m21755a(abstractC17201m.mo21220a(this.f54886b, Arrays.asList(interfaceC17229q3, interfaceC17229q4)).mo21455d().doubleValue());
    }
}
