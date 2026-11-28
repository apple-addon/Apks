package Fb;

import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", f = "ICloudRequests.kt", l = {BR.translation, BR.useWidePointer}, m = "checkAppleIdAvailability")
public final class d extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public StringBuilder f4229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AppleIdAvailabilityResponse.Companion f4230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f4231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f4232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4233f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(v vVar, p150gi.c cVar) {
        super(cVar);
        this.f4232e = vVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f4231d = obj;
        this.f4233f |= Integer.MIN_VALUE;
        return this.f4232e.d(null, null, null, null, null, this);
    }
}
