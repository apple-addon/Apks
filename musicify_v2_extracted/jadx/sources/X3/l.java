package X3;

import J4.C1483x;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.player.e1;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import com.apple.android.music.player.queuefa.NewPlayerQueueViewModel;
import java.util.ArrayList;
import p509z3.C7059w;
import p509z3.M;
import p509z3.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25724c;

    public /* synthetic */ l(Object obj, int i10, Object obj2) {
        this.f25722a = i10;
        this.f25723b = obj;
        this.f25724c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00f4  */
    @Override // java.lang.Runnable
    public final void run() {
        C1483x mediaBrowser;
        boolean z10;
        View viewE;
        switch (this.f25722a) {
            case 0:
                ((J.a) this.f25723b).onVideoSizeChanged((W) this.f25724c);
                return;
            default:
                NewPlayerQueueViewFragment newPlayerQueueViewFragment = (NewPlayerQueueViewFragment) this.f25723b;
                NewPlayerQueueViewFragment.AnonymousClass3 anonymousClass3 = newPlayerQueueViewFragment.f46504w0;
                if (anonymousClass3 == null || (mediaBrowser = newPlayerQueueViewFragment.getMediaBrowser()) == null) {
                    return;
                }
                boolean z11 = mediaBrowser.g().getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_EDIT_QUEUE, true);
                if (newPlayerQueueViewFragment.f46503v0) {
                    newPlayerQueueViewFragment.f46494m0 = true;
                    if (newPlayerQueueViewFragment.f46496o0 != null) {
                        newPlayerQueueViewFragment.f46496o0 = Boolean.valueOf(newPlayerQueueViewFragment.f46495n0);
                    }
                    int iE1 = anonymousClass3.e1();
                    int iF1 = anonymousClass3.f1();
                    p100ea.a aVar = newPlayerQueueViewFragment.f46501t0;
                    if (aVar == null) {
                        kotlin.jvm.internal.l.m("adapter");
                        throw null;
                    }
                    int i10 = aVar.f57197n;
                    if (iE1 <= i10 && i10 <= iF1 && (viewE = anonymousClass3.E(i10)) != null) {
                        viewE.getTop();
                    }
                    ArrayList arrayList = new ArrayList();
                    M m10 = (M) this.f25724c;
                    boolean z12 = false;
                    if (m10 != null && !m10.p()) {
                        M.d dVar = new M.d();
                        int iO = m10.o();
                        for (int iZ = mediaBrowser.Z(); iZ < iO; iZ++) {
                            C7059w mediaItem = m10.m(iZ, dVar, 0L).f86534c;
                            kotlin.jvm.internal.l.f(mediaItem, "mediaItem");
                            p509z3.y yVar = mediaItem.f86992d;
                            Bundle bundle = yVar.f87167J;
                            if (bundle == null || !bundle.getBoolean(MediaSessionConstants.METADATA_KEY_IS_IN_QUEUE_SECTION, false)) {
                                Bundle bundle2 = yVar.f87167J;
                                if (bundle2 == null || !bundle2.getBoolean(MediaSessionConstants.METADATA_KEY_IS_FROM_CONTINUOUS_PLAYBACK, false)) {
                                    arrayList.add(new p121fa.e(mediaItem, 7));
                                } else {
                                    arrayList.add(new p121fa.e(mediaItem, 9));
                                }
                            } else {
                                arrayList.add(new p121fa.e(mediaItem, 4));
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    boolean z13 = newPlayerQueueViewFragment.f46817b.f46293H == 2;
                    NewPlayerQueueViewModel newPlayerQueueViewModelF2 = newPlayerQueueViewFragment.f2();
                    e1 viewController = newPlayerQueueViewFragment.f46816a;
                    kotlin.jvm.internal.l.f(viewController, "viewController");
                    if (newPlayerQueueViewFragment.getActivity() == null) {
                        z10 = false;
                    } else {
                        C1483x mediaBrowser2 = newPlayerQueueViewFragment.getMediaBrowser();
                        Bundle bundleG = mediaBrowser2 != null ? mediaBrowser2.g() : null;
                        if (bundleG != null) {
                            z10 = bundleG.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_ADD_TO_QUEUE_SECTION);
                        } else {
                            z10 = false;
                        }
                    }
                    if (newPlayerQueueViewFragment.getActivity() != null) {
                        C1483x mediaBrowser3 = newPlayerQueueViewFragment.getMediaBrowser();
                        Bundle bundleG2 = mediaBrowser3 != null ? mediaBrowser3.g() : null;
                        if (bundleG2 != null) {
                            z12 = bundleG2.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_HAS_MULTIPLE_CONTAINERS);
                        }
                    }
                    newPlayerQueueViewModelF2.updateQueue(arrayList, viewController, z13, z10, z12);
                    newPlayerQueueViewFragment.f2().updateContinuePlayingSubtitle(newPlayerQueueViewFragment.e2());
                    p100ea.a aVar2 = newPlayerQueueViewFragment.f46501t0;
                    if (aVar2 != null) {
                        aVar2.f57195k = z11;
                        return;
                    } else {
                        kotlin.jvm.internal.l.m("adapter");
                        throw null;
                    }
                }
                return;
        }
    }
}
