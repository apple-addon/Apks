package p477xc;

import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.svgroupactivities.impl.SVGroupActivitiesImpl$Companion", f = "SVGroupActivitiesImpl.kt", l = {56}, m = "create")
public final class c extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f83750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d.a f83751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f83752c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d.a aVar, p150gi.c cVar) {
        super(cVar);
        this.f83751b = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83750a = obj;
        this.f83752c |= Integer.MIN_VALUE;
        return this.f83751b.a(null, this);
    }
}
