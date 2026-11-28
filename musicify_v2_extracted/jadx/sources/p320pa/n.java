package p320pa;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.remoteclient.RemoteClient", f = "RemoteClient.kt", l = {BR.isButtonEnabled, BR.isCloudIdUniversal}, m = "next")
public final class n extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f68275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f68276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f68277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f68278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68279e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(e eVar, c cVar) {
        super(cVar);
        this.f68278d = eVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f68277c = obj;
        this.f68279e |= Integer.MIN_VALUE;
        return this.f68278d.j(this);
    }
}
