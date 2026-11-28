package p299o9;

import Oc.c;
import android.content.Context;
import androidx.room.C2985t;
import androidx.room.w;
import com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p316p5.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static AudioAnalysisCache f67103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f67104b = new a(3, 4);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p157h5.a {
        @Override // p157h5.a
        public final void b(b database) {
            l.g(database, "database");
            database.F("ALTER TABLE cachedaudioanalysis ADD COLUMN hasFades INTEGER NOT NULL DEFAULT -1 ");
        }
    }

    public static final AudioAnalysisCache a() {
        synchronized (G.f62970a.b(AudioAnalysisCache.class)) {
            try {
                if (f67103a == null) {
                    w.a aVarA = C2985t.a((Context) c.h().a().f2301a, AudioAnalysisCache.class, "AudioAnalysisDB");
                    aVarA.a(f67104b);
                    aVarA.f33825p = false;
                    aVarA.f33826q = true;
                    f67103a = (AudioAnalysisCache) aVarA.b();
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        AudioAnalysisCache audioAnalysisCache = f67103a;
        if (audioAnalysisCache != null) {
            return audioAnalysisCache;
        }
        l.m("INSTANCE");
        throw null;
    }
}
