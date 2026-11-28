package com.apple.android.music.songcredits2;

import F3.m;
import Kf.f;
import O0.i;
import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.collection2.fragment.C3350b;
import com.apple.android.music.ui.modal.C4091c0;
import com.apple.android.music.ui.modal.H;
import com.apple.android.music.ui.modal.X;
import com.apple.android.music.ui.modal.Z;
import com.apple.android.music.ui.modal.b1;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.l;
import p003a0.h;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c extends C5267k implements p<ib.b.c, Integer, Unit> {
    @Override // p308oi.p
    public final Unit invoke(ib.b.c cVar, Integer num) {
        ib.b.c p8 = cVar;
        num.intValue();
        l.g(p8, "p0");
        SongCreditsFragment songCreditsFragment = (SongCreditsFragment) this.receiver;
        int i10 = SongCreditsFragment.f50525d;
        Context contextRequireContext = songCreditsFragment.requireContext();
        l.f(contextRequireContext, "requireContext(...)");
        com.apple.android.music.connect.activity.b bVar = new com.apple.android.music.connect.activity.b(songCreditsFragment, 1);
        float f10 = H.f50686g;
        Z z10 = new Z("report_concern", new X(Integer.valueOf(R.drawable.ic_actionsheet_report), null, null, null, m.c(contextRequireContext.getColor(R.color.label_color)), f10, 0.0f, null, null, false, null, null, null, 1048526), new C4091c0(null, contextRequireContext.getString(R.string.profile_report_concern), m.c(contextRequireContext.getColor(R.color.label_color)), null, 0, 121), new C3350b(bVar, 2, p8), 0);
        i.a aVar = i.a.f14365a;
        songCreditsFragment.showModalBottomSheet(new p183ib.a(Bd.c.l(z10), null, aVar, new b1(new X(null, p8.f59757d, null, f.f(aVar, h.f28635a), 0L, H.f50683d, 0.0f, null, null, false, null, null, null, 1048533), new C4091c0(null, p8.f59759f, m.c(contextRequireContext.getColor(R.color.label_color)), null, 0, 121), null, null, null, 28), 2));
        return Unit.f62964a;
    }
}
