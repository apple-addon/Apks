package p228Kf;

import com.google.android.gms.common.api.Status;
import java.util.Locale;
import ke.C19921b;

/* JADX INFO: renamed from: Kf.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3297c extends C19921b {
    public C3297c(int i10) {
        super(new Status(i10, String.format(Locale.getDefault(), "Age Signals Error: %d", Integer.valueOf(i10)), null, null));
        if (i10 == 0) {
            throw new IllegalArgumentException("errorCode should not be 0.");
        }
    }
}
