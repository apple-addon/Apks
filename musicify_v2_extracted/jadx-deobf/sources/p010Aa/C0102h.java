package p010Aa;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.C8878g;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.data.emoji.p584db.dao.EmojiDao_Impl;
import com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl;
import com.apple.android.music.room2.InterfaceC14612b;
import com.apple.android.music.room2.PathRoomFragment;
import com.apple.android.music.storeapi.model.BagConfig;
import eightbitlab.com.blurview.BlurTarget;
import eightbitlab.com.blurview.BlurView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p234L0.C3419l;
import p234L0.InterfaceC3421n;
import p295O1.C4296j;
import p295O1.C4298l;
import p418U.InterfaceC6502E;
import p419U0.C6543c;
import p457W.C7357v0;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20458A;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p828q7.EnumC21868l;
import p829q8.AbstractC22101Na;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Aa.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0102h implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f354a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f355b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f356c;

    public /* synthetic */ C0102h(Object obj, int i10, Object obj2) {
        this.f354a = i10;
        this.f355b = obj;
        this.f356c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f356c;
        Object obj3 = this.f355b;
        switch (this.f354a) {
            case 0:
                InterfaceC6502E StackedListScreen = (InterfaceC6502E) obj;
                C19981l.m26525g(StackedListScreen, "$this$StackedListScreen");
                InterfaceC14612b.c cVar = (InterfaceC14612b.c) obj2;
                ((PathRoomFragment) obj3).headers(StackedListScreen, cVar.f50056b, cVar.f50057c, cVar.f50058d);
                return Unit.f64582a;
            case 1:
                Context context = (Context) obj;
                C19981l.m26525g(context, "context");
                BlurView blurView = ((AbstractC22101Na) C8878g.m11715d(LayoutInflater.from(context), R.layout.option_button_blur, null, false, C8878g.f31039b)).f72367X;
                View decorView = ((Activity) obj3).getWindow().getDecorView();
                C19981l.m26524f(decorView, "getDecorView(...)");
                blurView.m24335b((BlurTarget) obj2).mo3102c().mo3103d(decorView.getBackground());
                return blurView;
            case 2:
                InterfaceC20458A it = (InterfaceC20458A) obj;
                C19981l.m26525g(it, "it");
                ((InterfaceC25623t0) obj3).setValue(new C6543c(it.mo26995I(0L)));
                ((InterfaceC25623t0) obj2).setValue(new C4298l(it.mo26997a()));
                return Unit.f64582a;
            case 3:
                return new C7357v0((InterfaceC3421n) obj3, (Map) obj, (C3419l) obj2);
            case 4:
                AbstractC20556y0.a aVar = (AbstractC20556y0.a) obj;
                ArrayList arrayList = (ArrayList) obj3;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        Pair pair = (Pair) arrayList.get(i10);
                        AbstractC20556y0.a.m27087j(aVar, (AbstractC20556y0) pair.component1(), ((C4296j) pair.component2()).f14583a);
                    }
                }
                ArrayList arrayList2 = (ArrayList) obj2;
                if (arrayList2 != null) {
                    int size2 = arrayList2.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        Pair pair2 = (Pair) arrayList2.get(i11);
                        AbstractC20556y0 abstractC20556y0 = (AbstractC20556y0) pair2.component1();
                        InterfaceC21222a interfaceC21222a = (InterfaceC21222a) pair2.component2();
                        AbstractC20556y0.a.m27087j(aVar, abstractC20556y0, interfaceC21222a != null ? ((C4296j) interfaceC21222a.invoke()).f14583a : 0L);
                    }
                }
                return Unit.f64582a;
            case 5:
                EnumC21868l multiSelectMode = (EnumC21868l) obj;
                C19981l.m26525g(multiSelectMode, "multiSelectMode");
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                ((InterfaceC25623t0) obj2).setValue(multiSelectMode);
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj3;
                if (multiSelectMode == EnumC21868l.SELECT_ALL) {
                    playlistEditFragment.m15517A1().selectAllForDeletion(true);
                } else if (multiSelectMode == EnumC21868l.DESELECT_ALL) {
                    playlistEditFragment.m15517A1().selectAllForDeletion(false);
                }
                return Unit.f64582a;
            case 6:
                return EmojiDao_Impl.insert$lambda$1((EmojiDao_Impl) obj3, (List) obj2, (InterfaceC21050a) obj);
            default:
                return PlaybackStoreConfigurationImpl.populateHlsAssetUrls$lambda$0((PlaybackStoreConfigurationImpl) obj3, (InterfaceC21238q) obj2, (BagConfig) obj);
        }
    }
}
