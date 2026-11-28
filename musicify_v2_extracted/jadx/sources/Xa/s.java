package Xa;

import com.apple.android.music.playback.BR;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.SocialProfileCache", f = "SocialProfileCache.kt", l = {336, BR.fullName}, m = "load")
public final class s extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f26179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Zj.a f26180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f26181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f26182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f26183e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(q qVar, Continuation<? super s> continuation) {
        super(continuation);
        this.f26182d = qVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f26181c = obj;
        this.f26183e |= Integer.MIN_VALUE;
        return this.f26182d.b(false, this);
    }
}
