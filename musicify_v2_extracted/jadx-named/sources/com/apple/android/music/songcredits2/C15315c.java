package com.apple.android.music.songcredits2;

import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.collection2.fragment.C11192b;
import com.apple.android.music.connect.activity.C12290b;
import com.apple.android.music.p586ui.modal.C15375H;
import com.apple.android.music.p586ui.modal.C15406X;
import com.apple.android.music.p586ui.modal.C15410Z;
import com.apple.android.music.p586ui.modal.C15417b1;
import com.apple.android.music.p586ui.modal.C15419c0;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p112F3.C1255m;
import p228Kf.C3300f;
import p294O0.InterfaceC4280i;
import p539a0.C8365h;
import p693ib.C19133a;
import p693ib.InterfaceC19134b;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.songcredits2.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C15315c extends C19980k implements InterfaceC21237p<InterfaceC19134b.c, Integer, Unit> {
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC19134b.c cVar, Integer num) {
        InterfaceC19134b.c p8 = cVar;
        num.intValue();
        C19981l.m26525g(p8, "p0");
        SongCreditsFragment songCreditsFragment = (SongCreditsFragment) this.receiver;
        int i10 = SongCreditsFragment.f51896d;
        Context contextRequireContext = songCreditsFragment.requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        C12290b c12290b = new C12290b(songCreditsFragment, 1);
        float f10 = C15375H.f52059g;
        C15410Z c15410z = new C15410Z("report_concern", new C15406X(Integer.valueOf(R.drawable.ic_actionsheet_report), null, null, null, C1255m.m2189c(contextRequireContext.getColor(R.color.label_color)), f10, 0.0f, null, null, false, null, null, null, 1048526), new C15419c0(null, contextRequireContext.getString(R.string.profile_report_concern), C1255m.m2189c(contextRequireContext.getColor(R.color.label_color)), null, 0, 121), new C11192b(c12290b, 2, p8), 0);
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        songCreditsFragment.showModalBottomSheet(new C19133a(C0354c.m568l(c15410z), null, aVar, new C15417b1(new C15406X(null, p8.f61325d, null, C3300f.m5179f(aVar, C8365h.f29043a), 0L, C15375H.f52056d, 0.0f, null, null, false, null, null, null, 1048533), new C15419c0(null, p8.f61327f, C1255m.m2189c(contextRequireContext.getColor(R.color.label_color)), null, 0, 121), null, null, null, 28), 2));
        return Unit.f64582a;
    }
}
