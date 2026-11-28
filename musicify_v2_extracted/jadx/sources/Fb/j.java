package Fb;

import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.icloud.SecurityQuestionsResponse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", f = "ICloudRequests.kt", l = {BR.softKeyboardHeight, 410}, m = "getChildSecurityQuestions")
public final class j extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SecurityQuestionsResponse.Companion f4264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f4265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f4266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4267e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(v vVar, p150gi.c cVar) {
        super(cVar);
        this.f4266d = vVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f4265c = obj;
        this.f4267e |= Integer.MIN_VALUE;
        return this.f4266d.j(null, this);
    }
}
