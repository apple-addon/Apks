package N9;

import J4.C1483x;
import Nj.G;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.navigation.deeplink.handlers.LyricsShareDeepLinkHandler$queueSongPaused$2", f = "LyricsShareDeepLinkHandler.kt", l = {BR.hometown, BR.horizontalPaddingOverride}, m = "invokeSuspend")
public final class g extends p150gi.i implements p<G, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1483x f13342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CollectionItemView f13343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ActivityC2871t f13345e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(C1483x c1483x, CollectionItemView collectionItemView, int i10, ActivityC2871t activityC2871t, Continuation<? super g> continuation) {
        super(2, continuation);
        this.f13342b = c1483x;
        this.f13343c = collectionItemView;
        this.f13344d = i10;
        this.f13345e = activityC2871t;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new g(this.f13342b, this.f13343c, this.f13344d, this.f13345e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super String> continuation) {
        return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:28:0x0065 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
    
        if (r9 == r0) goto L22;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
        /*
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f13341a
            J4.x r2 = r8.f13342b
            r3 = 0
            r4 = 2
            r5 = 1
            com.apple.android.music.model.CollectionItemView r6 = r8.f13343c
            if (r1 == 0) goto L21
            if (r1 == r5) goto L1d
            if (r1 != r4) goto L15
            p020ai.r.b(r9)
            goto L56
        L15:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1d:
            p020ai.r.b(r9)
            goto L38
        L21:
            p020ai.r.b(r9)
            N9.f r9 = new N9.f
            int r1 = r8.f13344d
            androidx.fragment.app.t r7 = r8.f13345e
            r9.<init>()
            r8.f13341a = r5
            java.lang.String r1 = "com.apple.android.music.playback.event.QUEUE_ITEMS_ADDED"
            java.lang.Object r9 = com.apple.android.music.common.views.G.f(r1, r9, r8)
            if (r9 != r0) goto L38
            goto L55
        L38:
            z3.w r9 = r2.c()
            if (r9 == 0) goto L41
            java.lang.String r9 = r9.f86989a
            goto L42
        L41:
            r9 = r3
        L42:
            java.lang.String r1 = r6.getId()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r9)
            if (r1 == 0) goto L4d
            goto L58
        L4d:
            r8.f13341a = r4
            java.lang.Object r9 = com.apple.android.music.common.views.G.a(r2, r8)
            if (r9 != r0) goto L56
        L55:
            return r0
        L56:
            java.lang.String r9 = (java.lang.String) r9
        L58:
            java.lang.String r8 = r6.getId()
            boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
            if (r8 != 0) goto L65
            N9.h r8 = N9.h.f13346a
            return r3
        L65:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: N9.g.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
