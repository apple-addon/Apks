package Fb;

import com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", f = "ICloudRequests.kt", l = {515, 521}, m = "declineInvitation")
public final class i extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f4258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ICloudBaseResponse.Companion f4259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f4260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f4261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4262g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(v vVar, p150gi.c cVar) {
        super(cVar);
        this.f4261f = vVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f4260e = obj;
        this.f4262g |= Integer.MIN_VALUE;
        return this.f4261f.i(null, null, this);
    }
}
