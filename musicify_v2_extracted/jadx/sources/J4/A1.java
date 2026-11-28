package J4;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.TextUtils;
import com.apple.android.music.playback.RecentlyPlayedMediaProvider;
import com.google.android.exoplayer2.util.Log;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class A1 extends AbstractServiceC1423k3 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final String f7981e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final String f7982f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final String f7983g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final String f7984h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bundle f7985a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f7986b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f7987c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f7988d;

        static {
            int i10 = C3.d0.f1720a;
            f7981e = Integer.toString(0, 36);
            f7982f = Integer.toString(1, 36);
            f7983g = Integer.toString(2, 36);
            f7984h = Integer.toString(3, 36);
        }

        public a(Bundle bundle, boolean z10, boolean z11, boolean z12) {
            this.f7985a = new Bundle(bundle);
            this.f7986b = z10;
            this.f7987c = z11;
            this.f7988d = z12;
        }

        public static a a(Bundle bundle) {
            Bundle bundleN = C3.d0.n(bundle.getBundle(f7981e));
            boolean z10 = bundle.getBoolean(f7982f, false);
            boolean z11 = bundle.getBoolean(f7983g, false);
            boolean z12 = bundle.getBoolean(f7984h, false);
            if (bundleN == null) {
                bundleN = Bundle.EMPTY;
            }
            return new a(bundleN, z10, z11, z12);
        }

        public final Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putBundle(f7981e, this.f7985a);
            bundle.putBoolean(f7982f, this.f7986b);
            bundle.putBoolean(f7983g, this.f7987c);
            bundle.putBoolean(f7984h, this.f7988d);
            return bundle;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends C1452q2 {

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends C1452q2.a<b, a, InterfaceC0072b> {

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            public boolean f7989n;
        }

        /* JADX INFO: renamed from: J4.A1$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public interface InterfaceC0072b extends C1452q2.b {
            default Zf.v g(final a aVar, final b bVar, final C1452q2.e eVar, final String str) {
                return C3.d0.d0(o(bVar, eVar, str), new Zf.g() { // from class: J4.B1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // Zf.g
                    public final Zf.q apply(Object obj) {
                        V v9;
                        Boolean bool;
                        C1468u c1468u = (C1468u) obj;
                        if (c1468u.f9023a != 0 || (v9 = c1468u.f9025c) == 0 || (bool = ((C7059w) v9).f86992d.f87185r) == null || !bool.booleanValue()) {
                            int i10 = c1468u.f9023a;
                            if (i10 == 0) {
                                i10 = -3;
                            }
                            return Zf.m.j1(C1468u.b(i10));
                        }
                        C1452q2.e eVarK = eVar;
                        if (eVarK.f8958b != 0) {
                            A1.b bVar2 = bVar;
                            bVar2.getClass();
                            String str2 = str;
                            F3.m.n(!TextUtils.isEmpty(str2));
                            C1377b2 c1377b2 = (C1377b2) bVar2.f8937a;
                            if (!c1377b2.f8073A || !c1377b2.o(eVarK) || (eVarK = c1377b2.k()) != null) {
                                c1377b2.f(eVarK, new X1(c1377b2, str2, Log.LOG_LEVEL_OFF, aVar));
                            }
                        }
                        return Zf.m.j1(new C1468u(0, SystemClock.elapsedRealtime(), null, null, null, 1));
                    }
                });
            }

            default Zf.q l(b bVar, C1452q2.e eVar, String str, int i10, a aVar) {
                return Zf.m.j1(C1468u.b(-6));
            }

            default Zf.o m(b bVar, C1452q2.e eVar, a aVar) {
                return Zf.m.j1(C1468u.b(-6));
            }

            default Zf.q<C1468u<Uf.E<C7059w>>> n(b bVar, C1452q2.e eVar, String str, int i10, int i11, a aVar) {
                return Zf.m.j1(C1468u.b(-6));
            }

            default Zf.o o(b bVar, C1452q2.e eVar, String str) {
                return Zf.m.j1(C1468u.b(-6));
            }

            default Zf.o q(b bVar, C1452q2.e eVar, String str) {
                return Zf.m.j1(new C1468u(0, SystemClock.elapsedRealtime(), null, null, null, 1));
            }

            default Zf.q r(a aVar, b bVar, C1452q2.e eVar, String str) {
                return Zf.m.j1(C1468u.b(-6));
            }
        }

        @Override // J4.C1452q2
        public final G2 b() {
            return (C1377b2) this.f8937a;
        }

        public final void f(int i10, a aVar) {
            String str = RecentlyPlayedMediaProvider.MEDIA_ID_RECENTS_ROOT;
            F3.m.n(!TextUtils.isEmpty(RecentlyPlayedMediaProvider.MEDIA_ID_RECENTS_ROOT));
            F3.m.n(i10 >= 0);
            C1377b2 c1377b2 = (C1377b2) this.f8937a;
            Uf.l0 l0VarH = c1377b2.f8439G.f8937a.h();
            for (int i11 = 0; i11 < l0VarH.f22822d; i11++) {
                C1452q2.e eVarK = (C1452q2.e) l0VarH.get(i11);
                if (!c1377b2.f8073A || !c1377b2.o(eVarK) || (eVarK = c1377b2.k()) != null) {
                    c1377b2.f(eVarK, new X1(c1377b2, str, i10, aVar));
                }
            }
        }
    }

    @Override // J4.AbstractServiceC1423k3
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public abstract b f(C1452q2.e eVar);

    @Override // J4.AbstractServiceC1423k3, androidx.lifecycle.F, android.app.Service
    public final IBinder onBind(Intent intent) {
        if (intent == null) {
            return null;
        }
        if (!"androidx.media3.session.MediaLibraryService".equals(intent.getAction())) {
            return super.onBind(intent);
        }
        AbstractServiceC1423k3.b bVar = this.f8676d;
        bVar.getClass();
        return bVar;
    }
}
