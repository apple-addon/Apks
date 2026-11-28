package com.apple.android.music.connect.activity;

import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.radio3.RadioScheduleFragment;
import com.apple.android.music.songcredits2.SongCreditsFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p262M9.C3671p;
import p292Nj.InterfaceC4052G;
import p508Yb.AbstractC7972f;
import p748l8.EnumC20133a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.connect.activity.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12290b implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f44138a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f44139b;

    public /* synthetic */ C12290b(Object obj, int i10) {
        this.f44138a = i10;
        this.f44139b = obj;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f44139b;
        switch (this.f44138a) {
            case 0:
                return ReportConcernViewModel.requestConcernsFromBag$lambda$5$lambda$4((ReportConcernViewModel) obj3, (Throwable) obj, (InterfaceC4052G) obj2);
            case 1:
                String songId = (String) obj;
                int i10 = SongCreditsFragment.f51896d;
                C19981l.m26525g(songId, "songId");
                SongCreditsFragment songCreditsFragment = (SongCreditsFragment) obj3;
                AbstractC7972f.dismissModalBottomSheet$default(songCreditsFragment, null, 1, null);
                songCreditsFragment.getClass();
                Bundle bundle = new Bundle();
                DialogHostFragmentKt.m15259b(bundle);
                bundle.putString(ReportConcernViewModel.BUNDLE_KEY_CONCERN_TYPE, EnumC20133a.CONCERN_TYPE_CREDIT_ARTIST.toString());
                bundle.putString(ReportConcernViewModel.REQUEST_PARAM_CREDITS_SONG_ID, songId);
                bundle.putString(ReportConcernViewModel.REQUEST_PARAM_CREDITS_ARTIST_ID, (String) obj2);
                C3671p.m5699p(C0953M.m1666g(songCreditsFragment), R.id.report_concern_fragment, bundle, null, null, 12);
                return Unit.f64582a;
            default:
                int iIntValue = ((Integer) obj).intValue();
                List entities = (List) obj2;
                int i11 = RadioScheduleFragment.f49582d;
                C19981l.m26525g(entities, "entities");
                RadioScheduleFragment radioScheduleFragment = (RadioScheduleFragment) obj3;
                radioScheduleFragment.onLockupLongClicked(iIntValue, radioScheduleFragment.m17709w1(entities), null);
                return Unit.f64582a;
        }
    }
}
