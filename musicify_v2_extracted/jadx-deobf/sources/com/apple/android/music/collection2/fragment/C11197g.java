package com.apple.android.music.collection2.fragment;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p731k8.C19767Z0;
import p803oi.InterfaceC21237p;
import p880t7.C23295e;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11197g implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40947a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f40948b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f40949c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f40950d;

    public /* synthetic */ C11197g(int i10, int i11, Object obj, Object obj2) {
        this.f40947a = i11;
        this.f40949c = obj;
        this.f40950d = obj2;
        this.f40948b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f40950d;
        Object obj4 = this.f40949c;
        int i10 = this.f40948b;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        Integer num = (Integer) obj2;
        switch (this.f40947a) {
            case 0:
                num.intValue();
                int i11 = AlbumPageFragment.f40849k;
                ((AlbumPageFragment) obj4).m15603u1((C23295e) obj3, interfaceC25604n, C13017o.m16738m(i10 | 1));
                break;
            default:
                num.getClass();
                C19767Z0.m26298a(C13017o.m16738m(i10 | 1), (InterfaceC4280i.a) obj4, (String) obj3, interfaceC25604n);
                break;
        }
        return Unit.f64582a;
    }
}
