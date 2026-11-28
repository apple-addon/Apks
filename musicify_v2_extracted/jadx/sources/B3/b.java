package B3;

import C3.C1004w;
import J3.InterfaceC1328b;
import Ve.InterfaceC2603f;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import java.util.List;
import kotlin.jvm.internal.l;
import p202ja.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Tf.e, C1004w.a, Dh.e, Dh.h, InterfaceC2603f {
    public static String a(String str, int i10, String str2, int i11, String str3) {
        return str + i10 + str2 + i11 + str3;
    }

    public static p413u3.d b(p374s3.a aVar, String str, f0 f0Var, e0.c cVar, p374s3.a aVar2) {
        l.g(aVar, str);
        return new p413u3.d(f0Var, cVar, aVar2);
    }

    @Override // Dh.e
    public void accept(Object obj) {
        MediaLibrary.a behavior = (MediaLibrary.a) obj;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        if (behavior == null) {
            behavior = MediaLibrary.a.AddToFavoritesBehaviorUndecided;
        }
        Y y10 = Y.f60604a;
        l.g(behavior, "behavior");
        Y.f60604a.getClass();
        Y.j().h(Y.f60592D, Integer.valueOf(behavior.ordinal()));
    }

    @Override // Tf.e
    public Object apply(Object obj) {
        return Integer.valueOf(((a) obj).f850r);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    @Override // Dh.h
    public boolean test(Object obj) {
        return !((List) obj).isEmpty();
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(Exception exc) {
    }
}
