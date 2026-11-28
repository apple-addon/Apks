package p457W;

import android.os.Build;
import java.util.Locale;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: W.H0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7291H0 {

    /* JADX INFO: renamed from: a */
    public static final a f24730a;

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    static {
        a aVar;
        String str = Build.FINGERPRINT;
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            C19981l.m26524f(lowerCase, "toLowerCase(...)");
            if (lowerCase.equals("robolectric")) {
                aVar = new a();
            } else {
                aVar = null;
            }
        } else {
            aVar = null;
        }
        f24730a = aVar;
    }

    /* JADX INFO: renamed from: W.H0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC7289G0 {
        @Override // p457W.InterfaceC7289G0
        /* JADX INFO: renamed from: a */
        public final void mo9754a(C7283D0.a aVar) {
        }
    }
}
