package p155H4;

import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0873e;
import p335Q.C4710l;
import p413Tf.InterfaceC6463e;
import p521Z3.InterfaceC8200n;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: H4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1894b implements InterfaceC6463e, InterfaceC0873e {
    /* JADX INFO: renamed from: a */
    public static int m3196a(int i10, int i11, int i12, int i13) {
        return ((i10 * i11) + i12) * i13;
    }

    /* JADX INFO: renamed from: b */
    public static C4710l m3197b(InterfaceC25604n interfaceC25604n) {
        C4710l c4710l = new C4710l();
        interfaceC25604n.mo31830t(c4710l);
        return c4710l;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        SVMediaError sVMediaError = (SVMediaError) obj;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        C19981l.m26522d(sVMediaError);
        Objects.toString(sVMediaError.code());
    }

    @Override // p413Tf.InterfaceC6463e
    public Object apply(Object obj) {
        return ((InterfaceC8200n) obj).m10739d().getClass().getSimpleName();
    }
}
