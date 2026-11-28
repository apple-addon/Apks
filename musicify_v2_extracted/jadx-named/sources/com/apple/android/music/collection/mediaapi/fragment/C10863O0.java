package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.replayinapp.C14523p;
import com.apple.android.music.replayinapp.InterfaceC14525r;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p398T0.InterfaceC6251o;
import p418U.InterfaceC6502E;
import p803oi.InterfaceC21233l;
import p930wa.InterfaceC24556B0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.O0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10863O0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f39998a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f39999b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f40000c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f40001d;

    public /* synthetic */ C10863O0(Object obj, Object obj2, Object obj3, int i10) {
        this.f39998a = i10;
        this.f39999b = obj;
        this.f40000c = obj2;
        this.f40001d = obj3;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f40001d;
        Object obj3 = this.f40000c;
        Object obj4 = this.f39999b;
        switch (this.f39998a) {
            case 0:
                MediaEntity entity = (MediaEntity) obj;
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                C19981l.m26525g(entity, "entity");
                ((InterfaceC6251o) obj4).mo8556x(false);
                AudioPreviewViewModel audioPreviewViewModel = (AudioPreviewViewModel) obj3;
                MediaEntity value = audioPreviewViewModel.getItemPreviewed().getValue();
                audioPreviewViewModel.playPreviewForEntity(entity);
                ClickEvent.ClickActionType clickActionType = value == entity ? ClickEvent.ClickActionType.PAUSE : ClickEvent.ClickActionType.PREVIEW;
                ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                String id2 = entity.getId();
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj2;
                playlistEditFragment.getClass();
                PlaylistEditFragment.m15514C1(playlistEditFragment, clickTargetType, clickActionType, "", id2, PlaylistEditFragment.m15516z1(entity, clickTargetType, null), null, C13449BR.repeatActionAllowed);
                break;
            default:
                InterfaceC6502E LazyRow = (InterfaceC6502E) obj;
                C19981l.m26525g(LazyRow, "$this$LazyRow");
                InterfaceC14525r.c cVar = (InterfaceC14525r.c) obj4;
                List<InterfaceC24556B0> list = cVar.f49905a;
                LazyRow.mo8745b(list.size(), null, new C14523p.d(list), new C1852h(2039820996, new C14523p.e(list, (InterfaceC24556B0) obj3, (InterfaceC21233l) obj2, cVar), true));
                break;
        }
        return Unit.f64582a;
    }
}
