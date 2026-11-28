package com.apple.android.music.common.activity;

import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import java.util.Objects;
import kotlin.Unit;
import p324P9.C4592d;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11816x implements InterfaceC21233l<C4592d, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseActivity f42527a;

    public C11816x(BaseActivity baseActivity) {
        this.f42527a = baseActivity;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C4592d c4592d) {
        C4592d c4592d2 = c4592d;
        if (c4592d2 == null) {
            return Unit.f64582a;
        }
        int i10 = BaseActivity.f42337R0;
        Object obj = c4592d2.f15520b;
        Objects.toString(obj);
        boolean z10 = obj instanceof AddToLibrarySuccessMLEvent;
        BaseActivity baseActivity = this.f42527a;
        if (z10) {
            baseActivity.onEventMainThread((AddToLibrarySuccessMLEvent) obj);
        } else if (obj instanceof RemoveFromLibrarySuccessMLEvent) {
            baseActivity.onEventMainThread((RemoveFromLibrarySuccessMLEvent) obj);
        } else if (obj instanceof RemoveOfflineAvailableSuccessMLEvent) {
            baseActivity.onEventMainThread((RemoveOfflineAvailableSuccessMLEvent) obj);
        }
        return Unit.f64582a;
    }
}
