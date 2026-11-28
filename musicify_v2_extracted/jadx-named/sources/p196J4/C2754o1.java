package p196J4;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Surface;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import p003A3.C0051f;
import p006A6.C0081g;
import p006A6.C0083i;
import p006A6.C0084j;
import p006A6.C0085k;
import p025B3.C0231c;
import p046C2.C0475a;
import p046C2.C0476b;
import p046C2.C0477c;
import p046C2.C0479e;
import p046C2.C0482h;
import p047C3.C0519d0;
import p047C3.C0549w;
import p047C3.C0550x;
import p047C3.InterfaceC0530j;
import p075D9.C0834k;
import p075D9.C0838o;
import p108F.C1199a;
import p112F3.C1255m;
import p118F9.C1363i;
import p134G4.C1509E;
import p134G4.C1517M;
import p145Gf.RunnableC1672A;
import p174I3.C2187G;
import p216K3.ExecutorC3153A;
import p217K4.AbstractServiceC3214g;
import p217K4.C3202A;
import p217K4.C3204C;
import p217K4.C3211d;
import p217K4.C3231x;
import p217K4.C3232y;
import p217K4.C3233z;
import p217K4.InterfaceC3209b;
import p434Uf.AbstractC6765E;
import p434Uf.AbstractC6772L;
import p434Uf.C6809l0;
import p533Zf.C8293m;
import p533Zf.InterfaceFutureC8297q;
import p987z3.AbstractC25712M;
import p987z3.C25703D;
import p987z3.C25704E;
import p987z3.C25715P;
import p987z3.C25716Q;
import p987z3.C25721W;
import p987z3.C25727f;
import p987z3.C25736o;
import p987z3.C25738q;
import p987z3.C25744w;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.o1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C2754o1 implements C2544B.b {

    /* JADX INFO: renamed from: a */
    public final Context f8947a;

    /* JADX INFO: renamed from: b */
    public final C2544B f8948b;

    /* JADX INFO: renamed from: c */
    public final C2805w4 f8949c;

    /* JADX INFO: renamed from: d */
    public final C0549w<InterfaceC25705F.c> f8950d;

    /* JADX INFO: renamed from: e */
    public final b f8951e;

    /* JADX INFO: renamed from: f */
    public final C2692e f8952f;

    /* JADX INFO: renamed from: g */
    public final Bundle f8953g;

    /* JADX INFO: renamed from: i */
    public C3231x f8955i;

    /* JADX INFO: renamed from: j */
    public C3211d f8956j;

    /* JADX INFO: renamed from: k */
    public boolean f8957k;

    /* JADX INFO: renamed from: l */
    public boolean f8958l;

    /* JADX INFO: renamed from: o */
    public boolean f8961o;

    /* JADX INFO: renamed from: s */
    public boolean f8965s;

    /* JADX INFO: renamed from: m */
    public d f8959m = new d();

    /* JADX INFO: renamed from: n */
    public d f8960n = new d();

    /* JADX INFO: renamed from: p */
    public c f8962p = new c();

    /* JADX INFO: renamed from: h */
    public final long f8954h = 100;

    /* JADX INFO: renamed from: q */
    public long f8963q = C16311C.TIME_UNSET;

    /* JADX INFO: renamed from: r */
    public long f8964r = C16311C.TIME_UNSET;

    /* JADX INFO: renamed from: J4.o1$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C3211d.b {
        public a() {
        }
    }

    /* JADX INFO: renamed from: J4.o1$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b extends C3231x.a {

        /* JADX INFO: renamed from: d */
        public final Handler f8967d;

        public b(Looper looper) {
            this.f8967d = new Handler(looper, new Handler.Callback() { // from class: J4.p1
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    C2754o1.b bVar = this.f9030a;
                    bVar.getClass();
                    if (message.what == 1) {
                        C2754o1 c2754o1 = C2754o1.this;
                        c2754o1.m4535i(false, c2754o1.f8960n);
                    }
                    return true;
                }
            });
        }

        @Override // p217K4.C3231x.a
        /* JADX INFO: renamed from: a */
        public final void mo4541a(C3231x.d dVar) {
            C2754o1 c2754o1 = C2754o1.this;
            d dVar2 = c2754o1.f8960n;
            int i10 = dVar2.f8981g;
            c2754o1.f8960n = new d(dVar, dVar2.f8976b, dVar2.f8977c, dVar2.f8978d, dVar2.f8979e, dVar2.f8980f, i10, dVar2.f8982h);
            m4553o();
        }

        @Override // p217K4.C3231x.a
        /* JADX INFO: renamed from: b */
        public final void mo4542b(boolean z10) {
            C2754o1 c2754o1 = C2754o1.this;
            C2544B c2544bMo4053h = c2754o1.mo4053h();
            c2544bMo4053h.getClass();
            C1255m.m2211y(Looper.myLooper() == c2544bMo4053h.f8089e.getLooper());
            Bundle bundle = new Bundle();
            bundle.putBoolean("androidx.media3.session.ARGUMENT_CAPTIONING_ENABLED", z10);
            c2544bMo4053h.f8088d.mo4140i(c2754o1.mo4053h(), new C2775r4("androidx.media3.session.SESSION_COMMAND_ON_CAPTIONING_ENABLED_CHANGED", Bundle.EMPTY), bundle);
        }

        @Override // p217K4.C3231x.a
        /* JADX INFO: renamed from: c */
        public final void mo4543c(Bundle bundle) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = bundle;
            C2754o1 c2754o1 = C2754o1.this;
            d dVar = c2754o1.f8960n;
            int i10 = dVar.f8980f;
            c2754o1.f8960n = new d(dVar.f8975a, dVar.f8976b, dVar.f8977c, dVar.f8978d, dVar.f8979e, i10, dVar.f8981g, bundle2);
            c2754o1.f8961o = true;
            m4553o();
        }

        @Override // p217K4.C3231x.a
        /* JADX INFO: renamed from: d */
        public final void mo4544d(C3233z c3233z) {
            C2754o1 c2754o1 = C2754o1.this;
            d dVar = c2754o1.f8960n;
            int i10 = dVar.f8981g;
            c2754o1.f8960n = new d(dVar.f8975a, dVar.f8976b, c3233z, dVar.f8978d, dVar.f8979e, dVar.f8980f, i10, dVar.f8982h);
            m4553o();
        }

        @Override // p217K4.C3231x.a
        /* JADX INFO: renamed from: e */
        public final void mo4545e(C3204C c3204c) {
            C2754o1 c2754o1 = C2754o1.this;
            d dVar = c2754o1.f8960n;
            C3204C c3204cM4532f = C2754o1.m4532f(c3204c);
            int i10 = dVar.f8981g;
            c2754o1.f8960n = new d(dVar.f8975a, c3204cM4532f, dVar.f8977c, dVar.f8978d, dVar.f8979e, dVar.f8980f, i10, dVar.f8982h);
            m4553o();
        }

        @Override // p217K4.C3231x.a
        /* JADX INFO: renamed from: f */
        public final void mo4546f(ArrayList arrayList) {
            C2754o1 c2754o1 = C2754o1.this;
            d dVar = c2754o1.f8960n;
            List listM4531e = C2754o1.m4531e(arrayList);
            int i10 = dVar.f8981g;
            c2754o1.f8960n = new d(dVar.f8975a, dVar.f8976b, dVar.f8977c, listM4531e, dVar.f8979e, dVar.f8980f, i10, dVar.f8982h);
            m4553o();
        }

        @Override // p217K4.C3231x.a
        /* JADX INFO: renamed from: g */
        public final void mo4547g(CharSequence charSequence) {
            C2754o1 c2754o1 = C2754o1.this;
            d dVar = c2754o1.f8960n;
            int i10 = dVar.f8981g;
            c2754o1.f8960n = new d(dVar.f8975a, dVar.f8976b, dVar.f8977c, dVar.f8978d, charSequence, dVar.f8980f, i10, dVar.f8982h);
            m4553o();
        }

        @Override // p217K4.C3231x.a
        /* JADX INFO: renamed from: h */
        public final void mo4548h(int i10) {
            C2754o1 c2754o1 = C2754o1.this;
            d dVar = c2754o1.f8960n;
            int i11 = dVar.f8981g;
            c2754o1.f8960n = new d(dVar.f8975a, dVar.f8976b, dVar.f8977c, dVar.f8978d, dVar.f8979e, i10, i11, dVar.f8982h);
            m4553o();
        }

        @Override // p217K4.C3231x.a
        /* JADX INFO: renamed from: i */
        public final void mo4549i() {
            C2754o1.this.mo4053h().release();
        }

        @Override // p217K4.C3231x.a
        /* JADX INFO: renamed from: j */
        public final void mo4550j(String str, Bundle bundle) {
            if (str == null) {
                return;
            }
            if (bundle == null) {
                bundle = Bundle.EMPTY;
            }
            C2754o1 c2754o1 = C2754o1.this;
            C2544B c2544bMo4053h = c2754o1.mo4053h();
            c2544bMo4053h.getClass();
            C1255m.m2211y(Looper.myLooper() == c2544bMo4053h.f8089e.getLooper());
            c2544bMo4053h.f8088d.mo4140i(c2754o1.mo4053h(), new C2775r4(str, bundle), bundle);
        }

        @Override // p217K4.C3231x.a
        /* JADX INFO: renamed from: k */
        public final void mo4551k() throws RemoteException {
            int repeatMode;
            boolean zMo5048r;
            C2754o1 c2754o1 = C2754o1.this;
            if (!c2754o1.f8958l) {
                c2754o1.m4537s0();
                return;
            }
            d dVar = c2754o1.f8960n;
            C3204C c3204cM4532f = C2754o1.m4532f(c2754o1.f8955i.m5082c());
            InterfaceC3209b interfaceC3209bM5050a = c2754o1.f8955i.f10772a.f10785e.m5050a();
            int shuffleMode = -1;
            if (interfaceC3209bM5050a != null) {
                try {
                    repeatMode = interfaceC3209bM5050a.getRepeatMode();
                } catch (RemoteException | SecurityException e10) {
                    C0550x.m1060e("Dead object in getRepeatMode.", e10);
                    repeatMode = -1;
                }
            } else {
                repeatMode = -1;
            }
            InterfaceC3209b interfaceC3209bM5050a2 = c2754o1.f8955i.f10772a.f10785e.m5050a();
            if (interfaceC3209bM5050a2 != null) {
                try {
                    shuffleMode = interfaceC3209bM5050a2.getShuffleMode();
                } catch (RemoteException | SecurityException e11) {
                    C0550x.m1060e("Dead object in getShuffleMode.", e11);
                }
            }
            int i10 = shuffleMode;
            c2754o1.f8960n = new d(dVar.f8975a, c3204cM4532f, dVar.f8977c, dVar.f8978d, dVar.f8979e, repeatMode, i10, dVar.f8982h);
            InterfaceC3209b interfaceC3209bM5050a3 = c2754o1.f8955i.f10772a.f10785e.m5050a();
            if (interfaceC3209bM5050a3 != null) {
                try {
                    zMo5048r = interfaceC3209bM5050a3.mo5048r();
                } catch (RemoteException | SecurityException e12) {
                    C0550x.m1060e("Dead object in isCaptioningEnabled.", e12);
                    zMo5048r = false;
                }
            } else {
                zMo5048r = false;
            }
            mo4542b(zMo5048r);
            this.f8967d.removeMessages(1);
            c2754o1.m4535i(false, c2754o1.f8960n);
        }

        @Override // p217K4.C3231x.a
        /* JADX INFO: renamed from: l */
        public final void mo4552l(int i10) {
            C2754o1 c2754o1 = C2754o1.this;
            d dVar = c2754o1.f8960n;
            int i11 = dVar.f8980f;
            c2754o1.f8960n = new d(dVar.f8975a, dVar.f8976b, dVar.f8977c, dVar.f8978d, dVar.f8979e, i11, i10, dVar.f8982h);
            m4553o();
        }

        /* JADX INFO: renamed from: o */
        public final void m4553o() {
            Handler handler = this.f8967d;
            if (handler.hasMessages(1)) {
                return;
            }
            handler.sendEmptyMessageDelayed(1, C2754o1.this.f8954h);
        }
    }

    public C2754o1(Context context, C2544B c2544b, C2805w4 c2805w4, Bundle bundle, Looper looper, C2692e c2692e) {
        this.f8950d = new C0549w<>(looper, InterfaceC0530j.f1762a, new C0479e(this, 2));
        this.f8947a = context;
        this.f8948b = c2544b;
        this.f8951e = new b(looper);
        this.f8949c = c2805w4;
        this.f8953g = bundle;
        this.f8952f = c2692e;
        C6809l0 c6809l0 = C6809l0.f23112e;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m4530d(c cVar) {
        C2745m4 c2745m4 = cVar.f8969a;
        if (c2745m4.f8892A == 1 || c2745m4.f8908j.m32091p()) {
            return false;
        }
        return cVar.f8971c.m32077a(2) || cVar.f8969a.f8920v;
    }

    /* JADX INFO: renamed from: e */
    public static List m4531e(ArrayList arrayList) {
        if (arrayList == null) {
            return Collections.EMPTY_LIST;
        }
        AbstractServiceC3214g.b bVar = C2733k4.f8785a;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj != null) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: f */
    public static C3204C m4532f(C3204C c3204c) {
        if (c3204c == null) {
            return null;
        }
        if (c3204c.f10631d > 0.0f) {
            return c3204c;
        }
        C0550x.m1062g("Adjusting playback speed to 1.0f because negative playback speed isn't supported.");
        ArrayList arrayList = new ArrayList();
        AbstractCollection abstractCollection = c3204c.f10636j;
        if (abstractCollection != null) {
            arrayList.addAll(abstractCollection);
        }
        return new C3204C(c3204c.f10628a, c3204c.f10629b, c3204c.f10630c, 1.0f, c3204c.f10632e, c3204c.f10633f, c3204c.f10634g, c3204c.f10635h, arrayList, c3204c.f10637k, c3204c.f10638l);
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC25705F.d m4533g(int i10, C25744w c25744w, long j10, boolean z10) {
        return new InterfaceC25705F.d(null, i10, c25744w, null, i10, j10, j10, z10 ? 0 : -1, z10 ? 0 : -1);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: A */
    public final C25716Q mo4145A() {
        return C25716Q.f88600b;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: B */
    public final boolean mo4146B() {
        return this.f8958l;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: C */
    public final C0231c mo4147C() {
        C0550x.m1062g("Session doesn't support getting Cue");
        return C0231c.f850d;
    }

    @Override // p196J4.C2544B.b
    @Deprecated
    /* JADX INFO: renamed from: D */
    public final void mo4148D(boolean z10) {
        mo4191o(1, z10);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: E */
    public final void mo4149E(C25746y c25746y) {
        C0550x.m1062g("Session doesn't support setting playlist metadata");
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: F */
    public final void mo4150F() {
        C0550x.m1062g("Session doesn't support muting the player");
    }

    @Override // p196J4.C2544B.b
    @Deprecated
    /* JADX INFO: renamed from: G */
    public final void mo4151G() {
        mo4194q(1);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: H */
    public final C25715P mo4152H() {
        return C25715P.f88481J;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: I */
    public final void mo4153I() {
        this.f8955i.m5083d().f10793a.skipToNext();
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: J */
    public final int mo4154J() {
        C2745m4 c2745m4 = this.f8962p.f8969a;
        if (c2745m4.f8917s.f88743a == 1) {
            return c2745m4.f8918t;
        }
        C3231x c3231x = this.f8955i;
        if (c3231x == null) {
            return 0;
        }
        C3231x.d dVarM5081b = c3231x.m5081b();
        AbstractC6772L<String> abstractC6772L = C2782t.f9111a;
        if (dVarM5081b == null) {
            return 0;
        }
        return dVarM5081b.f10791e;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: K */
    public final long mo4155K() {
        return C16311C.TIME_UNSET;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: L */
    public final InterfaceC25705F.a mo4156L() {
        return this.f8962p.f8971c;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: N */
    public final long mo4158N() {
        return this.f8962p.f8969a.f8896E;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: O */
    public final C25721W mo4159O() {
        C0550x.m1062g("Session doesn't support getting VideoSize");
        return C25721W.f88614d;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: P */
    public final void mo4160P(C25744w c25744w, int i10) {
        mo4197s(i10, i10 + 1, AbstractC6765E.m9119E(c25744w));
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: Q */
    public final C25736o mo4161Q() {
        return this.f8962p.f8969a.f8917s;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: R */
    public final void mo4162R(int i10, int i11) {
        int i12;
        C25736o c25736oMo4161Q = mo4161Q();
        if (c25736oMo4161Q.f88744b <= i10 && ((i12 = c25736oMo4161Q.f88745c) == 0 || i10 <= i12)) {
            C2745m4 c2745m4M4502c = this.f8962p.f8969a.m4502c(i10, mo4176d0());
            c cVar = this.f8962p;
            m4540v0(new c(c2745m4M4502c, cVar.f8970b, cVar.f8971c, cVar.f8972d, cVar.f8973e, null), null, null);
        }
        this.f8955i.f10772a.f10781a.setVolumeTo(i10, i11);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: S */
    public final void mo4163S(C25744w c25744w) {
        mo4196r(c25744w);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: T */
    public final void mo4164T(List<C25744w> list, int i10, long j10) {
        if (list.isEmpty()) {
            mo4186l();
            return;
        }
        C2745m4 c2745m4M4513n = this.f8962p.f8969a.m4513n(C2757o4.f9007g.m4560q(0, list), new C2793u4(m4533g(i10, list.get(i10), j10 == C16311C.TIME_UNSET ? 0L : j10, false), false, SystemClock.elapsedRealtime(), C16311C.TIME_UNSET, 0L, 0, 0L, C16311C.TIME_UNSET, C16311C.TIME_UNSET, 0L), 0);
        c cVar = this.f8962p;
        m4540v0(new c(c2745m4M4513n, cVar.f8970b, cVar.f8971c, cVar.f8972d, cVar.f8973e, null), null, null);
        if (m4530d(this.f8962p)) {
            m4536r0();
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: U */
    public final long mo4165U() {
        return this.f8962p.f8969a.f8895D;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: V */
    public final void mo4166V(int i10, List<C25744w> list) {
        C1255m.m2200n(i10 >= 0);
        if (list.isEmpty()) {
            return;
        }
        C2757o4 c2757o4 = (C2757o4) this.f8962p.f8969a.f8908j;
        if (c2757o4.m32091p()) {
            mo4164T(list, 0, C16311C.TIME_UNSET);
            return;
        }
        int iMin = Math.min(i10, getCurrentTimeline().mo3618o());
        C2757o4 c2757o4M4560q = c2757o4.m4560q(iMin, list);
        int iMo4170Z = mo4170Z();
        int size = list.size();
        if (iMo4170Z >= iMin) {
            iMo4170Z += size;
        }
        C2745m4 c2745m4M4512m = this.f8962p.f8969a.m4512m(c2757o4M4560q, iMo4170Z);
        c cVar = this.f8962p;
        m4540v0(new c(c2745m4M4512m, cVar.f8970b, cVar.f8971c, cVar.f8972d, cVar.f8973e, null), null, null);
        if (this.f8965s) {
            m4534c(iMin, list);
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: W */
    public final void mo4167W(C25744w c25744w, long j10) {
        mo4164T(AbstractC6765E.m9119E(c25744w), 0, j10);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: X */
    public final C25746y mo4168X() {
        return this.f8962p.f8969a.f8911m;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: Y */
    public final void mo4169Y(InterfaceC25705F.c cVar) {
        this.f8950d.m1050a(cVar);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: Z */
    public final int mo4170Z() {
        return this.f8962p.f8969a.f8901c.f9160a.f88389b;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: a */
    public final C25703D mo4171a() {
        return this.f8962p.f8969a.f8899a;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: a0 */
    public final void mo4172a0(int i10, int i11) {
        mo4174b0(i10, i10 + 1, i11);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: b */
    public final void mo4173b(C25704E c25704e) {
        if (!c25704e.equals(getPlaybackParameters())) {
            C2745m4 c2745m4M4504e = this.f8962p.f8969a.m4504e(c25704e);
            c cVar = this.f8962p;
            m4540v0(new c(c2745m4M4504e, cVar.f8970b, cVar.f8971c, cVar.f8972d, cVar.f8973e, null), null, null);
        }
        C3231x.h hVarM5083d = this.f8955i.m5083d();
        float f10 = c25704e.f88372a;
        if (f10 == 0.0f) {
            throw new IllegalArgumentException("speed must not be zero");
        }
        hVarM5083d.f10793a.setPlaybackSpeed(f10);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: b0 */
    public final void mo4174b0(int i10, int i11, int i12) {
        C1255m.m2200n(i10 >= 0 && i10 <= i11 && i12 >= 0);
        C2757o4 c2757o4 = (C2757o4) this.f8962p.f8969a.f8908j;
        int iMo3618o = c2757o4.mo3618o();
        int iMin = Math.min(i11, iMo3618o);
        int i13 = iMin - i10;
        int i14 = iMo3618o - i13;
        int i15 = i14 - 1;
        int iMin2 = Math.min(i12, i14);
        if (i10 >= iMo3618o || i10 == iMin || i10 == iMin2) {
            return;
        }
        int iMo4170Z = mo4170Z();
        if (iMo4170Z >= i10) {
            iMo4170Z = iMo4170Z < iMin ? -1 : iMo4170Z - i13;
        }
        if (iMo4170Z == -1) {
            iMo4170Z = C0519d0.m996j(i10, 0, i15);
            C0550x.m1062g("Currently playing item will be removed and added back to mimic move. Assumes item at " + iMo4170Z + " would be the new current item");
        }
        if (iMo4170Z >= iMin2) {
            iMo4170Z += i13;
        }
        ArrayList arrayList = new ArrayList(c2757o4.f9009e);
        C0519d0.m968M(i10, iMin, iMin2, arrayList);
        C2745m4 c2745m4M4512m = this.f8962p.f8969a.m4512m(new C2757o4(AbstractC6765E.m9125y(arrayList), c2757o4.f9010f), iMo4170Z);
        c cVar = this.f8962p;
        m4540v0(new c(c2745m4M4512m, cVar.f8970b, cVar.f8971c, cVar.f8972d, cVar.f8973e, null), null, null);
        if (this.f8965s) {
            ArrayList arrayList2 = new ArrayList();
            for (int i16 = 0; i16 < i13; i16++) {
                arrayList2.add(this.f8959m.f8978d.get(i10));
                this.f8955i.m5084e(this.f8959m.f8978d.get(i10).f10612a);
            }
            for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                this.f8955i.m5080a(((C3202A.g) arrayList2.get(i17)).f10612a, i17 + iMin2);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4534c(final int i10, final List list) {
        final ArrayList arrayList = new ArrayList();
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        Runnable runnable = new Runnable() { // from class: J4.l1
            @Override // java.lang.Runnable
            public final void run() {
                Bitmap bitmap;
                C2754o1 c2754o1 = this.f8800a;
                c2754o1.getClass();
                int iIncrementAndGet = atomicInteger.incrementAndGet();
                List list2 = list;
                if (iIncrementAndGet != list2.size() || c2754o1.f8957k || (c2754o1.f8955i.f10772a.f10781a.getFlags() & 4) == 0) {
                    return;
                }
                int i11 = 0;
                while (true) {
                    ArrayList arrayList2 = arrayList;
                    if (i11 >= arrayList2.size()) {
                        return;
                    }
                    InterfaceFutureC8297q interfaceFutureC8297q = (InterfaceFutureC8297q) arrayList2.get(i11);
                    if (interfaceFutureC8297q != null) {
                        try {
                            bitmap = (Bitmap) C8293m.m10848i1(interfaceFutureC8297q);
                        } catch (CancellationException | ExecutionException e10) {
                            C0550x.m1058c("Failed to get bitmap", e10);
                            bitmap = null;
                        }
                    } else {
                        bitmap = null;
                    }
                    c2754o1.f8955i.m5080a(C2782t.m4626i((C25744w) list2.get(i11), bitmap), i10 + i11);
                    i11++;
                }
            }
        };
        for (int i11 = 0; i11 < list.size(); i11++) {
            byte[] bArr = ((C25744w) list.get(i11)).f88928d.f89120k;
            if (bArr == null) {
                arrayList.add(null);
                runnable.run();
            } else {
                InterfaceFutureC8297q<Bitmap> interfaceFutureC8297qMo1018c = this.f8952f.mo1018c(bArr);
                arrayList.add(interfaceFutureC8297qMo1018c);
                Handler handler = mo4053h().f8089e;
                Objects.requireNonNull(handler);
                interfaceFutureC8297qMo1018c.mo8594o(runnable, new ExecutorC3153A(handler));
            }
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: c0 */
    public final void mo4175c0(List<C25744w> list) {
        mo4166V(Log.LOG_LEVEL_OFF, list);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: d0 */
    public final boolean mo4176d0() {
        C2745m4 c2745m4 = this.f8962p.f8969a;
        if (c2745m4.f8917s.f88743a == 1) {
            return c2745m4.f8919u;
        }
        C3231x c3231x = this.f8955i;
        if (c3231x == null) {
            return false;
        }
        C3231x.d dVarM5081b = c3231x.m5081b();
        AbstractC6772L<String> abstractC6772L = C2782t.f9111a;
        return dVarM5081b != null && dVarM5081b.f10791e == 0;
    }

    @Override // p196J4.C2544B.b
    @Deprecated
    /* JADX INFO: renamed from: e0 */
    public final void mo4177e0(int i10) {
        mo4162R(i10, 1);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: f0 */
    public final void mo4178f0(BinderC2721i4.g gVar) {
        C0550x.m1062g("Session doesn't support setting SurfaceHolder");
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: g0 */
    public final void mo4179g0() {
        this.f8955i.m5083d().f10793a.fastForward();
    }

    @Override // p196J4.C2544B.b
    public final C25727f getAudioAttributes() {
        return this.f8962p.f8969a.f8915q;
    }

    @Override // p196J4.C2544B.b
    public final int getBufferedPercentage() {
        return this.f8962p.f8969a.f8901c.f9165f;
    }

    @Override // p196J4.C2544B.b
    public final long getBufferedPosition() {
        return this.f8962p.f8969a.f8901c.f9164e;
    }

    @Override // p196J4.C2544B.b
    public final long getContentBufferedPosition() {
        return getBufferedPosition();
    }

    @Override // p196J4.C2544B.b
    public final long getContentDuration() {
        return getDuration();
    }

    @Override // p196J4.C2544B.b
    public final long getContentPosition() {
        return getCurrentPosition();
    }

    @Override // p196J4.C2544B.b
    public final int getCurrentAdGroupIndex() {
        return -1;
    }

    @Override // p196J4.C2544B.b
    public final int getCurrentAdIndexInAdGroup() {
        return -1;
    }

    @Override // p196J4.C2544B.b
    public final int getCurrentPeriodIndex() {
        return mo4170Z();
    }

    @Override // p196J4.C2544B.b
    public final long getCurrentPosition() {
        long jM4487c = C2733k4.m4487c(this.f8962p.f8969a, this.f8963q, this.f8964r, mo4053h().f8090f);
        this.f8963q = jM4487c;
        return jM4487c;
    }

    @Override // p196J4.C2544B.b
    public final AbstractC25712M getCurrentTimeline() {
        return this.f8962p.f8969a.f8908j;
    }

    @Override // p196J4.C2544B.b
    public final long getDuration() {
        return this.f8962p.f8969a.f8901c.f9163d;
    }

    @Override // p196J4.C2544B.b
    public final boolean getPlayWhenReady() {
        return this.f8962p.f8969a.f8920v;
    }

    @Override // p196J4.C2544B.b
    public final C25704E getPlaybackParameters() {
        return this.f8962p.f8969a.f8905g;
    }

    @Override // p196J4.C2544B.b
    public final int getPlaybackState() {
        return this.f8962p.f8969a.f8892A;
    }

    @Override // p196J4.C2544B.b
    public final int getPlaybackSuppressionReason() {
        return 0;
    }

    @Override // p196J4.C2544B.b
    public final int getRepeatMode() {
        return this.f8962p.f8969a.f8906h;
    }

    @Override // p196J4.C2544B.b
    public final boolean getShuffleModeEnabled() {
        return this.f8962p.f8969a.f8907i;
    }

    @Override // p196J4.C2544B.b
    public final long getTotalBufferedDuration() {
        return this.f8962p.f8969a.f8901c.f9166g;
    }

    @Override // p196J4.C2544B.b
    public final float getVolume() {
        return 1.0f;
    }

    /* JADX INFO: renamed from: h */
    public C2544B mo4053h() {
        return this.f8948b;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: h0 */
    public final void mo4180h0() {
        this.f8955i.m5083d().f10793a.rewind();
    }

    /* JADX WARN: Code duplicated, block: B:133:0x022f A[PHI: r9
      0x022f: PHI (r9v7 J4.o4) = (r9v2 J4.o4), (r9v9 J4.o4) binds: [B:135:0x0233, B:132:0x0229] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:136:0x0235  */
    /* JADX WARN: Code duplicated, block: B:138:0x023d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0243  */
    /* JADX WARN: Code duplicated, block: B:141:0x0245  */
    /* JADX WARN: Code duplicated, block: B:149:0x0269  */
    /* JADX WARN: Code duplicated, block: B:152:0x0274  */
    /* JADX WARN: Code duplicated, block: B:153:0x0283  */
    /* JADX WARN: Code duplicated, block: B:173:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:178:0x0307 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:179:0x0309  */
    /* JADX WARN: Code duplicated, block: B:185:0x031d  */
    /* JADX WARN: Code duplicated, block: B:189:0x032d  */
    /* JADX WARN: Code duplicated, block: B:192:0x033a  */
    /* JADX WARN: Code duplicated, block: B:198:0x0355  */
    /* JADX WARN: Code duplicated, block: B:201:0x0361  */
    /* JADX WARN: Code duplicated, block: B:204:0x036e  */
    /* JADX WARN: Code duplicated, block: B:207:0x037d  */
    /* JADX WARN: Code duplicated, block: B:210:0x038f  */
    /* JADX WARN: Code duplicated, block: B:213:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:216:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:219:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:222:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:224:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:226:0x03db  */
    /* JADX WARN: Code duplicated, block: B:229:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:232:0x0402  */
    /* JADX WARN: Code duplicated, block: B:234:0x0409  */
    /* JADX WARN: Code duplicated, block: B:236:0x0412  */
    /* JADX WARN: Code duplicated, block: B:239:0x0420  */
    /* JADX WARN: Code duplicated, block: B:242:0x0434  */
    /* JADX WARN: Code duplicated, block: B:244:0x043b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:245:0x043d  */
    /* JADX WARN: Code duplicated, block: B:246:0x0440  */
    /* JADX WARN: Code duplicated, block: B:249:0x045e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:252:0x046b  */
    /* JADX WARN: Code duplicated, block: B:255:0x0479 A[LOOP:4: B:253:0x0473->B:255:0x0479, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:257:0x0492  */
    /* JADX WARN: Code duplicated, block: B:260:0x049c  */
    /* JADX WARN: Code duplicated, block: B:264:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:267:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:269:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:273:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:274:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:277:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:279:0x0504  */
    /* JADX WARN: Code duplicated, block: B:280:0x0510  */
    /* JADX WARN: Code duplicated, block: B:283:0x0522  */
    /* JADX WARN: Code duplicated, block: B:284:0x0525  */
    /* JADX WARN: Code duplicated, block: B:287:0x0535  */
    /* JADX WARN: Code duplicated, block: B:289:0x053e  */
    /* JADX WARN: Code duplicated, block: B:290:0x0545  */
    /* JADX WARN: Code duplicated, block: B:292:0x0548  */
    /* JADX WARN: Code duplicated, block: B:294:0x0558  */
    /* JADX WARN: Code duplicated, block: B:296:0x0560  */
    /* JADX WARN: Code duplicated, block: B:302:0x058d  */
    /* JADX WARN: Code duplicated, block: B:303:0x0595  */
    /* JADX WARN: Code duplicated, block: B:310:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:311:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:315:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:319:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:320:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:324:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:325:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:327:0x0605  */
    /* JADX WARN: Code duplicated, block: B:329:0x060a  */
    /* JADX WARN: Code duplicated, block: B:331:0x060f  */
    /* JADX WARN: Code duplicated, block: B:332:0x0612  */
    /* JADX WARN: Code duplicated, block: B:335:0x0618  */
    /* JADX WARN: Code duplicated, block: B:337:0x061c A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:340:0x062b  */
    /* JADX WARN: Code duplicated, block: B:341:0x062d A[Catch: a -> 0x065e, TryCatch #0 {a -> 0x065e, blocks: (B:338:0x061e, B:344:0x0636, B:345:0x0638, B:346:0x063b, B:347:0x064e, B:341:0x062d), top: B:432:0x061e }] */
    /* JADX WARN: Code duplicated, block: B:346:0x063b A[Catch: a -> 0x065e, TryCatch #0 {a -> 0x065e, blocks: (B:338:0x061e, B:344:0x0636, B:345:0x0638, B:346:0x063b, B:347:0x064e, B:341:0x062d), top: B:432:0x061e }] */
    /* JADX WARN: Code duplicated, block: B:348:0x064f  */
    /* JADX WARN: Code duplicated, block: B:349:0x0651 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:350:0x0653 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:351:0x0655  */
    /* JADX WARN: Code duplicated, block: B:352:0x0658 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:357:0x0685  */
    /* JADX WARN: Code duplicated, block: B:358:0x0688  */
    /* JADX WARN: Code duplicated, block: B:362:0x0691  */
    /* JADX WARN: Code duplicated, block: B:364:0x0696  */
    /* JADX WARN: Code duplicated, block: B:366:0x069d  */
    /* JADX WARN: Code duplicated, block: B:367:0x069f  */
    /* JADX WARN: Code duplicated, block: B:370:0x06ab A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:373:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:376:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:377:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:379:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:380:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:385:0x06db  */
    /* JADX WARN: Code duplicated, block: B:386:0x06df  */
    /* JADX WARN: Code duplicated, block: B:389:0x0767 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:392:0x076f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:393:0x0771 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:395:0x0780  */
    /* JADX WARN: Code duplicated, block: B:397:0x078d  */
    /* JADX WARN: Code duplicated, block: B:400:0x0796  */
    /* JADX WARN: Code duplicated, block: B:403:0x079f  */
    /* JADX WARN: Code duplicated, block: B:406:0x07af A[LOOP:3: B:401:0x0797->B:406:0x07af, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:409:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:410:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:412:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:414:0x07dc  */
    /* JADX WARN: Code duplicated, block: B:417:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:419:0x07f7  */
    /* JADX WARN: Code duplicated, block: B:421:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:423:0x0805  */
    /* JADX WARN: Code duplicated, block: B:426:0x082b  */
    /* JADX WARN: Code duplicated, block: B:428:0x0841  */
    /* JADX WARN: Code duplicated, block: B:429:0x0844  */
    /* JADX WARN: Code duplicated, block: B:432:0x061e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:444:0x07b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:445:0x07ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:448:0x04a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:449:? A[LOOP:5: B:258:0x0496->B:449:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:452:0x04ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:455:0x0563 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:460:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e7  */
    /* JADX WARN: Instruction removed from duplicated block: B:346:0x063b, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v29, types: [java.util.AbstractCollection, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v30, types: [java.util.AbstractCollection, java.util.List] */
    /* JADX INFO: renamed from: i */
    public final void m4535i(boolean z10, d dVar) {
        boolean z11;
        long j10;
        C2757o4 c2757o4;
        int iMo3618o;
        boolean z12;
        C25746y c25746yM4629l;
        C25744w c25744w;
        C25744w c25744wM4628k;
        AbstractC6765E<C2757o4.a> abstractC6765E;
        int size;
        C2757o4.a aVar;
        boolean z13;
        C25746y c25746y;
        int i10;
        boolean z14;
        long j11;
        InterfaceC25705F.a aVar2;
        CharSequence charSequence;
        CharSequence charSequence2;
        C25746y c25746y2;
        int iM4636s;
        boolean zM4638u;
        Bundle bundle;
        HashSet<C2775r4> hashSet;
        C6809l0 c6809l0;
        int i11;
        C2781s4 c2781s4;
        AbstractC6765E.a aVar3;
        Iterator it;
        int i12;
        boolean z15;
        C2781s4 c2781s5;
        AbstractC6765E<C2698f> abstractC6765EM4363k;
        Bundle bundle2;
        int i13;
        C2698f.a aVar4;
        Bundle bundle3;
        String string;
        Uri uri;
        String scheme;
        C2781s4 c2781s6;
        Bundle bundle4;
        Context context;
        int i14;
        int iM4637t;
        C2787t4 c2787t4;
        CharSequence charSequence3;
        String strM4641x;
        Bundle bundle5;
        boolean z16;
        C25704E c25704e;
        C25727f c25727f;
        boolean z17;
        int i15;
        long jM4621d;
        boolean z18;
        int i16;
        boolean z19;
        int i17;
        boolean z20;
        C25736o c25736oM32145a;
        int i18;
        boolean z21;
        int i19;
        C2757o4 c2757o5;
        C25744w c25744w2;
        C2745m4 c2745m4;
        d dVar2;
        c cVar;
        long j12;
        boolean zM32091p;
        C25744w c25744wM4517s;
        C2757o4.a aVar5;
        int i20;
        AbstractC6765E<C2757o4.a> abstractC6765E2;
        boolean z22;
        Integer num;
        boolean z23;
        Integer num2;
        long jM4620c;
        long jM4620c2;
        Integer num3;
        C2544B c2544bMo4053h;
        boolean z24;
        int i21;
        boolean z25;
        Bitmap bitmap;
        C3233z c3233z;
        Bitmap bitmapM5093b;
        Bitmap bitmapM5093b2;
        d dVar3 = dVar;
        if (this.f8957k || !this.f8958l) {
            return;
        }
        d dVar4 = this.f8959m;
        c cVar2 = this.f8962p;
        String packageName = this.f8955i.f10772a.f10781a.getPackageName();
        long flags = this.f8955i.f10772a.f10781a.getFlags();
        boolean z26 = this.f8955i.f10772a.f10785e.m5050a() != null;
        int ratingType = this.f8955i.f10772a.f10781a.getRatingType();
        long j13 = mo4053h().f8090f;
        boolean z27 = this.f8961o;
        C3233z c3233z2 = dVar4.f8977c;
        if (c3233z2 == null || (c3233z = dVar3.f8977c) == null) {
            z11 = true;
        } else {
            z11 = true;
            if (c3233z2.f10808c != null && (bitmapM5093b = c3233z.m5093b()) != null && (bitmapM5093b2 = c3233z2.m5093b()) != null && bitmapM5093b.sameAs(bitmapM5093b2)) {
                c3233z.f10808c = c3233z2.f10808c;
            }
        }
        List<C3202A.g> list = dVar3.f8978d;
        List<C3202A.g> list2 = dVar4.f8978d;
        if (list2 != list) {
            HashMap map = new HashMap();
            int i22 = 0;
            while (i22 < list2.size()) {
                C3202A.g gVar = list2.get(i22);
                long j14 = flags;
                if (gVar.f10612a.f10798e != null) {
                    map.put(Long.valueOf(gVar.f10613b), gVar);
                }
                i22++;
                flags = j14;
            }
            j10 = flags;
            int i23 = 0;
            while (i23 < list.size()) {
                C3202A.g gVar2 = list.get(i23);
                if (gVar2.f10612a.f10798e != null) {
                    z25 = z27;
                    C3202A.g gVar3 = (C3202A.g) map.get(Long.valueOf(gVar2.f10613b));
                    if (gVar3 != null) {
                        C3232y c3232y = gVar2.f10612a;
                        c3232y.getClass();
                        C3232y c3232y2 = gVar3.f10612a;
                        if (c3232y2.f10799f == null || (bitmap = c3232y.f10798e) == null) {
                            i21 = i23;
                        } else {
                            i21 = i23;
                            Bitmap bitmap2 = c3232y2.f10798e;
                            if (bitmap2 != null && bitmap.sameAs(bitmap2)) {
                                c3232y.f10799f = c3232y2.f10799f;
                            }
                        }
                    } else {
                        i21 = i23;
                    }
                } else {
                    i21 = i23;
                    z25 = z27;
                }
                i23 = i21 + 1;
                z27 = z25;
            }
        } else {
            j10 = flags;
        }
        boolean z28 = z27;
        boolean z29 = list2 != list ? z11 : false;
        if (z29) {
            C2757o4 c2757o6 = C2757o4.f9007g;
            AbstractC6765E.a aVar6 = new AbstractC6765E.a();
            for (int i24 = 0; i24 < list.size(); i24++) {
                C3202A.g gVar4 = list.get(i24);
                AbstractC6772L<String> abstractC6772L = C2782t.f9111a;
                aVar6.m9111c(new C2757o4.a(C2782t.m4627j(gVar4.f10612a), gVar4.f10613b, C16311C.TIME_UNSET));
            }
            c2757o4 = new C2757o4(aVar6.m9128g(), null);
        } else {
            C2757o4 c2757o7 = (C2757o4) cVar2.f8969a.f8908j;
            c2757o4 = new C2757o4(c2757o7.f9009e, c2757o7.f9010f);
        }
        C3233z c3233z3 = dVar4.f8977c;
        C3233z c3233z4 = dVar3.f8977c;
        boolean z30 = (c3233z3 != c3233z4 || z10) ? z11 : false;
        C3204C c3204c = dVar4.f8976b;
        boolean z31 = z30;
        long j15 = c3204c == null ? -1L : c3204c.f10637k;
        boolean z32 = z29;
        C3204C c3204c2 = dVar3.f8976b;
        long j16 = j15;
        long j17 = c3204c2 == null ? -1L : c3204c2.f10637k;
        boolean z33 = (j16 != j17 || z10) ? z11 : false;
        long jM4621d2 = C2782t.m4621d(c3233z4);
        if (z31 || z33 || z32) {
            long j18 = j17;
            if (list == null || j18 == -1) {
                iMo3618o = -1;
                break;
            }
            int i25 = 0;
            while (true) {
                if (i25 >= list.size()) {
                    iMo3618o = -1;
                    break;
                }
                int i26 = i25;
                if (list.get(i25).f10613b == j18) {
                    iMo3618o = i26;
                    break;
                }
                i25 = i26 + 1;
            }
            boolean z34 = c3233z4 != null ? z11 : false;
            if (z34 && z31) {
                c25746yM4629l = C2782t.m4630m(c3233z4, ratingType);
                z12 = z34;
            } else if (z34 || !z33) {
                z12 = z34;
                c25746yM4629l = cVar2.f8969a.f8893B;
            } else {
                z12 = z34;
                c25746yM4629l = iMo3618o == -1 ? C25746y.f89063L : C2782t.m4629l(list.get(iMo3618o).f10612a, ratingType);
            }
            AbstractC6765E<C2757o4.a> abstractC6765E3 = c2757o4.f9009e;
            C25746y c25746y3 = c25746yM4629l;
            int i27 = -1;
            if (iMo3618o != -1) {
                if (iMo3618o != i27) {
                    c2757o4 = new C2757o4(abstractC6765E3, null);
                    if (z12) {
                        if (iMo3618o >= c2757o4.mo3618o()) {
                            c25744w = null;
                        } else {
                            c25744w = c2757o4.m4562s(iMo3618o).f9011a;
                        }
                        c25744w.getClass();
                        c25744wM4628k = C2782t.m4628k(c25744w.f88925a, c3233z4, ratingType);
                        abstractC6765E = c2757o4.f9009e;
                        size = abstractC6765E.size();
                        aVar = c2757o4.f9010f;
                        if (iMo3618o >= size || (iMo3618o == abstractC6765E.size() && aVar != null)) {
                            z13 = z11;
                        } else {
                            z13 = false;
                        }
                        C1255m.m2200n(z13);
                        if (iMo3618o == abstractC6765E.size()) {
                            c2757o4 = new C2757o4(abstractC6765E, new C2757o4.a(c25744wM4628k, -1L, jM4621d2));
                        } else {
                            long j19 = abstractC6765E.get(iMo3618o).f9012b;
                            AbstractC6765E.a aVar7 = new AbstractC6765E.a();
                            aVar7.m9113e(abstractC6765E.subList(0, iMo3618o));
                            aVar7.m9111c(new C2757o4.a(c25744wM4628k, j19, jM4621d2));
                            aVar7.m9113e(abstractC6765E.subList(iMo3618o + 1, abstractC6765E.size()));
                            c2757o4 = new C2757o4(aVar7.m9128g(), aVar);
                        }
                    }
                } else {
                    iMo3618o = 0;
                }
            } else if (!z31) {
                i27 = -1;
                if (iMo3618o != i27) {
                    c2757o4 = new C2757o4(abstractC6765E3, null);
                    if (z12) {
                        if (iMo3618o >= c2757o4.mo3618o()) {
                            c25744w = null;
                        } else {
                            c25744w = c2757o4.m4562s(iMo3618o).f9011a;
                        }
                        c25744w.getClass();
                        c25744wM4628k = C2782t.m4628k(c25744w.f88925a, c3233z4, ratingType);
                        abstractC6765E = c2757o4.f9009e;
                        size = abstractC6765E.size();
                        aVar = c2757o4.f9010f;
                        if (iMo3618o >= size) {
                            z13 = z11;
                        } else {
                            z13 = z11;
                        }
                        C1255m.m2200n(z13);
                        if (iMo3618o == abstractC6765E.size()) {
                            c2757o4 = new C2757o4(abstractC6765E, new C2757o4.a(c25744wM4628k, -1L, jM4621d2));
                        } else {
                            long j110 = abstractC6765E.get(iMo3618o).f9012b;
                            AbstractC6765E.a aVar8 = new AbstractC6765E.a();
                            aVar8.m9113e(abstractC6765E.subList(0, iMo3618o));
                            aVar8.m9111c(new C2757o4.a(c25744wM4628k, j110, jM4621d2));
                            aVar8.m9113e(abstractC6765E.subList(iMo3618o + 1, abstractC6765E.size()));
                            c2757o4 = new C2757o4(aVar8.m9128g(), aVar);
                        }
                    }
                } else {
                    iMo3618o = 0;
                }
            } else if (z12) {
                C0550x.m1062g("Adding a fake MediaItem at the end of the list because there's no QueueItem with the active queue id and current Timeline should have currently playing MediaItem.");
                CharSequence charSequence4 = c3233z4.f10806a.getCharSequence("android.media.metadata.MEDIA_ID");
                c2757o4 = new C2757o4(abstractC6765E3, new C2757o4.a(C2782t.m4628k(charSequence4 != null ? charSequence4.toString() : null, c3233z4, ratingType), -1L, jM4621d2));
                iMo3618o = c2757o4.mo3618o() - 1;
            } else {
                c2757o4 = new C2757o4(abstractC6765E3, null);
                iMo3618o = 0;
            }
            dVar3 = dVar;
            c25746y = c25746y3;
        } else {
            C2745m4 c2745m5 = cVar2.f8969a;
            iMo3618o = c2745m5.f8901c.f9160a.f88389b;
            c25746y = c2745m5.f8893B;
        }
        C3231x.d dVar5 = dVar3.f8975a;
        int i28 = dVar5 != null ? dVar5.f10789c : 0;
        C25738q.a aVar9 = new C25738q.a();
        C2757o4 c2757o8 = c2757o4;
        long j20 = c3204c2 == null ? 0L : c3204c2.f10632e;
        if (c3204c2 != null) {
            i10 = iMo3618o;
            switch (c3204c2.f10628a) {
                case 3:
                case 4:
                case 5:
                case 6:
                case 9:
                case 10:
                case 11:
                    z14 = z11;
                    break;
            }
            if (C2782t.m4642y(j20, 4L) || z14) {
                j11 = 4;
                if ((C2782t.m4642y(j20, 2L) && z14) || C2782t.m4642y(j20, 512L)) {
                }
                if (C2782t.m4642y(j20, 1024L) || C2782t.m4642y(j20, 2048L) || C2782t.m4642y(j20, 8192L)) {
                    aVar9.m32150a(31);
                }
                if (C2782t.m4642y(j20, 16384L) || C2782t.m4642y(j20, 32768L) || C2782t.m4642y(j20, 65536L) || C2782t.m4642y(j20, 131072L)) {
                    aVar9.m32150a(2);
                }
                if (C2782t.m4642y(j20, 8L)) {
                    aVar9.m32150a(11);
                }
                if (C2782t.m4642y(j20, 64L)) {
                    aVar9.m32150a(12);
                }
                if (C2782t.m4642y(j20, 256L)) {
                    aVar9.m32152c(5, 4);
                }
                if (C2782t.m4642y(j20, 32L)) {
                    aVar9.m32152c(9, 8);
                }
                if (C2782t.m4642y(j20, 16L)) {
                    aVar9.m32152c(7, 6);
                }
                if (C2782t.m4642y(j20, 4194304L)) {
                    aVar9.m32150a(13);
                }
                if (C2782t.m4642y(j20, 1L)) {
                    aVar9.m32150a(3);
                }
                if (i28 == 1) {
                    aVar9.m32152c(26, 34);
                } else if (i28 == 2) {
                    aVar9.m32152c(26, 34, 25, 33);
                }
                aVar9.m32152c(23, 17, 18, 16, 21, 32);
                if ((j10 & j11) != 0) {
                    aVar9.m32150a(20);
                }
                if (C2782t.m4642y(j20, 4096L)) {
                    aVar9.m32150a(10);
                }
                if (z26 != 0) {
                    if (C2782t.m4642y(j20, 262144L)) {
                        aVar9.m32150a(15);
                    }
                    if (C2782t.m4642y(j20, 2097152L)) {
                        aVar9.m32150a(14);
                    }
                }
                aVar2 = new InterfaceC25705F.a(aVar9.m32153d());
                charSequence = dVar4.f8979e;
                charSequence2 = dVar3.f8979e;
                if (charSequence == charSequence2) {
                    c25746y2 = cVar2.f8969a.f8911m;
                } else if (charSequence2 == null) {
                    c25746y2 = C25746y.f89063L;
                } else {
                    C25746y.a aVar10 = new C25746y.a();
                    aVar10.f89146a = charSequence2;
                    c25746y2 = new C25746y(aVar10);
                }
                C25746y c25746y4 = c25746y2;
                iM4636s = C2782t.m4636s(dVar3.f8980f);
                zM4638u = C2782t.m4638u(dVar3.f8981g);
                bundle = dVar3.f8982h;
                if (c3204c == c3204c2 || z28) {
                    hashSet = new HashSet();
                    c6809l0 = C2775r4.f9092d;
                    for (i11 = 0; i11 < c6809l0.size(); i11++) {
                        hashSet.add(new C2775r4(((Integer) c6809l0.get(i11)).intValue()));
                    }
                    if (!z26) {
                        for (C2775r4 c2775r4 : hashSet) {
                            if (c2775r4.f9097a == 40010) {
                                hashSet.remove(c2775r4);
                            }
                        }
                    }
                    if (c3204c2 != null) {
                        for (C3204C.b bVar : c3204c2.f10636j) {
                            String str = bVar.f10640a;
                            bundle4 = bVar.f10643d;
                            if (bundle4 == null) {
                                bundle4 = Bundle.EMPTY;
                            }
                            hashSet.add(new C2775r4(str, bundle4));
                        }
                    }
                    c2781s4 = new C2781s4(hashSet);
                    if (c3204c2 == null) {
                        AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
                        i12 = iM4636s;
                        z15 = zM4638u;
                        c2781s5 = c2781s4;
                        abstractC6765EM4363k = C6809l0.f23112e;
                    } else {
                        ?? r10 = c3204c2.f10636j;
                        aVar3 = new AbstractC6765E.a();
                        it = r10.iterator();
                        while (it.hasNext()) {
                            C3204C.b bVar3 = (C3204C.b) it.next();
                            String str2 = bVar3.f10640a;
                            int i29 = iM4636s;
                            bundle2 = bVar3.f10643d;
                            if (bundle2 != null) {
                                i13 = bundle2.getInt("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT", 0);
                            } else {
                                i13 = 0;
                            }
                            C2781s4 c2781s7 = c2781s4;
                            aVar4 = new C2698f.a(i13, bVar3.f10642c);
                            if (bundle2 == null) {
                                bundle3 = Bundle.EMPTY;
                            } else {
                                bundle3 = bundle2;
                            }
                            aVar4.m4376d(new C2775r4(str2, bundle3));
                            aVar4.f8656f = bVar3.f10641b;
                            aVar4.f8658h = true;
                            if (bundle2 != null) {
                                aVar4.f8657g = new Bundle(bundle2);
                            }
                            if (bundle2 != null) {
                                string = bundle2.getString("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_URI_COMPAT");
                            } else {
                                string = null;
                            }
                            if (string != null) {
                                uri = Uri.parse(string);
                                scheme = uri.getScheme();
                                if (Objects.equals(scheme, GetTracksResponseConstants.RESPONSE_KEY_CONTENT) || Objects.equals(scheme, "android.resource")) {
                                    aVar4.m4374b(uri);
                                }
                            }
                            aVar3.m9111c(aVar4.m4373a());
                            iM4636s = i29;
                            it = it;
                            zM4638u = zM4638u;
                            c2781s4 = c2781s7;
                        }
                        i12 = iM4636s;
                        z15 = zM4638u;
                        c2781s5 = c2781s4;
                        abstractC6765EM4363k = C2698f.m4363k(aVar3.m9128g(), aVar2, bundle);
                    }
                    c2781s6 = c2781s5;
                } else {
                    c2781s6 = cVar2.f8970b;
                    abstractC6765EM4363k = cVar2.f8972d;
                    i12 = iM4636s;
                    z15 = zM4638u;
                }
                context = this.f8947a;
                C25703D c25703dM4632o = C2782t.m4632o(c3204c2, context);
                if (c3204c2 != null || c3204c2.f10628a == 7 || (i14 = c3204c2.f10633f) == 0) {
                    c2787t4 = null;
                } else {
                    iM4637t = C2782t.m4637t(i14);
                    charSequence3 = c3204c2.f10634g;
                    if (charSequence3 != null) {
                        strM4641x = charSequence3.toString();
                    } else {
                        strM4641x = C2782t.m4641x(context, iM4637t);
                    }
                    bundle5 = c3204c2.f10638l;
                    if (bundle5 == null) {
                        bundle5 = Bundle.EMPTY;
                    }
                    c2787t4 = new C2787t4(strM4641x, iM4637t, bundle5);
                }
                long jM4620c3 = C2782t.m4620c(c3204c2, r12, j13);
                long jM4619b = C2782t.m4619b(c3204c2, r12, j13);
                C2787t4 c2787t5 = c2787t4;
                int iM4486b = C2733k4.m4486b(C2782t.m4619b(c3204c2, r12, j13), C2782t.m4621d(r12));
                long jM4619b2 = C2782t.m4619b(c3204c2, r12, j13) - C2782t.m4620c(c3204c2, r12, j13);
                if (r12 == 0 && r12.m5092a("android.media.metadata.ADVERTISEMENT") != 0) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (c3204c2 == null) {
                    c25704e = C25704E.f88369d;
                } else {
                    c25704e = new C25704E(c3204c2.f10631d);
                }
                if (dVar5 == null) {
                    c25727f = C25727f.f88664i;
                } else {
                    c25727f = dVar5.f10788b;
                }
                C25727f c25727f2 = c25727f;
                if (c3204c2 != null) {
                    switch (c3204c2.f10628a) {
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 9:
                        case 10:
                        case 11:
                            z17 = true;
                            break;
                        case 7:
                        case 8:
                        default:
                            z17 = false;
                            break;
                    }
                } else {
                    z17 = false;
                }
                if (c3204c2 == null) {
                    i15 = 1;
                } else {
                    try {
                        jM4621d = C2782t.m4621d(r12);
                        if (jM4621d == C16311C.TIME_UNSET && C2782t.m4620c(c3204c2, r12, j13) >= jM4621d) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        i16 = c3204c2.f10628a;
                        switch (i16) {
                            case 1:
                                if (z18) {
                                    i15 = 4;
                                    break;
                                }
                            case 0:
                            case 7:
                            case 8:
                                i15 = 1;
                                break;
                            case 2:
                                if (z18) {
                                    i15 = 4;
                                    break;
                                }
                            case 3:
                                i15 = 3;
                                break;
                            case 4:
                            case 5:
                            case 6:
                            case 9:
                            case 10:
                            case 11:
                                i15 = 2;
                                break;
                            default:
                                throw new C2782t.a("Invalid state of PlaybackStateCompat: " + i16);
                        }
                    } catch (C2782t.a unused) {
                        C0550x.m1059d("Received invalid playback state " + c3204c2.f10628a + " from package " + packageName + ". Keeping the previous state.");
                        i15 = cVar2.f8969a.f8892A;
                    }
                }
                int i30 = i15;
                if (c3204c2 == null && c3204c2.f10628a == 3) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                if (dVar5 == null) {
                    c25736oM32145a = C25736o.f88738e;
                } else {
                    if (dVar5.f10787a == 2) {
                        i17 = 1;
                    } else {
                        i17 = 0;
                    }
                    C25736o.a aVar11 = new C25736o.a(i17);
                    aVar11.f88749c = dVar5.f10790d;
                    String str3 = dVar5.f10792f;
                    if (i17 == 0 || str3 == null) {
                        z20 = true;
                    } else {
                        z20 = false;
                    }
                    C1255m.m2200n(z20);
                    aVar11.f88750d = str3;
                    c25736oM32145a = aVar11.m32145a();
                }
                C25736o c25736o = c25736oM32145a;
                if (dVar5 == null) {
                    i18 = 0;
                } else {
                    i18 = dVar5.f10791e;
                }
                if (dVar5 == null && dVar5.f10791e == 0) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                C2745m4 c2745m6 = cVar2.f8969a;
                long j21 = c2745m6.f8894C;
                i19 = i10;
                if (i19 >= c2757o8.mo3618o()) {
                    c2757o5 = c2757o8;
                    c25744w2 = null;
                } else {
                    c2757o5 = c2757o8;
                    c25744w2 = c2757o5.m4562s(i19).f9011a;
                }
                C2793u4 c2793u4 = new C2793u4(m4533g(i19, c25744w2, jM4620c3, z16), z16, SystemClock.elapsedRealtime(), jM4621d2, jM4619b, iM4486b, jM4619b2, C16311C.TIME_UNSET, jM4621d2, jM4619b);
                InterfaceC25705F.d dVar6 = C2793u4.f9148k;
                int i31 = i12;
                c2745m4 = new C2745m4(c25703dM4632o, 0, c2793u4, dVar6, dVar6, 0, c25704e, i31, z15, C25721W.f88614d, c2757o5, 0, c25746y4, 1.0f, 1.0f, c25727f2, 0, C0231c.f850d, c25736o, i18, z21, z17, 1, 0, i30, z19, false, c25746y, j21, c2745m6.f8895D, c2745m6.f8896E, C25716Q.f88600b, C25715P.f88481J);
                c cVar3 = new c(c2745m4, c2781s6, aVar2, abstractC6765EM4363k, dVar3.f8982h, c2787t5);
                dVar2 = this.f8959m;
                cVar = this.f8962p;
                j12 = mo4053h().f8090f;
                zM32091p = cVar.f8969a.f8908j.m32091p();
                boolean zM32091p2 = c2757o5.m32091p();
                if (!zM32091p && zM32091p2) {
                    num2 = null;
                    num = null;
                } else if (zM32091p || zM32091p2) {
                    c25744wM4517s = cVar.f8969a.m4517s();
                    c25744wM4517s.getClass();
                    aVar5 = c2757o5.f9010f;
                    if (aVar5 == null && c25744wM4517s.equals(aVar5.f9011a)) {
                        z22 = true;
                    } else {
                        i20 = 0;
                        while (true) {
                            abstractC6765E2 = c2757o5.f9009e;
                            if (i20 >= abstractC6765E2.size()) {
                                z22 = false;
                            } else if (c25744wM4517s.equals(abstractC6765E2.get(i20).f9011a)) {
                                z22 = true;
                            } else {
                                i20++;
                            }
                        }
                    }
                    if (z22) {
                        if (c25744wM4517s.equals(c2745m4.m4517s())) {
                            jM4620c = C2782t.m4620c(dVar2.f8976b, dVar2.f8977c, j12);
                            jM4620c2 = C2782t.m4620c(c3204c2, c3233z4, j12);
                            if (jM4620c2 == 0 || i31 != 1) {
                                if (Math.abs(jM4620c - jM4620c2) > 100) {
                                    num = 5;
                                } else {
                                    num = null;
                                }
                                num3 = null;
                            } else {
                                num = 0;
                                num3 = 0;
                            }
                            num2 = num3;
                        } else {
                            num = 0;
                            z23 = true;
                            num2 = 1;
                        }
                        Pair pairCreate = Pair.create(num, num2);
                        m4539u0(z10, dVar3, true, cVar3, (Integer) pairCreate.first, (Integer) pairCreate.second);
                        if (this.f8961o) {
                            this.f8961o = false;
                            c2544bMo4053h = mo4053h();
                            c2544bMo4053h.getClass();
                            if (Looper.myLooper() == c2544bMo4053h.f8089e.getLooper()) {
                                z24 = z23;
                            } else {
                                z24 = false;
                            }
                            C1255m.m2211y(z24);
                            c2544bMo4053h.f8088d.mo4143u(mo4053h(), bundle);
                        }
                    }
                    num = 4;
                    num2 = 3;
                } else {
                    num = 0;
                    num2 = 3;
                }
                z23 = true;
                Pair pairCreate2 = Pair.create(num, num2);
                m4539u0(z10, dVar3, true, cVar3, (Integer) pairCreate2.first, (Integer) pairCreate2.second);
                if (this.f8961o) {
                    this.f8961o = false;
                    c2544bMo4053h = mo4053h();
                    c2544bMo4053h.getClass();
                    if (Looper.myLooper() == c2544bMo4053h.f8089e.getLooper()) {
                        z24 = z23;
                    } else {
                        z24 = false;
                    }
                    C1255m.m2211y(z24);
                    c2544bMo4053h.f8088d.mo4143u(mo4053h(), bundle);
                }
            }
            j11 = 4;
            aVar9.m32150a(z11 ? 1 : 0);
            if (C2782t.m4642y(j20, 1024L)) {
                aVar9.m32150a(31);
            } else {
                aVar9.m32150a(31);
            }
            if (C2782t.m4642y(j20, 16384L)) {
                aVar9.m32150a(2);
            } else {
                aVar9.m32150a(2);
            }
            if (C2782t.m4642y(j20, 8L)) {
                aVar9.m32150a(11);
            }
            if (C2782t.m4642y(j20, 64L)) {
                aVar9.m32150a(12);
            }
            if (C2782t.m4642y(j20, 256L)) {
                aVar9.m32152c(5, 4);
            }
            if (C2782t.m4642y(j20, 32L)) {
                aVar9.m32152c(9, 8);
            }
            if (C2782t.m4642y(j20, 16L)) {
                aVar9.m32152c(7, 6);
            }
            if (C2782t.m4642y(j20, 4194304L)) {
                aVar9.m32150a(13);
            }
            if (C2782t.m4642y(j20, 1L)) {
                aVar9.m32150a(3);
            }
            if (i28 == 1) {
                aVar9.m32152c(26, 34);
            } else if (i28 == 2) {
                aVar9.m32152c(26, 34, 25, 33);
            }
            aVar9.m32152c(23, 17, 18, 16, 21, 32);
            if ((j10 & j11) != 0) {
                aVar9.m32150a(20);
            }
            if (C2782t.m4642y(j20, 4096L)) {
                aVar9.m32150a(10);
            }
            if (z26 != 0) {
                if (C2782t.m4642y(j20, 262144L)) {
                    aVar9.m32150a(15);
                }
                if (C2782t.m4642y(j20, 2097152L)) {
                    aVar9.m32150a(14);
                }
            }
            aVar2 = new InterfaceC25705F.a(aVar9.m32153d());
            charSequence = dVar4.f8979e;
            charSequence2 = dVar3.f8979e;
            if (charSequence == charSequence2) {
                c25746y2 = cVar2.f8969a.f8911m;
            } else if (charSequence2 == null) {
                c25746y2 = C25746y.f89063L;
            } else {
                C25746y.a aVar12 = new C25746y.a();
                aVar12.f89146a = charSequence2;
                c25746y2 = new C25746y(aVar12);
            }
            C25746y c25746y5 = c25746y2;
            iM4636s = C2782t.m4636s(dVar3.f8980f);
            zM4638u = C2782t.m4638u(dVar3.f8981g);
            bundle = dVar3.f8982h;
            if (c3204c == c3204c2) {
                hashSet = new HashSet();
                c6809l0 = C2775r4.f9092d;
                while (i11 < c6809l0.size()) {
                    hashSet.add(new C2775r4(((Integer) c6809l0.get(i11)).intValue()));
                }
                if (!z26) {
                    while (r11.hasNext()) {
                        if (c2775r4.f9097a == 40010) {
                            hashSet.remove(c2775r4);
                        }
                    }
                }
                if (c3204c2 != null) {
                    while (r11.hasNext()) {
                        String str4 = bVar.f10640a;
                        bundle4 = bVar.f10643d;
                        if (bundle4 == null) {
                            bundle4 = Bundle.EMPTY;
                        }
                        hashSet.add(new C2775r4(str4, bundle4));
                    }
                }
                c2781s4 = new C2781s4(hashSet);
                if (c3204c2 == null) {
                    AbstractC6765E.b bVar4 = AbstractC6765E.f22962b;
                    i12 = iM4636s;
                    z15 = zM4638u;
                    c2781s5 = c2781s4;
                    abstractC6765EM4363k = C6809l0.f23112e;
                } else {
                    ?? r11 = c3204c2.f10636j;
                    aVar3 = new AbstractC6765E.a();
                    it = r11.iterator();
                    while (it.hasNext()) {
                        C3204C.b bVar5 = (C3204C.b) it.next();
                        String str5 = bVar5.f10640a;
                        int i210 = iM4636s;
                        bundle2 = bVar5.f10643d;
                        if (bundle2 != null) {
                            i13 = bundle2.getInt("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT", 0);
                        } else {
                            i13 = 0;
                        }
                        C2781s4 c2781s8 = c2781s4;
                        aVar4 = new C2698f.a(i13, bVar5.f10642c);
                        if (bundle2 == null) {
                            bundle3 = Bundle.EMPTY;
                        } else {
                            bundle3 = bundle2;
                        }
                        aVar4.m4376d(new C2775r4(str5, bundle3));
                        aVar4.f8656f = bVar5.f10641b;
                        aVar4.f8658h = true;
                        if (bundle2 != null) {
                            aVar4.f8657g = new Bundle(bundle2);
                        }
                        if (bundle2 != null) {
                            string = bundle2.getString("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_URI_COMPAT");
                        } else {
                            string = null;
                        }
                        if (string != null) {
                            uri = Uri.parse(string);
                            scheme = uri.getScheme();
                            if (Objects.equals(scheme, GetTracksResponseConstants.RESPONSE_KEY_CONTENT)) {
                                aVar4.m4374b(uri);
                            } else {
                                aVar4.m4374b(uri);
                            }
                        }
                        aVar3.m9111c(aVar4.m4373a());
                        iM4636s = i210;
                        it = it;
                        zM4638u = zM4638u;
                        c2781s4 = c2781s8;
                    }
                    i12 = iM4636s;
                    z15 = zM4638u;
                    c2781s5 = c2781s4;
                    abstractC6765EM4363k = C2698f.m4363k(aVar3.m9128g(), aVar2, bundle);
                }
                c2781s6 = c2781s5;
            } else {
                hashSet = new HashSet();
                c6809l0 = C2775r4.f9092d;
                while (i11 < c6809l0.size()) {
                    hashSet.add(new C2775r4(((Integer) c6809l0.get(i11)).intValue()));
                }
                if (!z26) {
                    while (r11.hasNext()) {
                        if (c2775r4.f9097a == 40010) {
                            hashSet.remove(c2775r4);
                        }
                    }
                }
                if (c3204c2 != null) {
                    while (r11.hasNext()) {
                        String str6 = bVar.f10640a;
                        bundle4 = bVar.f10643d;
                        if (bundle4 == null) {
                            bundle4 = Bundle.EMPTY;
                        }
                        hashSet.add(new C2775r4(str6, bundle4));
                    }
                }
                c2781s4 = new C2781s4(hashSet);
                if (c3204c2 == null) {
                    AbstractC6765E.b bVar6 = AbstractC6765E.f22962b;
                    i12 = iM4636s;
                    z15 = zM4638u;
                    c2781s5 = c2781s4;
                    abstractC6765EM4363k = C6809l0.f23112e;
                } else {
                    ?? r12 = c3204c2.f10636j;
                    aVar3 = new AbstractC6765E.a();
                    it = r12.iterator();
                    while (it.hasNext()) {
                        C3204C.b bVar7 = (C3204C.b) it.next();
                        String str7 = bVar7.f10640a;
                        int i211 = iM4636s;
                        bundle2 = bVar7.f10643d;
                        if (bundle2 != null) {
                            i13 = bundle2.getInt("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT", 0);
                        } else {
                            i13 = 0;
                        }
                        C2781s4 c2781s9 = c2781s4;
                        aVar4 = new C2698f.a(i13, bVar7.f10642c);
                        if (bundle2 == null) {
                            bundle3 = Bundle.EMPTY;
                        } else {
                            bundle3 = bundle2;
                        }
                        aVar4.m4376d(new C2775r4(str7, bundle3));
                        aVar4.f8656f = bVar7.f10641b;
                        aVar4.f8658h = true;
                        if (bundle2 != null) {
                            aVar4.f8657g = new Bundle(bundle2);
                        }
                        if (bundle2 != null) {
                            string = bundle2.getString("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_URI_COMPAT");
                        } else {
                            string = null;
                        }
                        if (string != null) {
                            uri = Uri.parse(string);
                            scheme = uri.getScheme();
                            if (Objects.equals(scheme, GetTracksResponseConstants.RESPONSE_KEY_CONTENT)) {
                                aVar4.m4374b(uri);
                            } else {
                                aVar4.m4374b(uri);
                            }
                        }
                        aVar3.m9111c(aVar4.m4373a());
                        iM4636s = i211;
                        it = it;
                        zM4638u = zM4638u;
                        c2781s4 = c2781s9;
                    }
                    i12 = iM4636s;
                    z15 = zM4638u;
                    c2781s5 = c2781s4;
                    abstractC6765EM4363k = C2698f.m4363k(aVar3.m9128g(), aVar2, bundle);
                }
                c2781s6 = c2781s5;
            }
            context = this.f8947a;
            C25703D c25703dM4632o2 = C2782t.m4632o(c3204c2, context);
            if (c3204c2 != null) {
                c2787t4 = null;
            } else {
                iM4637t = C2782t.m4637t(i14);
                charSequence3 = c3204c2.f10634g;
                if (charSequence3 != null) {
                    strM4641x = charSequence3.toString();
                } else {
                    strM4641x = C2782t.m4641x(context, iM4637t);
                }
                bundle5 = c3204c2.f10638l;
                if (bundle5 == null) {
                    bundle5 = Bundle.EMPTY;
                }
                c2787t4 = new C2787t4(strM4641x, iM4637t, bundle5);
            }
            long jM4620c4 = C2782t.m4620c(c3204c2, r12, j13);
            long jM4619b3 = C2782t.m4619b(c3204c2, r12, j13);
            C2787t4 c2787t6 = c2787t4;
            int iM4486b2 = C2733k4.m4486b(C2782t.m4619b(c3204c2, r12, j13), C2782t.m4621d(r12));
            long jM4619b4 = C2782t.m4619b(c3204c2, r12, j13) - C2782t.m4620c(c3204c2, r12, j13);
            if (r12 == 0) {
                z16 = false;
            } else {
                z16 = true;
            }
            if (c3204c2 == null) {
                c25704e = C25704E.f88369d;
            } else {
                c25704e = new C25704E(c3204c2.f10631d);
            }
            if (dVar5 == null) {
                c25727f = C25727f.f88664i;
            } else {
                c25727f = dVar5.f10788b;
            }
            C25727f c25727f3 = c25727f;
            if (c3204c2 != null) {
                switch (c3204c2.f10628a) {
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 9:
                    case 10:
                    case 11:
                        z17 = true;
                        break;
                    case 7:
                    case 8:
                    default:
                        z17 = false;
                        break;
                }
            } else {
                z17 = false;
            }
            if (c3204c2 == null) {
                i15 = 1;
            } else {
                jM4621d = C2782t.m4621d(r12);
                if (jM4621d == C16311C.TIME_UNSET) {
                    z18 = false;
                } else {
                    z18 = true;
                }
                i16 = c3204c2.f10628a;
                switch (i16) {
                    case 1:
                        if (z18) {
                            i15 = 4;
                            break;
                        }
                    case 0:
                    case 7:
                    case 8:
                        i15 = 1;
                        break;
                    case 2:
                        if (z18) {
                            i15 = 4;
                            break;
                        }
                    case 3:
                        i15 = 3;
                        break;
                    case 4:
                    case 5:
                    case 6:
                    case 9:
                    case 10:
                    case 11:
                        i15 = 2;
                        break;
                    default:
                        throw new C2782t.a("Invalid state of PlaybackStateCompat: " + i16);
                }
            }
            int i32 = i15;
            if (c3204c2 == null) {
                z19 = false;
            } else {
                z19 = true;
            }
            if (dVar5 == null) {
                c25736oM32145a = C25736o.f88738e;
            } else {
                if (dVar5.f10787a == 2) {
                    i17 = 1;
                } else {
                    i17 = 0;
                }
                C25736o.a aVar13 = new C25736o.a(i17);
                aVar13.f88749c = dVar5.f10790d;
                String str8 = dVar5.f10792f;
                if (i17 == 0) {
                    z20 = true;
                } else {
                    z20 = true;
                }
                C1255m.m2200n(z20);
                aVar13.f88750d = str8;
                c25736oM32145a = aVar13.m32145a();
            }
            C25736o c25736o2 = c25736oM32145a;
            if (dVar5 == null) {
                i18 = 0;
            } else {
                i18 = dVar5.f10791e;
            }
            if (dVar5 == null) {
                z21 = false;
            } else {
                z21 = true;
            }
            C2745m4 c2745m7 = cVar2.f8969a;
            long j22 = c2745m7.f8894C;
            i19 = i10;
            if (i19 >= c2757o8.mo3618o()) {
                c2757o5 = c2757o8;
                c25744w2 = null;
            } else {
                c2757o5 = c2757o8;
                c25744w2 = c2757o5.m4562s(i19).f9011a;
            }
            C2793u4 c2793u5 = new C2793u4(m4533g(i19, c25744w2, jM4620c4, z16), z16, SystemClock.elapsedRealtime(), jM4621d2, jM4619b3, iM4486b2, jM4619b4, C16311C.TIME_UNSET, jM4621d2, jM4619b3);
            InterfaceC25705F.d dVar7 = C2793u4.f9148k;
            int i33 = i12;
            c2745m4 = new C2745m4(c25703dM4632o2, 0, c2793u5, dVar7, dVar7, 0, c25704e, i33, z15, C25721W.f88614d, c2757o5, 0, c25746y5, 1.0f, 1.0f, c25727f3, 0, C0231c.f850d, c25736o2, i18, z21, z17, 1, 0, i32, z19, false, c25746y, j22, c2745m7.f8895D, c2745m7.f8896E, C25716Q.f88600b, C25715P.f88481J);
            c cVar4 = new c(c2745m4, c2781s6, aVar2, abstractC6765EM4363k, dVar3.f8982h, c2787t6);
            dVar2 = this.f8959m;
            cVar = this.f8962p;
            j12 = mo4053h().f8090f;
            zM32091p = cVar.f8969a.f8908j.m32091p();
            boolean zM32091p3 = c2757o5.m32091p();
            if (!zM32091p) {
                if (zM32091p) {
                    c25744wM4517s = cVar.f8969a.m4517s();
                    c25744wM4517s.getClass();
                    aVar5 = c2757o5.f9010f;
                    if (aVar5 == null) {
                        i20 = 0;
                        while (true) {
                            abstractC6765E2 = c2757o5.f9009e;
                            if (i20 >= abstractC6765E2.size()) {
                                z22 = false;
                            } else if (c25744wM4517s.equals(abstractC6765E2.get(i20).f9011a)) {
                                z22 = true;
                            } else {
                                i20++;
                            }
                        }
                    } else {
                        i20 = 0;
                        while (true) {
                            abstractC6765E2 = c2757o5.f9009e;
                            if (i20 >= abstractC6765E2.size()) {
                                z22 = false;
                            } else if (c25744wM4517s.equals(abstractC6765E2.get(i20).f9011a)) {
                                z22 = true;
                            } else {
                                i20++;
                            }
                        }
                    }
                    if (z22) {
                        num = 4;
                        num2 = 3;
                    } else if (c25744wM4517s.equals(c2745m4.m4517s())) {
                        jM4620c = C2782t.m4620c(dVar2.f8976b, dVar2.f8977c, j12);
                        jM4620c2 = C2782t.m4620c(c3204c2, c3233z4, j12);
                        if (jM4620c2 == 0) {
                            if (Math.abs(jM4620c - jM4620c2) > 100) {
                                num = 5;
                            } else {
                                num = null;
                            }
                            num3 = null;
                        } else {
                            if (Math.abs(jM4620c - jM4620c2) > 100) {
                                num = 5;
                            } else {
                                num = null;
                            }
                            num3 = null;
                        }
                        num2 = num3;
                    } else {
                        num = 0;
                        z23 = true;
                        num2 = 1;
                    }
                    z23 = true;
                } else {
                    c25744wM4517s = cVar.f8969a.m4517s();
                    c25744wM4517s.getClass();
                    aVar5 = c2757o5.f9010f;
                    if (aVar5 == null) {
                        i20 = 0;
                        while (true) {
                            abstractC6765E2 = c2757o5.f9009e;
                            if (i20 >= abstractC6765E2.size()) {
                                z22 = false;
                            } else if (c25744wM4517s.equals(abstractC6765E2.get(i20).f9011a)) {
                                z22 = true;
                            } else {
                                i20++;
                            }
                        }
                    } else {
                        i20 = 0;
                        while (true) {
                            abstractC6765E2 = c2757o5.f9009e;
                            if (i20 >= abstractC6765E2.size()) {
                                z22 = false;
                            } else if (c25744wM4517s.equals(abstractC6765E2.get(i20).f9011a)) {
                                z22 = true;
                            } else {
                                i20++;
                            }
                        }
                    }
                    if (z22) {
                        num = 4;
                        num2 = 3;
                    } else if (c25744wM4517s.equals(c2745m4.m4517s())) {
                        jM4620c = C2782t.m4620c(dVar2.f8976b, dVar2.f8977c, j12);
                        jM4620c2 = C2782t.m4620c(c3204c2, c3233z4, j12);
                        if (jM4620c2 == 0) {
                            if (Math.abs(jM4620c - jM4620c2) > 100) {
                                num = 5;
                            } else {
                                num = null;
                            }
                            num3 = null;
                        } else {
                            if (Math.abs(jM4620c - jM4620c2) > 100) {
                                num = 5;
                            } else {
                                num = null;
                            }
                            num3 = null;
                        }
                        num2 = num3;
                    } else {
                        num = 0;
                        z23 = true;
                        num2 = 1;
                    }
                    z23 = true;
                }
            } else if (zM32091p) {
                c25744wM4517s = cVar.f8969a.m4517s();
                c25744wM4517s.getClass();
                aVar5 = c2757o5.f9010f;
                if (aVar5 == null) {
                    i20 = 0;
                    while (true) {
                        abstractC6765E2 = c2757o5.f9009e;
                        if (i20 >= abstractC6765E2.size()) {
                            z22 = false;
                        } else if (c25744wM4517s.equals(abstractC6765E2.get(i20).f9011a)) {
                            z22 = true;
                        } else {
                            i20++;
                        }
                    }
                } else {
                    i20 = 0;
                    while (true) {
                        abstractC6765E2 = c2757o5.f9009e;
                        if (i20 >= abstractC6765E2.size()) {
                            z22 = false;
                        } else if (c25744wM4517s.equals(abstractC6765E2.get(i20).f9011a)) {
                            z22 = true;
                        } else {
                            i20++;
                        }
                    }
                }
                if (z22) {
                    num = 4;
                    num2 = 3;
                } else if (c25744wM4517s.equals(c2745m4.m4517s())) {
                    jM4620c = C2782t.m4620c(dVar2.f8976b, dVar2.f8977c, j12);
                    jM4620c2 = C2782t.m4620c(c3204c2, c3233z4, j12);
                    if (jM4620c2 == 0) {
                        if (Math.abs(jM4620c - jM4620c2) > 100) {
                            num = 5;
                        } else {
                            num = null;
                        }
                        num3 = null;
                    } else {
                        if (Math.abs(jM4620c - jM4620c2) > 100) {
                            num = 5;
                        } else {
                            num = null;
                        }
                        num3 = null;
                    }
                    num2 = num3;
                } else {
                    num = 0;
                    z23 = true;
                    num2 = 1;
                }
                z23 = true;
            } else {
                c25744wM4517s = cVar.f8969a.m4517s();
                c25744wM4517s.getClass();
                aVar5 = c2757o5.f9010f;
                if (aVar5 == null) {
                    i20 = 0;
                    while (true) {
                        abstractC6765E2 = c2757o5.f9009e;
                        if (i20 >= abstractC6765E2.size()) {
                            z22 = false;
                        } else if (c25744wM4517s.equals(abstractC6765E2.get(i20).f9011a)) {
                            z22 = true;
                        } else {
                            i20++;
                        }
                    }
                } else {
                    i20 = 0;
                    while (true) {
                        abstractC6765E2 = c2757o5.f9009e;
                        if (i20 >= abstractC6765E2.size()) {
                            z22 = false;
                        } else if (c25744wM4517s.equals(abstractC6765E2.get(i20).f9011a)) {
                            z22 = true;
                        } else {
                            i20++;
                        }
                    }
                }
                if (z22) {
                    num = 4;
                    num2 = 3;
                } else if (c25744wM4517s.equals(c2745m4.m4517s())) {
                    jM4620c = C2782t.m4620c(dVar2.f8976b, dVar2.f8977c, j12);
                    jM4620c2 = C2782t.m4620c(c3204c2, c3233z4, j12);
                    if (jM4620c2 == 0) {
                        if (Math.abs(jM4620c - jM4620c2) > 100) {
                            num = 5;
                        } else {
                            num = null;
                        }
                        num3 = null;
                    } else {
                        if (Math.abs(jM4620c - jM4620c2) > 100) {
                            num = 5;
                        } else {
                            num = null;
                        }
                        num3 = null;
                    }
                    num2 = num3;
                } else {
                    num = 0;
                    z23 = true;
                    num2 = 1;
                }
                z23 = true;
            }
            Pair pairCreate3 = Pair.create(num, num2);
            m4539u0(z10, dVar3, true, cVar4, (Integer) pairCreate3.first, (Integer) pairCreate3.second);
            if (this.f8961o) {
                this.f8961o = false;
                c2544bMo4053h = mo4053h();
                c2544bMo4053h.getClass();
                if (Looper.myLooper() == c2544bMo4053h.f8089e.getLooper()) {
                    z24 = z23;
                } else {
                    z24 = false;
                }
                C1255m.m2211y(z24);
                c2544bMo4053h.f8088d.mo4143u(mo4053h(), bundle);
            }
        }
        i10 = iMo3618o;
        z14 = false;
        if (C2782t.m4642y(j20, 4L)) {
            j11 = 4;
            if (C2782t.m4642y(j20, 2L)) {
                aVar9.m32150a(z11 ? 1 : 0);
            } else {
                aVar9.m32150a(z11 ? 1 : 0);
            }
        } else {
            j11 = 4;
            if (C2782t.m4642y(j20, 2L)) {
                aVar9.m32150a(z11 ? 1 : 0);
            } else {
                aVar9.m32150a(z11 ? 1 : 0);
            }
        }
        if (C2782t.m4642y(j20, 1024L)) {
            aVar9.m32150a(31);
        } else {
            aVar9.m32150a(31);
        }
        if (C2782t.m4642y(j20, 16384L)) {
            aVar9.m32150a(2);
        } else {
            aVar9.m32150a(2);
        }
        if (C2782t.m4642y(j20, 8L)) {
            aVar9.m32150a(11);
        }
        if (C2782t.m4642y(j20, 64L)) {
            aVar9.m32150a(12);
        }
        if (C2782t.m4642y(j20, 256L)) {
            aVar9.m32152c(5, 4);
        }
        if (C2782t.m4642y(j20, 32L)) {
            aVar9.m32152c(9, 8);
        }
        if (C2782t.m4642y(j20, 16L)) {
            aVar9.m32152c(7, 6);
        }
        if (C2782t.m4642y(j20, 4194304L)) {
            aVar9.m32150a(13);
        }
        if (C2782t.m4642y(j20, 1L)) {
            aVar9.m32150a(3);
        }
        if (i28 == 1) {
            aVar9.m32152c(26, 34);
        } else if (i28 == 2) {
            aVar9.m32152c(26, 34, 25, 33);
        }
        aVar9.m32152c(23, 17, 18, 16, 21, 32);
        if ((j10 & j11) != 0) {
            aVar9.m32150a(20);
        }
        if (C2782t.m4642y(j20, 4096L)) {
            aVar9.m32150a(10);
        }
        if (z26 != 0) {
            if (C2782t.m4642y(j20, 262144L)) {
                aVar9.m32150a(15);
            }
            if (C2782t.m4642y(j20, 2097152L)) {
                aVar9.m32150a(14);
            }
        }
        aVar2 = new InterfaceC25705F.a(aVar9.m32153d());
        charSequence = dVar4.f8979e;
        charSequence2 = dVar3.f8979e;
        if (charSequence == charSequence2) {
            c25746y2 = cVar2.f8969a.f8911m;
        } else if (charSequence2 == null) {
            c25746y2 = C25746y.f89063L;
        } else {
            C25746y.a aVar14 = new C25746y.a();
            aVar14.f89146a = charSequence2;
            c25746y2 = new C25746y(aVar14);
        }
        C25746y c25746y6 = c25746y2;
        iM4636s = C2782t.m4636s(dVar3.f8980f);
        zM4638u = C2782t.m4638u(dVar3.f8981g);
        bundle = dVar3.f8982h;
        if (c3204c == c3204c2) {
            hashSet = new HashSet();
            c6809l0 = C2775r4.f9092d;
            while (i11 < c6809l0.size()) {
                hashSet.add(new C2775r4(((Integer) c6809l0.get(i11)).intValue()));
            }
            if (!z26) {
                while (r11.hasNext()) {
                    if (c2775r4.f9097a == 40010) {
                        hashSet.remove(c2775r4);
                    }
                }
            }
            if (c3204c2 != null) {
                while (r11.hasNext()) {
                    String str9 = bVar.f10640a;
                    bundle4 = bVar.f10643d;
                    if (bundle4 == null) {
                        bundle4 = Bundle.EMPTY;
                    }
                    hashSet.add(new C2775r4(str9, bundle4));
                }
            }
            c2781s4 = new C2781s4(hashSet);
            if (c3204c2 == null) {
                AbstractC6765E.b bVar8 = AbstractC6765E.f22962b;
                i12 = iM4636s;
                z15 = zM4638u;
                c2781s5 = c2781s4;
                abstractC6765EM4363k = C6809l0.f23112e;
            } else {
                ?? r13 = c3204c2.f10636j;
                aVar3 = new AbstractC6765E.a();
                it = r13.iterator();
                while (it.hasNext()) {
                    C3204C.b bVar9 = (C3204C.b) it.next();
                    String str10 = bVar9.f10640a;
                    int i212 = iM4636s;
                    bundle2 = bVar9.f10643d;
                    if (bundle2 != null) {
                        i13 = bundle2.getInt("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT", 0);
                    } else {
                        i13 = 0;
                    }
                    C2781s4 c2781s10 = c2781s4;
                    aVar4 = new C2698f.a(i13, bVar9.f10642c);
                    if (bundle2 == null) {
                        bundle3 = Bundle.EMPTY;
                    } else {
                        bundle3 = bundle2;
                    }
                    aVar4.m4376d(new C2775r4(str10, bundle3));
                    aVar4.f8656f = bVar9.f10641b;
                    aVar4.f8658h = true;
                    if (bundle2 != null) {
                        aVar4.f8657g = new Bundle(bundle2);
                    }
                    if (bundle2 != null) {
                        string = bundle2.getString("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_URI_COMPAT");
                    } else {
                        string = null;
                    }
                    if (string != null) {
                        uri = Uri.parse(string);
                        scheme = uri.getScheme();
                        if (Objects.equals(scheme, GetTracksResponseConstants.RESPONSE_KEY_CONTENT)) {
                            aVar4.m4374b(uri);
                        } else {
                            aVar4.m4374b(uri);
                        }
                    }
                    aVar3.m9111c(aVar4.m4373a());
                    iM4636s = i212;
                    it = it;
                    zM4638u = zM4638u;
                    c2781s4 = c2781s10;
                }
                i12 = iM4636s;
                z15 = zM4638u;
                c2781s5 = c2781s4;
                abstractC6765EM4363k = C2698f.m4363k(aVar3.m9128g(), aVar2, bundle);
            }
            c2781s6 = c2781s5;
        } else {
            hashSet = new HashSet();
            c6809l0 = C2775r4.f9092d;
            while (i11 < c6809l0.size()) {
                hashSet.add(new C2775r4(((Integer) c6809l0.get(i11)).intValue()));
            }
            if (!z26) {
                while (r11.hasNext()) {
                    if (c2775r4.f9097a == 40010) {
                        hashSet.remove(c2775r4);
                    }
                }
            }
            if (c3204c2 != null) {
                while (r11.hasNext()) {
                    String str11 = bVar.f10640a;
                    bundle4 = bVar.f10643d;
                    if (bundle4 == null) {
                        bundle4 = Bundle.EMPTY;
                    }
                    hashSet.add(new C2775r4(str11, bundle4));
                }
            }
            c2781s4 = new C2781s4(hashSet);
            if (c3204c2 == null) {
                AbstractC6765E.b bVar10 = AbstractC6765E.f22962b;
                i12 = iM4636s;
                z15 = zM4638u;
                c2781s5 = c2781s4;
                abstractC6765EM4363k = C6809l0.f23112e;
            } else {
                ?? r14 = c3204c2.f10636j;
                aVar3 = new AbstractC6765E.a();
                it = r14.iterator();
                while (it.hasNext()) {
                    C3204C.b bVar11 = (C3204C.b) it.next();
                    String str12 = bVar11.f10640a;
                    int i213 = iM4636s;
                    bundle2 = bVar11.f10643d;
                    if (bundle2 != null) {
                        i13 = bundle2.getInt("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT", 0);
                    } else {
                        i13 = 0;
                    }
                    C2781s4 c2781s11 = c2781s4;
                    aVar4 = new C2698f.a(i13, bVar11.f10642c);
                    if (bundle2 == null) {
                        bundle3 = Bundle.EMPTY;
                    } else {
                        bundle3 = bundle2;
                    }
                    aVar4.m4376d(new C2775r4(str12, bundle3));
                    aVar4.f8656f = bVar11.f10641b;
                    aVar4.f8658h = true;
                    if (bundle2 != null) {
                        aVar4.f8657g = new Bundle(bundle2);
                    }
                    if (bundle2 != null) {
                        string = bundle2.getString("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_URI_COMPAT");
                    } else {
                        string = null;
                    }
                    if (string != null) {
                        uri = Uri.parse(string);
                        scheme = uri.getScheme();
                        if (Objects.equals(scheme, GetTracksResponseConstants.RESPONSE_KEY_CONTENT)) {
                            aVar4.m4374b(uri);
                        } else {
                            aVar4.m4374b(uri);
                        }
                    }
                    aVar3.m9111c(aVar4.m4373a());
                    iM4636s = i213;
                    it = it;
                    zM4638u = zM4638u;
                    c2781s4 = c2781s11;
                }
                i12 = iM4636s;
                z15 = zM4638u;
                c2781s5 = c2781s4;
                abstractC6765EM4363k = C2698f.m4363k(aVar3.m9128g(), aVar2, bundle);
            }
            c2781s6 = c2781s5;
        }
        context = this.f8947a;
        C25703D c25703dM4632o3 = C2782t.m4632o(c3204c2, context);
        if (c3204c2 != null) {
            c2787t4 = null;
        } else {
            iM4637t = C2782t.m4637t(i14);
            charSequence3 = c3204c2.f10634g;
            if (charSequence3 != null) {
                strM4641x = charSequence3.toString();
            } else {
                strM4641x = C2782t.m4641x(context, iM4637t);
            }
            bundle5 = c3204c2.f10638l;
            if (bundle5 == null) {
                bundle5 = Bundle.EMPTY;
            }
            c2787t4 = new C2787t4(strM4641x, iM4637t, bundle5);
        }
        long jM4620c5 = C2782t.m4620c(c3204c2, r12, j13);
        long jM4619b5 = C2782t.m4619b(c3204c2, r12, j13);
        C2787t4 c2787t7 = c2787t4;
        int iM4486b3 = C2733k4.m4486b(C2782t.m4619b(c3204c2, r12, j13), C2782t.m4621d(r12));
        long jM4619b6 = C2782t.m4619b(c3204c2, r12, j13) - C2782t.m4620c(c3204c2, r12, j13);
        if (r12 == 0) {
            z16 = false;
        } else {
            z16 = true;
        }
        if (c3204c2 == null) {
            c25704e = C25704E.f88369d;
        } else {
            c25704e = new C25704E(c3204c2.f10631d);
        }
        if (dVar5 == null) {
            c25727f = C25727f.f88664i;
        } else {
            c25727f = dVar5.f10788b;
        }
        C25727f c25727f4 = c25727f;
        if (c3204c2 != null) {
            switch (c3204c2.f10628a) {
                case 3:
                case 4:
                case 5:
                case 6:
                case 9:
                case 10:
                case 11:
                    z17 = true;
                    break;
                case 7:
                case 8:
                default:
                    z17 = false;
                    break;
            }
        } else {
            z17 = false;
        }
        if (c3204c2 == null) {
            i15 = 1;
        } else {
            jM4621d = C2782t.m4621d(r12);
            if (jM4621d == C16311C.TIME_UNSET) {
                z18 = false;
            } else {
                z18 = true;
            }
            i16 = c3204c2.f10628a;
            switch (i16) {
                case 1:
                    if (z18) {
                        i15 = 4;
                        break;
                    }
                case 0:
                case 7:
                case 8:
                    i15 = 1;
                    break;
                case 2:
                    if (z18) {
                        i15 = 4;
                        break;
                    }
                case 3:
                    i15 = 3;
                    break;
                case 4:
                case 5:
                case 6:
                case 9:
                case 10:
                case 11:
                    i15 = 2;
                    break;
                default:
                    throw new C2782t.a("Invalid state of PlaybackStateCompat: " + i16);
            }
        }
        int i34 = i15;
        if (c3204c2 == null) {
            z19 = false;
        } else {
            z19 = true;
        }
        if (dVar5 == null) {
            c25736oM32145a = C25736o.f88738e;
        } else {
            if (dVar5.f10787a == 2) {
                i17 = 1;
            } else {
                i17 = 0;
            }
            C25736o.a aVar15 = new C25736o.a(i17);
            aVar15.f88749c = dVar5.f10790d;
            String str13 = dVar5.f10792f;
            if (i17 == 0) {
                z20 = true;
            } else {
                z20 = true;
            }
            C1255m.m2200n(z20);
            aVar15.f88750d = str13;
            c25736oM32145a = aVar15.m32145a();
        }
        C25736o c25736o3 = c25736oM32145a;
        if (dVar5 == null) {
            i18 = 0;
        } else {
            i18 = dVar5.f10791e;
        }
        if (dVar5 == null) {
            z21 = false;
        } else {
            z21 = true;
        }
        C2745m4 c2745m8 = cVar2.f8969a;
        long j23 = c2745m8.f8894C;
        i19 = i10;
        if (i19 >= c2757o8.mo3618o()) {
            c2757o5 = c2757o8;
            c25744w2 = null;
        } else {
            c2757o5 = c2757o8;
            c25744w2 = c2757o5.m4562s(i19).f9011a;
        }
        C2793u4 c2793u6 = new C2793u4(m4533g(i19, c25744w2, jM4620c5, z16), z16, SystemClock.elapsedRealtime(), jM4621d2, jM4619b5, iM4486b3, jM4619b6, C16311C.TIME_UNSET, jM4621d2, jM4619b5);
        InterfaceC25705F.d dVar8 = C2793u4.f9148k;
        int i35 = i12;
        c2745m4 = new C2745m4(c25703dM4632o3, 0, c2793u6, dVar8, dVar8, 0, c25704e, i35, z15, C25721W.f88614d, c2757o5, 0, c25746y6, 1.0f, 1.0f, c25727f4, 0, C0231c.f850d, c25736o3, i18, z21, z17, 1, 0, i34, z19, false, c25746y, j23, c2745m8.f8895D, c2745m8.f8896E, C25716Q.f88600b, C25715P.f88481J);
        c cVar5 = new c(c2745m4, c2781s6, aVar2, abstractC6765EM4363k, dVar3.f8982h, c2787t7);
        dVar2 = this.f8959m;
        cVar = this.f8962p;
        j12 = mo4053h().f8090f;
        zM32091p = cVar.f8969a.f8908j.m32091p();
        boolean zM32091p4 = c2757o5.m32091p();
        if (!zM32091p) {
            if (zM32091p) {
                c25744wM4517s = cVar.f8969a.m4517s();
                c25744wM4517s.getClass();
                aVar5 = c2757o5.f9010f;
                if (aVar5 == null) {
                    i20 = 0;
                    while (true) {
                        abstractC6765E2 = c2757o5.f9009e;
                        if (i20 >= abstractC6765E2.size()) {
                            z22 = false;
                        } else if (c25744wM4517s.equals(abstractC6765E2.get(i20).f9011a)) {
                            z22 = true;
                        } else {
                            i20++;
                        }
                    }
                } else {
                    i20 = 0;
                    while (true) {
                        abstractC6765E2 = c2757o5.f9009e;
                        if (i20 >= abstractC6765E2.size()) {
                            z22 = false;
                        } else if (c25744wM4517s.equals(abstractC6765E2.get(i20).f9011a)) {
                            z22 = true;
                        } else {
                            i20++;
                        }
                    }
                }
                if (z22) {
                    num = 4;
                    num2 = 3;
                } else if (c25744wM4517s.equals(c2745m4.m4517s())) {
                    jM4620c = C2782t.m4620c(dVar2.f8976b, dVar2.f8977c, j12);
                    jM4620c2 = C2782t.m4620c(c3204c2, c3233z4, j12);
                    if (jM4620c2 == 0) {
                        if (Math.abs(jM4620c - jM4620c2) > 100) {
                            num = 5;
                        } else {
                            num = null;
                        }
                        num3 = null;
                    } else {
                        if (Math.abs(jM4620c - jM4620c2) > 100) {
                            num = 5;
                        } else {
                            num = null;
                        }
                        num3 = null;
                    }
                    num2 = num3;
                } else {
                    num = 0;
                    z23 = true;
                    num2 = 1;
                }
                z23 = true;
            } else {
                c25744wM4517s = cVar.f8969a.m4517s();
                c25744wM4517s.getClass();
                aVar5 = c2757o5.f9010f;
                if (aVar5 == null) {
                    i20 = 0;
                    while (true) {
                        abstractC6765E2 = c2757o5.f9009e;
                        if (i20 >= abstractC6765E2.size()) {
                            z22 = false;
                        } else if (c25744wM4517s.equals(abstractC6765E2.get(i20).f9011a)) {
                            z22 = true;
                        } else {
                            i20++;
                        }
                    }
                } else {
                    i20 = 0;
                    while (true) {
                        abstractC6765E2 = c2757o5.f9009e;
                        if (i20 >= abstractC6765E2.size()) {
                            z22 = false;
                        } else if (c25744wM4517s.equals(abstractC6765E2.get(i20).f9011a)) {
                            z22 = true;
                        } else {
                            i20++;
                        }
                    }
                }
                if (z22) {
                    num = 4;
                    num2 = 3;
                } else if (c25744wM4517s.equals(c2745m4.m4517s())) {
                    jM4620c = C2782t.m4620c(dVar2.f8976b, dVar2.f8977c, j12);
                    jM4620c2 = C2782t.m4620c(c3204c2, c3233z4, j12);
                    if (jM4620c2 == 0) {
                        if (Math.abs(jM4620c - jM4620c2) > 100) {
                            num = 5;
                        } else {
                            num = null;
                        }
                        num3 = null;
                    } else {
                        if (Math.abs(jM4620c - jM4620c2) > 100) {
                            num = 5;
                        } else {
                            num = null;
                        }
                        num3 = null;
                    }
                    num2 = num3;
                } else {
                    num = 0;
                    z23 = true;
                    num2 = 1;
                }
                z23 = true;
            }
        } else if (zM32091p) {
            c25744wM4517s = cVar.f8969a.m4517s();
            c25744wM4517s.getClass();
            aVar5 = c2757o5.f9010f;
            if (aVar5 == null) {
                i20 = 0;
                while (true) {
                    abstractC6765E2 = c2757o5.f9009e;
                    if (i20 >= abstractC6765E2.size()) {
                        z22 = false;
                    } else if (c25744wM4517s.equals(abstractC6765E2.get(i20).f9011a)) {
                        z22 = true;
                    } else {
                        i20++;
                    }
                }
            } else {
                i20 = 0;
                while (true) {
                    abstractC6765E2 = c2757o5.f9009e;
                    if (i20 >= abstractC6765E2.size()) {
                        z22 = false;
                    } else if (c25744wM4517s.equals(abstractC6765E2.get(i20).f9011a)) {
                        z22 = true;
                    } else {
                        i20++;
                    }
                }
            }
            if (z22) {
                num = 4;
                num2 = 3;
            } else if (c25744wM4517s.equals(c2745m4.m4517s())) {
                jM4620c = C2782t.m4620c(dVar2.f8976b, dVar2.f8977c, j12);
                jM4620c2 = C2782t.m4620c(c3204c2, c3233z4, j12);
                if (jM4620c2 == 0) {
                    if (Math.abs(jM4620c - jM4620c2) > 100) {
                        num = 5;
                    } else {
                        num = null;
                    }
                    num3 = null;
                } else {
                    if (Math.abs(jM4620c - jM4620c2) > 100) {
                        num = 5;
                    } else {
                        num = null;
                    }
                    num3 = null;
                }
                num2 = num3;
            } else {
                num = 0;
                z23 = true;
                num2 = 1;
            }
            z23 = true;
        } else {
            c25744wM4517s = cVar.f8969a.m4517s();
            c25744wM4517s.getClass();
            aVar5 = c2757o5.f9010f;
            if (aVar5 == null) {
                i20 = 0;
                while (true) {
                    abstractC6765E2 = c2757o5.f9009e;
                    if (i20 >= abstractC6765E2.size()) {
                        z22 = false;
                    } else if (c25744wM4517s.equals(abstractC6765E2.get(i20).f9011a)) {
                        z22 = true;
                    } else {
                        i20++;
                    }
                }
            } else {
                i20 = 0;
                while (true) {
                    abstractC6765E2 = c2757o5.f9009e;
                    if (i20 >= abstractC6765E2.size()) {
                        z22 = false;
                    } else if (c25744wM4517s.equals(abstractC6765E2.get(i20).f9011a)) {
                        z22 = true;
                    } else {
                        i20++;
                    }
                }
            }
            if (z22) {
                num = 4;
                num2 = 3;
            } else if (c25744wM4517s.equals(c2745m4.m4517s())) {
                jM4620c = C2782t.m4620c(dVar2.f8976b, dVar2.f8977c, j12);
                jM4620c2 = C2782t.m4620c(c3204c2, c3233z4, j12);
                if (jM4620c2 == 0) {
                    if (Math.abs(jM4620c - jM4620c2) > 100) {
                        num = 5;
                    } else {
                        num = null;
                    }
                    num3 = null;
                } else {
                    if (Math.abs(jM4620c - jM4620c2) > 100) {
                        num = 5;
                    } else {
                        num = null;
                    }
                    num3 = null;
                }
                num2 = num3;
            } else {
                num = 0;
                z23 = true;
                num2 = 1;
            }
            z23 = true;
        }
        Pair pairCreate4 = Pair.create(num, num2);
        m4539u0(z10, dVar3, true, cVar5, (Integer) pairCreate4.first, (Integer) pairCreate4.second);
        if (this.f8961o) {
            this.f8961o = false;
            c2544bMo4053h = mo4053h();
            c2544bMo4053h.getClass();
            if (Looper.myLooper() == c2544bMo4053h.f8089e.getLooper()) {
                z24 = z23;
            } else {
                z24 = false;
            }
            C1255m.m2211y(z24);
            c2544bMo4053h.f8088d.mo4143u(mo4053h(), bundle);
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: i0 */
    public final C25746y mo4181i0() {
        C25744w c25744wM4517s = this.f8962p.f8969a.m4517s();
        return c25744wM4517s == null ? C25746y.f89063L : c25744wM4517s.f88928d;
    }

    @Override // p196J4.C2544B.b
    public final boolean isLoading() {
        return false;
    }

    @Override // p196J4.C2544B.b
    public final boolean isPlaying() {
        return this.f8962p.f8969a.f8922x;
    }

    @Override // p196J4.C2544B.b
    public final boolean isPlayingAd() {
        return this.f8962p.f8969a.f8901c.f9161b;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: j */
    public final void mo4182j(float f10) {
        if (f10 != getPlaybackParameters().f88372a) {
            C2745m4 c2745m4M4504e = this.f8962p.f8969a.m4504e(new C25704E(f10));
            c cVar = this.f8962p;
            m4540v0(new c(c2745m4M4504e, cVar.f8970b, cVar.f8971c, cVar.f8972d, cVar.f8973e, null), null, null);
        }
        C3231x.h hVarM5083d = this.f8955i.m5083d();
        if (f10 == 0.0f) {
            throw new IllegalArgumentException("speed must not be zero");
        }
        hVarM5083d.f10793a.setPlaybackSpeed(f10);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: j0 */
    public final void mo4183j0(List list) {
        mo4164T(list, 0, C16311C.TIME_UNSET);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: k */
    public final boolean mo4184k() {
        return this.f8958l;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: k0 */
    public final long mo4185k0() {
        return this.f8962p.f8969a.f8894C;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: l */
    public final void mo4186l() {
        mo4200v(0, Log.LOG_LEVEL_OFF);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: l0 */
    public C2781s4 mo4054l0() {
        return this.f8962p.f8970b;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: m */
    public final void mo4187m(InterfaceC25705F.c cVar) {
        this.f8950d.m1054e(cVar);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: m0 */
    public final Bundle mo4188m0() {
        return this.f8962p.f8973e;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: n */
    public final void mo4189n() {
        this.f8955i.m5083d().f10793a.skipToPrevious();
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: n0 */
    public final void mo4190n0() {
        C2805w4 c2805w4 = this.f8949c;
        if (c2805w4.f9207a.getType() != 0) {
            mo4053h().m4126p0(new RunnableC2730k1(this, 0));
            return;
        }
        Object objMo4663w = c2805w4.f9207a.mo4663w();
        objMo4663w.getClass();
        mo4053h().m4126p0(new RunnableC2706g1(this, 0, (C3202A.h) objMo4663w));
        mo4053h().f8089e.postDelayed(new RunnableC2680c(this, 1), 500L);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: o */
    public final void mo4191o(int i10, boolean z10) {
        if (z10 != mo4176d0()) {
            C2745m4 c2745m4M4502c = this.f8962p.f8969a.m4502c(mo4154J(), z10);
            c cVar = this.f8962p;
            m4540v0(new c(c2745m4M4502c, cVar.f8970b, cVar.f8971c, cVar.f8972d, cVar.f8973e, null), null, null);
        }
        this.f8955i.f10772a.f10781a.adjustVolume(z10 ? -100 : 100, i10);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: o0 */
    public final AbstractC6765E<C2698f> mo4192o0() {
        return this.f8962p.f8972d;
    }

    @Override // p196J4.C2544B.b
    @Deprecated
    /* JADX INFO: renamed from: p */
    public final void mo4193p() {
        mo4204z(1);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: p0 */
    public InterfaceFutureC8297q<C2799v4> mo4055p0(C2775r4 c2775r4, Bundle bundle) {
        if (this.f8955i == null) {
            return C1363i.m2294e(-100);
        }
        boolean zIsEmpty = bundle.isEmpty();
        Bundle bundle2 = c2775r4.f9099c;
        if (zIsEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        this.f8955i.m5083d().m5089a(c2775r4.f9098b, bundle);
        return C8293m.m10849j1(new C2799v4(0));
    }

    @Override // p196J4.C2544B.b
    public final void pause() {
        setPlayWhenReady(false);
    }

    @Override // p196J4.C2544B.b
    public final void play() {
        setPlayWhenReady(true);
    }

    @Override // p196J4.C2544B.b
    public final void prepare() {
        C2745m4 c2745m4 = this.f8962p.f8969a;
        if (c2745m4.f8892A != 1) {
            return;
        }
        C2745m4 c2745m4M4505f = c2745m4.m4505f(c2745m4.f8908j.m32091p() ? 4 : 2, null);
        c cVar = this.f8962p;
        m4540v0(new c(c2745m4M4505f, cVar.f8970b, cVar.f8971c, cVar.f8972d, cVar.f8973e, null), null, null);
        if (m4530d(this.f8962p)) {
            m4536r0();
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: q */
    public final void mo4194q(int i10) {
        int iMo4154J = mo4154J();
        int i11 = mo4161Q().f88745c;
        if (i11 == 0 || iMo4154J + 1 <= i11) {
            C2745m4 c2745m4M4502c = this.f8962p.f8969a.m4502c(iMo4154J + 1, mo4176d0());
            c cVar = this.f8962p;
            m4540v0(new c(c2745m4M4502c, cVar.f8970b, cVar.f8971c, cVar.f8972d, cVar.f8973e, null), null, null);
        }
        this.f8955i.f10772a.f10781a.adjustVolume(1, i10);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: q0 */
    public final Bundle mo4195q0() {
        return this.f8953g;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: r */
    public final void mo4196r(C25744w c25744w) {
        mo4167W(c25744w, C16311C.TIME_UNSET);
    }

    /* JADX INFO: renamed from: r0 */
    public final void m4536r0() {
        this.f8965s = true;
        AbstractC25712M.d dVar = new AbstractC25712M.d();
        C2745m4 c2745m4 = this.f8962p.f8969a;
        C2757o4 c2757o4 = (C2757o4) c2745m4.f8908j;
        int i10 = c2745m4.f8901c.f9160a.f88389b;
        c2757o4.mo3571m(i10, dVar, 0L);
        C25744w c25744w = dVar.f88455c;
        if (c2757o4.m4561r(i10) == -1) {
            C25744w.h hVar = c25744w.f88930f;
            if (hVar.f89034a != null) {
                if (this.f8962p.f8969a.f8920v) {
                    C3231x.h hVarM5083d = this.f8955i.m5083d();
                    Uri uri = hVar.f89034a;
                    Bundle bundle = hVar.f89036c;
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    hVarM5083d.f10793a.playFromUri(uri, bundle);
                } else {
                    C3231x.h hVarM5083d2 = this.f8955i.m5083d();
                    Uri uri2 = hVar.f89034a;
                    Bundle bundle2 = hVar.f89036c;
                    if (bundle2 == null) {
                        bundle2 = Bundle.EMPTY;
                    }
                    hVarM5083d2.f10793a.prepareFromUri(uri2, bundle2);
                }
            } else if (hVar.f89035b == null) {
                boolean z10 = this.f8962p.f8969a.f8920v;
                String str = c25744w.f88925a;
                if (z10) {
                    C3231x.h hVarM5083d3 = this.f8955i.m5083d();
                    Bundle bundle3 = hVar.f89036c;
                    if (bundle3 == null) {
                        bundle3 = Bundle.EMPTY;
                    }
                    hVarM5083d3.f10793a.playFromMediaId(str, bundle3);
                } else {
                    C3231x.h hVarM5083d4 = this.f8955i.m5083d();
                    Bundle bundle4 = hVar.f89036c;
                    if (bundle4 == null) {
                        bundle4 = Bundle.EMPTY;
                    }
                    hVarM5083d4.f10793a.prepareFromMediaId(str, bundle4);
                }
            } else if (this.f8962p.f8969a.f8920v) {
                C3231x.h hVarM5083d5 = this.f8955i.m5083d();
                String str2 = hVar.f89035b;
                Bundle bundle5 = hVar.f89036c;
                if (bundle5 == null) {
                    bundle5 = Bundle.EMPTY;
                }
                hVarM5083d5.f10793a.playFromSearch(str2, bundle5);
            } else {
                C3231x.h hVarM5083d6 = this.f8955i.m5083d();
                String str3 = hVar.f89035b;
                Bundle bundle6 = hVar.f89036c;
                if (bundle6 == null) {
                    bundle6 = Bundle.EMPTY;
                }
                hVarM5083d6.f10793a.prepareFromSearch(str3, bundle6);
            }
        } else if (this.f8962p.f8969a.f8920v) {
            this.f8955i.m5083d().f10793a.play();
        } else {
            this.f8955i.m5083d().f10793a.prepare();
        }
        if (this.f8962p.f8969a.f8901c.f9160a.f88393f != 0) {
            this.f8955i.m5083d().f10793a.seekTo(this.f8962p.f8969a.f8901c.f9160a.f88393f);
        }
        if (this.f8962p.f8971c.m32077a(20)) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < c2757o4.mo3618o(); i11++) {
                if (i11 != i10 && c2757o4.m4561r(i11) == -1) {
                    c2757o4.mo3571m(i11, dVar, 0L);
                    arrayList.add(dVar.f88455c);
                }
            }
            m4534c(0, arrayList);
        }
    }

    @Override // p196J4.C2544B.b
    public void release() {
        if (this.f8957k) {
            return;
        }
        this.f8957k = true;
        C3211d c3211d = this.f8956j;
        if (c3211d != null) {
            c3211d.m5064a();
            this.f8956j = null;
        }
        C3231x c3231x = this.f8955i;
        if (c3231x != null) {
            Set<C3231x.a> set = c3231x.f10773b;
            b bVar = this.f8951e;
            if (set.remove(bVar)) {
                try {
                    c3231x.f10772a.m5088b(bVar);
                    bVar.m5086n(null);
                } catch (Throwable th2) {
                    bVar.m5086n(null);
                    throw th2;
                }
            } else {
                C0550x.m1062g("the callback has never been registered");
            }
            bVar.f8967d.removeCallbacksAndMessages(null);
            this.f8955i = null;
        }
        this.f8958l = false;
        this.f8950d.m1053d();
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: s */
    public final void mo4197s(int i10, int i11, List<C25744w> list) {
        C1255m.m2200n(i10 >= 0 && i10 <= i11);
        int iMo3618o = ((C2757o4) this.f8962p.f8969a.f8908j).mo3618o();
        if (i10 > iMo3618o) {
            return;
        }
        int iMin = Math.min(i11, iMo3618o);
        mo4166V(iMin, list);
        mo4200v(i10, iMin);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m4537s0() {
        C3233z c3233zCreateFromParcel;
        if (this.f8957k || this.f8958l) {
            return;
        }
        this.f8958l = true;
        C3231x.d dVarM5081b = this.f8955i.m5081b();
        C3204C c3204cM4532f = m4532f(this.f8955i.m5082c());
        MediaMetadata metadata = this.f8955i.f10772a.f10781a.getMetadata();
        if (metadata != null) {
            C1199a<String, Integer> c1199a = C3233z.f10804d;
            Parcel parcelObtain = Parcel.obtain();
            metadata.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            c3233zCreateFromParcel = C3233z.CREATOR.createFromParcel(parcelObtain);
            parcelObtain.recycle();
            c3233zCreateFromParcel.f10807b = metadata;
        } else {
            c3233zCreateFromParcel = null;
        }
        List<MediaSession.QueueItem> queue = this.f8955i.f10772a.f10781a.getQueue();
        List listM4531e = m4531e(queue != null ? C3202A.g.m5049a(queue) : null);
        CharSequence queueTitle = this.f8955i.f10772a.f10781a.getQueueTitle();
        InterfaceC3209b interfaceC3209bM5050a = this.f8955i.f10772a.f10785e.m5050a();
        int repeatMode = -1;
        if (interfaceC3209bM5050a != null) {
            try {
                repeatMode = interfaceC3209bM5050a.getRepeatMode();
            } catch (RemoteException | SecurityException e10) {
                C0550x.m1060e("Dead object in getRepeatMode.", e10);
            }
        }
        InterfaceC3209b interfaceC3209bM5050a2 = this.f8955i.f10772a.f10785e.m5050a();
        if (interfaceC3209bM5050a2 != null) {
            try {
                repeatMode = interfaceC3209bM5050a2.getShuffleMode();
            } catch (RemoteException | SecurityException e11) {
                C0550x.m1060e("Dead object in getShuffleMode.", e11);
            }
        }
        m4535i(true, new d(dVarM5081b, c3204cM4532f, c3233zCreateFromParcel, listM4531e, queueTitle, repeatMode, repeatMode, C0519d0.m1000n(this.f8955i.f10772a.f10781a.getExtras())));
    }

    @Override // p196J4.C2544B.b
    public final void seekTo(long j10) {
        m4538t0(mo4170Z(), j10);
    }

    @Override // p196J4.C2544B.b
    public final void seekToDefaultPosition() {
        m4538t0(mo4170Z(), 0L);
    }

    @Override // p196J4.C2544B.b
    public final void setPlayWhenReady(boolean z10) {
        C2745m4 c2745m4 = this.f8962p.f8969a;
        if (c2745m4.f8920v == z10) {
            return;
        }
        this.f8963q = C2733k4.m4487c(c2745m4, this.f8963q, this.f8964r, mo4053h().f8090f);
        this.f8964r = SystemClock.elapsedRealtime();
        C2745m4 c2745m4M4503d = this.f8962p.f8969a.m4503d(1, 0, z10);
        c cVar = this.f8962p;
        m4540v0(new c(c2745m4M4503d, cVar.f8970b, cVar.f8971c, cVar.f8972d, cVar.f8973e, null), null, null);
        if (!this.f8965s) {
            if (m4530d(this.f8962p)) {
                m4536r0();
            }
        } else if (z10) {
            this.f8955i.m5083d().f10793a.play();
        } else {
            this.f8955i.m5083d().f10793a.pause();
        }
    }

    @Override // p196J4.C2544B.b
    public final void setRepeatMode(int i10) {
        if (i10 != getRepeatMode()) {
            C2745m4 c2745m4M4508i = this.f8962p.f8969a.m4508i(i10);
            c cVar = this.f8962p;
            m4540v0(new c(c2745m4M4508i, cVar.f8970b, cVar.f8971c, cVar.f8972d, cVar.f8973e, null), null, null);
        }
        C3231x.h hVarM5083d = this.f8955i.m5083d();
        int iM4633p = C2782t.m4633p(i10);
        Bundle bundle = new Bundle();
        bundle.putInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE", iM4633p);
        hVarM5083d.m5089a("android.support.v4.media.session.action.SET_REPEAT_MODE", bundle);
    }

    @Override // p196J4.C2544B.b
    public final void setShuffleModeEnabled(boolean z10) {
        if (z10 != getShuffleModeEnabled()) {
            C2745m4 c2745m4M4510k = this.f8962p.f8969a.m4510k(z10);
            c cVar = this.f8962p;
            m4540v0(new c(c2745m4M4510k, cVar.f8970b, cVar.f8971c, cVar.f8972d, cVar.f8973e, null), null, null);
        }
        C3231x.h hVarM5083d = this.f8955i.m5083d();
        AbstractC6772L<String> abstractC6772L = C2782t.f9111a;
        Bundle bundle = new Bundle();
        bundle.putInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE", z10 ? 1 : 0);
        hVarM5083d.m5089a("android.support.v4.media.session.action.SET_SHUFFLE_MODE", bundle);
    }

    @Override // p196J4.C2544B.b
    public final void setVideoSurface(Surface surface) {
        C0550x.m1062g("Session doesn't support setting Surface");
    }

    @Override // p196J4.C2544B.b
    public final void setVolume(float f10) {
        C0550x.m1062g("Session doesn't support setting player volume");
    }

    @Override // p196J4.C2544B.b
    public final void stop() {
        C2745m4 c2745m4 = this.f8962p.f8969a;
        if (c2745m4.f8892A == 1) {
            return;
        }
        C2793u4 c2793u4 = c2745m4.f8901c;
        InterfaceC25705F.d dVar = c2793u4.f9160a;
        long j10 = dVar.f88393f;
        long j11 = c2793u4.f9163d;
        int iM4486b = C2733k4.m4486b(j10, j11);
        C2745m4 c2745m4M4509j = c2745m4.m4509j(new C2793u4(dVar, c2793u4.f9161b, SystemClock.elapsedRealtime(), j11, j10, iM4486b, 0L, C16311C.TIME_UNSET, j11, j10));
        C2745m4 c2745m5 = this.f8962p.f8969a;
        if (c2745m5.f8892A != 1) {
            c2745m4M4509j = c2745m4M4509j.m4505f(1, c2745m5.f8899a);
        }
        C2745m4 c2745m6 = c2745m4M4509j;
        c cVar = this.f8962p;
        m4540v0(new c(c2745m6, cVar.f8970b, cVar.f8971c, cVar.f8972d, cVar.f8973e, null), null, null);
        this.f8965s = false;
        this.f8955i.m5083d().f10793a.stop();
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: t */
    public final void mo4198t(int i10) {
        mo4200v(i10, i10 + 1);
    }

    /* JADX INFO: renamed from: t0 */
    public final void m4538t0(int i10, long j10) {
        Integer num;
        Integer num2;
        int i11;
        long j11;
        long j12;
        long j13;
        int i12 = i10;
        long j14 = j10;
        C1255m.m2200n(i12 >= 0);
        int iMo4170Z = mo4170Z();
        AbstractC25712M abstractC25712M = this.f8962p.f8969a.f8908j;
        if ((abstractC25712M.m32091p() || i12 < abstractC25712M.mo3618o()) && !isPlayingAd()) {
            if (i12 != iMo4170Z) {
                long jM4561r = ((C2757o4) this.f8962p.f8969a.f8908j).m4561r(i12);
                if (jM4561r != -1) {
                    this.f8955i.m5083d().f10793a.skipToQueueItem(jM4561r);
                    num = 2;
                } else {
                    C0051f.m134f(i12, "Cannot seek to new media item due to the missing queue Id at media item, mediaItemIndex=");
                    i12 = iMo4170Z;
                    num = null;
                }
            } else {
                i12 = iMo4170Z;
                num = null;
            }
            long currentPosition = getCurrentPosition();
            if (j14 == C16311C.TIME_UNSET) {
                j14 = currentPosition;
                num2 = null;
            } else {
                this.f8955i.m5083d().f10793a.seekTo(j14);
                num2 = 1;
            }
            if (num == null) {
                long bufferedPosition = getBufferedPosition();
                long duration = getDuration();
                long jMax = j14 < currentPosition ? j14 : Math.max(j14, bufferedPosition);
                j11 = jMax;
                i11 = duration == C16311C.TIME_UNSET ? 0 : (int) ((100 * jMax) / duration);
                j12 = jMax - j14;
                j13 = duration;
            } else {
                i11 = 0;
                j11 = 0;
                j12 = 0;
                j13 = -9223372036854775807L;
            }
            C2745m4 c2745m4M4509j = this.f8962p.f8969a.m4509j(new C2793u4(m4533g(i12, !abstractC25712M.m32091p() ? abstractC25712M.mo3571m(i12, new AbstractC25712M.d(), 0L).f88455c : null, j14, false), false, SystemClock.elapsedRealtime(), j13, j11, i11, j12, C16311C.TIME_UNSET, j13, j11));
            if (c2745m4M4509j.f8892A != 1) {
                c2745m4M4509j = c2745m4M4509j.m4505f(2, null);
            }
            C2745m4 c2745m4 = c2745m4M4509j;
            c cVar = this.f8962p;
            m4540v0(new c(c2745m4, cVar.f8970b, cVar.f8971c, cVar.f8972d, cVar.f8973e, null), num2, num);
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: u */
    public final void mo4199u(C25727f c25727f, boolean z10) {
        C0550x.m1062g("Legacy session doesn't support setting audio attributes remotely");
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u0 */
    public final void m4539u0(boolean z10, d dVar, boolean z11, final c cVar, final Integer num, Integer num2) {
        C25703D c25703dM4632o;
        int i10;
        int i11;
        int i12 = 3;
        int i13 = 4;
        int i14 = 2;
        d dVar2 = this.f8959m;
        final c cVar2 = this.f8962p;
        if (z11) {
            this.f8959m = dVar;
            this.f8960n = dVar;
            if (m4530d(cVar)) {
                this.f8965s = true;
            }
        }
        this.f8962p = cVar;
        AbstractC6765E<C2698f> abstractC6765E = cVar.f8972d;
        if (z10) {
            mo4053h().m4121m0();
            if (cVar2.f8972d.equals(abstractC6765E)) {
                return;
            }
            mo4053h().f8089e.post(new RunnableC1672A(this, cVar));
            return;
        }
        AbstractC25712M abstractC25712M = cVar2.f8969a.f8908j;
        C2745m4 c2745m4 = cVar.f8969a;
        boolean zEquals = abstractC25712M.equals(c2745m4.f8908j);
        C0549w<InterfaceC25705F.c> c0549w = this.f8950d;
        if (!zEquals) {
            c0549w.m1052c(0, new C0085k(cVar));
        }
        if (!TextUtils.equals(dVar2.f8979e, dVar.f8979e)) {
            c0549w.m1052c(15, new C1509E(cVar, i14));
        }
        if (num != null) {
            c0549w.m1052c(11, new C0549w.a() { // from class: J4.h1
                @Override // p047C3.C0549w.a
                public final void invoke(Object obj) {
                    ((InterfaceC25705F.c) obj).onPositionDiscontinuity(cVar2.f8969a.f8901c.f9160a, cVar.f8969a.f8901c.f9160a, num.intValue());
                }
            });
        }
        if (num2 != null) {
            c0549w.m1052c(1, new C2718i1(num2, cVar));
        }
        AbstractServiceC3214g.b bVar = C2733k4.f8785a;
        C3204C c3204c = dVar2.f8976b;
        boolean z12 = c3204c != null && c3204c.f10628a == 7;
        C3204C c3204c2 = dVar.f8976b;
        boolean z13 = c3204c2 != null && c3204c2.f10628a == 7;
        if (z12 && z13) {
            int i15 = C0519d0.f1713a;
            if (c3204c.f10633f != c3204c2.f10633f || !TextUtils.equals(c3204c.f10634g, c3204c2.f10634g)) {
                c25703dM4632o = C2782t.m4632o(c3204c2, this.f8947a);
                c0549w.m1052c(10, new C2724j1(c25703dM4632o));
                if (c25703dM4632o != null) {
                    c0549w.m1052c(10, new C1517M(c25703dM4632o, i14));
                }
            }
        } else if (z12 != z13) {
            c25703dM4632o = C2782t.m4632o(c3204c2, this.f8947a);
            c0549w.m1052c(10, new C2724j1(c25703dM4632o));
            if (c25703dM4632o != null) {
                c0549w.m1052c(10, new C1517M(c25703dM4632o, i14));
            }
        }
        if (dVar2.f8977c != dVar.f8977c) {
            c0549w.m1052c(14, new C0475a(this, i13));
        }
        C2745m4 c2745m5 = cVar2.f8969a;
        if (c2745m5.f8892A != c2745m4.f8892A) {
            c0549w.m1052c(4, new C0476b(cVar, i12));
        }
        if (c2745m5.f8920v != c2745m4.f8920v) {
            c0549w.m1052c(5, new C0477c(cVar, i13));
        }
        if (c2745m5.f8922x != c2745m4.f8922x) {
            c0549w.m1052c(7, new C0482h(cVar));
        }
        if (!c2745m5.f8905g.equals(c2745m4.f8905g)) {
            c0549w.m1052c(12, new C0834k(cVar, i14));
        }
        if (c2745m5.f8906h != c2745m4.f8906h) {
            i10 = 0;
            c0549w.m1052c(8, new C2742m1(cVar, i10));
        } else {
            i10 = 0;
        }
        if (c2745m5.f8907i != c2745m4.f8907i) {
            c0549w.m1052c(9, new C2748n1(cVar));
        }
        if (!c2745m5.f8915q.equals(c2745m4.f8915q)) {
            c0549w.m1052c(20, new C0838o(cVar, i14));
        }
        if (c2745m5.f8914p != c2745m4.f8914p) {
            c0549w.m1052c(21, new C0081g(cVar, i12));
        }
        if (c2745m5.f8917s.equals(c2745m4.f8917s)) {
            i11 = 1;
        } else {
            i11 = 1;
            c0549w.m1052c(29, new C2187G(cVar, i11));
        }
        if (c2745m5.f8918t != c2745m4.f8918t || c2745m5.f8919u != c2745m4.f8919u) {
            c0549w.m1052c(30, new C0083i(cVar, i14));
        }
        if (!cVar2.f8971c.equals(cVar.f8971c)) {
            c0549w.m1052c(13, new C0084j(cVar));
        }
        if (!cVar2.f8970b.equals(cVar.f8970b)) {
            C2544B c2544bMo4053h = mo4053h();
            c2544bMo4053h.getClass();
            C1255m.m2211y(Looper.myLooper() == c2544bMo4053h.f8089e.getLooper() ? i11 : i10);
            c2544bMo4053h.f8088d.mo4144y();
        }
        if (!cVar2.f8972d.equals(abstractC6765E)) {
            C2544B c2544bMo4053h2 = mo4053h();
            c2544bMo4053h2.getClass();
            C1255m.m2211y(Looper.myLooper() == c2544bMo4053h2.f8089e.getLooper() ? i11 : i10);
            C2544B.a aVar = c2544bMo4053h2.f8088d;
            aVar.getClass();
            C2544B.a.m4139m();
            aVar.mo4141j();
        }
        if (cVar.f8974f != null) {
            C2544B c2544bMo4053h3 = mo4053h();
            c2544bMo4053h3.getClass();
            C1255m.m2211y(Looper.myLooper() == c2544bMo4053h3.f8089e.getLooper() ? i11 : i10);
            c2544bMo4053h3.f8088d.getClass();
        }
        c0549w.m1051b();
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: v */
    public final void mo4200v(int i10, int i11) {
        C1255m.m2200n(i10 >= 0 && i11 >= i10);
        int iMo3618o = getCurrentTimeline().mo3618o();
        int iMin = Math.min(i11, iMo3618o);
        if (i10 >= iMo3618o || i10 == iMin) {
            return;
        }
        C2757o4 c2757o4 = (C2757o4) this.f8962p.f8969a.f8908j;
        c2757o4.getClass();
        AbstractC6765E.a aVar = new AbstractC6765E.a();
        AbstractC6765E<C2757o4.a> abstractC6765E = c2757o4.f9009e;
        aVar.m9113e(abstractC6765E.subList(0, i10));
        aVar.m9113e(abstractC6765E.subList(iMin, abstractC6765E.size()));
        C2757o4 c2757o5 = new C2757o4(aVar.m9128g(), c2757o4.f9010f);
        int iMo4170Z = mo4170Z();
        int i12 = iMin - i10;
        if (iMo4170Z >= i10) {
            iMo4170Z = iMo4170Z < iMin ? -1 : iMo4170Z - i12;
        }
        if (iMo4170Z == -1) {
            iMo4170Z = C0519d0.m996j(i10, 0, c2757o5.mo3618o() - 1);
            C0550x.m1062g("Currently playing item is removed. Assumes item at " + iMo4170Z + " is the new current item");
        }
        C2745m4 c2745m4M4512m = this.f8962p.f8969a.m4512m(c2757o5, iMo4170Z);
        c cVar = this.f8962p;
        m4540v0(new c(c2745m4M4512m, cVar.f8970b, cVar.f8971c, cVar.f8972d, cVar.f8973e, null), null, null);
        if (this.f8965s) {
            while (i10 < iMin && i10 < this.f8959m.f8978d.size()) {
                this.f8955i.m5084e(this.f8959m.f8978d.get(i10).f10612a);
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final void m4540v0(c cVar, Integer num, Integer num2) {
        m4539u0(false, this.f8959m, false, cVar, num, num2);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: w */
    public final void mo4201w() {
        this.f8955i.m5083d().f10793a.skipToPrevious();
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: x */
    public final void mo4202x() {
        C0550x.m1062g("Session doesn't support unmuting the player");
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: y */
    public final void mo4203y() {
        this.f8955i.m5083d().f10793a.skipToNext();
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: z */
    public final void mo4204z(int i10) {
        int iMo4154J = mo4154J() - 1;
        if (iMo4154J >= mo4161Q().f88744b) {
            C2745m4 c2745m4M4502c = this.f8962p.f8969a.m4502c(iMo4154J, mo4176d0());
            c cVar = this.f8962p;
            m4540v0(new c(c2745m4M4502c, cVar.f8970b, cVar.f8971c, cVar.f8972d, cVar.f8973e, null), null, null);
        }
        this.f8955i.f10772a.f10781a.adjustVolume(-1, i10);
    }

    @Override // p196J4.C2544B.b
    public final void seekTo(int i10, long j10) {
        m4538t0(i10, j10);
    }

    @Override // p196J4.C2544B.b
    public final void seekToDefaultPosition(int i10) {
        m4538t0(i10, 0L);
    }

    /* JADX INFO: renamed from: J4.o1$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final C2745m4 f8969a;

        /* JADX INFO: renamed from: b */
        public final C2781s4 f8970b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC25705F.a f8971c;

        /* JADX INFO: renamed from: d */
        public final AbstractC6765E<C2698f> f8972d;

        /* JADX INFO: renamed from: e */
        public final Bundle f8973e;

        /* JADX INFO: renamed from: f */
        public final C2787t4 f8974f;

        public c() {
            this.f8969a = C2745m4.f8857H.m4511l(C2757o4.f9007g);
            this.f8970b = C2781s4.f9108b;
            this.f8971c = InterfaceC25705F.a.f88375b;
            this.f8972d = C6809l0.f23112e;
            this.f8973e = Bundle.EMPTY;
            this.f8974f = null;
        }

        public c(C2745m4 c2745m4, C2781s4 c2781s4, InterfaceC25705F.a aVar, AbstractC6765E<C2698f> abstractC6765E, Bundle bundle, C2787t4 c2787t4) {
            this.f8969a = c2745m4;
            this.f8970b = c2781s4;
            this.f8971c = aVar;
            this.f8972d = abstractC6765E;
            this.f8973e = bundle == null ? Bundle.EMPTY : bundle;
            this.f8974f = c2787t4;
        }
    }

    /* JADX INFO: renamed from: J4.o1$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final C3231x.d f8975a;

        /* JADX INFO: renamed from: b */
        public final C3204C f8976b;

        /* JADX INFO: renamed from: c */
        public final C3233z f8977c;

        /* JADX INFO: renamed from: d */
        public final List<C3202A.g> f8978d;

        /* JADX INFO: renamed from: e */
        public final CharSequence f8979e;

        /* JADX INFO: renamed from: f */
        public final int f8980f;

        /* JADX INFO: renamed from: g */
        public final int f8981g;

        /* JADX INFO: renamed from: h */
        public final Bundle f8982h;

        public d() {
            this.f8975a = null;
            this.f8976b = null;
            this.f8977c = null;
            this.f8978d = Collections.EMPTY_LIST;
            this.f8979e = null;
            this.f8980f = 0;
            this.f8981g = 0;
            this.f8982h = Bundle.EMPTY;
        }

        public d(C3231x.d dVar, C3204C c3204c, C3233z c3233z, List<C3202A.g> list, CharSequence charSequence, int i10, int i11, Bundle bundle) {
            this.f8975a = dVar;
            this.f8976b = c3204c;
            this.f8977c = c3233z;
            list.getClass();
            this.f8978d = list;
            this.f8979e = charSequence;
            this.f8980f = i10;
            this.f8981g = i11;
            this.f8982h = bundle == null ? Bundle.EMPTY : bundle;
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: M */
    public final void mo4157M(C25715P c25715p) {
    }
}
