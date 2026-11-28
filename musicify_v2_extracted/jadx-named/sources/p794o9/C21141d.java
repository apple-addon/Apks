package p794o9;

import android.content.Context;
import androidx.room.AbstractC9504w;
import androidx.room.C9501t;
import com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p306Oc.C4446c;
import p666h5.AbstractC18874a;
import p812p5.InterfaceC21518b;

/* JADX INFO: renamed from: o9.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21141d {

    /* JADX INFO: renamed from: a */
    public static AudioAnalysisCache f68777a;

    /* JADX INFO: renamed from: b */
    public static final a f68778b = new a(3, 4);

    /* JADX INFO: renamed from: o9.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC18874a {
        @Override // p666h5.AbstractC18874a
        /* JADX INFO: renamed from: b */
        public final void mo5969b(InterfaceC21518b database) {
            C19981l.m26525g(database, "database");
            database.mo28212F("ALTER TABLE cachedaudioanalysis ADD COLUMN hasFades INTEGER NOT NULL DEFAULT -1 ");
        }
    }

    /* JADX INFO: renamed from: a */
    public static final AudioAnalysisCache m27856a() {
        synchronized (C19965G.f64588a.mo26494b(AudioAnalysisCache.class)) {
            try {
                if (f68777a == null) {
                    AbstractC9504w.a aVarM13857a = C9501t.m13857a((Context) C4446c.m6770h().m26776a().f2300a, AudioAnalysisCache.class, "AudioAnalysisDB");
                    aVarM13857a.m13864a(f68778b);
                    aVarM13857a.f34341p = false;
                    aVarM13857a.f34342q = true;
                    f68777a = (AudioAnalysisCache) aVarM13857a.m13865b();
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        AudioAnalysisCache audioAnalysisCache = f68777a;
        if (audioAnalysisCache != null) {
            return audioAnalysisCache;
        }
        C19981l.m26531m("INSTANCE");
        throw null;
    }
}
