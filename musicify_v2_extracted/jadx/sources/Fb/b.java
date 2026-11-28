package Fb;

import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", f = "ICloudRequests.kt", l = {BR.isActionDisabled, BR.isButtonEnabled}, m = "addMemberToFamily")
public final class b extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinkedHashMap f4216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FamilyMemberDetailsResponse.Companion f4217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f4218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f4219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4220g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(v vVar, p150gi.c cVar) {
        super(cVar);
        this.f4219f = vVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f4218e = obj;
        this.f4220g |= Integer.MIN_VALUE;
        return this.f4219f.b(null, null, null, null, null, null, null, this);
    }
}
