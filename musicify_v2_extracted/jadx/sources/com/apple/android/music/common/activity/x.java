package com.apple.android.music.common.activity;

import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import java.util.Objects;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class x implements p308oi.l<P9.d, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseActivity f41335a;

    public x(BaseActivity baseActivity) {
        this.f41335a = baseActivity;
    }

    @Override // p308oi.l
    public final Unit invoke(P9.d dVar) {
        P9.d dVar2 = dVar;
        if (dVar2 == null) {
            return Unit.f62964a;
        }
        int i10 = BaseActivity.f41145R0;
        Object obj = dVar2.f15331b;
        Objects.toString(obj);
        boolean z10 = obj instanceof AddToLibrarySuccessMLEvent;
        BaseActivity baseActivity = this.f41335a;
        if (z10) {
            baseActivity.onEventMainThread((AddToLibrarySuccessMLEvent) obj);
        } else if (obj instanceof RemoveFromLibrarySuccessMLEvent) {
            baseActivity.onEventMainThread((RemoveFromLibrarySuccessMLEvent) obj);
        } else if (obj instanceof RemoveOfflineAvailableSuccessMLEvent) {
            baseActivity.onEventMainThread((RemoveOfflineAvailableSuccessMLEvent) obj);
        }
        return Unit.f62964a;
    }
}
