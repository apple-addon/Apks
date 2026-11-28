package H4;

import C3.C1004w;
import C3.InterfaceC0992j;
import C3.InterfaceC0997o;
import J3.InterfaceC1328b;
import J3.K;
import J4.n4;
import Z3.InterfaceC2806n;
import Z3.r;
import android.content.Context;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.g0;
import com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController;
import com.apple.android.music.playback.player.PlayerTrackSelector;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Predicate;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.x;
import p445vi.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements r, Tf.e, C1004w.a, InterfaceC0997o, Predicate, g0 {
    public static String b(int i10, Context context, String str) {
        String string = context.getResources().getString(i10);
        l.f(string, str);
        return string;
    }

    public static n c(Class cls, String str, String str2, int i10, H h3) {
        return h3.g(new x(cls, str, str2, i10));
    }

    @Override // C3.InterfaceC0997o
    public void accept(Object obj) {
        ((n4) obj).h0();
    }

    @Override // Tf.e
    public Object apply(Object obj) {
        return new K((InterfaceC0992j) obj);
    }

    @Override // Z3.r
    public InterfaceC2806n[] createExtractors() {
        return new InterfaceC2806n[]{new c()};
    }

    @Override // com.airbnb.epoxy.g0
    public void d(AbstractC3245w abstractC3245w, Object obj) {
        AddMusicSuggestionsEpoxyController.buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$12((p337q7.e) abstractC3245w, (q7.d.a) obj);
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(Object obj) {
        return PlayerTrackSelector.isAac((Format) obj);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }
}
