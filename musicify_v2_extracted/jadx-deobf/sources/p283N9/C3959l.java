package p283N9;

import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.R;
import com.apple.android.music.common.EnumC12179z;
import com.apple.android.music.navigation.deeplink.C13391I;
import com.apple.android.music.navigation.deeplink.C13397e;
import com.apple.android.music.navigation.deeplink.C13402j;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p170I.C2087X0;
import p292Nj.C4101g;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: N9.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3959l {

    /* JADX INFO: renamed from: a */
    public static final C3959l f13524a;

    /* JADX INFO: renamed from: b */
    public static final String f13525b;

    /* JADX INFO: renamed from: c */
    public static final C13402j f13526c;

    /* JADX INFO: renamed from: N9.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C19980k implements InterfaceC21237p<Uri, ActivityC9033t, Unit> {
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(Uri uri, ActivityC9033t activityC9033t) {
            Uri p8 = uri;
            ActivityC9033t p10 = activityC9033t;
            C19981l.m26525g(p8, "p0");
            C19981l.m26525g(p10, "p1");
            ((C3959l) this.receiver).getClass();
            Bundle bundle = new Bundle();
            C13391I.f46834a.getClass();
            C13391I.m16987c(p8, bundle);
            String string = bundle.getString("item_id");
            if (string == null) {
                p8.toString();
                C13397e.f46855a.getClass();
                C13397e.m16993d(p8, p10);
            } else {
                C4101g.m6221c(C0911a.m1575g(p10), null, null, new C3958k(string, p10, p8, bundle, null), 3);
            }
            return Unit.f64582a;
        }
    }

    static {
        C3959l c3959l = new C3959l();
        f13524a = c3959l;
        f13525b = C19965G.f64588a.mo26494b(C3959l.class).mo26515i();
        f13526c = new C13402j(new String[]{"/song/{id}", "/song/{name}/{id}"}, null, R.id.action_song_compose, EnumC12179z.NEW, null, null, new C3948a(new C2087X0(1), new a(2, c3959l, C3959l.class, "handleSongUri", "handleSongUri(Landroid/net/Uri;Landroidx/fragment/app/FragmentActivity;)V", 0)), null, null, null, new C3957j(), null, 2994);
    }
}
