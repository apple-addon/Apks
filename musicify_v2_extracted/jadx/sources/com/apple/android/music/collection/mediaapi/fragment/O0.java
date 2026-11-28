package com.apple.android.music.collection.mediaapi.fragment;

import T0.InterfaceC2347o;
import com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f38828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f38829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f38830d;

    public /* synthetic */ O0(Object obj, Object obj2, Object obj3, int i10) {
        this.f38827a = i10;
        this.f38828b = obj;
        this.f38829c = obj2;
        this.f38830d = obj3;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f38830d;
        Object obj3 = this.f38829c;
        Object obj4 = this.f38828b;
        switch (this.f38827a) {
            case 0:
                MediaEntity entity = (MediaEntity) obj;
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                kotlin.jvm.internal.l.g(entity, "entity");
                ((InterfaceC2347o) obj4).x(false);
                AudioPreviewViewModel audioPreviewViewModel = (AudioPreviewViewModel) obj3;
                MediaEntity value = audioPreviewViewModel.getItemPreviewed().getValue();
                audioPreviewViewModel.playPreviewForEntity(entity);
                ClickEvent.ClickActionType clickActionType = value == entity ? ClickEvent.ClickActionType.PAUSE : ClickEvent.ClickActionType.PREVIEW;
                ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                String id2 = entity.getId();
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj2;
                playlistEditFragment.getClass();
                PlaylistEditFragment.C1(playlistEditFragment, clickTargetType, clickActionType, "", id2, PlaylistEditFragment.z1(entity, clickTargetType, null), null, BR.repeatActionAllowed);
                break;
            default:
                U.E LazyRow = (U.E) obj;
                kotlin.jvm.internal.l.g(LazyRow, "$this$LazyRow");
                com.apple.android.music.replayinapp.r.c cVar = (com.apple.android.music.replayinapp.r.c) obj4;
                List<p456wa.B0> list = cVar.f48547a;
                LazyRow.b(list.size(), null, new com.apple.android.music.replayinapp.p.d(list), new H0.h(2039820996, new com.apple.android.music.replayinapp.p.e(list, (p456wa.B0) obj3, (p308oi.l) obj2, cVar), true));
                break;
        }
        return Unit.f62964a;
    }
}
