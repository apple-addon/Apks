package com.apple.android.music.collection2.fragment;

import ai.C8537n;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20238f2;
import la.C20258k2;
import p073D7.C0808n;
import p073D7.InterfaceC0801g;
import p803oi.InterfaceC21237p;
import p817pc.C21574E;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11199i implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40954a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40955b;

    public /* synthetic */ C11199i(int i10, int i11, Object obj) {
        this.f40954a = i11;
        this.f40955b = obj;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f40955b;
        switch (this.f40954a) {
            case 0:
                C0808n identity = (C0808n) obj;
                InterfaceC0801g action = (InterfaceC0801g) obj2;
                int i10 = AlbumPageFragment.f40849k;
                C19981l.m26525g(identity, "identity");
                C19981l.m26525g(action, "action");
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj3;
                albumPageFragment.getClass();
                MediaEntity itemById = albumPageFragment.m15607y1().getItemById(identity.f2713a);
                if (itemById != null) {
                    if (action.equals(InterfaceC0801g.b.f2692a)) {
                        Album data = albumPageFragment.m15607y1().getData();
                        if (data != null) {
                            albumPageFragment.m15608z1().m16082e0(itemById, data);
                        }
                    } else {
                        if (!action.equals(InterfaceC0801g.a.f2691a)) {
                            throw new C8537n();
                        }
                        albumPageFragment.m15608z1().m16074X(itemById);
                    }
                }
                return Unit.f64582a;
            case 1:
                ((Integer) obj2).getClass();
                C20238f2.m26749e((C20258k2) obj3, (InterfaceC25604n) obj, C13017o.m16738m(1));
                return Unit.f64582a;
            default:
                ((Integer) obj2).getClass();
                C21574E.m28268c((ArrayList) obj3, (InterfaceC25604n) obj, C13017o.m16738m(1));
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C11199i(AlbumPageFragment albumPageFragment) {
        this.f40954a = 0;
        this.f40955b = albumPageFragment;
    }
}
