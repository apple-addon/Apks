package Fb;

import com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", f = "ICloudRequests.kt", l = {497, 503}, m = "acceptInvitation")
public final class a extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AcceptFamilyInvitationResponse.Companion f4210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f4211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f4212f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4213g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(v vVar, p150gi.c cVar) {
        super(cVar);
        this.f4212f = vVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f4211e = obj;
        this.f4213g |= Integer.MIN_VALUE;
        return this.f4212f.a(null, null, null, null, this);
    }
}
