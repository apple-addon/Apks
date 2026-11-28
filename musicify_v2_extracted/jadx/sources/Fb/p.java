package Fb;

import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", f = "ICloudRequests.kt", l = {338, BR.progressContentItem}, m = "removeFamilyMember")
public final class p extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f4300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FamilyMemberDetailsResponse.Companion f4301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f4302e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f4303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4304g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(v vVar, p150gi.c cVar) {
        super(cVar);
        this.f4303f = vVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f4302e = obj;
        this.f4304g |= Integer.MIN_VALUE;
        return this.f4303f.q(0L, this, null);
    }
}
