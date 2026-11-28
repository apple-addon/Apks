package p174I3;

import android.os.Looper;
import androidx.media3.exoplayer.C9200c;
import com.apple.android.music.commerce.activities.StoreBaseActivity;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import kotlin.jvm.internal.C19981l;
import p003A3.C0055j;
import p047C3.C0519d0;
import p047C3.C0522f;
import p047C3.InterfaceC0546t;
import p047C3.RunnableC0516c;
import p064Ck.C0661I;
import p112F3.C1255m;
import p481X3.C7644k;
import p620ea.C18261a;

/* JADX INFO: renamed from: I3.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2254y implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7261a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7262b;

    public /* synthetic */ RunnableC2254y(Object obj, int i10) {
        this.f7261a = i10;
        this.f7262b = obj;
    }

    /* JADX WARN: Type inference failed for: r4v8, types: [T, java.lang.Integer, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        Integer num;
        int i10 = 0;
        Object obj = this.f7262b;
        switch (this.f7261a) {
            case 0:
                C9200c c9200c = (C9200c) obj;
                c9200c.getClass();
                int i11 = C0519d0.f1713a;
                int iGenerateAudioSessionId = C0055j.m141a(c9200c.f32186e).generateAudioSessionId();
                if (iGenerateAudioSessionId == -1) {
                    iGenerateAudioSessionId = 0;
                }
                C0522f<Integer> c0522f = c9200c.f32155C;
                c0522f.getClass();
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper == c0522f.f1736b.getLooper()) {
                    num = c0522f.f1738d;
                } else {
                    C1255m.m2211y(looperMyLooper == c0522f.f1735a.getLooper());
                    num = c0522f.f1739e;
                }
                if (num.intValue() != iGenerateAudioSessionId) {
                    ?? ValueOf = Integer.valueOf(iGenerateAudioSessionId);
                    c0522f.f1739e = ValueOf;
                    RunnableC0516c runnableC0516c = new RunnableC0516c(c0522f, i10, (Object) ValueOf);
                    InterfaceC0546t interfaceC0546t = c0522f.f1736b;
                    if (interfaceC0546t.getLooper().getThread().isAlive()) {
                        interfaceC0546t.post(runnableC0516c);
                    }
                    c9200c.m12856E0(1, 10, Integer.valueOf(iGenerateAudioSessionId));
                    c9200c.m12856E0(2, 10, Integer.valueOf(iGenerateAudioSessionId));
                    return;
                }
                return;
            case 1:
                ((C7644k) obj).f26038o--;
                return;
            case 2:
                int i12 = StoreBaseActivity.f41152n0;
                ((C0661I) obj).invoke(Boolean.FALSE);
                return;
            case 3:
                NewPlayerQueueViewFragment newPlayerQueueViewFragment = (NewPlayerQueueViewFragment) obj;
                NewPlayerQueueViewFragment.C136983 c136983 = newPlayerQueueViewFragment.f47775w0;
                if (c136983 != null) {
                    C18261a c18261a = newPlayerQueueViewFragment.f47772t0;
                    if (c18261a != null) {
                        c136983.mo13417u1(c18261a.f58713n + 1, 0);
                        return;
                    } else {
                        C19981l.m26531m("adapter");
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
