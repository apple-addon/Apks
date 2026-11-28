package p268Mf;

import com.google.android.gms.common.api.Status;
import java.util.HashMap;
import java.util.Locale;
import ke.C19921b;
import p174I3.C2212d;
import p288Nf.C3990a;

/* JADX INFO: renamed from: Mf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3721a extends C19921b {

    /* JADX INFO: renamed from: b */
    public final Exception f12638b;

    /* JADX WARN: Code duplicated, block: B:8:0x002e  */
    /* JADX WARN: Illegal instructions before constructor call */
    public C3721a(int i10, Exception exc) {
        String strM3577d;
        Locale locale = Locale.ROOT;
        HashMap map = C3990a.f13604a;
        Integer numValueOf = Integer.valueOf(i10);
        if (map.containsKey(numValueOf)) {
            HashMap map2 = C3990a.f13605b;
            if (map2.containsKey(numValueOf)) {
                strM3577d = C2212d.m3577d((String) map.get(numValueOf), " (https://developer.android.com/google/play/integrity/reference/com/google/android/play/core/integrity/model/StandardIntegrityErrorCode.html#", (String) map2.get(numValueOf), ")");
            } else {
                strM3577d = "";
            }
        } else {
            strM3577d = "";
        }
        super(new Status(i10, "Standard Integrity API error (" + i10 + "): " + strM3577d + ".", null, null));
        if (i10 == 0) {
            throw new IllegalArgumentException("ErrorCode should not be 0.");
        }
        this.f12638b = exc;
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        return this.f12638b;
    }
}
