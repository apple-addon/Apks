package com.apple.android.music.player;

import Nj.C1699g;
import Nj.C1709l;
import android.os.Bundle;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.MediaSessionConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$lookupCurrentItemInLibrary$1", f = "MediaPlaybackManager.kt", l = {1430}, m = "invokeSuspend")
public final class T extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaLibrary f46224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ M6.d f46225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q f46226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ M6.d.b f46227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Long f46228f;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$lookupCurrentItemInLibrary$1$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Q f46229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ M6.d.b f46230b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Long f46231c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ CollectionItemView f46232d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Q q2, M6.d.b bVar, Long l, CollectionItemView collectionItemView, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f46229a = q2;
            this.f46230b = bVar;
            this.f46231c = l;
            this.f46232d = collectionItemView;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f46229a, this.f46230b, this.f46231c, this.f46232d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            String string;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            int iE = this.f46230b.e();
            long jLongValue = this.f46231c.longValue();
            Q q2 = this.f46229a;
            C7059w c7059w = q2.f46113j;
            p509z3.y yVar = c7059w != null ? c7059w.f86992d : null;
            Bundle bundle = yVar != null ? yVar.f87167J : null;
            if (c7059w != null && yVar != null && bundle != null && ((M6.d.b.a(iE) != M6.d.b.ID_TYPE_PID || bundle.getLong(MediaSessionConstants.METADATA_KEY_PERSISTENT_ID) == jLongValue) && (string = bundle.getString(MediaSessionConstants.METADATA_KEY_MEDIA_ID)) != null && (M6.d.b.a(iE) != M6.d.b.ID_TYPE_SUBSCRIPTION_STORE_ID || Long.parseLong(string) == jLongValue))) {
                Bundle bundle2 = new Bundle(bundle);
                bundle2.putInt(MediaSessionConstants.METADATA_KEY_LIBRARY_STATE, 2);
                bundle2.putInt(MediaSessionConstants.METADATA_KEY_LIKE_STATE, 1);
                CollectionItemView collectionItemView = this.f46232d;
                if (collectionItemView != null) {
                    bundle2.putInt(MediaSessionConstants.METADATA_KEY_LIBRARY_STATE, collectionItemView.isInLibrary() ? 1 : 2);
                    bundle2.putInt(MediaSessionConstants.METADATA_KEY_LIKE_STATE, collectionItemView.getLikeState());
                }
                C7059w.b bVarA = c7059w.a();
                z3.y.a aVarA = yVar.a();
                aVarA.f87201I = bundle2;
                bVarA.f87011k = new p509z3.y(aVarA);
                q2.P(bVarA.a(), 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(MediaLibrary mediaLibrary, M6.d dVar, Q q2, M6.d.b bVar, Long l, Continuation<? super T> continuation) {
        super(2, continuation);
        this.f46224b = mediaLibrary;
        this.f46225c = dVar;
        this.f46226d = q2;
        this.f46227e = bVar;
        this.f46228f = l;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new T(this.f46224b, this.f46225c, this.f46226d, this.f46227e, this.f46228f, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((T) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th2;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f46223a;
        com.apple.android.medialibrary.results.l lVar = null;
        try {
            if (i10 == 0) {
                p020ai.r.b(obj);
                p522zh.m<com.apple.android.medialibrary.results.l> mVarP = this.f46224b.P(this.f46225c);
                this.f46223a = 1;
                C1709l c1709l = new C1709l(1, com.apple.android.music.library3.W.c(this));
                c1709l.s();
                mVarP.b(new p248lh.f(c1709l));
                obj = c1709l.r();
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            com.apple.android.medialibrary.results.l lVar2 = (com.apple.android.medialibrary.results.l) obj;
            try {
                CollectionItemView itemAtIndex = lVar2.getItemCount() > 0 ? lVar2.getItemAtIndex(0) : null;
                Q q2 = this.f46226d;
                C1699g.c(q2.f46110g, null, null, new a(q2, this.f46227e, this.f46228f, itemAtIndex, null), 3);
                lVar2.release();
            } catch (Exception unused) {
                lVar = lVar2;
                if (lVar != null) {
                    lVar.release();
                }
            } catch (Throwable th3) {
                th2 = th3;
                lVar = lVar2;
                if (lVar == null) {
                    throw th2;
                }
                lVar.release();
                throw th2;
            }
        } catch (Exception unused2) {
        } catch (Throwable th4) {
            th2 = th4;
        }
        return Unit.f62964a;
    }
}
