package com.apple.android.music.common;

import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.room.PaginatedPathRoomFragment;
import com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p814p7.C21528a;

/* JADX INFO: renamed from: com.apple.android.music.common.G0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11503G0 implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41642a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f41643b;

    public /* synthetic */ C11503G0(Object obj, int i10) {
        this.f41642a = i10;
        this.f41643b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        Object obj2 = this.f41643b;
        switch (this.f41642a) {
            case 0:
                C11590T0 result = (C11590T0) obj;
                int i10 = SwipingAddDownloadStateButton.f41849L;
                C19981l.m26525g(result, "result");
                SwipingAddDownloadStateButton swipingAddDownloadStateButton = (SwipingAddDownloadStateButton) obj2;
                if (swipingAddDownloadStateButton.isAttachedToWindow()) {
                    MediaEntity mediaEntity = (MediaEntity) result.f41892c;
                    if (result.f41890a == EnumC11592U0.SUCCESS && mediaEntity != null) {
                        swipingAddDownloadStateButton.item = mediaEntity;
                        swipingAddDownloadStateButton.m15872q(mediaEntity);
                        break;
                    }
                }
                break;
            default:
                List list = (List) obj;
                int i11 = PaginatedPathRoomFragment.f49961j;
                C19981l.m26522d(list);
                ((PaginatedPathRoomEpoxyController) obj2).updateViewController(new C21528a((MediaEntity[]) list.toArray(new MediaEntity[0]), null, null));
                break;
        }
    }
}
