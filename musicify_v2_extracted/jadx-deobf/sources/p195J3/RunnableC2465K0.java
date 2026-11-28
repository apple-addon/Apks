package p195J3;

import android.media.metrics.TrackChangeEvent;
import com.apple.android.music.player.fragment.C13663C;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC22570oa;

/* JADX INFO: renamed from: J3.K0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2465K0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7975a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7976b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f7977c;

    public /* synthetic */ RunnableC2465K0(Object obj, int i10, Object obj2) {
        this.f7975a = i10;
        this.f7976b = obj;
        this.f7977c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        switch (this.f7975a) {
            case 0:
                ((C2473O0) this.f7976b).f8007d.reportTrackChangeEvent((TrackChangeEvent) this.f7977c);
                return;
            default:
                AbstractC22570oa abstractC22570oa = ((NewPlayerQueueViewFragment) this.f7977c).f47770r0;
                if (abstractC22570oa != null) {
                    ((C13663C) this.f7976b).mo13323c(abstractC22570oa.f74847c0, 0, 0);
                    return;
                } else {
                    C19981l.m26531m("queueSheetBinding");
                    throw null;
                }
        }
    }
}
