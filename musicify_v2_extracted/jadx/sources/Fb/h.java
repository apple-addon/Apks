package Fb;

import com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", f = "ICloudRequests.kt", l = {98, 102}, m = "createFamilyIfEligible")
public final class h extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FamilyResponse.Companion f4252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f4253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f4254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4255e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(v vVar, p150gi.c cVar) {
        super(cVar);
        this.f4254d = vVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f4253c = obj;
        this.f4255e |= Integer.MIN_VALUE;
        return this.f4254d.h(null, this);
    }
}
