package p283N9;

import ai.C8541r;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.AbstractC9187u;
import com.apple.android.music.navigation.deeplink.C13387E;
import com.apple.android.music.navigation.deeplink.C13394b;
import com.apple.android.music.navigation.deeplink.C13402j;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p262M9.C3671p;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: N9.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.navigation.deeplink.handlers.SongDeepLinkHandler$handleSongUri$1", m24904f = "SongDeepLinkHandler.kt", m24905l = {53}, m24906m = "invokeSuspend")
public final class C3958k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f13519a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f13520b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ActivityC9033t f13521c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Uri f13522d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Bundle f13523e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3958k(String str, ActivityC9033t activityC9033t, Uri uri, Bundle bundle, Continuation<? super C3958k> continuation) {
        super(2, continuation);
        this.f13520b = str;
        this.f13521c = activityC9033t;
        this.f13522d = uri;
        this.f13523e = bundle;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3958k(this.f13520b, this.f13521c, this.f13522d, this.f13523e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C3958k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f13519a;
        String str = this.f13520b;
        ActivityC9033t activityC9033t = this.f13521c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C13387E c13387e = C13387E.f46821a;
            this.f13519a = 1;
            obj = c13387e.m16984a(str, activityC9033t, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        C13387E.a aVar = (C13387E.a) obj;
        if (!activityC9033t.f63366a.f31896d.m12827a(AbstractC9187u.b.STARTED)) {
            C3959l c3959l = C3959l.f13524a;
            Objects.toString(this.f13522d);
            return Unit.f64582a;
        }
        Bundle bundle = this.f13523e;
        if (aVar == null) {
            C4060K.m6151c(Log.w(C3959l.f13525b, "handleSongUri: failed to resolve parent album for song " + str + ", navigating without it"));
        } else {
            bundle.putString("adamId", aVar.f46822a);
            bundle.putString("url", aVar.f46823b);
        }
        C3959l.f13524a.getClass();
        C13402j c13402j = C3959l.f13526c;
        C3671p.f12515f.mo6950e(new C13394b(c13402j.f46876c, bundle, c13402j.f46877d, null, false, 24));
        return Unit.f64582a;
    }
}
