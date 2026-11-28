package p195J3;

import android.util.Log;
import java.lang.reflect.Constructor;
import p047C3.C0549w;
import p297O3.C4335r;
import p297O3.C4342y;
import p331Pg.InterfaceC4661a;
import p331Pg.InterfaceC4662b;
import p513Yg.InterfaceC7994a;
import p521Z3.C8197k;
import p521Z3.InterfaceC8200n;

/* JADX INFO: renamed from: J3.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2523s implements C0549w.a, C4342y.d, C8197k.a.InterfaceC26078a, InterfaceC4661a.a {
    @Override // p521Z3.C8197k.a.InterfaceC26078a
    /* JADX INFO: renamed from: a */
    public Constructor mo4030a() {
        if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke(null, new Object[0]))) {
            return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(InterfaceC8200n.class).getConstructor(Integer.TYPE);
        }
        return null;
    }

    @Override // p331Pg.InterfaceC4661a.a
    /* JADX INFO: renamed from: d */
    public void mo2679d(InterfaceC4662b interfaceC4662b) {
        ((InterfaceC7994a) interfaceC4662b.get()).m10458a();
        Log.isLoggable("FirebaseCrashlytics", 3);
    }

    @Override // p297O3.C4342y.d
    public int getScore(Object obj) {
        String str = ((C4335r) obj).f14672a;
        return (str.startsWith("OMX.google") || str.startsWith("c2.android")) ? 1 : 0;
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }
}
