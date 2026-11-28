package androidx.work.impl.utils;

import K.C1566w0;
import androidx.lifecycle.C;
import androidx.work.impl.WorkDatabase;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.model.FcKind;
import java.util.HashMap;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f34110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f34111c;

    public /* synthetic */ n(Object obj, int i10, Object obj2) {
        this.f34109a = i10;
        this.f34110b = obj;
        this.f34111c = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f34111c;
        Object obj2 = this.f34110b;
        switch (this.f34109a) {
            case 0:
                return ((C1566w0) obj2).invoke((WorkDatabase) obj);
            case 1:
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                ((p308oi.a) obj2).invoke();
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj;
                playlistEditFragment.D1();
                PlaylistEditFragment.C1(playlistEditFragment, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION, playlistEditFragment.getMetricPageId(), null, null, FcKind.MULTIPLY_RADIO_LIST);
                return Unit.f62964a;
            default:
                return ListenNowEpoxyController.mUpcomingEventsLiveData_delegate$lambda$6((C) obj2, (ListenNowEpoxyController) obj);
        }
    }
}
