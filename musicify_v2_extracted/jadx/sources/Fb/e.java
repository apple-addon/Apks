package Fb;

import com.apple.android.music.storeapi.model.responses.icloud.FamilyEligibilityResponse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", f = "ICloudRequests.kt", l = {83, 87}, m = "checkEligibilityToOrganizeFamily")
public final class e extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FamilyEligibilityResponse.Companion f4235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f4236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f4237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4238e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(v vVar, p150gi.c cVar) {
        super(cVar);
        this.f4237d = vVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f4236c = obj;
        this.f4238e |= Integer.MIN_VALUE;
        return this.f4237d.e(null, this);
    }
}
