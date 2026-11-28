package p155H4;

import android.content.Context;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController;
import com.apple.android.music.playback.player.PlayerTrackSelector;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Predicate;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p047C3.C0549w;
import p047C3.InterfaceC0530j;
import p047C3.InterfaceC0540o;
import p195J3.C2464K;
import p195J3.InterfaceC2489b;
import p196J4.C2751n4;
import p413Tf.InterfaceC6463e;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8204r;
import p828q7.AbstractC21860d;
import p828q7.C21861e;
import vi.InterfaceC23825n;

/* JADX INFO: renamed from: H4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1893a implements InterfaceC8204r, InterfaceC6463e, C0549w.a, InterfaceC0540o, Predicate, InterfaceC10423g0 {
    /* JADX INFO: renamed from: b */
    public static String m3194b(int i10, Context context, String str) {
        String string = context.getResources().getString(i10);
        C19981l.m26524f(string, str);
        return string;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC23825n m3195c(Class cls, String str, String str2, int i10, C19966H c19966h) {
        return c19966h.mo26499g(new C19993x(cls, str, str2, i10));
    }

    @Override // p047C3.InterfaceC0540o
    public void accept(Object obj) {
        ((C2751n4) obj).mo4111h0();
    }

    @Override // p413Tf.InterfaceC6463e
    public Object apply(Object obj) {
        return new C2464K((InterfaceC0530j) obj);
    }

    @Override // p521Z3.InterfaceC8204r
    public InterfaceC8200n[] createExtractors() {
        return new InterfaceC8200n[]{new C1895c()};
    }

    @Override // com.airbnb.epoxy.InterfaceC10423g0
    /* JADX INFO: renamed from: d */
    public void mo220d(AbstractC10469w abstractC10469w, Object obj) {
        AddMusicSuggestionsEpoxyController.buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$12((C21861e) abstractC10469w, (AbstractC21860d.a) obj);
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(Object obj) {
        return PlayerTrackSelector.isAac((Format) obj);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }
}
