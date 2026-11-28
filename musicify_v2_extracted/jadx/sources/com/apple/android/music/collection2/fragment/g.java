package com.apple.android.music.collection2.fragment;

import kotlin.Unit;
import p221k8.Z0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f39768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f39770d;

    public /* synthetic */ g(int i10, int i11, Object obj, Object obj2) {
        this.f39767a = i11;
        this.f39769c = obj;
        this.f39770d = obj2;
        this.f39768b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f39770d;
        Object obj4 = this.f39769c;
        int i10 = this.f39768b;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        Integer num = (Integer) obj2;
        switch (this.f39767a) {
            case 0:
                num.intValue();
                int i11 = AlbumPageFragment.f39671k;
                ((AlbumPageFragment) obj4).u1((p397t7.e) obj3, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
                break;
            default:
                num.getClass();
                Z0.a(com.apple.android.music.library3.librarypin.o.m(i10 | 1), (O0.i.a) obj4, (String) obj3, interfaceC6988n);
                break;
        }
        return Unit.f62964a;
    }
}
