package p139g7;

import com.apple.android.music.playback.BR;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.bootstrapper.storeapi.StoreApiDialogConnector", f = "StoreApiDialogConnector.kt", l = {BR.explicit}, m = "reAuthNeeded")
public final class c extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f58658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f58659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f58660c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b bVar, p150gi.c cVar) {
        super(cVar);
        this.f58659b = bVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f58658a = obj;
        this.f58660c |= Integer.MIN_VALUE;
        return this.f58659b.e(this);
    }
}
