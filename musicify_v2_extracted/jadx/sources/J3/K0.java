package J3;

import android.media.metrics.TrackChangeEvent;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import p338q8.AbstractC6046oa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7888c;

    public /* synthetic */ K0(Object obj, int i10, Object obj2) {
        this.f7886a = i10;
        this.f7887b = obj;
        this.f7888c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        switch (this.f7886a) {
            case 0:
                ((O0) this.f7887b).f7918d.reportTrackChangeEvent((TrackChangeEvent) this.f7888c);
                return;
            default:
                AbstractC6046oa abstractC6046oa = ((NewPlayerQueueViewFragment) this.f7888c).f46499r0;
                if (abstractC6046oa != null) {
                    ((com.apple.android.music.player.fragment.C) this.f7887b).c(abstractC6046oa.f73139c0, 0, 0);
                    return;
                } else {
                    kotlin.jvm.internal.l.m("queueSheetBinding");
                    throw null;
                }
        }
    }
}
