package com.apple.android.music.connect.activity;

import E1.M;
import Nj.G;
import Yb.f;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.radio3.RadioScheduleFragment;
import com.apple.android.music.songcredits2.SongCreditsFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f42931b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f42930a = i10;
        this.f42931b = obj;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f42931b;
        switch (this.f42930a) {
            case 0:
                return ReportConcernViewModel.requestConcernsFromBag$lambda$5$lambda$4((ReportConcernViewModel) obj3, (Throwable) obj, (G) obj2);
            case 1:
                String songId = (String) obj;
                int i10 = SongCreditsFragment.f50525d;
                l.g(songId, "songId");
                SongCreditsFragment songCreditsFragment = (SongCreditsFragment) obj3;
                f.dismissModalBottomSheet$default(songCreditsFragment, null, 1, null);
                songCreditsFragment.getClass();
                Bundle bundle = new Bundle();
                DialogHostFragmentKt.b(bundle);
                bundle.putString(ReportConcernViewModel.BUNDLE_KEY_CONCERN_TYPE, p240l8.a.CONCERN_TYPE_CREDIT_ARTIST.toString());
                bundle.putString(ReportConcernViewModel.REQUEST_PARAM_CREDITS_SONG_ID, songId);
                bundle.putString(ReportConcernViewModel.REQUEST_PARAM_CREDITS_ARTIST_ID, (String) obj2);
                M9.p.p(M.g(songCreditsFragment), R.id.report_concern_fragment, bundle, null, null, 12);
                return Unit.f62964a;
            default:
                int iIntValue = ((Integer) obj).intValue();
                List entities = (List) obj2;
                int i11 = RadioScheduleFragment.f48281d;
                l.g(entities, "entities");
                RadioScheduleFragment radioScheduleFragment = (RadioScheduleFragment) obj3;
                radioScheduleFragment.onLockupLongClicked(iIntValue, radioScheduleFragment.w1(entities), null);
                return Unit.f62964a;
        }
    }
}
