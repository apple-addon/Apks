package Cg;

import C3.d0;
import Ed.h;
import Hd.x;
import Hd.y;
import I3.C1280b;
import J3.O0;
import Ve.l;
import X3.I;
import android.media.metrics.PlaybackStateEvent;
import android.util.Log;
import androidx.media3.exoplayer.drm.j;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.concurrent.CountDownLatch;
import p443vg.z;
import p501yg.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2158c;

    public /* synthetic */ d(Object obj, int i10, Object obj2) {
        this.f2156a = i10;
        this.f2157b = obj;
        this.f2158c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f2158c;
        Object obj2 = this.f2157b;
        switch (this.f2156a) {
            case 0:
                e eVar = (e) obj2;
                eVar.getClass();
                try {
                    h<F> hVar = eVar.f2166h;
                    Ed.e eVar2 = Ed.e.HIGHEST;
                    if (hVar instanceof x) {
                        y.a().f6305d.a(((x) hVar).f6296a.e(eVar2), 1);
                    } else if (Log.isLoggable("TRuntime.".concat("ForcedSender"), 5)) {
                        String.format("Expected instance of `TransportImpl`, got `%s`.", hVar);
                    }
                    break;
                } catch (Exception unused) {
                }
                ((CountDownLatch) obj).countDown();
                break;
            case 1:
                ((O0) obj2).f7918d.reportPlaybackStateEvent((PlaybackStateEvent) obj);
                break;
            case 2:
                I i10 = (I) obj2;
                i10.getClass();
                int i11 = d0.f1720a;
                androidx.media3.exoplayer.c.a.a(androidx.media3.exoplayer.c.this.f31690G, (C1280b) obj);
                break;
            case 3:
                j.a aVar = (j.a) obj2;
                ((j) obj).onDrmKeysRestored(aVar.f31941a, aVar.f31942b);
                break;
            case 4:
                ((FirebaseMessaging) obj2).lambda$deleteToken$9((l) obj);
                break;
            default:
                ((z) obj2).a((Dg.h) obj);
                break;
        }
    }
}
