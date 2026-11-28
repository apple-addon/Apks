package p481X3;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import com.apple.android.music.player.queuefa.NewPlayerQueueViewModel;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p196J4.C2806x;
import p620ea.C18261a;
import p639fa.C18435e;
import p987z3.AbstractC25712M;
import p987z3.C25721W;
import p987z3.C25744w;
import p987z3.C25746y;

/* JADX INFO: renamed from: X3.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC7645l implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26068a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f26069b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f26070c;

    public /* synthetic */ RunnableC7645l(Object obj, int i10, Object obj2) {
        this.f26068a = i10;
        this.f26069b = obj;
        this.f26070c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00f4  */
    @Override // java.lang.Runnable
    public final void run() {
        C2806x mediaBrowser;
        boolean z10;
        View viewMo13383E;
        switch (this.f26068a) {
            case 0:
                ((InterfaceC7633J.a) this.f26069b).onVideoSizeChanged((C25721W) this.f26070c);
                return;
            default:
                NewPlayerQueueViewFragment newPlayerQueueViewFragment = (NewPlayerQueueViewFragment) this.f26069b;
                NewPlayerQueueViewFragment.C136983 c136983 = newPlayerQueueViewFragment.f47775w0;
                if (c136983 == null || (mediaBrowser = newPlayerQueueViewFragment.getMediaBrowser()) == null) {
                    return;
                }
                boolean z11 = mediaBrowser.m4108g().getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_EDIT_QUEUE, true);
                if (newPlayerQueueViewFragment.f47774v0) {
                    newPlayerQueueViewFragment.f47765m0 = true;
                    if (newPlayerQueueViewFragment.f47767o0 != null) {
                        newPlayerQueueViewFragment.f47767o0 = Boolean.valueOf(newPlayerQueueViewFragment.f47766n0);
                    }
                    int iM13398e1 = c136983.m13398e1();
                    int iM13400f1 = c136983.m13400f1();
                    C18261a c18261a = newPlayerQueueViewFragment.f47772t0;
                    if (c18261a == null) {
                        C19981l.m26531m("adapter");
                        throw null;
                    }
                    int i10 = c18261a.f58713n;
                    if (iM13398e1 <= i10 && i10 <= iM13400f1 && (viewMo13383E = c136983.mo13383E(i10)) != null) {
                        viewMo13383E.getTop();
                    }
                    ArrayList arrayList = new ArrayList();
                    AbstractC25712M abstractC25712M = (AbstractC25712M) this.f26070c;
                    boolean z12 = false;
                    if (abstractC25712M != null && !abstractC25712M.m32091p()) {
                        AbstractC25712M.d dVar = new AbstractC25712M.d();
                        int iMo3618o = abstractC25712M.mo3618o();
                        for (int iMo4095Z = mediaBrowser.mo4095Z(); iMo4095Z < iMo3618o; iMo4095Z++) {
                            C25744w mediaItem = abstractC25712M.mo3571m(iMo4095Z, dVar, 0L).f88455c;
                            C19981l.m26524f(mediaItem, "mediaItem");
                            C25746y c25746y = mediaItem.f88928d;
                            Bundle bundle = c25746y.f89108J;
                            if (bundle == null || !bundle.getBoolean(MediaSessionConstants.METADATA_KEY_IS_IN_QUEUE_SECTION, false)) {
                                Bundle bundle2 = c25746y.f89108J;
                                if (bundle2 == null || !bundle2.getBoolean(MediaSessionConstants.METADATA_KEY_IS_FROM_CONTINUOUS_PLAYBACK, false)) {
                                    arrayList.add(new C18435e(mediaItem, 7));
                                } else {
                                    arrayList.add(new C18435e(mediaItem, 9));
                                }
                            } else {
                                arrayList.add(new C18435e(mediaItem, 4));
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    boolean z13 = newPlayerQueueViewFragment.f48089b.f47563H == 2;
                    NewPlayerQueueViewModel newPlayerQueueViewModelM17342f2 = newPlayerQueueViewFragment.m17342f2();
                    C13655e1 viewController = newPlayerQueueViewFragment.f48088a;
                    C19981l.m26524f(viewController, "viewController");
                    if (newPlayerQueueViewFragment.getActivity() == null) {
                        z10 = false;
                    } else {
                        C2806x mediaBrowser2 = newPlayerQueueViewFragment.getMediaBrowser();
                        Bundle bundleM4108g = mediaBrowser2 != null ? mediaBrowser2.m4108g() : null;
                        if (bundleM4108g != null) {
                            z10 = bundleM4108g.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_ADD_TO_QUEUE_SECTION);
                        } else {
                            z10 = false;
                        }
                    }
                    if (newPlayerQueueViewFragment.getActivity() != null) {
                        C2806x mediaBrowser3 = newPlayerQueueViewFragment.getMediaBrowser();
                        Bundle bundleM4108g2 = mediaBrowser3 != null ? mediaBrowser3.m4108g() : null;
                        if (bundleM4108g2 != null) {
                            z12 = bundleM4108g2.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_HAS_MULTIPLE_CONTAINERS);
                        }
                    }
                    newPlayerQueueViewModelM17342f2.updateQueue(arrayList, viewController, z13, z10, z12);
                    newPlayerQueueViewFragment.m17342f2().updateContinuePlayingSubtitle(newPlayerQueueViewFragment.m17340e2());
                    C18261a c18261a2 = newPlayerQueueViewFragment.f47772t0;
                    if (c18261a2 != null) {
                        c18261a2.f58710k = z11;
                        return;
                    } else {
                        C19981l.m26531m("adapter");
                        throw null;
                    }
                }
                return;
        }
    }
}
