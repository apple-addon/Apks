package p195j3;

import Pj.j;
import android.content.Context;
import p150gi.c;
import p150gi.e;
import p308oi.l;

/* JADX INFO: renamed from: j3.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.glance.session.Session", f = "Session.kt", l = {93, 95}, m = "receiveEvents", v = 1)
public final class C5089i extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f60076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f60077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f60078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f60079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractC5090j f60080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f60081f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5089i(AbstractC5090j abstractC5090j, c cVar) {
        super(cVar);
        this.f60080e = abstractC5090j;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60079d = obj;
        this.f60081f |= Integer.MIN_VALUE;
        return this.f60080e.g(null, null, this);
    }
}
