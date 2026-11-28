package p474x9;

import com.google.android.gms.internal.cast.C4393f0;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: x9.o1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiSearchImpl", f = "MediaApiSearchImpl.kt", l = {93, 108, 111, 111}, m = "getSearchByQueryResults")
public final class C6823o1 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C4393f0 f83540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83541f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6823o1(C4393f0 c4393f0, c cVar) {
        super(cVar);
        this.f83540e = c4393f0;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83539d = obj;
        this.f83541f |= Integer.MIN_VALUE;
        return this.f83540e.a(null, null, null, null, null, this);
    }
}
