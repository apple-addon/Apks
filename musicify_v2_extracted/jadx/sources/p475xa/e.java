package p475xa;

import kotlin.jvm.internal.E;
import p150gi.c;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.room.datasource.PathRoomPositionalDataSource", f = "PathRoomPositionalDataSource.kt", l = {331, 336, 340}, m = "retryIO")
public final class e<T> extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f83720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f83721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f83722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public E f83723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f83724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f83726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b f83727h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f83728j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(b bVar, c cVar) {
        super(cVar);
        this.f83727h = bVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83726g = obj;
        this.f83728j |= Integer.MIN_VALUE;
        return b.i(this.f83727h, 0, 0L, 0L, 0.0f, null, this);
    }
}
