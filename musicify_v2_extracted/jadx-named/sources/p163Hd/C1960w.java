package p163Hd;

import android.content.SharedPreferences;
import com.apple.android.music.AppleMusicApplication;
import com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener;
import com.google.android.exoplayer2.util.EventDispatcher;
import p006A6.C0087m;
import p047C3.C0549w;
import p047C3.InterfaceC0540o;
import p083Dh.InterfaceC0873e;
import p101Ed.InterfaceC1068j;
import p174I3.C2214e;
import p195J3.InterfaceC2489b;
import p196J4.C2751n4;
import p360R3.InterfaceC4998u;
import p413Tf.InterfaceC6463e;
import p434Uf.AbstractC6765E;
import p434Uf.C6778S;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8204r;
import p633f4.C18388b;

/* JADX INFO: renamed from: Hd.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1960w implements InterfaceC1068j, C0549w.a, InterfaceC0540o, InterfaceC6463e, InterfaceC0873e, EventDispatcher.Event, InterfaceC8204r {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6349a;

    public /* synthetic */ C1960w(int i10) {
        this.f6349a = i10;
    }

    /* JADX INFO: renamed from: c */
    public static void m3267c(SharedPreferences sharedPreferences, String str, boolean z10) {
        sharedPreferences.edit().putBoolean(str, z10).apply();
    }

    @Override // p047C3.InterfaceC0540o
    public void accept(Object obj) {
        switch (this.f6349a) {
            case 2:
                ((C2751n4) obj).mo4125p();
                break;
            default:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                break;
        }
    }

    @Override // p413Tf.InterfaceC6463e
    public Object apply(Object obj) {
        return AbstractC6765E.m9125y(C6778S.m9160a(new C0087m(), ((InterfaceC4998u) obj).getTrackGroups().f16907b));
    }

    @Override // p521Z3.InterfaceC8204r
    public InterfaceC8200n[] createExtractors() {
        return new InterfaceC8200n[]{new C18388b()};
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    @Override // com.google.android.exoplayer2.util.EventDispatcher.Event
    public void sendTo(Object obj) {
        ((DefaultDrmSessionEventListener) obj).onDrmKeysLoaded();
    }

    public /* synthetic */ C1960w(InterfaceC2489b.a aVar, C2214e c2214e) {
        this.f6349a = 1;
    }

    @Override // p101Ed.InterfaceC1068j
    /* JADX INFO: renamed from: b */
    public void mo1210b(Exception exc) {
    }
}
