package U5;

import android.text.TextUtils;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.concerts.ConcertHubFragment;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22098c;

    public /* synthetic */ J(Object obj, int i10, Object obj2) {
        this.f22096a = i10;
        this.f22097b = obj;
        this.f22098c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        MediaEntity[] mediaEntityArr;
        Object obj2 = this.f22098c;
        Object obj3 = this.f22097b;
        switch (this.f22096a) {
            case 0:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                ((S) obj3).f22116b.insert(_connection, (z) obj2);
                return Unit.f62964a;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                ((InterfaceC7000t0) obj3).setValue(bool);
                ((InterfaceC7000t0) obj2).setValue(p337q7.l.NONE);
                return Unit.f62964a;
            case 2:
                Y5.b.AbstractC0289b.C0290b error = (Y5.b.AbstractC0289b.C0290b) obj;
                kotlin.jvm.internal.l.g(error, "error");
                error.f26729b.f59582c.getMessage();
                String str = (String) ((InterfaceC7000t0) obj2).getValue();
                com.apple.android.music.common.N n10 = com.apple.android.music.common.N.INSTANCE;
                MediaEntity mediaEntity = (MediaEntity) obj3;
                mediaEntity.getTitle();
                com.apple.android.music.common.N.INSTANCE.getClass();
                String strT = com.apple.android.music.common.N.t(mediaEntity);
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strT)) {
                    p179i7.j.INSTANCE.v(strT);
                }
                return Unit.f62964a;
            case 3:
                PlayerLyricsViewModel.e highlightProps = (PlayerLyricsViewModel.e) obj;
                kotlin.jvm.internal.l.g(highlightProps, "highlightProps");
                ((com.apple.android.music.player.A) obj3).W((com.apple.android.music.player.A.a) obj2, highlightProps.f47123a, highlightProps.f47124b, highlightProps.f47127e, highlightProps.f47130h);
                return Unit.f62964a;
            default:
                p506z0.S DisposableEffect = (p506z0.S) obj;
                int i10 = ConcertHubFragment.f42745d;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                ConcertHubFragment concertHubFragment = (ConcertHubFragment) obj3;
                if (concertHubFragment.t1().getShowDateBottomSheetState().getValue().booleanValue() || !((mediaEntityArr = (MediaEntity[]) ((InterfaceC7000t0) obj2).getValue()) == null || mediaEntityArr.length == 0)) {
                    com.apple.android.music.metrics.c.i(concertHubFragment, p042bi.G.o(new Pair(Event.PAGE_DISPLAY_TYPE, "cardView")));
                } else {
                    com.apple.android.music.metrics.c.i(concertHubFragment, null);
                }
                return new ConcertHubFragment.b();
        }
    }
}
