package com.apple.android.music.collection.mediaapi.fragment;

import V0.AbstractC2555v;
import android.view.ViewGroup;
import com.apple.android.music.common.NavTabsViewModel;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl;
import eightbitlab.com.blurview.BlurView;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import p338q8.Q4;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3295k0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39207c;

    public /* synthetic */ C3295k0(Object obj, int i10, Object obj2) {
        this.f39205a = i10;
        this.f39206b = obj;
        this.f39207c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        int i10;
        Object obj2 = this.f39207c;
        Object obj3 = this.f39206b;
        switch (this.f39205a) {
            case 0:
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                ((PlaylistEditCoverFragment) obj3).y1((Boolean) obj2);
                return Unit.f62964a;
            case 1:
                p252m1.A lc2 = (p252m1.A) obj;
                kotlin.jvm.internal.l.g(lc2, "lc");
                ((NavTabsViewModel) obj3).setTopNavTabsCoordinates(lc2);
                long jA = lc2.a();
                Q4 q10 = ((MusicContentFragment) obj2).f41442a;
                if (q10 == null) {
                    kotlin.jvm.internal.l.m("binding");
                    throw null;
                }
                BlurView blurView = q10.f70873f0;
                if (blurView != null && (blurView.getWidth() != (i10 = (int) (jA >> 32)) || blurView.getHeight() != ((int) (jA & 4294967295L)))) {
                    ViewGroup.LayoutParams layoutParams = blurView.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    layoutParams.width = i10;
                    layoutParams.height = (int) (jA & 4294967295L);
                    blurView.setLayoutParams(layoutParams);
                }
                return Unit.f62964a;
            case 2:
                return EmojiDao_Impl.getEmojiByCodePoints$lambda$7((String) obj3, (List) obj2, (p295o5.a) obj);
            default:
                X0.e record = (X0.e) obj;
                kotlin.jvm.internal.l.g(record, "$this$record");
                p268mh.z zVar = (p268mh.z) obj3;
                X0.e.J1(record, zVar.f65623c, 0L, 0L, 0.0f, null, null, zVar.f65622b, 62);
                X0.e.J1(record, (AbstractC2555v) obj2, 0L, 0L, 0.0f, null, null, 6, 62);
                return Unit.f62964a;
        }
    }
}
