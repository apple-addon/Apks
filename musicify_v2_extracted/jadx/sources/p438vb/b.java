package p438vb;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.operations.icloud.ICloudBagProvider", f = "ICloudExtensions.kt", l = {115}, m = "fetchBag")
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f77589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f77590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f77591c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, c cVar2) {
        super(cVar2);
        this.f77590b = cVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f77589a = obj;
        this.f77591c |= Integer.MIN_VALUE;
        return this.f77590b.a(this);
    }
}
