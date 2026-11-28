package Hd;

import C3.C1004w;
import C3.InterfaceC0997o;
import I3.C1284e;
import J3.InterfaceC1328b;
import J4.n4;
import R3.InterfaceC1870u;
import Uf.E;
import Uf.S;
import Z3.InterfaceC2806n;
import android.content.SharedPreferences;
import com.apple.android.music.AppleMusicApplication;
import com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener;
import com.google.android.exoplayer2.util.EventDispatcher;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w implements Ed.j, C1004w.a, InterfaceC0997o, Tf.e, Dh.e, EventDispatcher.Event, Z3.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6295a;

    public /* synthetic */ w(int i10) {
        this.f6295a = i10;
    }

    public static void c(SharedPreferences sharedPreferences, String str, boolean z10) {
        sharedPreferences.edit().putBoolean(str, z10).apply();
    }

    @Override // C3.InterfaceC0997o
    public void accept(Object obj) {
        switch (this.f6295a) {
            case 2:
                ((n4) obj).p();
                break;
            default:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                break;
        }
    }

    @Override // Tf.e
    public Object apply(Object obj) {
        return E.y(S.a(new A6.m(), ((InterfaceC1870u) obj).getTrackGroups().f16697b));
    }

    @Override // Z3.r
    public InterfaceC2806n[] createExtractors() {
        return new InterfaceC2806n[]{new p115f4.b()};
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    @Override // com.google.android.exoplayer2.util.EventDispatcher.Event
    public void sendTo(Object obj) {
        ((DefaultDrmSessionEventListener) obj).onDrmKeysLoaded();
    }

    public /* synthetic */ w(InterfaceC1328b.a aVar, C1284e c1284e) {
        this.f6295a = 1;
    }

    @Override // Ed.j
    public void b(Exception exc) {
    }
}
