package Bb;

import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.update.SoftwareUpdatesResponse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.browse.BrowsePageRequestKt", f = "BrowsePageRequest.kt", l = {BR.isTitleEditable}, m = "getAppUpdateCheck")
public final class a extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SoftwareUpdatesResponse.Companion f1217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f1218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1219c;

    public a() {
        throw null;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f1218b = obj;
        this.f1219c |= Integer.MIN_VALUE;
        return g.a(this);
    }
}
