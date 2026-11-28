package p468x2;

import Fj.k;
import android.view.View;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.h;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.core.view.ViewKt$allViews$1", f = "View.kt", l = {410, BR.spotlightTitle}, m = "invokeSuspend")
public final class L extends h implements p<k<? super View>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f82799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f82800c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(View view, Continuation<? super L> continuation) {
        super(2, continuation);
        this.f82800c = view;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        L l = new L(this.f82800c, continuation);
        l.f82799b = obj;
        return l;
    }

    @Override // p308oi.p
    public final Object invoke(k<? super View> kVar, Continuation<? super Unit> continuation) {
        return ((L) create(kVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
    
        if (r5 == r0) goto L20;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f82798a
            android.view.View r2 = r5.f82800c
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            p020ai.r.b(r6)
            goto L5b
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1a:
            java.lang.Object r1 = r5.f82799b
            Fj.k r1 = (Fj.k) r1
            p020ai.r.b(r6)
            goto L35
        L22:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f82799b
            r1 = r6
            Fj.k r1 = (Fj.k) r1
            r5.f82799b = r1
            r5.f82798a = r4
            fi.a r6 = r1.a(r2, r5)
            if (r6 != r0) goto L35
            goto L5a
        L35:
            boolean r6 = r2 instanceof android.view.ViewGroup
            if (r6 == 0) goto L5b
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r6 = 0
            r5.f82799b = r6
            r5.f82798a = r3
            r1.getClass()
            x2.x r6 = new x2.x
            x2.J r3 = new x2.J
            r3.<init>(r2)
            x2.I r2 = p468x2.I.f82795a
            r6.<init>(r3, r2)
            java.lang.Object r5 = r1.b(r6, r5)
            if (r5 != r0) goto L56
            goto L58
        L56:
            kotlin.Unit r5 = kotlin.Unit.f62964a
        L58:
            if (r5 != r0) goto L5b
        L5a:
            return r0
        L5b:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p468x2.L.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
