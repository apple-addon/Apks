package Mf;

import I3.C1283d;
import com.google.android.gms.common.api.Status;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p227ke.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Exception f12485b;

    /* JADX WARN: Code duplicated, block: B:8:0x002e  */
    /* JADX WARN: Illegal instructions before constructor call */
    public a(int i10, Exception exc) {
        String strD;
        Locale locale = Locale.ROOT;
        HashMap map = Nf.a.f13434a;
        Integer numValueOf = Integer.valueOf(i10);
        if (map.containsKey(numValueOf)) {
            HashMap map2 = Nf.a.f13435b;
            if (map2.containsKey(numValueOf)) {
                strD = C1283d.d((String) map.get(numValueOf), " (https://developer.android.com/google/play/integrity/reference/com/google/android/play/core/integrity/model/StandardIntegrityErrorCode.html#", (String) map2.get(numValueOf), ")");
            } else {
                strD = "";
            }
        } else {
            strD = "";
        }
        super(new Status(i10, "Standard Integrity API error (" + i10 + "): " + strD + ".", null, null));
        if (i10 == 0) {
            throw new IllegalArgumentException("ErrorCode should not be 0.");
        }
        this.f12485b = exc;
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        return this.f12485b;
    }
}
