package N9;

import I.X0;
import Nj.C1699g;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.R;
import com.apple.android.music.common.EnumC3570z;
import com.apple.android.music.navigation.deeplink.C3836e;
import com.apple.android.music.navigation.deeplink.I;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.G;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f13354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f13355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.apple.android.music.navigation.deeplink.j f13356c;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C5267k implements p<Uri, ActivityC2871t, Unit> {
        @Override // p308oi.p
        public final Unit invoke(Uri uri, ActivityC2871t activityC2871t) {
            Uri p8 = uri;
            ActivityC2871t p10 = activityC2871t;
            kotlin.jvm.internal.l.g(p8, "p0");
            kotlin.jvm.internal.l.g(p10, "p1");
            ((l) this.receiver).getClass();
            Bundle bundle = new Bundle();
            I.f45586a.getClass();
            I.c(p8, bundle);
            String string = bundle.getString("item_id");
            if (string == null) {
                p8.toString();
                C3836e.f45607a.getClass();
                C3836e.d(p8, p10);
            } else {
                C1699g.c(E.a.g(p10), null, null, new k(string, p10, p8, bundle, null), 3);
            }
            return Unit.f62964a;
        }
    }

    static {
        l lVar = new l();
        f13354a = lVar;
        f13355b = G.f62970a.b(l.class).i();
        f13356c = new com.apple.android.music.navigation.deeplink.j(new String[]{"/song/{id}", "/song/{name}/{id}"}, null, R.id.action_song_compose, EnumC3570z.NEW, null, null, new N9.a(new X0(1), new a(2, lVar, l.class, "handleSongUri", "handleSongUri(Landroid/net/Uri;Landroidx/fragment/app/FragmentActivity;)V", 0)), null, null, null, new j(), null, 2994);
    }
}
