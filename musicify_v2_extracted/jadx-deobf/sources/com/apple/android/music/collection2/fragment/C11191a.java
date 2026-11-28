package com.apple.android.music.collection2.fragment;

import com.apple.android.music.common.fragment.C11883a;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import mh.C20704w;
import p116F7.C1333p;
import p298O4.C4351H;
import p368Rb.C5058d;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11191a implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40921a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11883a f40922b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f40923c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f40924d;

    public /* synthetic */ C11191a(C11883a c11883a, Object obj, Object obj2, int i10, int i11) {
        this.f40921a = i11;
        this.f40922b = c11883a;
        this.f40923c = obj;
        this.f40924d = obj2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        C11883a c11883a = this.f40922b;
        Object obj3 = this.f40924d;
        Object obj4 = this.f40923c;
        int i10 = this.f40921a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                int i11 = AlbumPageFragment.f40849k;
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) c11883a;
                albumPageFragment.m15606x1((C20704w) obj4, (C5058d) obj3, interfaceC25604n, C13017o.m16738m(7));
                break;
            default:
                MusicContentFragment musicContentFragment = (MusicContentFragment) c11883a;
                musicContentFragment.m16022h1((C4351H) obj4, (C1333p) obj3, interfaceC25604n, C13017o.m16738m(1));
                break;
        }
        return Unit.f64582a;
    }
}
