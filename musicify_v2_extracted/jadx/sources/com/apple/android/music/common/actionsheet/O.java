package com.apple.android.music.common.actionsheet;

import android.util.Log;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.activity.TopNavigationActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.actionsheet.PlaylistSortFragment$changeSortDescriptor$2", f = "PlaylistSortFragment.kt", l = {124, 128}, m = "invokeSuspend")
public final class O extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ M6.d f40830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f40831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N6.l.b f40832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ M f40833e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.actionsheet.PlaylistSortFragment$changeSortDescriptor$2$1", f = "PlaylistSortFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f40834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ M f40835b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(M m10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f40835b = m10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f40835b, continuation);
            aVar.f40834a = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            BaseActivityFragment baseActivityFragmentY0;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            ActivityC2871t activity = this.f40835b.getActivity();
            TopNavigationActivity topNavigationActivity = activity instanceof TopNavigationActivity ? (TopNavigationActivity) activity : null;
            if (topNavigationActivity != null && (baseActivityFragmentY0 = topNavigationActivity.Y0()) != null) {
                if (baseActivityFragmentY0 instanceof PlaylistFragment) {
                    ((PlaylistFragment) baseActivityFragmentY0).L1();
                } else {
                    Nj.K.c(Log.e("M", "changeSortDescriptor(): ERROR: Fragment mismatch " + kotlin.jvm.internal.G.f62970a.b(baseActivityFragmentY0.getClass()).i()));
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(M6.d dVar, int i10, N6.l.b bVar, M m10, Continuation<? super O> continuation) {
        super(2, continuation);
        this.f40830b = dVar;
        this.f40831c = i10;
        this.f40832d = bVar;
        this.f40833e = m10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new O(this.f40830b, this.f40831c, this.f40832d, this.f40833e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((O) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00cc, code lost:
    
        if (Nj.C1699g.f(r12, r1, r11) == r0) goto L25;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.actionsheet.O.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
