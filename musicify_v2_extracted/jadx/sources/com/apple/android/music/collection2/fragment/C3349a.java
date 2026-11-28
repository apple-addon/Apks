package com.apple.android.music.collection2.fragment;

import O4.H;
import Rb.C1875d;
import com.apple.android.music.common.fragment.C3464a;
import com.apple.android.music.common.fragment.MusicContentFragment;
import kotlin.Unit;
import p268mh.C5525w;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3349a implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3464a f39742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f39744d;

    public /* synthetic */ C3349a(C3464a c3464a, Object obj, Object obj2, int i10, int i11) {
        this.f39741a = i11;
        this.f39742b = c3464a;
        this.f39743c = obj;
        this.f39744d = obj2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        C3464a c3464a = this.f39742b;
        Object obj3 = this.f39744d;
        Object obj4 = this.f39743c;
        int i10 = this.f39741a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                int i11 = AlbumPageFragment.f39671k;
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) c3464a;
                albumPageFragment.x1((C5525w) obj4, (C1875d) obj3, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(7));
                break;
            default:
                MusicContentFragment musicContentFragment = (MusicContentFragment) c3464a;
                musicContentFragment.h1((H) obj4, (F7.p) obj3, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1));
                break;
        }
        return Unit.f62964a;
    }
}
