package com.apple.android.music.common.coil;

import Nj.G;
import android.content.Context;
import android.graphics.drawable.Drawable;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p042bi.v;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.coil.ImageUtilKt$createFourUpImage$drawable$1", f = "ImageUtil.kt", l = {91}, m = "invokeSuspend")
public final class j extends p150gi.i implements p<G, Continuation<? super Drawable>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f41395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List<String> f41396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f41397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f41398e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(int i10, int i11, Context context, List list, Continuation continuation) {
        super(2, continuation);
        this.f41395b = context;
        this.f41396c = list;
        this.f41397d = i10;
        this.f41398e = i11;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new j(this.f41397d, this.f41398e, this.f41395b, this.f41396c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Drawable> continuation) {
        return ((j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f41394a;
        if (i10 == 0) {
            r.b(obj);
            Context context = this.f41395b;
            i6.g.a aVar2 = new i6.g.a(context);
            aVar2.f59616c = v.d0(this.f41396c);
            aVar2.e(this.f41397d, this.f41398e);
            aVar2.l = Boolean.FALSE;
            p178i6.g gVarA = aVar2.a();
            X5.g gVarA2 = X5.a.a(context);
            this.f41394a = 1;
            obj = gVarA2.b(gVarA, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return ((p178i6.h) obj).a();
    }
}
