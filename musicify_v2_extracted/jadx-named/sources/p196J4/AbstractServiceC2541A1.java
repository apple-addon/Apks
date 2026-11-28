package p196J4;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.TextUtils;
import com.apple.android.music.playback.RecentlyPlayedMediaProvider;
import com.google.android.exoplayer2.util.Log;
import p047C3.C0519d0;
import p112F3.C1255m;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p533Zf.C8293m;
import p533Zf.C8295o;
import p533Zf.C8302v;
import p533Zf.InterfaceC8287g;
import p533Zf.InterfaceFutureC8297q;
import p987z3.C25744w;

/* JADX INFO: renamed from: J4.A1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractServiceC2541A1 extends AbstractServiceC2732k3 {

    /* JADX INFO: renamed from: J4.A1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: e */
        public static final String f8072e;

        /* JADX INFO: renamed from: f */
        public static final String f8073f;

        /* JADX INFO: renamed from: g */
        public static final String f8074g;

        /* JADX INFO: renamed from: h */
        public static final String f8075h;

        /* JADX INFO: renamed from: a */
        public final Bundle f8076a;

        /* JADX INFO: renamed from: b */
        public final boolean f8077b;

        /* JADX INFO: renamed from: c */
        public final boolean f8078c;

        /* JADX INFO: renamed from: d */
        public final boolean f8079d;

        static {
            int i10 = C0519d0.f1713a;
            f8072e = Integer.toString(0, 36);
            f8073f = Integer.toString(1, 36);
            f8074g = Integer.toString(2, 36);
            f8075h = Integer.toString(3, 36);
        }

        public a(Bundle bundle, boolean z10, boolean z11, boolean z12) {
            this.f8076a = new Bundle(bundle);
            this.f8077b = z10;
            this.f8078c = z11;
            this.f8079d = z12;
        }

        /* JADX INFO: renamed from: a */
        public static a m4058a(Bundle bundle) {
            Bundle bundleM1000n = C0519d0.m1000n(bundle.getBundle(f8072e));
            boolean z10 = bundle.getBoolean(f8073f, false);
            boolean z11 = bundle.getBoolean(f8074g, false);
            boolean z12 = bundle.getBoolean(f8075h, false);
            if (bundleM1000n == null) {
                bundleM1000n = Bundle.EMPTY;
            }
            return new a(bundleM1000n, z10, z11, z12);
        }

        /* JADX INFO: renamed from: b */
        public final Bundle m4059b() {
            Bundle bundle = new Bundle();
            bundle.putBundle(f8072e, this.f8076a);
            bundle.putBoolean(f8073f, this.f8077b);
            bundle.putBoolean(f8074g, this.f8078c);
            bundle.putBoolean(f8075h, this.f8079d);
            return bundle;
        }
    }

    /* JADX INFO: renamed from: J4.A1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends C2767q2 {

        /* JADX INFO: renamed from: J4.A1$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends C2767q2.a<b, a, InterfaceC25967b> {

            /* JADX INFO: renamed from: n */
            public boolean f8080n;
        }

        /* JADX INFO: renamed from: J4.A1$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public interface InterfaceC25967b extends C2767q2.b {
            /* JADX INFO: renamed from: g */
            default C8302v mo4062g(final a aVar, final b bVar, final C2767q2.e eVar, final String str) {
                return C0519d0.m989d0(mo4066o(bVar, eVar, str), new InterfaceC8287g() { // from class: J4.B1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p533Zf.InterfaceC8287g
                    public final InterfaceFutureC8297q apply(Object obj) {
                        V v9;
                        Boolean bool;
                        C2788u c2788u = (C2788u) obj;
                        if (c2788u.f9132a != 0 || (v9 = c2788u.f9134c) == 0 || (bool = ((C25744w) v9).f88928d.f89127r) == null || !bool.booleanValue()) {
                            int i10 = c2788u.f9132a;
                            if (i10 == 0) {
                                i10 = -3;
                            }
                            return C8293m.m10849j1(C2788u.m4646b(i10));
                        }
                        C2767q2.e eVarM4221k = eVar;
                        if (eVarM4221k.f9066b != 0) {
                            AbstractServiceC2541A1.b bVar2 = bVar;
                            bVar2.getClass();
                            String str2 = str;
                            C1255m.m2200n(!TextUtils.isEmpty(str2));
                            C2677b2 c2677b2 = (C2677b2) bVar2.f9044a;
                            if (!c2677b2.f8164A || !c2677b2.m4225o(eVarM4221k) || (eVarM4221k = c2677b2.m4221k()) != null) {
                                c2677b2.m4216f(eVarM4221k, new C2655X1(c2677b2, str2, Log.LOG_LEVEL_OFF, aVar));
                            }
                        }
                        return C8293m.m10849j1(new C2788u(0, SystemClock.elapsedRealtime(), null, null, null, 1));
                    }
                });
            }

            /* JADX INFO: renamed from: l */
            default InterfaceFutureC8297q mo4063l(b bVar, C2767q2.e eVar, String str, int i10, a aVar) {
                return C8293m.m10849j1(C2788u.m4646b(-6));
            }

            /* JADX INFO: renamed from: m */
            default C8295o mo4064m(b bVar, C2767q2.e eVar, a aVar) {
                return C8293m.m10849j1(C2788u.m4646b(-6));
            }

            /* JADX INFO: renamed from: n */
            default InterfaceFutureC8297q<C2788u<AbstractC6765E<C25744w>>> mo4065n(b bVar, C2767q2.e eVar, String str, int i10, int i11, a aVar) {
                return C8293m.m10849j1(C2788u.m4646b(-6));
            }

            /* JADX INFO: renamed from: o */
            default C8295o mo4066o(b bVar, C2767q2.e eVar, String str) {
                return C8293m.m10849j1(C2788u.m4646b(-6));
            }

            /* JADX INFO: renamed from: q */
            default C8295o mo4067q(b bVar, C2767q2.e eVar, String str) {
                return C8293m.m10849j1(new C2788u(0, SystemClock.elapsedRealtime(), null, null, null, 1));
            }

            /* JADX INFO: renamed from: r */
            default InterfaceFutureC8297q mo4068r(a aVar, b bVar, C2767q2.e eVar, String str) {
                return C8293m.m10849j1(C2788u.m4646b(-6));
            }
        }

        @Override // p196J4.C2767q2
        /* JADX INFO: renamed from: b */
        public final C2572G2 mo4060b() {
            return (C2677b2) this.f9044a;
        }

        /* JADX INFO: renamed from: f */
        public final void m4061f(int i10, a aVar) {
            String str = RecentlyPlayedMediaProvider.MEDIA_ID_RECENTS_ROOT;
            C1255m.m2200n(!TextUtils.isEmpty(RecentlyPlayedMediaProvider.MEDIA_ID_RECENTS_ROOT));
            C1255m.m2200n(i10 >= 0);
            C2677b2 c2677b2 = (C2677b2) this.f9044a;
            C6809l0 c6809l0Mo4218h = c2677b2.f8534G.f9044a.mo4218h();
            for (int i11 = 0; i11 < c6809l0Mo4218h.f23114d; i11++) {
                C2767q2.e eVarM4221k = (C2767q2.e) c6809l0Mo4218h.get(i11);
                if (!c2677b2.f8164A || !c2677b2.m4225o(eVarM4221k) || (eVarM4221k = c2677b2.m4221k()) != null) {
                    c2677b2.m4216f(eVarM4221k, new C2655X1(c2677b2, str, i10, aVar));
                }
            }
        }
    }

    @Override // p196J4.AbstractServiceC2732k3
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public abstract b mo4056f(C2767q2.e eVar);

    @Override // p196J4.AbstractServiceC2732k3, androidx.lifecycle.ServiceC9136F, android.app.Service
    public final IBinder onBind(Intent intent) {
        if (intent == null) {
            return null;
        }
        if (!"androidx.media3.session.MediaLibraryService".equals(intent.getAction())) {
            return super.onBind(intent);
        }
        AbstractServiceC2732k3.b bVar = this.f8775d;
        bVar.getClass();
        return bVar;
    }
}
