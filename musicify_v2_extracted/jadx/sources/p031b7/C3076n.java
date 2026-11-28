package p031b7;

import com.apple.android.music.playback.BR;
import kotlin.coroutines.Continuation;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: b7.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.LibraryMediaProvider", f = "LibraryMediaProvider.kt", l = {BR.icon}, m = "createLibraryQueueProvider")
public final class C3076n extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f35310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f35311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f35312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B f35313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35314e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3076n(B b10, Continuation<? super C3076n> continuation) {
        super(continuation);
        this.f35313d = b10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35312c = obj;
        this.f35314e |= Integer.MIN_VALUE;
        return this.f35313d.e(null, null, false, this);
    }
}
