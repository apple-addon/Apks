package com.apple.android.music.collection2.fragment;

import com.apple.android.music.browse.C10648l;
import com.apple.android.music.library.fragments.C12751h;
import kotlin.Unit;
import p029B7.C0260e;
import p029B7.InterfaceC0259d;
import p116F7.C1322e;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p388Sa.C5798e0;
import p792o7.C21062E;
import p803oi.InterfaceC21222a;
import p920w0.C24154n4;
import p984z0.C25512C0;

/* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11193c implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40928a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40929b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f40930c;

    public /* synthetic */ C11193c(Object obj, int i10, Object obj2) {
        this.f40928a = i10;
        this.f40929b = obj;
        this.f40930c = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f40929b;
        Object obj2 = this.f40930c;
        switch (this.f40928a) {
            case 0:
                int i10 = AlbumPageFragment.f40849k;
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj;
                if (albumPageFragment.getActivity() == null) {
                    return Unit.f64582a;
                }
                C21062E c21062eM15608z1 = albumPageFragment.m15608z1();
                C25512C0 c25512c0 = ((C0260e) obj2).f922a;
                InterfaceC0259d interfaceC0259d = (InterfaceC0259d) c25512c0.getValue();
                String title = interfaceC0259d != null ? interfaceC0259d.getTitle() : null;
                InterfaceC0259d interfaceC0259d2 = (InterfaceC0259d) c25512c0.getValue();
                c21062eM15608z1.m27834N0(title, interfaceC0259d2 != null ? interfaceC0259d2.mo519a() : null);
                return Unit.f64582a;
            case 1:
                C24154n4 c24154n4 = (C24154n4) obj2;
                return C4101g.m6221c((InterfaceC4052G) obj, null, null, new C12751h.a(c24154n4, null), 3).mo6129G(new C10648l(c24154n4, 1));
            default:
                ((C1322e) obj).invoke((C5798e0) obj2);
                return Unit.f64582a;
        }
    }
}
