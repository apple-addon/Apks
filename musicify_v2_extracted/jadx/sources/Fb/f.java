package Fb;

import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", f = "ICloudRequests.kt", l = {BR.hideEllipse, BR.hideSeparatorItemAtPosition}, m = "checkIfICloudMember")
public final class f extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CheckICloudMemberResponse.Companion f4241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f4242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f4243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4244f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(v vVar, p150gi.c cVar) {
        super(cVar);
        this.f4243e = vVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f4242d = obj;
        this.f4244f |= Integer.MIN_VALUE;
        return this.f4243e.f(null, null, this);
    }
}
