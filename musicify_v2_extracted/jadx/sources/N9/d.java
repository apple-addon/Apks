package N9;

import J4.C1483x;
import Nj.G;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.ActivityC2871t;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.music.common.event.UpsellEvent;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.navigation.deeplink.C3833b;
import com.apple.android.music.navigation.deeplink.C3836e;
import com.apple.android.music.navigation.deeplink.E;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.player.f1;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.n;
import p020ai.r;
import p308oi.p;
import p509z3.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.navigation.deeplink.handlers.LyricsShareDeepLinkHandler$handleLyricsShareUri$1", f = "LyricsShareDeepLinkHandler.kt", l = {86, 124}, m = "invokeSuspend")
public final class d extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bundle f13322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d0 f13323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f13325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ActivityC2871t f13326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Uri f13327f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f13328g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f13329a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p089e.i iVar) {
            super(0);
            this.f13329a = iVar;
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            return this.f13329a.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f13330a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(p089e.i iVar) {
            super(0);
            this.f13330a = iVar;
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return this.f13330a.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f13331a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p089e.i iVar) {
            super(0);
            this.f13331a = iVar;
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return this.f13331a.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str, ActivityC2871t activityC2871t, Uri uri, int i10, Continuation<? super d> continuation) {
        super(2, continuation);
        this.f13325d = str;
        this.f13326e = activityC2871t;
        this.f13327f = uri;
        this.f13328g = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d(this.f13325d, this.f13326e, this.f13327f, this.f13328g, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0134  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Bundle bundle;
        Bundle bundle2;
        d0 d0Var;
        y yVarI0;
        Bundle bundle3;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f13324c;
        if (i10 == 0) {
            r.b(obj);
            E e10 = E.f45573a;
            String str = this.f13325d;
            ActivityC2871t activityC2871t = this.f13326e;
            this.f13324c = 1;
            obj = e10.a(str, activityC2871t, this);
            if (obj != aVar) {
            }
            return aVar;
        }
        if (i10 == 1) {
            r.b(obj);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d0Var = this.f13323b;
            bundle2 = this.f13322a;
            r.b(obj);
        }
        if (obj != null) {
            bundle2.putBoolean(com.apple.android.music.utils.G.f51125x, true);
            ((PlayerLyricsViewModel) d0Var.getValue()).setLyricsDeeplink(this.f13325d, this.f13328g, false);
        }
        bundle = bundle2;
        h.f13346a.getClass();
        com.apple.android.music.navigation.deeplink.j jVar = h.f13347b;
        M9.p.f12363f.e(new C3833b(jVar.f45628c, bundle, jVar.f45629d, null, false, 24));
        return Unit.f62964a;
        E.a aVar2 = (E.a) obj;
        if (!this.f13326e.f61764a.f31431d.a(AbstractC2922u.b.STARTED)) {
            h hVar = h.f13346a;
            Objects.toString(this.f13327f);
            return Unit.f62964a;
        }
        if (aVar2 == null) {
            h hVar2 = h.f13346a;
            C3836e c3836e = C3836e.f45607a;
            Uri uri = this.f13327f;
            ActivityC2871t activityC2871t2 = this.f13326e;
            c3836e.getClass();
            C3836e.d(uri, activityC2871t2);
            return Unit.f62964a;
        }
        Bundle bundle4 = new Bundle();
        String str2 = this.f13325d;
        bundle4.putString("adamId", aVar2.f45574a);
        bundle4.putString("url", aVar2.f45575b);
        bundle4.putString("highlightItemId", str2);
        Qb.a.f15781a.getClass();
        if (!Qb.a.h()) {
            h.f13346a.getClass();
            com.apple.android.music.navigation.deeplink.j jVar2 = h.f13347b;
            M9.p.f12363f.e(new C3833b(jVar2.f45628c, bundle4, jVar2.f45629d, null, false, 24));
            p248lh.b.b().f(new UpsellEvent(aVar2.f45576c));
            return Unit.f62964a;
        }
        ActivityC2871t activityC2871t3 = this.f13326e;
        d0 d0Var2 = new d0(kotlin.jvm.internal.G.f62970a.b(PlayerLyricsViewModel.class), new b(activityC2871t3), new a(activityC2871t3), new c(activityC2871t3));
        C1483x c1483x = p182ia.a.f59746f;
        boolean z10 = c1483x != null && f1.b(c1483x.getPlaybackState(), c1483x.getPlayWhenReady()) == 1;
        Integer num = (c1483x == null || (yVarI0 = c1483x.i0()) == null || (bundle3 = yVarI0.f87167J) == null) ? null : new Integer(bundle3.getInt(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_TYPE, 0));
        boolean z11 = (num != null && num.intValue() == 3) || (num != null && num.intValue() == 6);
        if (!z10 && !z11) {
            h hVar3 = h.f13346a;
            CollectionItemView collectionItemView = aVar2.f45576c;
            int i11 = this.f13328g;
            ActivityC2871t activityC2871t4 = this.f13326e;
            this.f13322a = bundle4;
            this.f13323b = d0Var2;
            this.f13324c = 2;
            obj = h.a(hVar3, collectionItemView, i11, activityC2871t4, this);
            if (obj != aVar) {
                bundle2 = bundle4;
                d0Var = d0Var2;
                if (obj != null) {
                    bundle2.putBoolean(com.apple.android.music.utils.G.f51125x, true);
                    ((PlayerLyricsViewModel) d0Var.getValue()).setLyricsDeeplink(this.f13325d, this.f13328g, false);
                }
                bundle = bundle2;
            }
            return aVar;
        }
        ((PlayerLyricsViewModel) d0Var2.getValue()).setLyricsDeeplink(this.f13325d, this.f13328g, true);
        bundle = bundle4;
        h.f13346a.getClass();
        com.apple.android.music.navigation.deeplink.j jVar3 = h.f13347b;
        M9.p.f12363f.e(new C3833b(jVar3.f45628c, bundle, jVar3.f45629d, null, false, 24));
        return Unit.f62964a;
    }
}
