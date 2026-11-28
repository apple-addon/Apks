package p320pa;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.remoteclient.RemoteClient", f = "RemoteClient.kt", l = {188, 189}, m = "pause")
public final class o extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f68280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f68281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f68282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f68283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68284e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(e eVar, c cVar) {
        super(cVar);
        this.f68283d = eVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f68282c = obj;
        this.f68284e |= Integer.MIN_VALUE;
        return this.f68283d.l(this);
    }
}
