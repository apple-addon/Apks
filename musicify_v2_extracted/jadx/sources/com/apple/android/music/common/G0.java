package com.apple.android.music.common;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.room.PaginatedPathRoomFragment;
import com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class G0 implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f40458b;

    public /* synthetic */ G0(Object obj, int i10) {
        this.f40457a = i10;
        this.f40458b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        Object obj2 = this.f40458b;
        switch (this.f40457a) {
            case 0:
                T0 result = (T0) obj;
                int i10 = SwipingAddDownloadStateButton.f40662L;
                kotlin.jvm.internal.l.g(result, "result");
                SwipingAddDownloadStateButton swipingAddDownloadStateButton = (SwipingAddDownloadStateButton) obj2;
                if (swipingAddDownloadStateButton.isAttachedToWindow()) {
                    MediaEntity mediaEntity = (MediaEntity) result.f40704c;
                    if (result.f40702a == U0.SUCCESS && mediaEntity != null) {
                        swipingAddDownloadStateButton.item = mediaEntity;
                        swipingAddDownloadStateButton.q(mediaEntity);
                        break;
                    }
                }
                break;
            default:
                List list = (List) obj;
                int i11 = PaginatedPathRoomFragment.f48601j;
                kotlin.jvm.internal.l.d(list);
                ((PaginatedPathRoomEpoxyController) obj2).updateViewController(new p318p7.a((MediaEntity[]) list.toArray(new MediaEntity[0]), null, null));
                break;
        }
    }
}
