package com.apple.android.music;

import Nj.C1699g;
import com.apple.android.music.storeapi.model.Bag;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V0 implements p512z6.d {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.SSBagProvider$getBagValue$1", f = "SSBagProvider.kt", l = {12}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f38231b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f38231b = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f38231b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super String> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            String strUrlFromKey;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f38230a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                p243lb.b bVarE = D1.v.e();
                this.f38230a = 1;
                obj = Pb.e.b(new p243lb.d(bVarE, lb.b.a.None, jb.j.a.f61057V2, null), this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            Bag bag = (Bag) obj;
            return (bag == null || (strUrlFromKey = bag.urlFromKey(this.f38231b)) == null) ? "" : strUrlFromKey;
        }
    }

    @Override // p512z6.d
    public final String a(String key) {
        kotlin.jvm.internal.l.g(key, "key");
        return (String) C1699g.d(p108ei.f.f57341a, new a(key, null));
    }
}
