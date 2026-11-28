package com.apple.android.music.settings2.fragment;

import ac.C8478e;
import ac.C8480g;
import com.apple.android.music.R;
import kotlin.Unit;
import p151H0.C1852h;
import p295O1.C4303q;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14970r {

    /* JADX INFO: renamed from: a */
    public static final C1852h f50938a = new C1852h(-1717667485, a.f50940a, false);

    /* JADX INFO: renamed from: b */
    public static final C1852h f50939b = new C1852h(-955786174, b.f50941a, false);

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f50940a = new a();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C8480g.m10975a(null, C4303q.m6520s(interfaceC25604n2, R.string.transfer_error_download_in_progress_dialog_title), null, 0L, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.r$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final b f50941a = new b();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C8478e.m10974a(null, C4303q.m6520s(interfaceC25604n2, R.string.transfer_error_download_in_progress_dialog_text), null, 0L, 0, interfaceC25604n2, 0, 29);
            }
            return Unit.f64582a;
        }
    }
}
