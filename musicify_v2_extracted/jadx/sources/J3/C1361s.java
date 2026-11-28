package J3;

import C3.C1004w;
import Z3.C2803k;
import Z3.InterfaceC2806n;
import android.util.Log;
import java.lang.reflect.Constructor;

/* JADX INFO: renamed from: J3.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1361s implements C1004w.a, O3.y.d, C2803k.a.InterfaceC0312a, Pg.a.InterfaceC0161a {
    @Override // Z3.C2803k.a.InterfaceC0312a
    public Constructor a() {
        if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke(null, new Object[0]))) {
            return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(InterfaceC2806n.class).getConstructor(Integer.TYPE);
        }
        return null;
    }

    @Override // Pg.a.InterfaceC0161a
    public void d(Pg.b bVar) {
        ((Yg.a) bVar.get()).a();
        Log.isLoggable("FirebaseCrashlytics", 3);
    }

    @Override // O3.y.d
    public int getScore(Object obj) {
        String str = ((O3.r) obj).f14487a;
        return (str.startsWith("OMX.google") || str.startsWith("c2.android")) ? 1 : 0;
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }
}
