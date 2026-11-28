package W;

import android.os.Build;
import java.util.Locale;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f24410a;

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    static {
        a aVar;
        String str = Build.FINGERPRINT;
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.l.f(lowerCase, "toLowerCase(...)");
            if (lowerCase.equals("robolectric")) {
                aVar = new a();
            } else {
                aVar = null;
            }
        } else {
            aVar = null;
        }
        f24410a = aVar;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements G0 {
        @Override // W.G0
        public final void a(D0.a aVar) {
        }
    }
}
