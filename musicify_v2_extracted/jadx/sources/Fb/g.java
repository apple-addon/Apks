package Fb;

import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.icloud.CreateChildAccountResponse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", f = "ICloudRequests.kt", l = {BR.subImageUrl, BR.subtitleVisibility}, m = "createChildAccount")
public final class g extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CreateChildAccountResponse.Companion f4247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f4248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f4249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4250f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(v vVar, p150gi.c cVar) {
        super(cVar);
        this.f4249e = vVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f4248d = obj;
        this.f4250f |= Integer.MIN_VALUE;
        return this.f4249e.g(null, null, this);
    }
}
