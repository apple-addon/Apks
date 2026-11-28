package com.apple.android.music.common.coil;

import Nj.G;
import android.content.Context;
import android.graphics.Bitmap;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.p;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.coil.ImageUtilKt$createFourUpArtworkFromML$2$1", f = "ImageUtil.kt", l = {68}, m = "invokeSuspend")
public final class h extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC7000t0 f41384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Bitmap> f41386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f41387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<List<String>> f41388e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, Continuation continuation, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1) {
        super(2, continuation);
        this.f41386c = interfaceC7000t0;
        this.f41387d = context;
        this.f41388e = interfaceC7000t1;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InterfaceC7000t0<List<String>> interfaceC7000t0 = this.f41388e;
        return new h(this.f41387d, continuation, this.f41386c, interfaceC7000t0);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        InterfaceC7000t0 interfaceC7000t0;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f41385b;
        if (i10 == 0) {
            r.b(obj);
            List<String> value = this.f41388e.getValue();
            InterfaceC7000t0<Bitmap> interfaceC7000t1 = this.f41386c;
            this.f41384a = interfaceC7000t1;
            this.f41385b = 1;
            obj = ImageUtilKt.a(this.f41387d, 500, 500, value, this);
            if (obj == aVar) {
                return aVar;
            }
            interfaceC7000t0 = interfaceC7000t1;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7000t0 = this.f41384a;
            r.b(obj);
        }
        interfaceC7000t0.setValue(obj);
        return Unit.f62964a;
    }
}
