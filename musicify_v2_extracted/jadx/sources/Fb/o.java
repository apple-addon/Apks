package Fb;

import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.icloud.LeaveFamilyResponse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", f = "ICloudRequests.kt", l = {BR.notes, BR.numberSongs}, m = "leaveFamily")
public final class o extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LeaveFamilyResponse.Companion f4294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f4295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f4296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4297e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(v vVar, p150gi.c cVar) {
        super(cVar);
        this.f4296d = vVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f4295c = obj;
        this.f4297e |= Integer.MIN_VALUE;
        return this.f4296d.o(null, this);
    }
}
