package com.google.android.gms.internal.measurement;

import p134G4.C1505A;
import p195J3.C2446B;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17112a0 extends AbstractC17128c0 {

    /* JADX INFO: renamed from: b */
    public final String f55119b = "";

    /* JADX INFO: renamed from: c */
    public final EnumC17144e0 f55120c;

    /* JADX INFO: renamed from: d */
    public final EnumC17136d0 f55121d;

    public C17112a0(EnumC17144e0 enumC17144e0, EnumC17136d0 enumC17136d0) {
        this.f55120c = enumC17144e0;
        this.f55121d = enumC17136d0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17128c0
    /* JADX INFO: renamed from: a */
    public final EnumC17144e0 mo21391a() {
        return this.f55120c;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17128c0
    /* JADX INFO: renamed from: b */
    public final EnumC17136d0 mo21392b() {
        return this.f55121d;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17128c0
    /* JADX INFO: renamed from: c */
    public final String mo21393c() {
        return this.f55119b;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17128c0
    /* JADX INFO: renamed from: d */
    public final boolean mo21394d() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC17128c0)) {
            return false;
        }
        AbstractC17128c0 abstractC17128c0 = (AbstractC17128c0) obj;
        return this.f55119b.equals(abstractC17128c0.mo21393c()) && !abstractC17128c0.mo21394d() && this.f55120c.equals(abstractC17128c0.mo21391a()) && this.f55121d.equals(abstractC17128c0.mo21392b());
    }

    public final int hashCode() {
        return this.f55121d.hashCode() ^ ((((((this.f55119b.hashCode() ^ 1000003) * 1000003) ^ 1237) * 1000003) ^ this.f55120c.hashCode()) * 583896283);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f55120c);
        String strValueOf2 = String.valueOf(this.f55121d);
        StringBuilder sb2 = new StringBuilder("FileComplianceOptions{fileOwner=");
        C1505A.m2596c(sb2, this.f55119b, ", hasDifferentDmaOwner=false, fileChecks=", strValueOf, ", dataForwardingNotAllowedResolver=null, multipleProductIdGroupsResolver=null, filePurpose=");
        return C2446B.m3847a(sb2, strValueOf2, "}");
    }
}
