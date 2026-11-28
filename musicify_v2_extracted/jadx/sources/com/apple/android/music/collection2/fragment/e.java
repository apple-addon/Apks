package com.apple.android.music.collection2.fragment;

import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import com.apple.android.music.mediaapi.models.Album;
import kotlin.Unit;
import p221k8.W0;
import p221k8.f2;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f39763d;

    public /* synthetic */ e(Object obj, Object obj2, Object obj3, int i10, int i11) {
        this.f39760a = i11;
        this.f39761b = obj;
        this.f39762c = obj2;
        this.f39763d = obj3;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f39761b;
        Object obj4 = this.f39763d;
        Object obj5 = this.f39762c;
        int i10 = this.f39760a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                int i11 = AlbumPageFragment.f39671k;
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj3;
                albumPageFragment.t1((N8.d) obj5, (Album) obj4, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1));
                break;
            case 1:
                W0.b((String) obj3, (ConcertHubLocationPickerFragment.a) obj5, (p308oi.l) obj4, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1));
                break;
            default:
                O0.i.a aVar = (O0.i.a) obj3;
                f2.a(aVar, (String) obj5, (p308oi.a) obj4, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1));
                break;
        }
        return Unit.f62964a;
    }
}
