package p202ja;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.EncryptedTokenStore", f = "EncryptedTokenStore.kt", l = {BR.isDigitalMaster, BR.isLive}, m = "writeSuspending")
public final class P extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f60543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ T f60544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f60545c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(T t9, c cVar) {
        super(cVar);
        this.f60544b = t9;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60543a = obj;
        this.f60545c |= Integer.MIN_VALUE;
        T t9 = T.f60556a;
        return this.f60544b.g(null, null, this);
    }
}
