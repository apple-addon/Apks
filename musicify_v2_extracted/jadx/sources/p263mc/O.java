package p263mc;

import G8.m;
import Gj.A;
import I.V0;
import I.W;
import J3.B;
import J4.C1483x;
import J4.r4;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.H;
import Nj.J0;
import Nj.K;
import Nj.L0;
import Nj.S;
import Nj.Y;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.l0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import Uj.C2505d;
import Uj.q;
import Z2.AbstractC2753f0;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.Artist;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.f1;
import com.apple.android.music.widget.AppleMusicWidget;
import com.apple.android.music.widget.ChartsWidgetProvider;
import com.apple.android.music.widget.PinsWidgetReceiver;
import com.apple.android.music.widget.RadioWidgetReceiver;
import com.apple.android.music.widget.RecentlyPlayedWidgetProvider;
import com.apple.android.music.widget.RecommendationsWidgetProvider;
import com.google.android.exoplayer2.C;
import com.google.android.gms.internal.measurement.C4609h0;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.o;
import p202ja.h1;
import p308oi.p;
import p421uc.C6297e;
import p509z3.C7054q;
import p509z3.C7059w;
import p509z3.F;
import p509z3.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final O f65263a = new O();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f65264b = O.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static J0 f65265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2505d f65266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f65267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C2505d f65268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static J0 f65269g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static J0 f65270h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C2505d f65271i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final y0 f65272j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final l0 f65273k;
    public static final y0 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final l0 f65274m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final y0 f65275n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final l0 f65276o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Handler f65277p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static C7059w f65278q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final e f65279r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final C2505d f65280s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final C2505d f65281t;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.WidgetHelper$1", f = "WidgetHelper.kt", l = {BR.hometown}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f65282a;

        /* JADX INFO: renamed from: mc.O$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0772a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0772a<T> f65283a = new C0772a<>();

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                Boolean bool = (Boolean) obj;
                bool.getClass();
                y0 y0Var = O.f65275n;
                y0Var.getClass();
                y0Var.j(null, bool);
                return Unit.f62964a;
            }
        }

        public a() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f65282a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1832g interfaceC1832gC = h1.c().c(h1.f60827b, Boolean.FALSE);
                InterfaceC1833h interfaceC1833h = C0772a.f65283a;
                this.f65282a = 1;
                if (interfaceC1832gC.collect(interfaceC1833h, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p182ia.a.InterfaceC0705a {
        @Override // p182ia.a.InterfaceC0705a
        public final void onBrowserConnected(C1483x mediaBrowser) {
            l.g(mediaBrowser, "mediaBrowser");
            O o10 = O.f65263a;
            mediaBrowser.Y(O.f65279r);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c DEFAULT;
        public static final c LIVE;
        public static final c SEEKABLE;

        static {
            c cVar = new c("DEFAULT", 0);
            DEFAULT = cVar;
            c cVar2 = new c("SEEKABLE", 1);
            SEEKABLE = cVar2;
            c cVar3 = new c("LIVE", 2);
            LIVE = cVar3;
            c[] cVarArr = {cVar, cVar2, cVar3};
            $VALUES = cVarArr;
            $ENTRIES = C4609h0.e(cVarArr);
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f65284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f65285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f65286c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f65287d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f65288e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f65289f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Bitmap f65290g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Bitmap f65291h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f65292i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f65293j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final c f65294k;
        public final boolean l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f65295m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final int f65296n;

        public d() {
            this(null, null, null, null, null, false, false, null, false, false, 0, 32767);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return l.c(this.f65284a, dVar.f65284a) && l.c(this.f65285b, dVar.f65285b) && l.c(this.f65286c, dVar.f65286c) && l.c(this.f65287d, dVar.f65287d) && l.c(this.f65288e, dVar.f65288e) && this.f65289f == dVar.f65289f && l.c(this.f65290g, dVar.f65290g) && l.c(this.f65291h, dVar.f65291h) && this.f65292i == dVar.f65292i && this.f65293j == dVar.f65293j && this.f65294k == dVar.f65294k && this.l == dVar.l && this.f65295m == dVar.f65295m && this.f65296n == dVar.f65296n;
        }

        public final int hashCode() {
            int iHashCode = this.f65284a.hashCode() * 31;
            String str = this.f65285b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f65286c;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f65287d;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f65288e;
            int iA = W.a(this.f65289f, (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 961, 31);
            Bitmap bitmap = this.f65290g;
            int iHashCode5 = (iA + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
            Bitmap bitmap2 = this.f65291h;
            return Integer.hashCode(this.f65296n) + F9.j.b(F9.j.b((this.f65294k.hashCode() + F9.j.b(F9.j.b((iHashCode5 + (bitmap2 != null ? bitmap2.hashCode() : 0)) * 31, 31, this.f65292i), 31, this.f65293j)) * 31, 31, this.l), 31, this.f65295m);
        }

        public final String toString() {
            int i10 = this.f65289f;
            Bitmap bitmap = this.f65290g;
            Bitmap bitmap2 = this.f65291h;
            StringBuilder sb2 = new StringBuilder("GlancePlaybackInfo(title=");
            sb2.append(this.f65284a);
            sb2.append(", subtitle=");
            sb2.append(this.f65285b);
            sb2.append(", containerId=");
            sb2.append(this.f65286c);
            sb2.append(", mediaId=");
            sb2.append(this.f65287d);
            sb2.append(", artworkUri=");
            B.e(sb2, this.f65288e, ", albumArtwork=null, colorSample=", i10, ", backgroundSample=");
            sb2.append(bitmap);
            sb2.append(", vibrantBackground=");
            sb2.append(bitmap2);
            sb2.append(", isPlaying=");
            sb2.append(this.f65292i);
            sb2.append(", isExplicit=");
            sb2.append(this.f65293j);
            sb2.append(", controlSet=");
            sb2.append(this.f65294k);
            sb2.append(", hasNext=");
            sb2.append(this.l);
            sb2.append(", hasPrev=");
            sb2.append(this.f65295m);
            sb2.append(", queueSize=");
            return m.b(this.f65296n, ")", sb2);
        }

        public d(String str, String str2, String str3, String str4, String str5, boolean z10, boolean z11, c controlSet, boolean z12, boolean z13, int i10, int i11) {
            str = (i11 & 1) != 0 ? "" : str;
            str2 = (i11 & 2) != 0 ? null : str2;
            str3 = (i11 & 4) != 0 ? null : str3;
            str4 = (i11 & 8) != 0 ? null : str4;
            str5 = (i11 & 16) != 0 ? null : str5;
            z10 = (i11 & 512) != 0 ? false : z10;
            z11 = (i11 & 1024) != 0 ? false : z11;
            controlSet = (i11 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? c.DEFAULT : controlSet;
            z12 = (i11 & 4096) != 0 ? false : z12;
            z13 = (i11 & C.ROLE_FLAG_EASY_TO_READ) != 0 ? false : z13;
            i10 = (i11 & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? 0 : i10;
            l.g(controlSet, "controlSet");
            this.f65284a = str;
            this.f65285b = str2;
            this.f65286c = str3;
            this.f65287d = str4;
            this.f65288e = str5;
            this.f65289f = -12303292;
            this.f65290g = null;
            this.f65291h = null;
            this.f65292i = z10;
            this.f65293j = z11;
            this.f65294k = controlSet;
            this.l = z12;
            this.f65295m = z13;
            this.f65296n = i10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements F.c {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // z3.F.c
        public final void onEvents(F player, F.b bVar) {
            Uri uri;
            CharSequence charSequence;
            SpannableString spannableStringB;
            String string;
            CharSequence charSequence2;
            String string2;
            l.g(player, "player");
            C7054q c7054q = bVar.f86462a;
            int size = c7054q.f86832a.size();
            String str = "";
            String str2 = "";
            for (int i10 = 0; i10 < size; i10++) {
                str2 = str2 + c7054q.b(i10) + ", ";
            }
            O o10 = O.f65263a;
            c7054q.f86832a.size();
            if (c7054q.a(5, 4, 1, 14, 0)) {
                O.f65263a.getClass();
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                Context contextA = AppleMusicApplication.a.a();
                for (Class cls : o.t(AppleMusicWidget.class, RecentlyPlayedWidgetProvider.class, ChartsWidgetProvider.class, RecommendationsWidgetProvider.class, PinsWidgetReceiver.class, RadioWidgetReceiver.class)) {
                    O.f65263a.getClass();
                    int[] iArrD = O.d(contextA, cls);
                    if (l.c(iArrD != null ? Boolean.valueOf(!(iArrD.length == 0)) : null, Boolean.TRUE)) {
                        y yVarI0 = player.i0();
                        Bundle bundle = yVarI0 != null ? yVarI0.f87167J : null;
                        C7059w c7059wC = player.c();
                        if (yVarI0 != null && (charSequence2 = yVarI0.f87169a) != null && (string2 = charSequence2.toString()) != null) {
                            str = string2;
                        }
                        boolean z10 = bundle != null ? bundle.getBoolean(MediaSessionConstants.METADATA_KEY_IS_EXPLICIT) : false;
                        String str3 = (!z10 || (spannableStringB = O.b(str)) == null || (string = spannableStringB.toString()) == null) ? str : string;
                        String string3 = (yVarI0 == null || (charSequence = yVarI0.f87170b) == null) ? null : charSequence.toString();
                        String str4 = c7059wC != null ? c7059wC.f86989a : null;
                        String string4 = bundle != null ? bundle.getString(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_ID) : null;
                        String string5 = (yVarI0 == null || (uri = yVarI0.f87181n) == null) ? null : uri.toString();
                        int playbackState = player.getPlaybackState();
                        d dVar = new d(str3, string3, string4, str4, string5, player.getPlayWhenReady() && (playbackState == 2 || playbackState == 3), z10, O.h(c7059wC), player.B(), player.h(6), player.f(), 480);
                        String str5 = dVar.f65284a;
                        d dVar2 = (d) O.f65273k.f16135a.getValue();
                        boolean zC = l.c(dVar2.f65287d, dVar.f65287d);
                        boolean z11 = (l.c(dVar2.f65284a, str5) || A.Q(str5)) ? false : true;
                        boolean zC2 = l.c(dVar2.f65288e, dVar.f65288e);
                        boolean z12 = dVar2.f65292i != dVar.f65292i;
                        boolean z13 = dVar2.f65296n != dVar.f65296n;
                        AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                        Context contextA2 = AppleMusicApplication.a.a();
                        if (!zC || z11 || !zC2 || z12 || z13) {
                            O.f65278q = c7059wC;
                            J0 j10 = O.f65269g;
                            if (j10 != null) {
                                j10.a(null);
                            }
                            O.f65269g = C1699g.c(O.f65268f, null, null, new S(dVar, contextA2, null), 3);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.WidgetHelper$refreshWidgetUI$1", f = "WidgetHelper.kt", l = {353}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f65297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f65298b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.widget.WidgetHelper$refreshWidgetUI$1$1", f = "WidgetHelper.kt", l = {BR.recyclerViewPool, BR.releaseDate, BR.removeThreeDotsIcon, BR.repeatActionAllowed, BR.retryClickListener, BR.reverseFollowState}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f65299a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Context f65300b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f65300b = context;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f65300b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code duplicated, block: B:18:0x0046  */
            /* JADX WARN: Code duplicated, block: B:21:0x0052  */
            /* JADX WARN: Code duplicated, block: B:24:0x005e  */
            /* JADX WARN: Code duplicated, block: B:27:0x006a  */
            /* JADX WARN: Code restructure failed: missing block: B:28:0x0073, code lost:
            
                if (Z2.C2759i0.b(r4, r2, r3) == r0) goto L29;
             */
            @Override // p150gi.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                /*
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f65299a
                    android.content.Context r2 = r3.f65300b
                    switch(r1) {
                        case 0: goto L29;
                        case 1: goto L25;
                        case 2: goto L21;
                        case 3: goto L1d;
                        case 4: goto L19;
                        case 5: goto L15;
                        case 6: goto L11;
                        default: goto L9;
                    }
                L9:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L11:
                    p020ai.r.b(r4)
                    goto L76
                L15:
                    p020ai.r.b(r4)
                    goto L6a
                L19:
                    p020ai.r.b(r4)
                    goto L5e
                L1d:
                    p020ai.r.b(r4)
                    goto L52
                L21:
                    p020ai.r.b(r4)
                    goto L46
                L25:
                    p020ai.r.b(r4)
                    goto L3a
                L29:
                    p020ai.r.b(r4)
                    mc.O r4 = p263mc.O.f65263a
                    nc.d r4 = p281nc.d.f65817c
                    r1 = 1
                    r3.f65299a = r1
                    java.lang.Object r4 = Z2.C2759i0.b(r4, r2, r3)
                    if (r4 != r0) goto L3a
                    goto L75
                L3a:
                    qc.c r4 = p341qc.c.f74166c
                    r1 = 2
                    r3.f65299a = r1
                    java.lang.Object r4 = Z2.C2759i0.b(r4, r2, r3)
                    if (r4 != r0) goto L46
                    goto L75
                L46:
                    tc.d r4 = p401tc.d.f76228c
                    r1 = 3
                    r3.f65299a = r1
                    java.lang.Object r4 = Z2.C2759i0.b(r4, r2, r3)
                    if (r4 != r0) goto L52
                    goto L75
                L52:
                    uc.e r4 = p421uc.C6297e.f76598c
                    r1 = 4
                    r3.f65299a = r1
                    java.lang.Object r4 = Z2.C2759i0.b(r4, r2, r3)
                    if (r4 != r0) goto L5e
                    goto L75
                L5e:
                    vc.g r4 = p439vc.g.f77621c
                    r1 = 5
                    r3.f65299a = r1
                    java.lang.Object r4 = Z2.C2759i0.b(r4, r2, r3)
                    if (r4 != r0) goto L6a
                    goto L75
                L6a:
                    rc.d r4 = p362rc.d.f74911c
                    r1 = 6
                    r3.f65299a = r1
                    java.lang.Object r3 = Z2.C2759i0.b(r4, r2, r3)
                    if (r3 != r0) goto L76
                L75:
                    return r0
                L76:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: mc.O.f.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f65298b = context;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f65298b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f65297a;
            if (i10 == 0) {
                r.b(obj);
                this.f65297a = 1;
                if (S.b(800L, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            O.f65263a.getClass();
            C1699g.c(O.f65268f, null, null, new a(this.f65298b, null), 3);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.WidgetHelper$resetWidgetCaches$1", f = "WidgetHelper.kt", l = {317, 319}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f65301a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Iterator f65302b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Iterator f65303c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f65304d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ List<Class<? extends AbstractC2753f0>> f65305e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Context f65306f;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.widget.WidgetHelper$resetWidgetCaches$1$1$1$1", f = "WidgetHelper.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p<O2.a, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f65307a;

            public a() {
                throw null;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(2, continuation);
                aVar.f65307a = obj;
                return aVar;
            }

            @Override // p308oi.p
            public final Object invoke(O2.a aVar, Continuation<? super Unit> continuation) {
                return ((a) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                r.b(obj);
                O2.a aVar2 = (O2.a) this.f65307a;
                aVar2.f();
                aVar2.f14414a.clear();
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(List<? extends Class<? extends AbstractC2753f0>> list, Context context, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f65305e = list;
            this.f65306f = context;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f65305e, this.f65306f, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x003e  */
        /* JADX WARN: Code duplicated, block: B:16:0x0058  */
        /* JADX WARN: Code duplicated, block: B:19:0x0069  */
        /* JADX WARN: Code duplicated, block: B:26:0x0082 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:28:? A[LOOP:0: B:17:0x0063->B:28:?, LOOP_END, SYNTHETIC] */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f65304d
                r2 = 0
                r3 = 1
                r4 = 2
                if (r1 == 0) goto L29
                if (r1 == r3) goto L21
                if (r1 != r4) goto L19
                java.util.Iterator r1 = r9.f65303c
                java.util.Iterator r5 = r9.f65302b
                android.content.Context r6 = r9.f65301a
                p020ai.r.b(r10)
                r10 = r5
                r5 = r6
                goto L63
            L19:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L21:
                java.util.Iterator r1 = r9.f65302b
                android.content.Context r5 = r9.f65301a
                p020ai.r.b(r10)
                goto L58
            L29:
                p020ai.r.b(r10)
                java.util.List<java.lang.Class<? extends Z2.f0>> r10 = r9.f65305e
                java.lang.Iterable r10 = (java.lang.Iterable) r10
                java.util.Iterator r10 = r10.iterator()
                android.content.Context r1 = r9.f65306f
                r5 = r1
            L37:
                r1 = r10
                boolean r10 = r1.hasNext()
                if (r10 == 0) goto L83
                java.lang.Object r10 = r1.next()
                java.lang.Class r10 = (java.lang.Class) r10
                Z2.j0 r6 = new Z2.j0
                r6.<init>(r5)
                r9.f65301a = r5
                r9.f65302b = r1
                r9.f65303c = r2
                r9.f65304d = r3
                java.io.Serializable r10 = r6.d(r10, r9)
                if (r10 != r0) goto L58
                goto L82
            L58:
                java.util.List r10 = (java.util.List) r10
                java.lang.Iterable r10 = (java.lang.Iterable) r10
                java.util.Iterator r10 = r10.iterator()
                r8 = r1
                r1 = r10
                r10 = r8
            L63:
                boolean r6 = r1.hasNext()
                if (r6 == 0) goto L37
                java.lang.Object r6 = r1.next()
                X2.r r6 = (X2.r) r6
                mc.O$g$a r7 = new mc.O$g$a
                r7.<init>(r4, r2)
                r9.f65301a = r5
                r9.f65302b = r10
                r9.f65303c = r1
                r9.f65304d = r4
                java.lang.Object r6 = p287ni.a.l(r5, r6, r7, r9)
                if (r6 != r0) goto L63
            L82:
                return r0
            L83:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: mc.O.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            O o10 = O.f65263a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            O o10 = O.f65263a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            O o10 = O.f65263a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.WidgetHelper$withBrowser$1", f = "WidgetHelper.kt", l = {}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f65308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<C1483x, Unit> f65309b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements p182ia.a.InterfaceC0705a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f65310a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p308oi.l<C1483x, Unit> f65311b;

            /* JADX INFO: renamed from: mc.O$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.widget.WidgetHelper$withBrowser$1$1$onBrowserConnected$1", f = "WidgetHelper.kt", l = {}, m = "invokeSuspend")
            public static final class C0773a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ p308oi.l<C1483x, Unit> f65312a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1483x f65313b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f65314c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0773a(p308oi.l<? super C1483x, Unit> lVar, C1483x c1483x, String str, Continuation<? super C0773a> continuation) {
                    super(2, continuation);
                    this.f65312a = lVar;
                    this.f65313b = c1483x;
                    this.f65314c = str;
                }

                @Override // p150gi.a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0773a(this.f65312a, this.f65313b, this.f65314c, continuation);
                }

                @Override // p308oi.p
                public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                    return ((C0773a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    r.b(obj);
                    try {
                        this.f65312a.invoke(this.f65313b);
                    } catch (RemoteException unused) {
                        O o10 = O.f65263a;
                    }
                    return Unit.f62964a;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(String str, p308oi.l<? super C1483x, Unit> lVar) {
                this.f65310a = str;
                this.f65311b = lVar;
            }

            @Override // p182ia.a.InterfaceC0705a
            public final void onBrowserConnected(C1483x mediaBrowser) {
                l.g(mediaBrowser, "mediaBrowser");
                C1699g.c(O.f65281t, null, null, new C0773a(this.f65311b, mediaBrowser, this.f65310a, null), 3);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(String str, p308oi.l<? super C1483x, Unit> lVar, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f65308a = str;
            this.f65309b = lVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.f65308a, this.f65309b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            p182ia.a.f59741a.getClass();
            C1483x c1483x = p182ia.a.f59746f;
            if (c1483x != null) {
                O o10 = O.f65263a;
                try {
                    this.f65309b.invoke(c1483x);
                    Unit unit = Unit.f62964a;
                } catch (RemoteException e10) {
                    K.c(Log.e(O.f65264b, this.f65308a.concat(": "), e10));
                }
            } else {
                O o11 = O.f65263a;
                p182ia.a.c(new a(this.f65308a, this.f65309b));
            }
            return Unit.f62964a;
        }
    }

    static {
        L0 l0C = Gj.p.c();
        Xj.c cVar = Y.f13596a;
        Oj.e eVar = q.f22955a;
        f65266d = H.a(ei.e.a.C0675a.c(l0C, eVar.z0()));
        f65267e = 40;
        new LinkedHashMap();
        p108ei.e eVarPlus = Y.f13596a.plus(Gj.p.c());
        D.a aVar = D.a.f13561a;
        C2505d c2505dA = H.a(eVarPlus.plus(new h(aVar)));
        f65268f = c2505dA;
        f65271i = H.a(ei.e.a.C0675a.c(Gj.p.c(), eVar.z0()));
        z0.a(-12303292);
        y0 y0VarA = z0.a(new d("", "", "", "", null, false, false, null, false, false, 0, 32752));
        f65272j = y0VarA;
        f65273k = Q0.f(y0VarA);
        Boolean bool = Boolean.FALSE;
        y0 y0VarA2 = z0.a(bool);
        l = y0VarA2;
        f65274m = Q0.f(y0VarA2);
        y0 y0VarA3 = z0.a(bool);
        f65275n = y0VarA3;
        f65276o = Q0.f(y0VarA3);
        C1699g.c(c2505dA, null, null, new a(2, null), 3);
        f65279r = new e();
        L0 l0C2 = Gj.p.c();
        Xj.b.f26480b.getClass();
        boolean z10 = true;
        f65280s = H.a(ei.e.a.C0675a.c(l0C2, Xj.j.f26494b.v0(1, "WidgetHelper")).plus(new i(aVar)));
        f65281t = H.a(ei.e.a.C0675a.c(Gj.p.c(), eVar).plus(new j(aVar)));
        Handler handler = new Handler(Looper.getMainLooper());
        f65277p = handler;
        String MANUFACTURER = Build.MANUFACTURER;
        l.f(MANUFACTURER, "MANUFACTURER");
        String lowerCase = MANUFACTURER.toLowerCase(Locale.ROOT);
        l.f(lowerCase, "toLowerCase(...)");
        if (Build.VERSION.SDK_INT < 31 || (!lowerCase.equals("samsung") && !lowerCase.equals("google"))) {
            z10 = false;
        }
        h1.d(z10);
        p182ia.a.a(new b());
        handler.post(new M());
    }

    public static final void a(O o10, C1483x c1483x, Parcelable parcelable) {
        o10.getClass();
        try {
            Bundle bundle = new Bundle();
            bundle.putParcelable(MediaSessionConstants.ACTION_ARGUMENT_PROVIDER, parcelable);
            bundle.putInt(MediaSessionConstants.ACTION_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, 5);
            bundle.putBoolean(MediaSessionConstants.ACTION_ARGUMENT_FORCE_PLAY_LOCALLY, false);
            bundle.putInt(MediaSessionConstants.ACTION_ARGUMENT_START_PLAYBACK_POSITION, 0);
            l.d(c1483x.q0(new r4(MediaSessionConstants.ACTION_PLAY_PROVIDER, bundle), bundle));
        } catch (RemoteException unused) {
        }
    }

    public static SpannableString b(String str) {
        if (str == null || A.Q(str)) {
            return null;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        AppleMusicApplication.a.a();
        int color = AppleMusicApplication.a.a().getColor(R.color.white_alpha_50);
        String strQ = (String) ((x0) p202ja.L0.f60522q.getValue()).getValue();
        if (strQ.length() == 0) {
            strQ = C4153i.q();
        }
        SpannableString spannableString = new SpannableString(str.concat(strQ));
        spannableString.setSpan(new ForegroundColorSpan(color), str.length(), spannableString.length(), 33);
        return spannableString;
    }

    public static ArrayList c(Context context, float f10, boolean z10) {
        ArrayList arrayListV = o.v(new p238l6.b(f10, f10, f10, f10));
        if (z10) {
            arrayListV.add(new T7.d(f10, f1.b(p302oc.b.f67306B, context), context.getColor(R.color.appwidget_image_outline_color)));
        }
        return arrayListV;
    }

    public static int[] d(Context context, Class className) {
        l.g(className, "className");
        ComponentName componentName = new ComponentName(context, (Class<?>) className);
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        if (appWidgetManager != null) {
            return appWidgetManager.getAppWidgetIds(componentName);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:39:0x0075  */
    public static Intent e(MediaEntity mediaEntity, String str) {
        String strC;
        String imageUrl;
        String title;
        Long persistentId;
        String id2;
        String str2;
        String url;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        if (mediaEntity != null) {
            Long persistentId2 = mediaEntity.getPersistentId();
            boolean z10 = false;
            if (persistentId2 != null && persistentId2.longValue() != 0) {
                z10 = true;
            }
            if (mediaEntity instanceof Playlist) {
                id2 = mediaEntity.getId();
                str2 = "apple-musics://music.apple.com/library/playlist/";
            } else {
                if (mediaEntity instanceof Album) {
                    strC = A.b.e("apple-musics://music.apple.com/library/album/", mediaEntity.getId());
                } else if (mediaEntity instanceof Artist) {
                    id2 = mediaEntity.getId();
                    str2 = "apple-musics://music.apple.com/library/artist/";
                } else if (mediaEntity instanceof Song) {
                    String id3 = mediaEntity.getId();
                    if (str != null) {
                        strC = F9.j.c("apple-musics://music.apple.com/library/album/", str, id3 != null ? "?i=".concat(id3) : "");
                    } else {
                        strC = null;
                    }
                } else {
                    strC = null;
                }
                if ((z10 || strC == null) && (url = mediaEntity.getUrl()) != null) {
                    if (A.Q(url)) {
                        url = null;
                    }
                    if (url != null) {
                        strC = url;
                    }
                }
            }
            strC = A.b.e(str2, id2);
            if (z10) {
                if (A.Q(url)) {
                    url = null;
                }
                if (url != null) {
                    strC = url;
                }
            } else {
                if (A.Q(url)) {
                    url = null;
                }
                if (url != null) {
                    strC = url;
                }
            }
        } else {
            strC = null;
        }
        if (strC == null) {
            Intent intent = new Intent(contextA, (Class<?>) MainActivity.class);
            intent.setPackage(contextA.getPackageName());
            intent.addFlags(872415232);
            return intent;
        }
        Uri uriBuild = Uri.parse(strC).buildUpon().appendQueryParameter("incomingRefApp", "com.apple.android.music.MusicWidgets").scheme("apple-musics").build();
        Objects.toString(uriBuild);
        Intent intent2 = new Intent("android.intent.action.VIEW", uriBuild);
        intent2.setPackage(contextA.getPackageName());
        intent2.addFlags(872415232);
        if (mediaEntity != null && (persistentId = mediaEntity.getPersistentId()) != null) {
            Long l10 = persistentId.longValue() != 0 ? persistentId : null;
            if (l10 != null) {
                intent2.putExtra("medialibrary_pid", l10.longValue());
            }
        }
        if (mediaEntity != null && (title = mediaEntity.getTitle()) != null) {
            intent2.putExtra("titleOfPage", title);
        }
        if (mediaEntity != null && (imageUrl = mediaEntity.getImageUrl()) != null) {
            intent2.putExtra("artwork_url", imageUrl);
        }
        return intent2;
    }

    public static /* synthetic */ Intent f(O o10, MediaEntity mediaEntity, int i10) {
        if ((i10 & 1) != 0) {
            mediaEntity = null;
        }
        o10.getClass();
        return e(mediaEntity, null);
    }

    public static Intent g(Context context) {
        l.g(context, "context");
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.putExtra("com.apple.android.music.intent.showfullplayer", true);
        }
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(872415232);
        }
        return launchIntentForPackage == null ? new Intent(context, (Class<?>) MainActivity.class) : launchIntentForPackage;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a7, code lost:
    
        if (r3.intValue() != r7) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static mc.O.c h(p509z3.C7059w r7) {
        /*
            if (r7 == 0) goto Laf
            z3.y r0 = r7.f86992d
            java.lang.Long r0 = r0.f87176h
            if (r0 == 0) goto Ld
            long r0 = r0.longValue()
            goto Lf
        Ld:
            r0 = -1
        Lf:
            z3.y r2 = r7.f86992d
            android.os.Bundle r2 = r2.f87167J
            r3 = 0
            if (r2 == 0) goto L21
            java.lang.String r4 = "com.apple.android.music.playback.metadata.MEDIA_ITEM_TYPE"
            int r2 = r2.getInt(r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L22
        L21:
            r2 = r3
        L22:
            z3.y r4 = r7.f86992d
            android.os.Bundle r4 = r4.f87167J
            if (r4 == 0) goto L33
            java.lang.String r5 = "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_TYPE"
            int r4 = r4.getInt(r5)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L34
        L33:
            r4 = r3
        L34:
            J4.x r5 = p182ia.a.f59746f
            if (r5 == 0) goto L45
            android.os.Bundle r5 = r5.g()
            if (r5 == 0) goto L45
            java.lang.String r6 = "com.apple.android.music.playback.playbackstate.EXTRA_LIVE_STREAM"
            boolean r5 = r5.getBoolean(r6)
            goto L46
        L45:
            r5 = 0
        L46:
            z3.y r7 = r7.f86992d
            android.os.Bundle r7 = r7.f87167J
            if (r7 == 0) goto L56
            java.lang.String r3 = "com.apple.android.music.playback.metadata.METADATA_KEY_STREAM_TYPE"
            int r7 = r7.getInt(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
        L56:
            if (r5 == 0) goto L61
            r5 = 0
            int r7 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r7 >= 0) goto L61
            mc.O$c r7 = mc.O.c.LIVE
            return r7
        L61:
            r7 = 300000(0x493e0, float:4.2039E-40)
            long r5 = (long) r7
            int r7 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r7 <= 0) goto Lac
            if (r2 != 0) goto L6c
            goto L73
        L6c:
            int r7 = r2.intValue()
            r0 = 6
            if (r7 == r0) goto La9
        L73:
            if (r2 != 0) goto L76
            goto L7d
        L76:
            int r7 = r2.intValue()
            r0 = 5
            if (r7 == r0) goto La9
        L7d:
            r7 = 3
            if (r2 != 0) goto L81
            goto L87
        L81:
            int r0 = r2.intValue()
            if (r0 == r7) goto La9
        L87:
            if (r2 != 0) goto L8a
            goto L91
        L8a:
            int r0 = r2.intValue()
            r1 = 4
            if (r0 == r1) goto La9
        L91:
            if (r4 != 0) goto L94
            goto Lac
        L94:
            int r0 = r4.intValue()
            if (r0 != r7) goto Lac
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r7 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.Other
            int r7 = r7.ordinal()
            if (r3 != 0) goto La3
            goto La9
        La3:
            int r0 = r3.intValue()
            if (r0 == r7) goto Lac
        La9:
            mc.O$c r7 = mc.O.c.SEEKABLE
            return r7
        Lac:
            mc.O$c r7 = mc.O.c.DEFAULT
            return r7
        Laf:
            mc.O$c r7 = mc.O.c.DEFAULT
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p263mc.O.h(z3.w):mc.O$c");
    }

    public static void i(String tag, Throwable throwable) {
        l.g(tag, "tag");
        l.g(throwable, "throwable");
        FirebaseCrashlytics.getInstance().recordException(throwable);
        String message = throwable.getMessage();
        if (message == null || A.Q(message) || !A.F(message, "bitmap", true)) {
            return;
        }
        h1.d(false);
    }

    public static void j() {
        q("handlePlayPause", new V0(7));
    }

    public static void k(O o10, MediaEntity entity, int i10, boolean z10, int i11) {
        int i12 = (i11 & 2) != 0 ? 0 : i10;
        boolean z11 = (i11 & 4) != 0 ? false : z10;
        o10.getClass();
        l.g(entity, "entity");
        entity.getTitle();
        entity.getCloudId();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        p144gc.d.d().getClass();
        if (p144gc.d.f(contextA)) {
            Qb.a.f15781a.getClass();
            if (Qb.a.h()) {
                C1699g.c(f65280s, null, null, new Q(entity, z11, contextA, i12, null), 3);
            }
        }
    }

    public static void l() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        J0 j10 = f65270h;
        if (j10 != null) {
            j10.a(null);
        }
        f65270h = C1699g.c(f65271i, null, null, new f(contextA, null), 3);
    }

    public static Object n(O o10, Context context, float f10, String str, float f11, p150gi.i iVar, int i10) {
        if ((i10 & 8) != 0) {
            f11 = 0;
        }
        return o10.m(context, f10, str, f11, false, iVar);
    }

    public static void p(Context context) {
        l.g(context, "context");
        C1699g.c(f65280s, null, null, new g(o.t(p341qc.c.class, C6297e.class, p439vc.g.class, p281nc.d.class, p362rc.d.class, p401tc.d.class), context, null), 3);
    }

    public static void q(String str, p308oi.l lVar) {
        C1699g.c(f65281t, null, null, new k(str, lVar, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(Context context, float f10, String str, float f11, boolean z10, p150gi.c cVar) {
        T t9;
        kotlin.jvm.internal.F f12;
        if (cVar instanceof T) {
            t9 = (T) cVar;
            int i10 = t9.f65334d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                t9.f65334d = i10 - Integer.MIN_VALUE;
            } else {
                t9 = new T(this, cVar);
            }
        } else {
            t9 = new T(this, cVar);
        }
        Object objB = t9.f65332b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = t9.f65334d;
        if (i11 == 0) {
            r.b(objB);
            O1.f fVar = new O1.f(f10);
            O1.f fVar2 = new O1.f(p302oc.b.f67305A);
            if (fVar.compareTo(fVar2) < 0) {
                fVar = fVar2;
            }
            float fB = f1.b(fVar.f14397a, context);
            float fB2 = f1.b(f11, context);
            kotlin.jvm.internal.F f13 = new kotlin.jvm.internal.F();
            i6.g.a aVar2 = new i6.g.a(context);
            aVar2.f59616c = str;
            aVar2.f59620g = p276n6.b.a(c(context, fB2, z10));
            int i12 = (int) fB;
            aVar2.e(i12, i12);
            aVar2.f59617d = new U(f13);
            aVar2.c();
            p178i6.g gVarA = aVar2.a();
            X5.g gVarA2 = com.apple.android.music.common.coil.f.a();
            t9.f65331a = f13;
            t9.f65334d = 1;
            objB = gVarA2.b(gVarA, t9);
            if (objB == aVar) {
                return aVar;
            }
            f12 = f13;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f12 = t9.f65331a;
            r.b(objB);
        }
        p178i6.h hVar = (p178i6.h) objB;
        if (hVar instanceof p178i6.e) {
            Throwable th2 = ((p178i6.e) hVar).f59582c;
        }
        return f12.f62969a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(Context context, float f10, int i10, float f11, boolean z10, p150gi.c cVar) {
        V v9;
        kotlin.jvm.internal.F f12;
        if (cVar instanceof V) {
            v9 = (V) cVar;
            int i11 = v9.f65339d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                v9.f65339d = i11 - Integer.MIN_VALUE;
            } else {
                v9 = new V(this, cVar);
            }
        } else {
            v9 = new V(this, cVar);
        }
        Object objB = v9.f65337b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = v9.f65339d;
        if (i12 == 0) {
            r.b(objB);
            O1.f fVar = new O1.f(f10);
            O1.f fVar2 = new O1.f(p302oc.b.f67305A);
            if (fVar.compareTo(fVar2) < 0) {
                fVar = fVar2;
            }
            float fB = f1.b(fVar.f14397a, context);
            float fB2 = f1.b(f11, context);
            kotlin.jvm.internal.F f13 = new kotlin.jvm.internal.F();
            i6.g.a aVar2 = new i6.g.a(context);
            aVar2.f59616c = new Integer(i10);
            aVar2.f59620g = p276n6.b.a(c(context, fB2, z10));
            int i13 = (int) fB;
            aVar2.e(i13, i13);
            aVar2.f59617d = new W(f13);
            aVar2.c();
            p178i6.g gVarA = aVar2.a();
            X5.g gVarA2 = com.apple.android.music.common.coil.f.a();
            v9.f65336a = f13;
            v9.f65339d = 1;
            objB = gVarA2.b(gVarA, v9);
            if (objB == aVar) {
                return aVar;
            }
            f12 = f13;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f12 = v9.f65336a;
            r.b(objB);
        }
        p178i6.h hVar = (p178i6.h) objB;
        if (hVar instanceof p178i6.e) {
            Throwable th2 = ((p178i6.e) hVar).f59582c;
        }
        return f12.f62969a;
    }
}
