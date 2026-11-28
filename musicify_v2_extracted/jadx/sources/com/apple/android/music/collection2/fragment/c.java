package com.apple.android.music.collection2.fragment;

import F7.C1126e;
import Nj.C1699g;
import Nj.G;
import Sa.e0;
import com.apple.android.music.library.fragments.C3625h;
import kotlin.Unit;
import p297o7.E;
import p446w0.C6461n4;
import p506z0.C0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39750c;

    public /* synthetic */ c(Object obj, int i10, Object obj2) {
        this.f39748a = i10;
        this.f39749b = obj;
        this.f39750c = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f39749b;
        Object obj2 = this.f39750c;
        switch (this.f39748a) {
            case 0:
                int i10 = AlbumPageFragment.f39671k;
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj;
                if (albumPageFragment.getActivity() == null) {
                    return Unit.f62964a;
                }
                E eZ1 = albumPageFragment.z1();
                C0 c10 = ((B7.e) obj2).f940a;
                B7.d dVar = (B7.d) c10.getValue();
                String title = dVar != null ? dVar.getTitle() : null;
                B7.d dVar2 = (B7.d) c10.getValue();
                eZ1.N0(title, dVar2 != null ? dVar2.a() : null);
                return Unit.f62964a;
            case 1:
                C6461n4 c6461n4 = (C6461n4) obj2;
                return C1699g.c((G) obj, null, null, new C3625h.a(c6461n4, null), 3).G(new com.apple.android.music.browse.l(c6461n4, 1));
            default:
                ((C1126e) obj).invoke((e0) obj2);
                return Unit.f62964a;
        }
    }
}
