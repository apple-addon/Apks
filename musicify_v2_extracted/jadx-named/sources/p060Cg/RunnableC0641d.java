package p060Cg;

import android.media.metrics.PlaybackStateEvent;
import android.util.Log;
import androidx.media3.exoplayer.C9200c;
import androidx.media3.exoplayer.drm.InterfaceC9211j;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.concurrent.CountDownLatch;
import p047C3.C0519d0;
import p082Dg.C0864h;
import p101Ed.EnumC1063e;
import p101Ed.InterfaceC1066h;
import p163Hd.C1961x;
import p163Hd.C1962y;
import p174I3.C2208b;
import p195J3.C2473O0;
import p452Ve.C7202l;
import p481X3.C7632I;
import p978yg.AbstractC25403F;
import vg.C23807z;

/* JADX INFO: renamed from: Cg.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC0641d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2153a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2154b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f2155c;

    public /* synthetic */ RunnableC0641d(Object obj, int i10, Object obj2) {
        this.f2153a = i10;
        this.f2154b = obj;
        this.f2155c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f2155c;
        Object obj2 = this.f2154b;
        switch (this.f2153a) {
            case 0:
                C0642e c0642e = (C0642e) obj2;
                c0642e.getClass();
                try {
                    InterfaceC1066h<AbstractC25403F> interfaceC1066h = c0642e.f2163h;
                    EnumC1063e enumC1063e = EnumC1063e.HIGHEST;
                    if (interfaceC1066h instanceof C1961x) {
                        C1962y.m3269a().f6359d.m6068a(((C1961x) interfaceC1066h).f6350a.m3266e(enumC1063e), 1);
                    } else if (Log.isLoggable("TRuntime.".concat("ForcedSender"), 5)) {
                        String.format("Expected instance of `TransportImpl`, got `%s`.", interfaceC1066h);
                    }
                    break;
                } catch (Exception unused) {
                }
                ((CountDownLatch) obj).countDown();
                break;
            case 1:
                ((C2473O0) obj2).f8007d.reportPlaybackStateEvent((PlaybackStateEvent) obj);
                break;
            case 2:
                C7632I c7632i = (C7632I) obj2;
                c7632i.getClass();
                int i10 = C0519d0.f1713a;
                C9200c.a.m12875a(C9200c.this.f32159G, (C2208b) obj);
                break;
            case 3:
                InterfaceC9211j.a aVar = (InterfaceC9211j.a) obj2;
                ((InterfaceC9211j) obj).onDrmKeysRestored(aVar.f32417a, aVar.f32418b);
                break;
            case 4:
                ((FirebaseMessaging) obj2).lambda$deleteToken$9((C7202l) obj);
                break;
            default:
                ((C23807z) obj2).m30168a((C0864h) obj);
                break;
        }
    }
}
