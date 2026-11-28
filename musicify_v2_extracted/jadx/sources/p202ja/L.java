package p202ja;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.EncryptedTokenStore", f = "EncryptedTokenStore.kt", l = {BR.hideSchedule, 189}, m = "readSuspending")
public final class L extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T f60502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f60503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f60504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ T f60505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f60506e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(T t9, c cVar) {
        super(cVar);
        this.f60505d = t9;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60504c = obj;
        this.f60506e |= Integer.MIN_VALUE;
        T t9 = T.f60556a;
        return this.f60505d.e(null, this);
    }
}
