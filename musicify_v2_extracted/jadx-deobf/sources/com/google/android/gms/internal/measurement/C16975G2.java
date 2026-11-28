package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.G2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16975G2 extends AbstractC16947C2<Long> {
    @Override // com.google.android.gms.internal.measurement.AbstractC16947C2
    /* JADX INFO: renamed from: c */
    public final Long mo20755c(Object obj) {
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof String) {
            try {
                return Long.valueOf(Long.parseLong((String) obj));
            } catch (NumberFormatException unused) {
            }
        }
        String str = this.f54856a.f54912c;
        if (str != null) {
            str.isEmpty();
        }
        String.valueOf(obj);
        return null;
    }
}
