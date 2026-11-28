package p041bh;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@e(c = "com.google.firebase.sessions.settings.SessionsSettings", f = "SessionsSettings.kt", l = {138, BR.extendGradientColor}, m = "updateSettings")
public final class g extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f36187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f36189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36190d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(f fVar, c cVar) {
        super(cVar);
        this.f36189c = fVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f36188b = obj;
        this.f36190d |= Integer.MIN_VALUE;
        return this.f36189c.b(this);
    }
}
