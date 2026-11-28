package N9;

import Nj.G;
import Nj.K;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.ActivityC2871t;
import androidx.lifecycle.AbstractC2922u;
import com.apple.android.music.navigation.deeplink.C3833b;
import com.apple.android.music.navigation.deeplink.E;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.navigation.deeplink.handlers.SongDeepLinkHandler$handleSongUri$1", f = "SongDeepLinkHandler.kt", l = {53}, m = "invokeSuspend")
public final class k extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f13350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ActivityC2871t f13351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Uri f13352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f13353e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String str, ActivityC2871t activityC2871t, Uri uri, Bundle bundle, Continuation<? super k> continuation) {
        super(2, continuation);
        this.f13350b = str;
        this.f13351c = activityC2871t;
        this.f13352d = uri;
        this.f13353e = bundle;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new k(this.f13350b, this.f13351c, this.f13352d, this.f13353e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f13349a;
        String str = this.f13350b;
        ActivityC2871t activityC2871t = this.f13351c;
        if (i10 == 0) {
            r.b(obj);
            E e10 = E.f45573a;
            this.f13349a = 1;
            obj = e10.a(str, activityC2871t, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        E.a aVar2 = (E.a) obj;
        if (!activityC2871t.f61764a.f31431d.a(AbstractC2922u.b.STARTED)) {
            l lVar = l.f13354a;
            Objects.toString(this.f13352d);
            return Unit.f62964a;
        }
        Bundle bundle = this.f13353e;
        if (aVar2 == null) {
            K.c(Log.w(l.f13355b, "handleSongUri: failed to resolve parent album for song " + str + ", navigating without it"));
        } else {
            bundle.putString("adamId", aVar2.f45574a);
            bundle.putString("url", aVar2.f45575b);
        }
        l.f13354a.getClass();
        com.apple.android.music.navigation.deeplink.j jVar = l.f13356c;
        M9.p.f12363f.e(new C3833b(jVar.f45628c, bundle, jVar.f45629d, null, false, 24));
        return Unit.f62964a;
    }
}
