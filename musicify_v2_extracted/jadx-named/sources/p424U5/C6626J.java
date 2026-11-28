package p424U5;

import android.text.TextUtils;
import bi.C10055G;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.concerts.ConcertHubFragment;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.player.C13583A;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p503Y5.C7919b;
import p689i7.EnumC19125j;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p828q7.EnumC21868l;
import p984z0.C25549S;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: U5.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6626J implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22379a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f22380b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f22381c;

    public /* synthetic */ C6626J(Object obj, int i10, Object obj2) {
        this.f22379a = i10;
        this.f22380b = obj;
        this.f22381c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        MediaEntity[] mediaEntityArr;
        Object obj2 = this.f22381c;
        Object obj3 = this.f22380b;
        switch (this.f22379a) {
            case 0:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                ((C6634S) obj3).f22399b.insert(_connection, (C6665z) obj2);
                return Unit.f64582a;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                ((InterfaceC25623t0) obj3).setValue(bool);
                ((InterfaceC25623t0) obj2).setValue(EnumC21868l.NONE);
                return Unit.f64582a;
            case 2:
                C7919b.b.C26068b error = (C7919b.b.C26068b) obj;
                C19981l.m26525g(error, "error");
                error.f27092b.f61145c.getMessage();
                String str = (String) ((InterfaceC25623t0) obj2).getValue();
                EnumC11551N enumC11551N = EnumC11551N.INSTANCE;
                MediaEntity mediaEntity = (MediaEntity) obj3;
                mediaEntity.getTitle();
                EnumC11551N.INSTANCE.getClass();
                String strM15826t = EnumC11551N.m15826t(mediaEntity);
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strM15826t)) {
                    EnumC19125j.INSTANCE.m25368v(strM15826t);
                }
                return Unit.f64582a;
            case 3:
                PlayerLyricsViewModel.C13896e highlightProps = (PlayerLyricsViewModel.C13896e) obj;
                C19981l.m26525g(highlightProps, "highlightProps");
                ((C13583A) obj3).m17179W((C13583A.a) obj2, highlightProps.f48401a, highlightProps.f48402b, highlightProps.f48405e, highlightProps.f48408h);
                return Unit.f64582a;
            default:
                C25549S DisposableEffect = (C25549S) obj;
                int i10 = ConcertHubFragment.f43952d;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                ConcertHubFragment concertHubFragment = (ConcertHubFragment) obj3;
                if (concertHubFragment.m16212t1().getShowDateBottomSheetState().getValue().booleanValue() || !((mediaEntityArr = (MediaEntity[]) ((InterfaceC25623t0) obj2).getValue()) == null || mediaEntityArr.length == 0)) {
                    C13332c.m16938i(concertHubFragment, C10055G.m14318o(new Pair(Event.PAGE_DISPLAY_TYPE, "cardView")));
                } else {
                    C13332c.m16938i(concertHubFragment, null);
                }
                return new ConcertHubFragment.C12203b();
        }
    }
}
