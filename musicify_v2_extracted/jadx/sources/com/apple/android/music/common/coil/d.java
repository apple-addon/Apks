package com.apple.android.music.common.coil;

import Nj.G;
import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.coil.ImageDownloader$downloadImage$result$1", f = "ImageDownloader.kt", l = {52}, m = "invokeSuspend")
public final class d extends p150gi.i implements p<G, Continuation<? super p178i6.h>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f41374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f41375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f41376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f41377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f41378f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, String str, int i10, int i11, a aVar, Continuation continuation) {
        super(2, continuation);
        this.f41374b = context;
        this.f41375c = str;
        this.f41376d = i10;
        this.f41377e = i11;
        this.f41378f = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d(this.f41374b, this.f41375c, this.f41376d, this.f41377e, this.f41378f, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super p178i6.h> continuation) {
        return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f41373a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        i6.g.a aVar2 = new i6.g.a(this.f41374b);
        aVar2.f59616c = this.f41375c;
        aVar2.e(this.f41376d, this.f41377e);
        aVar2.b(false);
        aVar2.f59630r = null;
        aVar2.f59629q = 0;
        i6.g.a.d(aVar2, "coil_crop_code", null);
        i6.g.a.d(aVar2, "coil_file_format", this.f41378f.a());
        p178i6.g gVarA = aVar2.a();
        X5.g gVarA2 = f.a();
        this.f41373a = 1;
        Object objB = gVarA2.b(gVarA, this);
        return objB == aVar ? aVar : objB;
    }
}
