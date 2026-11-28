package p301ob;

import com.apple.android.music.foothill.javanative.FPDIInterface;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.foothill.FpdiSession", f = "FpdiSession.kt", l = {120, 127}, m = "establishSession")
public final class c extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f67252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FPDIInterface.FPDIContextRef f67253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f67254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f67255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f67256e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b bVar, p150gi.c cVar) {
        super(cVar);
        this.f67255d = bVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f67254c = obj;
        this.f67256e |= Integer.MIN_VALUE;
        return this.f67255d.a(null, this);
    }
}
