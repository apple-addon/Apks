package G8;

import C3.C1004w;
import android.webkit.URLUtil;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.common.K;
import com.apple.android.music.common.N;
import com.apple.android.music.common.O;
import com.apple.android.music.library.LibraryBaseViewModel;
import com.apple.android.music.playback.player.PlayerTrackSelector;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Predicate;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import p509z3.E;
import p509z3.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements Dh.e, C1004w.a, W0.i, Dh.g, Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5108b;

    public /* synthetic */ l(long j10, x xVar) {
        this.f5107a = 0;
        this.f5108b = xVar;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        switch (this.f5107a) {
            case 0:
                SVMediaError error = (SVMediaError) obj;
                kotlin.jvm.internal.l.g(error, "error");
                Objects.toString(error.code());
                if (error.code() == SVMediaError.a.NoError) {
                    x xVar = (x) this.f5108b;
                    xVar.getClass();
                    xVar.f5128a.c(new C8.h(C8.h.a.ON_COLLECTIONS_DOWNLOADING_REFRESH, null, 0, null, 14));
                }
                break;
            default:
                ((LibraryBaseViewModel) this.f5108b).lambda$resetAndInitializeLibrary$2((SVMediaError) obj);
                break;
        }
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) throws Throwable {
        O o10 = (O) obj;
        ((N) this.f5108b).getClass();
        ArrayList<K> arrayList = o10.f40601e;
        if (arrayList != null) {
            arrayList.size();
        }
        if (arrayList != null) {
            for (K k10 : arrayList) {
                if (p179i7.a.i(k10.f40493g)) {
                    k10.f40490d = p179i7.a.f(k10.f40493g);
                    o10.c(k10);
                } else if (k10.f40489c == 4 || !p179i7.a.i(k10.f40487a)) {
                    try {
                        String strP = p179i7.j.INSTANCE.p(k10.f40487a);
                        if (strP != null && URLUtil.isValidUrl(strP)) {
                            k10.f40490d = strP;
                            o10.c(k10);
                        }
                    } catch (IOException unused) {
                    }
                } else {
                    k10.f40490d = p179i7.a.f(k10.f40487a);
                    o10.c(k10);
                }
            }
        }
        return o10;
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(Object obj) {
        return PlayerTrackSelector.lambda$getSpatialAudioAdaptiveTracks$1((Predicate) this.f5108b, (Format) obj);
    }

    @Override // W0.i
    public double h(double d10) {
        float[] fArr = W0.e.f24662a;
        return W0.e.d((W0.p) this.f5108b, d10);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((F.c) obj).onPlaybackParametersChanged((E) this.f5108b);
    }

    public /* synthetic */ l(Object obj, int i10) {
        this.f5107a = i10;
        this.f5108b = obj;
    }
}
