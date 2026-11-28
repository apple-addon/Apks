package p138G8;

import android.webkit.URLUtil;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.common.C11510K;
import com.apple.android.music.common.C11557O;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.library.LibraryBaseViewModel;
import com.apple.android.music.playback.player.PlayerTrackSelector;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Predicate;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p052C8.C0573h;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p458W0.C7370e;
import p458W0.C7381p;
import p458W0.InterfaceC7374i;
import p689i7.C19116a;
import p689i7.EnumC19125j;
import p987z3.C25704E;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: G8.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1591l implements InterfaceC0873e, C0549w.a, InterfaceC7374i, InterfaceC0875g, Predicate {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5145a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5146b;

    public /* synthetic */ C1591l(long j10, C1603x c1603x) {
        this.f5145a = 0;
        this.f5146b = c1603x;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        switch (this.f5145a) {
            case 0:
                SVMediaError error = (SVMediaError) obj;
                C19981l.m26525g(error, "error");
                Objects.toString(error.code());
                if (error.code() == SVMediaError.EnumC10513a.NoError) {
                    C1603x c1603x = (C1603x) this.f5146b;
                    c1603x.getClass();
                    c1603x.f5166a.mo1744c(new C0573h(C0573h.a.ON_COLLECTIONS_DOWNLOADING_REFRESH, null, 0, null, 14));
                }
                break;
            default:
                ((LibraryBaseViewModel) this.f5146b).lambda$resetAndInitializeLibrary$2((SVMediaError) obj);
                break;
        }
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) throws Throwable {
        C11557O c11557o = (C11557O) obj;
        ((EnumC11551N) this.f5146b).getClass();
        ArrayList<C11510K> arrayList = c11557o.f41787e;
        if (arrayList != null) {
            arrayList.size();
        }
        if (arrayList != null) {
            for (C11510K c11510k : arrayList) {
                if (C19116a.m25331i(c11510k.f41679g)) {
                    c11510k.f41676d = C19116a.m25328f(c11510k.f41679g);
                    c11557o.mo3785c(c11510k);
                } else if (c11510k.f41675c == 4 || !C19116a.m25331i(c11510k.f41673a)) {
                    try {
                        String strM25362p = EnumC19125j.INSTANCE.m25362p(c11510k.f41673a);
                        if (strM25362p != null && URLUtil.isValidUrl(strM25362p)) {
                            c11510k.f41676d = strM25362p;
                            c11557o.mo3785c(c11510k);
                        }
                    } catch (IOException unused) {
                    }
                } else {
                    c11510k.f41676d = C19116a.m25328f(c11510k.f41673a);
                    c11557o.mo3785c(c11510k);
                }
            }
        }
        return c11557o;
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(Object obj) {
        return PlayerTrackSelector.lambda$getSpatialAudioAdaptiveTracks$1((Predicate) this.f5146b, (Format) obj);
    }

    @Override // p458W0.InterfaceC7374i
    /* JADX INFO: renamed from: h */
    public double mo8h(double d10) {
        float[] fArr = C7370e.f24984a;
        return C7370e.m9828d((C7381p) this.f5146b, d10);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onPlaybackParametersChanged((C25704E) this.f5146b);
    }

    public /* synthetic */ C1591l(Object obj, int i10) {
        this.f5145a = i10;
        this.f5146b = obj;
    }
}
