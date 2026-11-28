package Fb;

import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", f = "ICloudRequests.kt", l = {BR.gradientColorOverride, BR.hasProfile}, m = "getSharedPaymentDetails")
public final class n extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinkedHashMap f4288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ITunesAccountPaymentInfoResponse.Companion f4289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f4290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f4291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4292g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(v vVar, p150gi.c cVar) {
        super(cVar);
        this.f4291f = vVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f4290e = obj;
        this.f4292g |= Integer.MIN_VALUE;
        return this.f4291f.n(null, 0L, false, null, this);
    }
}
