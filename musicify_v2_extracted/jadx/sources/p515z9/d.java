package p515z9;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.others.MediaApiUrlUtil", f = "MediaApiUrlUtil.kt", l = {54}, m = "parseUrlInformation")
public final class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f87304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f87305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f87306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f87307d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(b bVar, c cVar) {
        super(cVar);
        this.f87306c = bVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f87305b = obj;
        this.f87307d |= Integer.MIN_VALUE;
        return this.f87306c.c(null, this);
    }
}
