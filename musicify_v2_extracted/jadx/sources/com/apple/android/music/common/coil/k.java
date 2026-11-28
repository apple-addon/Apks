package com.apple.android.music.common.coil;

import Nj.C1699g;
import Nj.G;
import android.content.Context;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.coil.ImageUtilKt$createFourUpImage$drawables$1", f = "ImageUtil.kt", l = {105}, m = "invokeSuspend")
public final class k extends p150gi.i implements p<G, Continuation<? super List<? extends Drawable>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f41400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List<String> f41401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f41402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f41403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f41404f;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.coil.ImageUtilKt$createFourUpImage$drawables$1$1$1", f = "ImageUtil.kt", l = {103}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p<G, Continuation<? super Drawable>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f41406b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f41407c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f41408d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f41409e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, String str, int i10, int i11, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f41406b = context;
            this.f41407c = str;
            this.f41408d = i10;
            this.f41409e = i11;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f41406b, this.f41407c, this.f41408d, this.f41409e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Drawable> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41405a;
            if (i10 == 0) {
                r.b(obj);
                Context context = this.f41406b;
                i6.g.a aVar2 = new i6.g.a(context);
                aVar2.f59616c = this.f41407c;
                aVar2.e(this.f41408d / 2, this.f41409e / 2);
                aVar2.l = Boolean.FALSE;
                p178i6.g gVarA = aVar2.a();
                X5.g gVarA2 = X5.a.a(context);
                this.f41405a = 1;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(int i10, int i11, Context context, List list, Continuation continuation) {
        super(2, continuation);
        this.f41401c = list;
        this.f41402d = context;
        this.f41403e = i10;
        this.f41404f = i11;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        List<String> list = this.f41401c;
        k kVar = new k(this.f41403e, this.f41404f, this.f41402d, list, continuation);
        kVar.f41400b = obj;
        return kVar;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super List<? extends Drawable>> continuation) {
        return ((k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f41399a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        G g10 = (G) this.f41400b;
        List<String> list = this.f41401c;
        ArrayList arrayList = new ArrayList(p042bi.p.A(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C1699g.a(g10, null, null, new a(this.f41402d, (String) it.next(), this.f41403e, this.f41404f, null), 3));
        }
        this.f41399a = 1;
        Object objD = G.b.d(arrayList, this);
        return objD == aVar ? aVar : objD;
    }
}
