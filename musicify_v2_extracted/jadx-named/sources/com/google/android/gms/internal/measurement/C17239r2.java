package com.google.android.gms.internal.measurement;

import android.content.Context;
import p195J3.C2505j;
import p413Tf.AbstractC6466h;
import p413Tf.InterfaceC6476r;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17239r2 extends AbstractC17017M2 {

    /* JADX INFO: renamed from: a */
    public final Context f55316a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6476r<AbstractC6466h<InterfaceC16933A2>> f55317b;

    public C17239r2(Context context, InterfaceC6476r<AbstractC6466h<InterfaceC16933A2>> interfaceC6476r) {
        this.f55316a = context;
        this.f55317b = interfaceC6476r;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17017M2
    /* JADX INFO: renamed from: a */
    public final Context mo20989a() {
        return this.f55316a;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17017M2
    /* JADX INFO: renamed from: b */
    public final InterfaceC6476r<AbstractC6466h<InterfaceC16933A2>> mo20990b() {
        return this.f55317b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC17017M2)) {
            return false;
        }
        AbstractC17017M2 abstractC17017M2 = (AbstractC17017M2) obj;
        if (!this.f55316a.equals(abstractC17017M2.mo20989a())) {
            return false;
        }
        InterfaceC6476r<AbstractC6466h<InterfaceC16933A2>> interfaceC6476r = this.f55317b;
        if (interfaceC6476r == null) {
            return abstractC17017M2.mo20990b() == null;
        }
        return interfaceC6476r.equals(abstractC17017M2.mo20990b());
    }

    public final int hashCode() {
        int iHashCode = (this.f55316a.hashCode() ^ 1000003) * 1000003;
        InterfaceC6476r<AbstractC6466h<InterfaceC16933A2>> interfaceC6476r = this.f55317b;
        return (interfaceC6476r == null ? 0 : interfaceC6476r.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        return C2505j.m3999e("FlagsContext{context=", String.valueOf(this.f55316a), ", hermeticFileOverrides=", String.valueOf(this.f55317b), "}");
    }
}
