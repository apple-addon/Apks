package p474x9;

import com.google.android.gms.internal.cast.C4393f0;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: x9.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiSearchImpl", f = "MediaApiSearchImpl.kt", l = {93, 108, 111, 111}, m = "getSearchStationsResults")
public final class C6834s1 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C4393f0 f83594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83595f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6834s1(C4393f0 c4393f0, c cVar) {
        super(cVar);
        this.f83594e = c4393f0;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83593d = obj;
        this.f83595f |= Integer.MIN_VALUE;
        return this.f83594e.c(null, null, null, null, null, null, this);
    }
}
