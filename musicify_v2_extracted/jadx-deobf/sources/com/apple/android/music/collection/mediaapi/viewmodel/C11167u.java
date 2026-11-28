package com.apple.android.music.collection.mediaapi.viewmodel;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.mediaservices.utils.C10530b;
import com.apple.android.music.commerce.activities.StoreBaseActivity;
import com.apple.android.music.common.actionsheet.C11639S;
import com.apple.android.music.common.actionsheet.ShareSheetViewModel;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.HashMap;
import java.util.Objects;
import p178I7.C2315b;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11167u implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40824a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40825b;

    public /* synthetic */ C11167u(Object obj, int i10) {
        this.f40824a = i10;
        this.f40825b = obj;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        Object obj2 = this.f40825b;
        switch (this.f40824a) {
            case 0:
                SelectPlaylistViewModel.liveDataObserver$lambda$4((SelectPlaylistViewModel) obj2, (MediaApiSearchResultsResponse) obj);
                break;
            case 1:
                int i10 = StoreBaseActivity.f41152n0;
                ((StoreBaseActivity) obj2).mo15643h0((C2315b) obj);
                break;
            default:
                C10530b c10530b = (C10530b) obj;
                String str = C11639S.f42043j;
                C11639S c11639s = (C11639S) obj2;
                if (c10530b != null && !c10530b.m15175b()) {
                    String str2 = c11639s.f42051e == null ? "story" : "lyric";
                    Context contextRequireContext = c11639s.requireContext();
                    C9163d0 c9163d0 = c11639s.f42048b;
                    CollectionItemView itemToShare = ((ShareSheetViewModel) c9163d0.getValue()).getItemToShare();
                    CollectionItemView shareOptionItem = ((ShareSheetViewModel) c9163d0.getValue()).getShareOptionItem();
                    EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                    HashMap map = new HashMap();
                    if (itemToShare != null) {
                        map.put("kind", EnumC13331b.m16918q(itemToShare));
                    }
                    EnumC13331b.m16922u(contextRequireContext, ClickEvent.ClickTargetType.app, ClickEvent.ClickActionType.SHARE, shareOptionItem.getId(), null, null, map, null, str2);
                    try {
                        c11639s.startActivityForResult((Intent) c10530b.m15174a(), 3434);
                        Objects.toString(c10530b.m15174a());
                        break;
                    } catch (ActivityNotFoundException unused) {
                    }
                }
                ExtensionsKt.m19317w(c11639s);
                break;
        }
    }
}
