package com.apple.android.music.collection2.fragment;

import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.ArrayList;
import kotlin.Unit;
import p242la.f2;
import p242la.k2;
import p322pc.E;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39775b;

    public /* synthetic */ i(int i10, int i11, Object obj) {
        this.f39774a = i11;
        this.f39775b = obj;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f39775b;
        switch (this.f39774a) {
            case 0:
                D7.n identity = (D7.n) obj;
                D7.g action = (D7.g) obj2;
                int i10 = AlbumPageFragment.f39671k;
                kotlin.jvm.internal.l.g(identity, "identity");
                kotlin.jvm.internal.l.g(action, "action");
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj3;
                albumPageFragment.getClass();
                MediaEntity itemById = albumPageFragment.y1().getItemById(identity.f2711a);
                if (itemById != null) {
                    if (action.equals(D7.g.b.f2690a)) {
                        Album data = albumPageFragment.y1().getData();
                        if (data != null) {
                            albumPageFragment.z1().e0(itemById, data);
                        }
                    } else {
                        if (!action.equals(D7.g.a.f2689a)) {
                            throw new p020ai.n();
                        }
                        albumPageFragment.z1().X(itemById);
                    }
                }
                return Unit.f62964a;
            case 1:
                ((Integer) obj2).getClass();
                f2.e((k2) obj3, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                return Unit.f62964a;
            default:
                ((Integer) obj2).getClass();
                E.c((ArrayList) obj3, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                return Unit.f62964a;
        }
    }

    public /* synthetic */ i(AlbumPageFragment albumPageFragment) {
        this.f39774a = 0;
        this.f39775b = albumPageFragment;
    }
}
