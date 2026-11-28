package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.I2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16989I2 extends AbstractC16947C2<Double> {
    @Override // com.google.android.gms.internal.measurement.AbstractC16947C2
    /* JADX INFO: renamed from: c */
    public final Double mo20755c(Object obj) {
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if (obj instanceof String) {
            try {
                return Double.valueOf(Double.parseDouble((String) obj));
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
