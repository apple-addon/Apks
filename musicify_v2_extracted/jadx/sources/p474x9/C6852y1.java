package p474x9;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: x9.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiSocialImpl", f = "MediaApiSocialImpl.kt", l = {BR.networkBadgeUrl, 316, 319, 319}, m = "approveFollowRequests")
public final class C6852y1 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Z1 f83675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83676f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6852y1(Z1 z10, c cVar) {
        super(cVar);
        this.f83675e = z10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83674d = obj;
        this.f83676f |= Integer.MIN_VALUE;
        return this.f83675e.i(null, null, null, null, null, this);
    }
}
