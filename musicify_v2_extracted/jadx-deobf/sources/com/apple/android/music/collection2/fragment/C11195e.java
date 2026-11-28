package com.apple.android.music.collection2.fragment;

import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.Album;
import kotlin.Unit;
import p282N8.C3932d;
import p294O0.InterfaceC4280i;
import p731k8.C19758W0;
import p731k8.C19792f2;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11195e implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40940a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40941b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f40942c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f40943d;

    public /* synthetic */ C11195e(Object obj, Object obj2, Object obj3, int i10, int i11) {
        this.f40940a = i11;
        this.f40941b = obj;
        this.f40942c = obj2;
        this.f40943d = obj3;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f40941b;
        Object obj4 = this.f40943d;
        Object obj5 = this.f40942c;
        int i10 = this.f40940a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                int i11 = AlbumPageFragment.f40849k;
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj3;
                albumPageFragment.m15602t1((C3932d) obj5, (Album) obj4, interfaceC25604n, C13017o.m16738m(1));
                break;
            case 1:
                C19758W0.m26296b((String) obj3, (ConcertHubLocationPickerFragment.C12209a) obj5, (InterfaceC21233l) obj4, interfaceC25604n, C13017o.m16738m(1));
                break;
            default:
                InterfaceC4280i.a aVar = (InterfaceC4280i.a) obj3;
                C19792f2.m26306a(aVar, (String) obj5, (InterfaceC21222a) obj4, interfaceC25604n, C13017o.m16738m(1));
                break;
        }
        return Unit.f64582a;
    }
}
