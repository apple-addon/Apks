package com.google.android.gms.internal.measurement;

import J3.C1344j;
import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4680r2 extends M2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f53871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Tf.r<Tf.h<A2>> f53872b;

    public C4680r2(Context context, Tf.r<Tf.h<A2>> rVar) {
        this.f53871a = context;
        this.f53872b = rVar;
    }

    @Override // com.google.android.gms.internal.measurement.M2
    public final Context a() {
        return this.f53871a;
    }

    @Override // com.google.android.gms.internal.measurement.M2
    public final Tf.r<Tf.h<A2>> b() {
        return this.f53872b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof M2)) {
            return false;
        }
        M2 m10 = (M2) obj;
        if (!this.f53871a.equals(m10.a())) {
            return false;
        }
        Tf.r<Tf.h<A2>> rVar = this.f53872b;
        if (rVar == null) {
            return m10.b() == null;
        }
        return rVar.equals(m10.b());
    }

    public final int hashCode() {
        int iHashCode = (this.f53871a.hashCode() ^ 1000003) * 1000003;
        Tf.r<Tf.h<A2>> rVar = this.f53872b;
        return (rVar == null ? 0 : rVar.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        return C1344j.e("FlagsContext{context=", String.valueOf(this.f53871a), ", hermeticFileOverrides=", String.valueOf(this.f53872b), "}");
    }
}
