package p297o7;

import Nj.G;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p032b8.c;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.collection.mediaapi.controller.CollectionAdapterCallbacksImpl$playPreviewForEntity$1", f = "CollectionAdapterCallbacksImpl.kt", l = {BR.isTitleVisible, BR.lineText}, m = "invokeSuspend")
public final class C extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f66885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f66886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B f66887c;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.collection.mediaapi.controller.CollectionAdapterCallbacksImpl$playPreviewForEntity$1$1", f = "CollectionAdapterCallbacksImpl.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ B f66888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f66889b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(B b10, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f66888a = b10;
            this.f66889b = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f66888a, this.f66889b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            c cVar = this.f66888a.f66873e;
            if (cVar != null) {
                cVar.a(this.f66889b);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(MediaEntity mediaEntity, B b10, Continuation<? super C> continuation) {
        super(2, continuation);
        this.f66886b = mediaEntity;
        this.f66887c = b10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C(this.f66886b, this.f66887c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0060  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ba  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008b, code lost:
    
        if (r9 == r0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00cb, code lost:
    
        if (Nj.C1699g.f(r1, r3, r8) == r0) goto L49;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p297o7.C.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
