package Fb;

import com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", f = "ICloudRequests.kt", l = {320, 326}, m = "getParentalDisclosure")
public final class m extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ParentConsentTermsConditionsResponse.Companion f4282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f4283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f4284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4285f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(v vVar, p150gi.c cVar) {
        super(cVar);
        this.f4284e = vVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f4283d = obj;
        this.f4285f |= Integer.MIN_VALUE;
        return this.f4284e.m(null, null, this);
    }
}
