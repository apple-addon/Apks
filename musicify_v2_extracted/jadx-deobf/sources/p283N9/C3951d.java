package p283N9;

import ai.C8541r;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import com.apple.android.music.common.event.UpsellEvent;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.navigation.deeplink.C13387E;
import com.apple.android.music.navigation.deeplink.C13394b;
import com.apple.android.music.navigation.deeplink.C13397e;
import com.apple.android.music.navigation.deeplink.C13402j;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.player.C13658f1;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import com.apple.android.music.utils.C15495G;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import p196J4.C2806x;
import p262M9.C3671p;
import p292Nj.InterfaceC4052G;
import p347Qb.C4777a;
import p609e.ActivityC18198i;
import p692ia.C19132a;
import p753lh.C20390b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p865s3.AbstractC23015a;
import p987z3.C25746y;

/* JADX INFO: renamed from: N9.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.navigation.deeplink.handlers.LyricsShareDeepLinkHandler$handleLyricsShareUri$1", m24904f = "LyricsShareDeepLinkHandler.kt", m24905l = {86, 124}, m24906m = "invokeSuspend")
public final class C3951d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public Bundle f13492a;

    /* JADX INFO: renamed from: b */
    public C9163d0 f13493b;

    /* JADX INFO: renamed from: c */
    public int f13494c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f13495d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ActivityC9033t f13496e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Uri f13497f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f13498g;

    /* JADX INFO: renamed from: N9.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC18198i f13499a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ActivityC18198i activityC18198i) {
            super(0);
            this.f13499a = activityC18198i;
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            return this.f13499a.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: N9.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC18198i f13500a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ActivityC18198i activityC18198i) {
            super(0);
            this.f13500a = activityC18198i;
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return this.f13500a.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: N9.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC18198i f13501a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ActivityC18198i activityC18198i) {
            super(0);
            this.f13501a = activityC18198i;
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return this.f13501a.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3951d(String str, ActivityC9033t activityC9033t, Uri uri, int i10, Continuation<? super C3951d> continuation) {
        super(2, continuation);
        this.f13495d = str;
        this.f13496e = activityC9033t;
        this.f13497f = uri;
        this.f13498g = i10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3951d(this.f13495d, this.f13496e, this.f13497f, this.f13498g, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C3951d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0134  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        Bundle bundle;
        Bundle bundle2;
        C9163d0 c9163d0;
        C25746y c25746yMo4113i0;
        Bundle bundle3;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f13494c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C13387E c13387e = C13387E.f46821a;
            String str = this.f13495d;
            ActivityC9033t activityC9033t = this.f13496e;
            this.f13494c = 1;
            obj = c13387e.m16984a(str, activityC9033t, this);
            if (obj != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            C8541r.m11034b(obj);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c9163d0 = this.f13493b;
            bundle2 = this.f13492a;
            C8541r.m11034b(obj);
        }
        if (obj != null) {
            bundle2.putBoolean(C15495G.f52505x, true);
            ((PlayerLyricsViewModel) c9163d0.getValue()).setLyricsDeeplink(this.f13495d, this.f13498g, false);
        }
        bundle = bundle2;
        C3955h.f13516a.getClass();
        C13402j c13402j = C3955h.f13517b;
        C3671p.f12515f.mo6950e(new C13394b(c13402j.f46876c, bundle, c13402j.f46877d, null, false, 24));
        return Unit.f64582a;
        C13387E.a aVar = (C13387E.a) obj;
        if (!this.f13496e.f63366a.f31896d.m12827a(AbstractC9187u.b.STARTED)) {
            C3955h c3955h = C3955h.f13516a;
            Objects.toString(this.f13497f);
            return Unit.f64582a;
        }
        if (aVar == null) {
            C3955h c3955h2 = C3955h.f13516a;
            C13397e c13397e = C13397e.f46855a;
            Uri uri = this.f13497f;
            ActivityC9033t activityC9033t2 = this.f13496e;
            c13397e.getClass();
            C13397e.m16993d(uri, activityC9033t2);
            return Unit.f64582a;
        }
        Bundle bundle4 = new Bundle();
        String str2 = this.f13495d;
        bundle4.putString("adamId", aVar.f46822a);
        bundle4.putString("url", aVar.f46823b);
        bundle4.putString("highlightItemId", str2);
        C4777a.f15977a.getClass();
        if (!C4777a.m7054h()) {
            C3955h.f13516a.getClass();
            C13402j c13402j2 = C3955h.f13517b;
            C3671p.f12515f.mo6950e(new C13394b(c13402j2.f46876c, bundle4, c13402j2.f46877d, null, false, 24));
            C20390b.m26863b().m26867f(new UpsellEvent(aVar.f46824c));
            return Unit.f64582a;
        }
        ActivityC9033t activityC9033t3 = this.f13496e;
        C9163d0 c9163d1 = new C9163d0(C19965G.f64588a.mo26494b(PlayerLyricsViewModel.class), new b(activityC9033t3), new a(activityC9033t3), new c(activityC9033t3));
        C2806x c2806x = C19132a.f61314f;
        boolean z10 = c2806x != null && C13658f1.m17309b(c2806x.getPlaybackState(), c2806x.getPlayWhenReady()) == 1;
        Integer num = (c2806x == null || (c25746yMo4113i0 = c2806x.mo4113i0()) == null || (bundle3 = c25746yMo4113i0.f89108J) == null) ? null : new Integer(bundle3.getInt(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_TYPE, 0));
        boolean z11 = (num != null && num.intValue() == 3) || (num != null && num.intValue() == 6);
        if (!z10 && !z11) {
            C3955h c3955h3 = C3955h.f13516a;
            CollectionItemView collectionItemView = aVar.f46824c;
            int i11 = this.f13498g;
            ActivityC9033t activityC9033t4 = this.f13496e;
            this.f13492a = bundle4;
            this.f13493b = c9163d1;
            this.f13494c = 2;
            obj = C3955h.m6052a(c3955h3, collectionItemView, i11, activityC9033t4, this);
            if (obj != enumC18475a) {
                bundle2 = bundle4;
                c9163d0 = c9163d1;
                if (obj != null) {
                    bundle2.putBoolean(C15495G.f52505x, true);
                    ((PlayerLyricsViewModel) c9163d0.getValue()).setLyricsDeeplink(this.f13495d, this.f13498g, false);
                }
                bundle = bundle2;
            }
            return enumC18475a;
        }
        ((PlayerLyricsViewModel) c9163d1.getValue()).setLyricsDeeplink(this.f13495d, this.f13498g, true);
        bundle = bundle4;
        C3955h.f13516a.getClass();
        C13402j c13402j3 = C3955h.f13517b;
        C3671p.f12515f.mo6950e(new C13394b(c13402j3.f46876c, bundle, c13402j3.f46877d, null, false, 24));
        return Unit.f64582a;
    }
}
