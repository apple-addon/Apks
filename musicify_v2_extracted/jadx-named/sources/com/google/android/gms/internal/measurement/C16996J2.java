package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.J2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16996J2 extends AbstractC16947C2<Boolean> {
    @Override // com.google.android.gms.internal.measurement.AbstractC16947C2
    /* JADX INFO: renamed from: c */
    public final Boolean mo20755c(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (C17169h2.f55214c.matcher(str).matches()) {
                return Boolean.TRUE;
            }
            if (C17169h2.f55215d.matcher(str).matches()) {
                return Boolean.FALSE;
            }
        }
        String str2 = this.f54856a.f54912c;
        if (str2 != null) {
            str2.isEmpty();
        }
        String.valueOf(obj);
        return null;
    }
}
