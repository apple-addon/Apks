package com.apple.android.music.player.mediarouter.cast;

import android.content.Context;
import be.C9992h;
import com.apple.android.music.R;
import com.google.android.gms.internal.cast.C16667W0;
import de.C18120a;
import de.C18126g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p582ce.AbstractC10319l;
import p582ce.C10299O;
import p582ce.C10301Q;
import p582ce.C10310c;
import p582ce.InterfaceC10314g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastOptionsProvider;", "Lce/g;", "<init>", "()V", "Landroid/content/Context;", "context", "Lce/c;", "getCastOptions", "(Landroid/content/Context;)Lce/c;", "", "Lce/l;", "getAdditionalSessionProviders", "(Landroid/content/Context;)Ljava/util/List;", "Companion", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CastOptionsProvider implements InterfaceC10314g {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "CastOptionsProvider";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastOptionsProvider$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "getReceiverApplicationId", "context", "Landroid/content/Context;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getReceiverApplicationId(Context context) {
            String string = context.getString(R.string.prod_shipping_cast_application_id);
            C19981l.m26524f(string, "getString(...)");
            return string;
        }

        private Companion() {
        }
    }

    @Override // p582ce.InterfaceC10314g
    public List<AbstractC10319l> getAdditionalSessionProviders(Context context) {
        C19981l.m26525g(context, "context");
        return null;
    }

    @Override // p582ce.InterfaceC10314g
    public C10310c getCastOptions(Context context) {
        C19981l.m26525g(context, "context");
        Companion companion = INSTANCE;
        companion.getReceiverApplicationId(context);
        new C18126g(C18126g.f58303k0, C18126g.f58304l0, 10000L, null, C18126g.a.m24121a("smallIconDrawableResId"), C18126g.a.m24121a("stopLiveStreamDrawableResId"), C18126g.a.m24121a("pauseDrawableResId"), C18126g.a.m24121a("playDrawableResId"), C18126g.a.m24121a("skipNextDrawableResId"), C18126g.a.m24121a("skipPrevDrawableResId"), C18126g.a.m24121a("forwardDrawableResId"), C18126g.a.m24121a("forward10DrawableResId"), C18126g.a.m24121a("forward30DrawableResId"), C18126g.a.m24121a("rewindDrawableResId"), C18126g.a.m24121a("rewind10DrawableResId"), C18126g.a.m24121a("rewind30DrawableResId"), C18126g.a.m24121a("disconnectDrawableResId"), C18126g.a.m24121a("notificationImageSizeDimenResId"), C18126g.a.m24121a("castingToDeviceStringResId"), C18126g.a.m24121a("stopLiveStreamStringResId"), C18126g.a.m24121a("pauseStringResId"), C18126g.a.m24121a("playStringResId"), C18126g.a.m24121a("skipNextStringResId"), C18126g.a.m24121a("skipPrevStringResId"), C18126g.a.m24121a("forwardStringResId"), C18126g.a.m24121a("forward10StringResId"), C18126g.a.m24121a("forward30StringResId"), C18126g.a.m24121a("rewindStringResId"), C18126g.a.m24121a("rewind10StringResId"), C18126g.a.m24121a("rewind30StringResId"), C18126g.a.m24121a("disconnectStringResId"), null, false, false);
        C18120a c18120a = new C18120a("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        ArrayList arrayList = new ArrayList();
        C9992h c9992h = new C9992h();
        ArrayList arrayList2 = new ArrayList();
        String receiverApplicationId = companion.getReceiverApplicationId(context);
        C16667W0.m20462a(C10310c.f37818W, "use Optional.orNull() instead of Optional.or(null)");
        C10299O c10299o = C10310c.f37816U;
        C16667W0.m20462a(c10299o, "use Optional.orNull() instead of Optional.or(null)");
        C10301Q c10301q = C10310c.f37817V;
        C16667W0.m20462a(c10301q, "use Optional.orNull() instead of Optional.or(null)");
        return new C10310c(receiverApplicationId, arrayList, false, c9992h, true, c18120a, true, 0.05000000074505806d, false, false, true, arrayList2, true, false, c10299o, c10301q, false, false);
    }
}
