package Fb;

import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", f = "ICloudRequests.kt", l = {128, 132}, m = "getFamilyMemberDetails")
public final class l extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FamilyMemberDetailsResponse.Companion f4276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f4277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f4278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4279e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(v vVar, p150gi.c cVar) {
        super(cVar);
        this.f4278d = vVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f4277c = obj;
        this.f4279e |= Integer.MIN_VALUE;
        return this.f4278d.l(null, this);
    }
}
