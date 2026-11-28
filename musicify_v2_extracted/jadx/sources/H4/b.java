package H4;

import Q.l;
import Z3.InterfaceC2806n;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import java.util.Objects;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Tf.e, Dh.e {
    public static int a(int i10, int i11, int i12, int i13) {
        return ((i10 * i11) + i12) * i13;
    }

    public static l b(InterfaceC6988n interfaceC6988n) {
        l lVar = new l();
        interfaceC6988n.t(lVar);
        return lVar;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        SVMediaError sVMediaError = (SVMediaError) obj;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        kotlin.jvm.internal.l.d(sVMediaError);
        Objects.toString(sVMediaError.code());
    }

    @Override // Tf.e
    public Object apply(Object obj) {
        return ((InterfaceC2806n) obj).d().getClass().getSimpleName();
    }
}
