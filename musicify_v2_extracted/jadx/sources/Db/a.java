package Db;

import com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.requests.commerce.RedeemRequestsKt", f = "RedeemRequests.kt", l = {28}, m = "redeemCodeSrv")
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RedeemCodeResponse.Companion f2847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2849c;

    public a() {
        throw null;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f2848b = obj;
        this.f2849c |= Integer.MIN_VALUE;
        return b.a(null, this);
    }
}
