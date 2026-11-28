package com.apple.android.music.collection.mediaapi.viewmodel;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.K;
import androidx.lifecycle.d0;
import com.apple.android.music.commerce.activities.StoreBaseActivity;
import com.apple.android.music.common.actionsheet.S;
import com.apple.android.music.common.actionsheet.ShareSheetViewModel;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39647b;

    public /* synthetic */ u(Object obj, int i10) {
        this.f39646a = i10;
        this.f39647b = obj;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        Object obj2 = this.f39647b;
        switch (this.f39646a) {
            case 0:
                SelectPlaylistViewModel.liveDataObserver$lambda$4((SelectPlaylistViewModel) obj2, (MediaApiSearchResultsResponse) obj);
                break;
            case 1:
                int i10 = StoreBaseActivity.f39972n0;
                ((StoreBaseActivity) obj2).h0((I7.b) obj);
                break;
            default:
                com.apple.android.mediaservices.utils.b bVar = (com.apple.android.mediaservices.utils.b) obj;
                String str = S.f40853j;
                S s10 = (S) obj2;
                if (bVar != null && !bVar.b()) {
                    String str2 = s10.f40860e == null ? "story" : "lyric";
                    Context contextRequireContext = s10.requireContext();
                    d0 d0Var = s10.f40857b;
                    CollectionItemView itemToShare = ((ShareSheetViewModel) d0Var.getValue()).getItemToShare();
                    CollectionItemView shareOptionItem = ((ShareSheetViewModel) d0Var.getValue()).getShareOptionItem();
                    com.apple.android.music.metrics.b bVar2 = com.apple.android.music.metrics.b.INSTANCE;
                    HashMap map = new HashMap();
                    if (itemToShare != null) {
                        map.put("kind", com.apple.android.music.metrics.b.q(itemToShare));
                    }
                    com.apple.android.music.metrics.b.u(contextRequireContext, ClickEvent.ClickTargetType.app, ClickEvent.ClickActionType.SHARE, shareOptionItem.getId(), null, null, map, null, str2);
                    try {
                        s10.startActivityForResult((Intent) bVar.a(), 3434);
                        Objects.toString(bVar.a());
                        break;
                    } catch (ActivityNotFoundException unused) {
                    }
                }
                ExtensionsKt.w(s10);
                break;
        }
    }
}
