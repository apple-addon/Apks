package Fb;

import com.apple.android.music.playback.BR;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", f = "ICloudRequests.kt", l = {BR.sharedPlaylist, BR.showcaseFootnote}, m = "getCreateChildTermsAndConditions")
public final class k extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f4270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map f4271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f4272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f4273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4274g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(v vVar, p150gi.c cVar) {
        super(cVar);
        this.f4273f = vVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f4272e = obj;
        this.f4274g |= Integer.MIN_VALUE;
        return this.f4273f.k(null, null, null, null, this);
    }
}
