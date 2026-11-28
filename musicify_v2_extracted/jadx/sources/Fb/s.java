package Fb;

import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", f = "ICloudRequests.kt", l = {BR.menuAction, BR.moduleFcKind}, m = "updateFamilyMember")
public final class s extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FamilyMemberDetailsResponse.Companion f4321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f4322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f4323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4324f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(v vVar, p150gi.c cVar) {
        super(cVar);
        this.f4323e = vVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f4322d = obj;
        this.f4324f |= Integer.MIN_VALUE;
        return this.f4323e.t(null, null, this);
    }
}
