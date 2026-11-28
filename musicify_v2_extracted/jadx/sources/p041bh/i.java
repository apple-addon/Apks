package p041bh;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@e(c = "com.google.firebase.sessions.settings.SettingsCache", f = "SettingsCache.kt", l = {BR.duration}, m = "updateConfigValue")
public final class i<T> extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f36201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f36202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36203c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(h hVar, c cVar) {
        super(cVar);
        this.f36202b = hVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f36201a = obj;
        this.f36203c |= Integer.MIN_VALUE;
        O2.e.a<Boolean> aVar = h.f36191c;
        return this.f36202b.c(null, null, this);
    }
}
