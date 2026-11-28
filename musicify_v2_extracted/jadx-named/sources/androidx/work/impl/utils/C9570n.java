package androidx.work.impl.utils;

import androidx.lifecycle.InterfaceC9131C;
import androidx.work.impl.WorkDatabase;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.FcKind;
import java.util.HashMap;
import kotlin.Unit;
import p212K.C3059w0;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: androidx.work.impl.utils.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9570n implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34630a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f34631b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f34632c;

    public /* synthetic */ C9570n(Object obj, int i10, Object obj2) {
        this.f34630a = i10;
        this.f34631b = obj;
        this.f34632c = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f34632c;
        Object obj2 = this.f34631b;
        switch (this.f34630a) {
            case 0:
                return ((C3059w0) obj2).invoke((WorkDatabase) obj);
            case 1:
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                ((InterfaceC21222a) obj2).invoke();
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj;
                playlistEditFragment.m15518D1();
                PlaylistEditFragment.m15514C1(playlistEditFragment, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION, playlistEditFragment.getMetricPageId(), null, null, FcKind.MULTIPLY_RADIO_LIST);
                return Unit.f64582a;
            default:
                return ListenNowEpoxyController.mUpcomingEventsLiveData_delegate$lambda$6((InterfaceC9131C) obj2, (ListenNowEpoxyController) obj);
        }
    }
}
