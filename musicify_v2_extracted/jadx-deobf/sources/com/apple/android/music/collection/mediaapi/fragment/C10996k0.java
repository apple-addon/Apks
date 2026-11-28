package com.apple.android.music.collection.mediaapi.fragment;

import android.view.ViewGroup;
import com.apple.android.music.common.NavTabsViewModel;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.data.emoji.p584db.dao.EmojiDao_Impl;
import eightbitlab.com.blurview.BlurView;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20707z;
import p438V0.AbstractC7014v;
import p478X0.InterfaceC7568e;
import p757m1.InterfaceC20458A;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22146Q4;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10996k0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40383a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40384b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f40385c;

    public /* synthetic */ C10996k0(Object obj, int i10, Object obj2) {
        this.f40383a = i10;
        this.f40384b = obj;
        this.f40385c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        int i10;
        Object obj2 = this.f40385c;
        Object obj3 = this.f40384b;
        switch (this.f40383a) {
            case 0:
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                ((PlaylistEditCoverFragment) obj3).m15512y1((Boolean) obj2);
                return Unit.f64582a;
            case 1:
                InterfaceC20458A lc2 = (InterfaceC20458A) obj;
                C19981l.m26525g(lc2, "lc");
                ((NavTabsViewModel) obj3).setTopNavTabsCoordinates(lc2);
                long jMo26997a = lc2.mo26997a();
                AbstractC22146Q4 abstractC22146Q4 = ((MusicContentFragment) obj2).f42634a;
                if (abstractC22146Q4 == null) {
                    C19981l.m26531m("binding");
                    throw null;
                }
                BlurView blurView = abstractC22146Q4.f72581f0;
                if (blurView != null && (blurView.getWidth() != (i10 = (int) (jMo26997a >> 32)) || blurView.getHeight() != ((int) (jMo26997a & 4294967295L)))) {
                    ViewGroup.LayoutParams layoutParams = blurView.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    layoutParams.width = i10;
                    layoutParams.height = (int) (jMo26997a & 4294967295L);
                    blurView.setLayoutParams(layoutParams);
                }
                return Unit.f64582a;
            case 2:
                return EmojiDao_Impl.getEmojiByCodePoints$lambda$7((String) obj3, (List) obj2, (InterfaceC21050a) obj);
            default:
                InterfaceC7568e record = (InterfaceC7568e) obj;
                C19981l.m26525g(record, "$this$record");
                C20707z c20707z = (C20707z) obj3;
                InterfaceC7568e.m10037J1(record, c20707z.f67279c, 0L, 0L, 0.0f, null, null, c20707z.f67278b, 62);
                InterfaceC7568e.m10037J1(record, (AbstractC7014v) obj2, 0L, 0L, 0.0f, null, null, 6, 62);
                return Unit.f64582a;
        }
    }
}
