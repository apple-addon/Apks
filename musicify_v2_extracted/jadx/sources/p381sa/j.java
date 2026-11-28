package p381sa;

import java.util.Iterator;
import kotlin.Pair;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.remoteclient.transport.ProtoSession", f = "ProtoSession.kt", l = {192}, m = "sendQueueUpMessages")
public final class j extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f75524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f75525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Pair f75526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f75527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f75528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f75529f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(f fVar, c cVar) {
        super(cVar);
        this.f75528e = fVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f75527d = obj;
        this.f75529f |= Integer.MIN_VALUE;
        return this.f75528e.d(this);
    }
}
