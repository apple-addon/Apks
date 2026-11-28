package Fb;

import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.icloud.VerifyCVVResponse;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", f = "ICloudRequests.kt", l = {BR.likeState, BR.loading}, m = "verifyCVV")
public final class u extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinkedHashMap f4334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public VerifyCVVResponse.Companion f4335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f4336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f4337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4338g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar, p150gi.c cVar) {
        super(cVar);
        this.f4337f = vVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f4336e = obj;
        this.f4338g |= Integer.MIN_VALUE;
        return this.f4337f.v(null, null, null, null, null, null, null, null, this);
    }
}
