package I3;

import C3.C0988f;
import C3.InterfaceC1001t;
import C3.RunnableC0985c;
import android.os.Looper;
import com.apple.android.music.commerce.activities.StoreBaseActivity;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;

/* JADX INFO: renamed from: I3.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1303y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7188b;

    public /* synthetic */ RunnableC1303y(Object obj, int i10) {
        this.f7187a = i10;
        this.f7188b = obj;
    }

    /* JADX WARN: Type inference failed for: r4v8, types: [T, java.lang.Integer, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        Integer num;
        int i10 = 0;
        Object obj = this.f7188b;
        switch (this.f7187a) {
            case 0:
                androidx.media3.exoplayer.c cVar = (androidx.media3.exoplayer.c) obj;
                cVar.getClass();
                int i11 = C3.d0.f1720a;
                int iGenerateAudioSessionId = A3.j.a(cVar.f31717e).generateAudioSessionId();
                if (iGenerateAudioSessionId == -1) {
                    iGenerateAudioSessionId = 0;
                }
                C0988f<Integer> c0988f = cVar.f31686C;
                c0988f.getClass();
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper == c0988f.f1742b.getLooper()) {
                    num = c0988f.f1744d;
                } else {
                    F3.m.y(looperMyLooper == c0988f.f1741a.getLooper());
                    num = c0988f.f1745e;
                }
                if (num.intValue() != iGenerateAudioSessionId) {
                    ?? ValueOf = Integer.valueOf(iGenerateAudioSessionId);
                    c0988f.f1745e = ValueOf;
                    RunnableC0985c runnableC0985c = new RunnableC0985c(c0988f, i10, (Object) ValueOf);
                    InterfaceC1001t interfaceC1001t = c0988f.f1742b;
                    if (interfaceC1001t.getLooper().getThread().isAlive()) {
                        interfaceC1001t.post(runnableC0985c);
                    }
                    cVar.E0(1, 10, Integer.valueOf(iGenerateAudioSessionId));
                    cVar.E0(2, 10, Integer.valueOf(iGenerateAudioSessionId));
                    return;
                }
                return;
            case 1:
                ((X3.k) obj).f25692o--;
                return;
            case 2:
                int i12 = StoreBaseActivity.f39972n0;
                ((Ck.I) obj).invoke(Boolean.FALSE);
                return;
            case 3:
                NewPlayerQueueViewFragment newPlayerQueueViewFragment = (NewPlayerQueueViewFragment) obj;
                NewPlayerQueueViewFragment.AnonymousClass3 anonymousClass3 = newPlayerQueueViewFragment.f46504w0;
                if (anonymousClass3 != null) {
                    p100ea.a aVar = newPlayerQueueViewFragment.f46501t0;
                    if (aVar != null) {
                        anonymousClass3.u1(aVar.f57197n + 1, 0);
                        return;
                    } else {
                        kotlin.jvm.internal.l.m("adapter");
                        throw null;
                    }
                }
                return;
            default:
                ((AudioRendererEventListener.EventDispatcher) obj).lambda$renderedFirstFrame$6();
                return;
        }
    }
}
