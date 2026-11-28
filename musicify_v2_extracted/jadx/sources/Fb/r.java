package Fb;

import com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", f = "ICloudRequests.kt", l = {537, 543}, m = "sendTOS")
public final class r extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ICloudBaseResponse.Companion f4315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f4316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f4317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4318g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(v vVar, p150gi.c cVar) {
        super(cVar);
        this.f4317f = vVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f4316e = obj;
        this.f4318g |= Integer.MIN_VALUE;
        return this.f4317f.s(null, null, null, null, this);
    }
}
