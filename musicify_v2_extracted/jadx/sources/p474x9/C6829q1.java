package p474x9;

import com.google.android.gms.internal.cast.C4393f0;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: x9.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiSearchImpl", f = "MediaApiSearchImpl.kt", l = {93, 108, 111, 111}, m = "getSearchResults")
public final class C6829q1 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C4393f0 f83567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83568f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6829q1(C4393f0 c4393f0, c cVar) {
        super(cVar);
        this.f83567e = c4393f0;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83566d = obj;
        this.f83568f |= Integer.MIN_VALUE;
        return this.f83567e.b(null, null, null, null, null, null, this);
    }
}
