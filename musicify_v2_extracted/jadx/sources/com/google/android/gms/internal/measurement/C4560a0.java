package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4560a0 extends AbstractC4574c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f53675b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EnumC4588e0 f53676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final EnumC4581d0 f53677d;

    public C4560a0(EnumC4588e0 enumC4588e0, EnumC4581d0 enumC4581d0) {
        this.f53676c = enumC4588e0;
        this.f53677d = enumC4581d0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4574c0
    public final EnumC4588e0 a() {
        return this.f53676c;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4574c0
    public final EnumC4581d0 b() {
        return this.f53677d;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4574c0
    public final String c() {
        return this.f53675b;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4574c0
    public final boolean d() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC4574c0)) {
            return false;
        }
        AbstractC4574c0 abstractC4574c0 = (AbstractC4574c0) obj;
        return this.f53675b.equals(abstractC4574c0.c()) && !abstractC4574c0.d() && this.f53676c.equals(abstractC4574c0.a()) && this.f53677d.equals(abstractC4574c0.b());
    }

    public final int hashCode() {
        return this.f53677d.hashCode() ^ ((((((this.f53675b.hashCode() ^ 1000003) * 1000003) ^ 1237) * 1000003) ^ this.f53676c.hashCode()) * 583896283);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f53676c);
        String strValueOf2 = String.valueOf(this.f53677d);
        StringBuilder sb2 = new StringBuilder("FileComplianceOptions{fileOwner=");
        G4.A.c(sb2, this.f53675b, ", hasDifferentDmaOwner=false, fileChecks=", strValueOf, ", dataForwardingNotAllowedResolver=null, multipleProductIdGroupsResolver=null, filePurpose=");
        return J3.B.a(sb2, strValueOf2, "}");
    }
}
