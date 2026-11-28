package p243lb;

import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.ErrorCode;
import p150gi.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.api.StoreApi", f = "StoreApi.kt", l = {BR.invitee_first_name, BR.isAvailable}, m = "signIn")
public final class e extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f64322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ErrorCode f64323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f64324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f64325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f64326e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(b bVar, c cVar) {
        super(cVar);
        this.f64325d = bVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f64324c = obj;
        this.f64326e |= Integer.MIN_VALUE;
        return this.f64325d.j(false, this);
    }
}
