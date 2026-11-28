package p031b7;

import kotlin.coroutines.Continuation;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: b7.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.HomeMediaProvider", f = "HomeMediaProvider.kt", l = {67}, m = "createListenNowQueueProvider")
public final class C3066d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f35261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f35262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3071i f35263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35264d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3066d(C3071i c3071i, Continuation<? super C3066d> continuation) {
        super(continuation);
        this.f35263c = c3071i;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35262b = obj;
        this.f35264d |= Integer.MIN_VALUE;
        return this.f35263c.b(null, null, null, null, this);
    }
}
