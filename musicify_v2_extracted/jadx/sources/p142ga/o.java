package p142ga;

import J3.C1367y;
import Nj.C1699g;
import Nj.G;
import Nj.K;
import Nj.Y;
import Uj.q;
import Xj.c;
import android.os.Bundle;
import android.util.Log;
import com.apple.android.music.model.Artwork;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.utils.B0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.player.queuefa.viewholder.SharePlayQueueItemViewHolder$bind$1", f = "SharePlayQueueItemViewHolder.kt", l = {71}, m = "invokeSuspend")
public final class o extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C7059w f58696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f58697c;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.player.queuefa.viewholder.SharePlayQueueItemViewHolder$bind$1$1", f = "SharePlayQueueItemViewHolder.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ F<SocialProfile> f58698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p f58699b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(F<SocialProfile> f10, p pVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f58698a = f10;
            this.f58699b = pVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f58698a, this.f58699b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x003e  */
        /* JADX WARN: Code duplicated, block: B:15:0x0042  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            SocialProfile socialProfile;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            F<SocialProfile> f10 = this.f58698a;
            SocialProfile socialProfile2 = f10.f62969a;
            SocialProfile socialProfile3 = socialProfile2;
            Artwork artwork = socialProfile3 != null ? socialProfile3.artwork : null;
            p pVar = this.f58699b;
            if (artwork == null || socialProfile2.artwork.url == null) {
                socialProfile = f10.f62969a;
                if (socialProfile != null) {
                    pVar.f58701v.r0(socialProfile.getSubTitle());
                }
            } else {
                String url = socialProfile2.artwork.url;
                l.f(url, "url");
                if (url.length() > 0) {
                    pVar.f58701v.o0(f10.f62969a.artwork.url);
                } else {
                    socialProfile = f10.f62969a;
                    if (socialProfile != null) {
                        pVar.f58701v.r0(socialProfile.getSubTitle());
                    }
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(C7059w c7059w, p pVar, Continuation<? super o> continuation) {
        super(2, continuation);
        this.f58696b = c7059w;
        this.f58697c = pVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new o(this.f58696b, this.f58697c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((o) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [T, com.apple.android.music.model.SocialProfile] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f58695a;
        try {
            if (i10 == 0) {
                F fA = C1367y.a(obj);
                Bundle bundle = this.f58696b.f86992d.f87167J;
                String string = bundle != null ? bundle.getString(MediaSessionConstants.METADATA_KEY_SOCIAL_PROFILE) : null;
                if (string != null) {
                    fA.f62969a = B0.k(string);
                    c cVar = Y.f13596a;
                    Oj.e eVar = q.f22955a;
                    a aVar2 = new a(fA, this.f58697c, null);
                    this.f58695a = 1;
                    if (C1699g.f(eVar, aVar2, this) == aVar) {
                        return aVar;
                    }
                }
                return Unit.f62964a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        } catch (Exception e10) {
            K.c(Log.e(p.w, "bind() ERROR msg: " + e10.getMessage()));
        }
        return Unit.f62964a;
    }
}
