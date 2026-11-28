package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J2 extends C2<Boolean> {
    @Override // com.google.android.gms.internal.measurement.C2
    public final Boolean c(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (C4611h2.f53770c.matcher(str).matches()) {
                return Boolean.TRUE;
            }
            if (C4611h2.f53771d.matcher(str).matches()) {
                return Boolean.FALSE;
            }
        }
        String str2 = this.f53415a.f53471c;
        if (str2 != null) {
            str2.isEmpty();
        }
        String.valueOf(obj);
        return null;
    }
}
