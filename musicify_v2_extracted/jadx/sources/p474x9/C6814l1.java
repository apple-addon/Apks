package p474x9;

import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: x9.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiSearchHintsImpl", f = "MediaApiSearchHintsImpl.kt", l = {61, 76, 79, 79}, m = "getSearchHints")
public final class C6814l1 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C6817m1 f83500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83501f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6814l1(C6817m1 c6817m1, c cVar) {
        super(cVar);
        this.f83500e = c6817m1;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83499d = obj;
        this.f83501f |= Integer.MIN_VALUE;
        return this.f83500e.a(null, null, null, null, null, null, this);
    }
}
