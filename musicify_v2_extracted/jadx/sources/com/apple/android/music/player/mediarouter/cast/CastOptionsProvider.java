package com.apple.android.music.player.mediarouter.cast;

import android.content.Context;
import com.apple.android.music.R;
import com.google.android.gms.internal.cast.W0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p038be.C3119h;
import p060ce.AbstractC3212l;
import p060ce.C3203c;
import p060ce.InterfaceC3207g;
import p060ce.O;
import p060ce.Q;
import p082de.C4922a;
import p082de.C4928g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastOptionsProvider;", "Lce/g;", "<init>", "()V", "Landroid/content/Context;", "context", "Lce/c;", "getCastOptions", "(Landroid/content/Context;)Lce/c;", "", "Lce/l;", "getAdditionalSessionProviders", "(Landroid/content/Context;)Ljava/util/List;", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CastOptionsProvider implements InterfaceC3207g {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "CastOptionsProvider";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastOptionsProvider$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "getReceiverApplicationId", "context", "Landroid/content/Context;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getReceiverApplicationId(Context context) {
            String string = context.getString(R.string.prod_shipping_cast_application_id);
            l.f(string, "getString(...)");
            return string;
        }

        private Companion() {
        }
    }

    @Override // p060ce.InterfaceC3207g
    public List<AbstractC3212l> getAdditionalSessionProviders(Context context) {
        l.g(context, "context");
        return null;
    }

    @Override // p060ce.InterfaceC3207g
    public C3203c getCastOptions(Context context) {
        l.g(context, "context");
        Companion companion = INSTANCE;
        companion.getReceiverApplicationId(context);
        new C4928g(C4928g.f56796k0, C4928g.f56797l0, 10000L, null, C4928g.a.a("smallIconDrawableResId"), C4928g.a.a("stopLiveStreamDrawableResId"), C4928g.a.a("pauseDrawableResId"), C4928g.a.a("playDrawableResId"), C4928g.a.a("skipNextDrawableResId"), C4928g.a.a("skipPrevDrawableResId"), C4928g.a.a("forwardDrawableResId"), C4928g.a.a("forward10DrawableResId"), C4928g.a.a("forward30DrawableResId"), C4928g.a.a("rewindDrawableResId"), C4928g.a.a("rewind10DrawableResId"), C4928g.a.a("rewind30DrawableResId"), C4928g.a.a("disconnectDrawableResId"), C4928g.a.a("notificationImageSizeDimenResId"), C4928g.a.a("castingToDeviceStringResId"), C4928g.a.a("stopLiveStreamStringResId"), C4928g.a.a("pauseStringResId"), C4928g.a.a("playStringResId"), C4928g.a.a("skipNextStringResId"), C4928g.a.a("skipPrevStringResId"), C4928g.a.a("forwardStringResId"), C4928g.a.a("forward10StringResId"), C4928g.a.a("forward30StringResId"), C4928g.a.a("rewindStringResId"), C4928g.a.a("rewind10StringResId"), C4928g.a.a("rewind30StringResId"), C4928g.a.a("disconnectStringResId"), null, false, false);
        C4922a c4922a = new C4922a("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        ArrayList arrayList = new ArrayList();
        C3119h c3119h = new C3119h();
        ArrayList arrayList2 = new ArrayList();
        String receiverApplicationId = companion.getReceiverApplicationId(context);
        W0.a(C3203c.f37238W, "use Optional.orNull() instead of Optional.or(null)");
        O o10 = C3203c.f37236U;
        W0.a(o10, "use Optional.orNull() instead of Optional.or(null)");
        Q q2 = C3203c.f37237V;
        W0.a(q2, "use Optional.orNull() instead of Optional.or(null)");
        return new C3203c(receiverApplicationId, arrayList, false, c3119h, true, c4922a, true, 0.05000000074505806d, false, false, true, arrayList2, true, false, o10, q2, false, false);
    }
}
