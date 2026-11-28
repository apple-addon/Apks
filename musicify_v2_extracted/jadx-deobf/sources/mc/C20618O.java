package mc;

import ai.C8541r;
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
import bi.C10076o;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.coil.C11828f;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.Artist;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.model.PlayerRadioMediaItem;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.widget.AppleMusicWidget;
import com.apple.android.music.widget.ChartsWidgetProvider;
import com.apple.android.music.widget.PinsWidgetReceiver;
import com.apple.android.music.widget.RadioWidgetReceiver;
import com.apple.android.music.widget.RecentlyPlayedWidgetProvider;
import com.apple.android.music.widget.RecommendationsWidgetProvider;
import com.google.android.exoplayer2.C16311C;
import com.google.android.gms.internal.measurement.C17167h0;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import nc.C20785d;
import p000A.C0001b;
import p118F9.C1364j;
import p138G8.C1592m;
import p149Gj.C1708A;
import p149Gj.C1725p;
import p170I.C2083V0;
import p170I.C2084W;
import p195J3.C2446B;
import p196J4.C2775r4;
import p196J4.C2806x;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4060K;
import p292Nj.C4063L0;
import p292Nj.C4075S;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p295O1.C4292f;
import p296O2.C4306a;
import p313Oj.AbstractC4538e;
import p347Qb.C4777a;
import p355Qj.C4875l0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4899x0;
import p405T7.C6365d;
import p436Uj.C6877d;
import p436Uj.C6890q;
import p483X5.InterfaceC7668g;
import p496Xj.C7858c;
import p496Xj.C7865j;
import p496Xj.ExecutorC7857b;
import p520Z2.AbstractC8116f0;
import p520Z2.C8125i0;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p658gc.C18715d;
import p679hi.InterfaceC18961a;
import p688i6.AbstractC19103h;
import p688i6.C19100e;
import p688i6.C19102g;
import p692ia.C19132a;
import p712ja.C19388L0;
import p712ja.C19439h1;
import p746l6.C20129b;
import p775n6.C20753b;
import p797oc.C21181b;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p831qc.C22779c;
import p853rc.C22946d;
import p897uc.C23458e;
import p987z3.C25738q;
import p987z3.C25744w;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;
import tc.C23318d;
import vc.C23728g;

/* JADX INFO: renamed from: mc.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20618O {

    /* JADX INFO: renamed from: a */
    public static final C20618O f66915a = new C20618O();

    /* JADX INFO: renamed from: b */
    public static final String f66916b = C20618O.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    public static C4059J0 f66917c;

    /* JADX INFO: renamed from: d */
    public static final C6877d f66918d;

    /* JADX INFO: renamed from: e */
    public static final int f66919e;

    /* JADX INFO: renamed from: f */
    public static final C6877d f66920f;

    /* JADX INFO: renamed from: g */
    public static C4059J0 f66921g;

    /* JADX INFO: renamed from: h */
    public static C4059J0 f66922h;

    /* JADX INFO: renamed from: i */
    public static final C6877d f66923i;

    /* JADX INFO: renamed from: j */
    public static final C4901y0 f66924j;

    /* JADX INFO: renamed from: k */
    public static final C4875l0 f66925k;

    /* JADX INFO: renamed from: l */
    public static final C4901y0 f66926l;

    /* JADX INFO: renamed from: m */
    public static final C4875l0 f66927m;

    /* JADX INFO: renamed from: n */
    public static final C4901y0 f66928n;

    /* JADX INFO: renamed from: o */
    public static final C4875l0 f66929o;

    /* JADX INFO: renamed from: p */
    public static final Handler f66930p;

    /* JADX INFO: renamed from: q */
    public static C25744w f66931q;

    /* JADX INFO: renamed from: r */
    public static final e f66932r;

    /* JADX INFO: renamed from: s */
    public static final C6877d f66933s;

    /* JADX INFO: renamed from: t */
    public static final C6877d f66934t;

    /* JADX INFO: renamed from: mc.O$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.WidgetHelper$1", m24904f = "WidgetHelper.kt", m24905l = {C13449BR.hometown}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f66935a;

        /* JADX INFO: renamed from: mc.O$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26252a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public static final C26252a<T> f66936a = new C26252a<>();

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                Boolean bool = (Boolean) obj;
                bool.getClass();
                C4901y0 c4901y0 = C20618O.f66928n;
                c4901y0.getClass();
                c4901y0.m7131j(null, bool);
                return Unit.f64582a;
            }
        }

        public a() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f66935a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4864g interfaceC4864gM25678c = C19439h1.m25787c().m25678c(C19439h1.f62410b, Boolean.FALSE);
                InterfaceC4866h interfaceC4866h = C26252a.f66936a;
                this.f66935a = 1;
                if (interfaceC4864gM25678c.collect(interfaceC4866h, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: mc.O$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements C19132a.a {
        @Override // p692ia.C19132a.a
        public final void onBrowserConnected(C2806x mediaBrowser) {
            C19981l.m26525g(mediaBrowser, "mediaBrowser");
            C20618O c20618o = C20618O.f66915a;
            mediaBrowser.mo4094Y(C20618O.f66932r);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: mc.O$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(cVarArr);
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

    /* JADX INFO: renamed from: mc.O$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final String f66937a;

        /* JADX INFO: renamed from: b */
        public final String f66938b;

        /* JADX INFO: renamed from: c */
        public final String f66939c;

        /* JADX INFO: renamed from: d */
        public final String f66940d;

        /* JADX INFO: renamed from: e */
        public final String f66941e;

        /* JADX INFO: renamed from: f */
        public int f66942f;

        /* JADX INFO: renamed from: g */
        public Bitmap f66943g;

        /* JADX INFO: renamed from: h */
        public Bitmap f66944h;

        /* JADX INFO: renamed from: i */
        public final boolean f66945i;

        /* JADX INFO: renamed from: j */
        public final boolean f66946j;

        /* JADX INFO: renamed from: k */
        public final c f66947k;

        /* JADX INFO: renamed from: l */
        public final boolean f66948l;

        /* JADX INFO: renamed from: m */
        public final boolean f66949m;

        /* JADX INFO: renamed from: n */
        public final int f66950n;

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
            return C19981l.m26521c(this.f66937a, dVar.f66937a) && C19981l.m26521c(this.f66938b, dVar.f66938b) && C19981l.m26521c(this.f66939c, dVar.f66939c) && C19981l.m26521c(this.f66940d, dVar.f66940d) && C19981l.m26521c(this.f66941e, dVar.f66941e) && this.f66942f == dVar.f66942f && C19981l.m26521c(this.f66943g, dVar.f66943g) && C19981l.m26521c(this.f66944h, dVar.f66944h) && this.f66945i == dVar.f66945i && this.f66946j == dVar.f66946j && this.f66947k == dVar.f66947k && this.f66948l == dVar.f66948l && this.f66949m == dVar.f66949m && this.f66950n == dVar.f66950n;
        }

        public final int hashCode() {
            int iHashCode = this.f66937a.hashCode() * 31;
            String str = this.f66938b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f66939c;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f66940d;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f66941e;
            int iM3470a = C2084W.m3470a(this.f66942f, (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 961, 31);
            Bitmap bitmap = this.f66943g;
            int iHashCode5 = (iM3470a + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
            Bitmap bitmap2 = this.f66944h;
            return Integer.hashCode(this.f66950n) + C1364j.m2296b(C1364j.m2296b((this.f66947k.hashCode() + C1364j.m2296b(C1364j.m2296b((iHashCode5 + (bitmap2 != null ? bitmap2.hashCode() : 0)) * 31, 31, this.f66945i), 31, this.f66946j)) * 31, 31, this.f66948l), 31, this.f66949m);
        }

        public final String toString() {
            int i10 = this.f66942f;
            Bitmap bitmap = this.f66943g;
            Bitmap bitmap2 = this.f66944h;
            StringBuilder sb2 = new StringBuilder("GlancePlaybackInfo(title=");
            sb2.append(this.f66937a);
            sb2.append(", subtitle=");
            sb2.append(this.f66938b);
            sb2.append(", containerId=");
            sb2.append(this.f66939c);
            sb2.append(", mediaId=");
            sb2.append(this.f66940d);
            sb2.append(", artworkUri=");
            C2446B.m3850e(sb2, this.f66941e, ", albumArtwork=null, colorSample=", i10, ", backgroundSample=");
            sb2.append(bitmap);
            sb2.append(", vibrantBackground=");
            sb2.append(bitmap2);
            sb2.append(", isPlaying=");
            sb2.append(this.f66945i);
            sb2.append(", isExplicit=");
            sb2.append(this.f66946j);
            sb2.append(", controlSet=");
            sb2.append(this.f66947k);
            sb2.append(", hasNext=");
            sb2.append(this.f66948l);
            sb2.append(", hasPrev=");
            sb2.append(this.f66949m);
            sb2.append(", queueSize=");
            return C1592m.m2677b(this.f66950n, ")", sb2);
        }

        public d(String str, String str2, String str3, String str4, String str5, boolean z10, boolean z11, c controlSet, boolean z12, boolean z13, int i10, int i11) {
            str = (i11 & 1) != 0 ? "" : str;
            str2 = (i11 & 2) != 0 ? null : str2;
            str3 = (i11 & 4) != 0 ? null : str3;
            str4 = (i11 & 8) != 0 ? null : str4;
            str5 = (i11 & 16) != 0 ? null : str5;
            z10 = (i11 & 512) != 0 ? false : z10;
            z11 = (i11 & 1024) != 0 ? false : z11;
            controlSet = (i11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? c.DEFAULT : controlSet;
            z12 = (i11 & 4096) != 0 ? false : z12;
            z13 = (i11 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? false : z13;
            i10 = (i11 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? 0 : i10;
            C19981l.m26525g(controlSet, "controlSet");
            this.f66937a = str;
            this.f66938b = str2;
            this.f66939c = str3;
            this.f66940d = str4;
            this.f66941e = str5;
            this.f66942f = -12303292;
            this.f66943g = null;
            this.f66944h = null;
            this.f66945i = z10;
            this.f66946j = z11;
            this.f66947k = controlSet;
            this.f66948l = z12;
            this.f66949m = z13;
            this.f66950n = i10;
        }
    }

    /* JADX INFO: renamed from: mc.O$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC25705F.c {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p987z3.InterfaceC25705F.c
        public final void onEvents(InterfaceC25705F player, InterfaceC25705F.b bVar) {
            Uri uri;
            CharSequence charSequence;
            SpannableString spannableStringM27173b;
            String string;
            CharSequence charSequence2;
            String string2;
            C19981l.m26525g(player, "player");
            C25738q c25738q = bVar.f88380a;
            int size = c25738q.f88763a.size();
            String str = "";
            String str2 = "";
            for (int i10 = 0; i10 < size; i10++) {
                str2 = str2 + c25738q.m32149b(i10) + ", ";
            }
            C20618O c20618o = C20618O.f66915a;
            c25738q.f88763a.size();
            if (c25738q.m32148a(5, 4, 1, 14, 0)) {
                C20618O.f66915a.getClass();
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                for (Class cls : C10076o.m14390t(AppleMusicWidget.class, RecentlyPlayedWidgetProvider.class, ChartsWidgetProvider.class, RecommendationsWidgetProvider.class, PinsWidgetReceiver.class, RadioWidgetReceiver.class)) {
                    C20618O.f66915a.getClass();
                    int[] iArrM27175d = C20618O.m27175d(contextM15193a, cls);
                    if (C19981l.m26521c(iArrM27175d != null ? Boolean.valueOf(!(iArrM27175d.length == 0)) : null, Boolean.TRUE)) {
                        C25746y c25746yMo4113i0 = player.mo4113i0();
                        Bundle bundle = c25746yMo4113i0 != null ? c25746yMo4113i0.f89108J : null;
                        C25744w c25744wMo4100c = player.mo4100c();
                        if (c25746yMo4113i0 != null && (charSequence2 = c25746yMo4113i0.f89110a) != null && (string2 = charSequence2.toString()) != null) {
                            str = string2;
                        }
                        boolean z10 = bundle != null ? bundle.getBoolean(MediaSessionConstants.METADATA_KEY_IS_EXPLICIT) : false;
                        String str3 = (!z10 || (spannableStringM27173b = C20618O.m27173b(str)) == null || (string = spannableStringM27173b.toString()) == null) ? str : string;
                        String string3 = (c25746yMo4113i0 == null || (charSequence = c25746yMo4113i0.f89111b) == null) ? null : charSequence.toString();
                        String str4 = c25744wMo4100c != null ? c25744wMo4100c.f88925a : null;
                        String string4 = bundle != null ? bundle.getString(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_ID) : null;
                        String string5 = (c25746yMo4113i0 == null || (uri = c25746yMo4113i0.f89123n) == null) ? null : uri.toString();
                        int playbackState = player.getPlaybackState();
                        d dVar = new d(str3, string3, string4, str4, string5, player.getPlayWhenReady() && (playbackState == 2 || playbackState == 3), z10, C20618O.m27179h(c25744wMo4100c), player.mo4071B(), player.mo4110h(6), player.mo4106f(), 480);
                        String str5 = dVar.f66937a;
                        d dVar2 = (d) C20618O.f66925k.f16334a.getValue();
                        boolean zM26521c = C19981l.m26521c(dVar2.f66940d, dVar.f66940d);
                        boolean z11 = (C19981l.m26521c(dVar2.f66937a, str5) || C1708A.m2860Q(str5)) ? false : true;
                        boolean zM26521c2 = C19981l.m26521c(dVar2.f66941e, dVar.f66941e);
                        boolean z12 = dVar2.f66945i != dVar.f66945i;
                        boolean z13 = dVar2.f66950n != dVar.f66950n;
                        AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                        Context contextM15193a2 = AppleMusicApplication.C10541a.m15193a();
                        if (!zM26521c || z11 || !zM26521c2 || z12 || z13) {
                            C20618O.f66931q = c25744wMo4100c;
                            C4059J0 c4059j0 = C20618O.f66921g;
                            if (c4059j0 != null) {
                                c4059j0.mo6132a(null);
                            }
                            C20618O.f66921g = C4101g.m6221c(C20618O.f66920f, null, null, new C20621S(dVar, contextM15193a2, null), 3);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: mc.O$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.WidgetHelper$refreshWidgetUI$1", m24904f = "WidgetHelper.kt", m24905l = {353}, m24906m = "invokeSuspend")
    public static final class f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f66951a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f66952b;

        /* JADX INFO: renamed from: mc.O$f$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.widget.WidgetHelper$refreshWidgetUI$1$1", m24904f = "WidgetHelper.kt", m24905l = {C13449BR.recyclerViewPool, C13449BR.releaseDate, C13449BR.removeThreeDotsIcon, C13449BR.repeatActionAllowed, C13449BR.retryClickListener, C13449BR.reverseFollowState}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f66953a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Context f66954b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f66954b = context;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f66954b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Code duplicated, block: B:18:0x0046  */
            /* JADX WARN: Code duplicated, block: B:21:0x0052  */
            /* JADX WARN: Code duplicated, block: B:24:0x005e  */
            /* JADX WARN: Code duplicated, block: B:27:0x006a  */
            /* JADX WARN: Code restructure failed: missing block: B:28:0x0073, code lost:
            
                if (p520Z2.C8125i0.m10647b(r4, r2, r3) == r0) goto L29;
             */
            @Override // gi.AbstractC18773a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                C22779c c22779c;
                C23318d c23318d;
                C23458e c23458e;
                C23728g c23728g;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f66953a;
                Context context = this.f66954b;
                switch (i10) {
                    case 0:
                        C8541r.m11034b(obj);
                        C20618O c20618o = C20618O.f66915a;
                        C20785d c20785d = C20785d.f67473c;
                        this.f66953a = 1;
                        if (C8125i0.m10647b(c20785d, context, this) != enumC18475a) {
                            c22779c = C22779c.f75874c;
                            this.f66953a = 2;
                            if (C8125i0.m10647b(c22779c, context, this) != enumC18475a) {
                                c23318d = C23318d.f77973c;
                                this.f66953a = 3;
                                if (C8125i0.m10647b(c23318d, context, this) != enumC18475a) {
                                    c23458e = C23458e.f78347c;
                                    this.f66953a = 4;
                                    if (C8125i0.m10647b(c23458e, context, this) != enumC18475a) {
                                        c23728g = C23728g.f79380c;
                                        this.f66953a = 5;
                                        if (C8125i0.m10647b(c23728g, context, this) != enumC18475a) {
                                            C22946d c22946d = C22946d.f76633c;
                                            this.f66953a = 6;
                                        }
                                    }
                                }
                            }
                            break;
                        }
                        return enumC18475a;
                    case 1:
                        C8541r.m11034b(obj);
                        c22779c = C22779c.f75874c;
                        this.f66953a = 2;
                        if (C8125i0.m10647b(c22779c, context, this) != enumC18475a) {
                            c23318d = C23318d.f77973c;
                            this.f66953a = 3;
                            if (C8125i0.m10647b(c23318d, context, this) != enumC18475a) {
                                c23458e = C23458e.f78347c;
                                this.f66953a = 4;
                                if (C8125i0.m10647b(c23458e, context, this) != enumC18475a) {
                                    c23728g = C23728g.f79380c;
                                    this.f66953a = 5;
                                    if (C8125i0.m10647b(c23728g, context, this) != enumC18475a) {
                                        C22946d c22946d2 = C22946d.f76633c;
                                        this.f66953a = 6;
                                    }
                                }
                            }
                            break;
                        }
                        return enumC18475a;
                    case 2:
                        C8541r.m11034b(obj);
                        c23318d = C23318d.f77973c;
                        this.f66953a = 3;
                        if (C8125i0.m10647b(c23318d, context, this) != enumC18475a) {
                            c23458e = C23458e.f78347c;
                            this.f66953a = 4;
                            if (C8125i0.m10647b(c23458e, context, this) != enumC18475a) {
                                c23728g = C23728g.f79380c;
                                this.f66953a = 5;
                                if (C8125i0.m10647b(c23728g, context, this) != enumC18475a) {
                                    C22946d c22946d3 = C22946d.f76633c;
                                    this.f66953a = 6;
                                }
                            }
                            break;
                        }
                        return enumC18475a;
                    case 3:
                        C8541r.m11034b(obj);
                        c23458e = C23458e.f78347c;
                        this.f66953a = 4;
                        if (C8125i0.m10647b(c23458e, context, this) != enumC18475a) {
                            c23728g = C23728g.f79380c;
                            this.f66953a = 5;
                            if (C8125i0.m10647b(c23728g, context, this) != enumC18475a) {
                                C22946d c22946d4 = C22946d.f76633c;
                                this.f66953a = 6;
                            }
                            break;
                        }
                        return enumC18475a;
                    case 4:
                        C8541r.m11034b(obj);
                        c23728g = C23728g.f79380c;
                        this.f66953a = 5;
                        if (C8125i0.m10647b(c23728g, context, this) != enumC18475a) {
                            C22946d c22946d5 = C22946d.f76633c;
                            this.f66953a = 6;
                            break;
                        }
                        return enumC18475a;
                    case 5:
                        C8541r.m11034b(obj);
                        C22946d c22946d6 = C22946d.f76633c;
                        this.f66953a = 6;
                        break;
                    case 6:
                        C8541r.m11034b(obj);
                        return Unit.f64582a;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f66952b = context;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f66952b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f66951a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f66951a = 1;
                if (C4075S.m6178b(800L, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C20618O.f66915a.getClass();
            C4101g.m6221c(C20618O.f66920f, null, null, new a(this.f66952b, null), 3);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: mc.O$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.WidgetHelper$resetWidgetCaches$1", m24904f = "WidgetHelper.kt", m24905l = {317, 319}, m24906m = "invokeSuspend")
    public static final class g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public Context f66955a;

        /* JADX INFO: renamed from: b */
        public Iterator f66956b;

        /* JADX INFO: renamed from: c */
        public Iterator f66957c;

        /* JADX INFO: renamed from: d */
        public int f66958d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<Class<? extends AbstractC8116f0>> f66959e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Context f66960f;

        /* JADX INFO: renamed from: mc.O$g$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.widget.WidgetHelper$resetWidgetCaches$1$1$1$1", m24904f = "WidgetHelper.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<C4306a, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ Object f66961a;

            public a() {
                throw null;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(2, continuation);
                aVar.f66961a = obj;
                return aVar;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(C4306a c4306a, Continuation<? super Unit> continuation) {
                return ((a) create(c4306a, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                C4306a c4306a = (C4306a) this.f66961a;
                c4306a.m6535f();
                c4306a.f14597a.clear();
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(List<? extends Class<? extends AbstractC8116f0>> list, Context context, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f66959e = list;
            this.f66960f = context;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f66959e, this.f66960f, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
                int r1 = r9.f66958d
                r2 = 0
                r3 = 1
                r4 = 2
                if (r1 == 0) goto L29
                if (r1 == r3) goto L21
                if (r1 != r4) goto L19
                java.util.Iterator r1 = r9.f66957c
                java.util.Iterator r5 = r9.f66956b
                android.content.Context r6 = r9.f66955a
                ai.C8541r.m11034b(r10)
                r10 = r5
                r5 = r6
                goto L63
            L19:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L21:
                java.util.Iterator r1 = r9.f66956b
                android.content.Context r5 = r9.f66955a
                ai.C8541r.m11034b(r10)
                goto L58
            L29:
                ai.C8541r.m11034b(r10)
                java.util.List<java.lang.Class<? extends Z2.f0>> r10 = r9.f66959e
                java.lang.Iterable r10 = (java.lang.Iterable) r10
                java.util.Iterator r10 = r10.iterator()
                android.content.Context r1 = r9.f66960f
                r5 = r1
            L37:
                r1 = r10
                boolean r10 = r1.hasNext()
                if (r10 == 0) goto L83
                java.lang.Object r10 = r1.next()
                java.lang.Class r10 = (java.lang.Class) r10
                Z2.j0 r6 = new Z2.j0
                r6.<init>(r5)
                r9.f66955a = r5
                r9.f66956b = r1
                r9.f66957c = r2
                r9.f66958d = r3
                java.io.Serializable r10 = r6.m10651d(r10, r9)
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
                X2.r r6 = (p480X2.InterfaceC7615r) r6
                mc.O$g$a r7 = new mc.O$g$a
                r7.<init>(r4, r2)
                r9.f66955a = r5
                r9.f66956b = r10
                r9.f66957c = r1
                r9.f66958d = r4
                java.lang.Object r6 = ni.C20883a.m27455l(r5, r6, r7, r9)
                if (r6 != r0) goto L63
            L82:
                return r0
            L83:
                kotlin.Unit r9 = kotlin.Unit.f64582a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: mc.C20618O.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: mc.O$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C20618O c20618o = C20618O.f66915a;
        }
    }

    /* JADX INFO: renamed from: mc.O$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C20618O c20618o = C20618O.f66915a;
        }
    }

    /* JADX INFO: renamed from: mc.O$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C20618O c20618o = C20618O.f66915a;
        }
    }

    /* JADX INFO: renamed from: mc.O$k */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.WidgetHelper$withBrowser$1", m24904f = "WidgetHelper.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f66962a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21233l<C2806x, Unit> f66963b;

        /* JADX INFO: renamed from: mc.O$k$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements C19132a.a {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ String f66964a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC21233l<C2806x, Unit> f66965b;

            /* JADX INFO: renamed from: mc.O$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.apple.android.music.widget.WidgetHelper$withBrowser$1$1$onBrowserConnected$1", m24904f = "WidgetHelper.kt", m24905l = {}, m24906m = "invokeSuspend")
            public static final class C26253a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC21233l<C2806x, Unit> f66966a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C2806x f66967b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f66968c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C26253a(InterfaceC21233l<? super C2806x, Unit> interfaceC21233l, C2806x c2806x, String str, Continuation<? super C26253a> continuation) {
                    super(2, continuation);
                    this.f66966a = interfaceC21233l;
                    this.f66967b = c2806x;
                    this.f66968c = str;
                }

                @Override // gi.AbstractC18773a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C26253a(this.f66966a, this.f66967b, this.f66968c, continuation);
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                    return ((C26253a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    C8541r.m11034b(obj);
                    try {
                        this.f66966a.invoke(this.f66967b);
                    } catch (RemoteException unused) {
                        C20618O c20618o = C20618O.f66915a;
                    }
                    return Unit.f64582a;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(String str, InterfaceC21233l<? super C2806x, Unit> interfaceC21233l) {
                this.f66964a = str;
                this.f66965b = interfaceC21233l;
            }

            @Override // p692ia.C19132a.a
            public final void onBrowserConnected(C2806x mediaBrowser) {
                C19981l.m26525g(mediaBrowser, "mediaBrowser");
                C4101g.m6221c(C20618O.f66934t, null, null, new C26253a(this.f66965b, mediaBrowser, this.f66964a, null), 3);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(String str, InterfaceC21233l<? super C2806x, Unit> interfaceC21233l, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f66962a = str;
            this.f66963b = interfaceC21233l;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.f66962a, this.f66963b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C19132a.f61309a.getClass();
            C2806x c2806x = C19132a.f61314f;
            if (c2806x != null) {
                C20618O c20618o = C20618O.f66915a;
                try {
                    this.f66963b.invoke(c2806x);
                    Unit unit = Unit.f64582a;
                } catch (RemoteException e10) {
                    C4060K.m6151c(Log.e(C20618O.f66916b, this.f66962a.concat(": "), e10));
                }
            } else {
                C20618O c20618o2 = C20618O.f66915a;
                C19132a.m25374c(new a(this.f66962a, this.f66963b));
            }
            return Unit.f64582a;
        }
    }

    static {
        C4063L0 c4063l0M2943c = C1725p.m2943c();
        C7858c c7858c = C4087Y.f13770a;
        AbstractC4538e abstractC4538e = C6890q.f23247a;
        f66918d = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, abstractC4538e.mo6852z0()));
        f66919e = 40;
        new LinkedHashMap();
        InterfaceC18310e interfaceC18310ePlus = C4087Y.f13770a.plus(C1725p.m2943c());
        InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
        C6877d c6877dM6142a = C4054H.m6142a(interfaceC18310ePlus.plus(new h(aVar)));
        f66920f = c6877dM6142a;
        f66923i = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(C1725p.m2943c(), abstractC4538e.mo6852z0()));
        C4903z0.m7132a(-12303292);
        C4901y0 c4901y0M7132a = C4903z0.m7132a(new d("", "", "", "", null, false, false, null, false, false, 0, 32752));
        f66924j = c4901y0M7132a;
        f66925k = C12947Q0.m16676f(c4901y0M7132a);
        Boolean bool = Boolean.FALSE;
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a(bool);
        f66926l = c4901y0M7132a2;
        f66927m = C12947Q0.m16676f(c4901y0M7132a2);
        C4901y0 c4901y0M7132a3 = C4903z0.m7132a(bool);
        f66928n = c4901y0M7132a3;
        f66929o = C12947Q0.m16676f(c4901y0M7132a3);
        C4101g.m6221c(c6877dM6142a, null, null, new a(2, null), 3);
        f66932r = new e();
        C4063L0 c4063l0M2943c2 = C1725p.m2943c();
        ExecutorC7857b.f26834b.getClass();
        boolean z10 = true;
        f66933s = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c2, C7865j.f26848b.mo6127v0(1, "WidgetHelper")).plus(new i(aVar)));
        f66934t = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(C1725p.m2943c(), abstractC4538e).plus(new j(aVar)));
        Handler handler = new Handler(Looper.getMainLooper());
        f66930p = handler;
        String MANUFACTURER = Build.MANUFACTURER;
        C19981l.m26524f(MANUFACTURER, "MANUFACTURER");
        String lowerCase = MANUFACTURER.toLowerCase(Locale.ROOT);
        C19981l.m26524f(lowerCase, "toLowerCase(...)");
        if (Build.VERSION.SDK_INT < 31 || (!lowerCase.equals("samsung") && !lowerCase.equals("google"))) {
            z10 = false;
        }
        C19439h1.m25788d(z10);
        C19132a.m25372a(new b());
        handler.post(new RunnableC20616M());
    }

    /* JADX INFO: renamed from: a */
    public static final void m27172a(C20618O c20618o, C2806x c2806x, Parcelable parcelable) {
        c20618o.getClass();
        try {
            Bundle bundle = new Bundle();
            bundle.putParcelable(MediaSessionConstants.ACTION_ARGUMENT_PROVIDER, parcelable);
            bundle.putInt(MediaSessionConstants.ACTION_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, 5);
            bundle.putBoolean(MediaSessionConstants.ACTION_ARGUMENT_FORCE_PLAY_LOCALLY, false);
            bundle.putInt(MediaSessionConstants.ACTION_ARGUMENT_START_PLAYBACK_POSITION, 0);
            C19981l.m26522d(c2806x.m4128q0(new C2775r4(MediaSessionConstants.ACTION_PLAY_PROVIDER, bundle), bundle));
        } catch (RemoteException unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static SpannableString m27173b(String str) {
        if (str == null || C1708A.m2860Q(str)) {
            return null;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        AppleMusicApplication.C10541a.m15193a();
        int color = AppleMusicApplication.C10541a.m15193a().getColor(R.color.white_alpha_50);
        String strM19434q = (String) ((InterfaceC4899x0) C19388L0.f62097q.getValue()).getValue();
        if (strM19434q.length() == 0) {
            strM19434q = C15564i.m19434q();
        }
        SpannableString spannableString = new SpannableString(str.concat(strM19434q));
        spannableString.setSpan(new ForegroundColorSpan(color), str.length(), spannableString.length(), 33);
        return spannableString;
    }

    /* JADX INFO: renamed from: c */
    public static ArrayList m27174c(Context context, float f10, boolean z10) {
        ArrayList arrayListM14392v = C10076o.m14392v(new C20129b(f10, f10, f10, f10));
        if (z10) {
            arrayListM14392v.add(new C6365d(f10, C15557f1.m19398b(C21181b.f68981B, context), context.getColor(R.color.appwidget_image_outline_color)));
        }
        return arrayListM14392v;
    }

    /* JADX INFO: renamed from: d */
    public static int[] m27175d(Context context, Class className) {
        C19981l.m26525g(className, "className");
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
    /* JADX INFO: renamed from: e */
    public static Intent m27176e(MediaEntity mediaEntity, String str) {
        String strM2297c;
        String imageUrl;
        String title;
        Long persistentId;
        String id2;
        String str2;
        String url;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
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
                    strM2297c = C0001b.m5e("apple-musics://music.apple.com/library/album/", mediaEntity.getId());
                } else if (mediaEntity instanceof Artist) {
                    id2 = mediaEntity.getId();
                    str2 = "apple-musics://music.apple.com/library/artist/";
                } else if (mediaEntity instanceof Song) {
                    String id3 = mediaEntity.getId();
                    if (str != null) {
                        strM2297c = C1364j.m2297c("apple-musics://music.apple.com/library/album/", str, id3 != null ? "?i=".concat(id3) : "");
                    } else {
                        strM2297c = null;
                    }
                } else {
                    strM2297c = null;
                }
                if ((z10 || strM2297c == null) && (url = mediaEntity.getUrl()) != null) {
                    if (C1708A.m2860Q(url)) {
                        url = null;
                    }
                    if (url != null) {
                        strM2297c = url;
                    }
                }
            }
            strM2297c = C0001b.m5e(str2, id2);
            if (z10) {
                if (C1708A.m2860Q(url)) {
                    url = null;
                }
                if (url != null) {
                    strM2297c = url;
                }
            } else {
                if (C1708A.m2860Q(url)) {
                    url = null;
                }
                if (url != null) {
                    strM2297c = url;
                }
            }
        } else {
            strM2297c = null;
        }
        if (strM2297c == null) {
            Intent intent = new Intent(contextM15193a, (Class<?>) MainActivity.class);
            intent.setPackage(contextM15193a.getPackageName());
            intent.addFlags(872415232);
            return intent;
        }
        Uri uriBuild = Uri.parse(strM2297c).buildUpon().appendQueryParameter("incomingRefApp", "com.apple.android.music.MusicWidgets").scheme("apple-musics").build();
        Objects.toString(uriBuild);
        Intent intent2 = new Intent("android.intent.action.VIEW", uriBuild);
        intent2.setPackage(contextM15193a.getPackageName());
        intent2.addFlags(872415232);
        if (mediaEntity != null && (persistentId = mediaEntity.getPersistentId()) != null) {
            Long l = persistentId.longValue() != 0 ? persistentId : null;
            if (l != null) {
                intent2.putExtra("medialibrary_pid", l.longValue());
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

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Intent m27177f(C20618O c20618o, MediaEntity mediaEntity, int i10) {
        if ((i10 & 1) != 0) {
            mediaEntity = null;
        }
        c20618o.getClass();
        return m27176e(mediaEntity, null);
    }

    /* JADX INFO: renamed from: g */
    public static Intent m27178g(Context context) {
        C19981l.m26525g(context, "context");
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
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static c m27179h(C25744w c25744w) {
        Bundle bundleM4108g;
        if (c25744w == null) {
            return c.DEFAULT;
        }
        Long l = c25744w.f88928d.f89117h;
        long jLongValue = l != null ? l.longValue() : -1L;
        Bundle bundle = c25744w.f88928d.f89108J;
        Integer numValueOf = bundle != null ? Integer.valueOf(bundle.getInt(MediaSessionConstants.METADATA_KEY_MEDIA_ITEM_TYPE)) : null;
        Bundle bundle2 = c25744w.f88928d.f89108J;
        Integer numValueOf2 = bundle2 != null ? Integer.valueOf(bundle2.getInt(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_TYPE)) : null;
        C2806x c2806x = C19132a.f61314f;
        boolean z10 = (c2806x == null || (bundleM4108g = c2806x.m4108g()) == null) ? false : bundleM4108g.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_LIVE_STREAM);
        Bundle bundle3 = c25744w.f88928d.f89108J;
        Integer numValueOf3 = bundle3 != null ? Integer.valueOf(bundle3.getInt(MediaSessionConstants.METADATA_KEY_STREAM_TYPE)) : null;
        if (z10 && jLongValue < 0) {
            return c.LIVE;
        }
        if (jLongValue > 300000) {
            if ((numValueOf == null || numValueOf.intValue() != 6) && ((numValueOf == null || numValueOf.intValue() != 5) && ((numValueOf == null || numValueOf.intValue() != 3) && (numValueOf == null || numValueOf.intValue() != 4)))) {
                if (numValueOf2 != null && numValueOf2.intValue() == 3) {
                    int iOrdinal = PlayerRadioMediaItem.StreamType.Other.ordinal();
                    if (numValueOf3 != null) {
                    }
                }
            }
            return c.SEEKABLE;
        }
        return c.DEFAULT;
    }

    /* JADX INFO: renamed from: i */
    public static void m27180i(String tag, Throwable throwable) {
        C19981l.m26525g(tag, "tag");
        C19981l.m26525g(throwable, "throwable");
        FirebaseCrashlytics.getInstance().recordException(throwable);
        String message = throwable.getMessage();
        if (message == null || C1708A.m2860Q(message) || !C1708A.m2849F(message, "bitmap", true)) {
            return;
        }
        C19439h1.m25788d(false);
    }

    /* JADX INFO: renamed from: j */
    public static void m27181j() {
        m27186q("handlePlayPause", new C2083V0(7));
    }

    /* JADX INFO: renamed from: k */
    public static void m27182k(C20618O c20618o, MediaEntity entity, int i10, boolean z10, int i11) {
        int i12 = (i11 & 2) != 0 ? 0 : i10;
        boolean z11 = (i11 & 4) != 0 ? false : z10;
        c20618o.getClass();
        C19981l.m26525g(entity, "entity");
        entity.getTitle();
        entity.getCloudId();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        C18715d.m24829d().getClass();
        if (C18715d.m24831f(contextM15193a)) {
            C4777a.f15977a.getClass();
            if (C4777a.m7054h()) {
                C4101g.m6221c(f66933s, null, null, new C20620Q(entity, z11, contextM15193a, i12, null), 3);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m27183l() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        C4059J0 c4059j0 = f66922h;
        if (c4059j0 != null) {
            c4059j0.mo6132a(null);
        }
        f66922h = C4101g.m6221c(f66923i, null, null, new f(contextM15193a, null), 3);
    }

    /* JADX INFO: renamed from: n */
    public static Object m27184n(C20618O c20618o, Context context, float f10, String str, float f11, AbstractC18781i abstractC18781i, int i10) {
        if ((i10 & 8) != 0) {
            f11 = 0;
        }
        return c20618o.m27187m(context, f10, str, f11, false, abstractC18781i);
    }

    /* JADX INFO: renamed from: p */
    public static void m27185p(Context context) {
        C19981l.m26525g(context, "context");
        C4101g.m6221c(f66933s, null, null, new g(C10076o.m14390t(C22779c.class, C23458e.class, C23728g.class, C20785d.class, C22946d.class, C23318d.class), context, null), 3);
    }

    /* JADX INFO: renamed from: q */
    public static void m27186q(String str, InterfaceC21233l interfaceC21233l) {
        C4101g.m6221c(f66934t, null, null, new k(str, interfaceC21233l, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: m */
    public final Object m27187m(Context context, float f10, String str, float f11, boolean z10, AbstractC18775c abstractC18775c) {
        C20622T c20622t;
        C19964F c19964f;
        if (abstractC18775c instanceof C20622T) {
            c20622t = (C20622T) abstractC18775c;
            int i10 = c20622t.f66988d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c20622t.f66988d = i10 - Integer.MIN_VALUE;
            } else {
                c20622t = new C20622T(this, abstractC18775c);
            }
        } else {
            c20622t = new C20622T(this, abstractC18775c);
        }
        Object objMo10205b = c20622t.f66986b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c20622t.f66988d;
        if (i11 == 0) {
            C8541r.m11034b(objMo10205b);
            C4292f c4292f = new C4292f(f10);
            C4292f c4292f2 = new C4292f(C21181b.f68980A);
            if (c4292f.compareTo(c4292f2) < 0) {
                c4292f = c4292f2;
            }
            float fM19398b = C15557f1.m19398b(c4292f.f14580a, context);
            float fM19398b2 = C15557f1.m19398b(f11, context);
            C19964F c19964f2 = new C19964F();
            C19102g.a aVar = new C19102g.a(context);
            aVar.f61181c = str;
            aVar.f61185g = C20753b.m27344a(m27174c(context, fM19398b2, z10));
            int i12 = (int) fM19398b;
            aVar.m25314e(i12, i12);
            aVar.f61182d = new C20623U(c19964f2);
            aVar.m25313c();
            C19102g c19102gM25311a = aVar.m25311a();
            InterfaceC7668g interfaceC7668gM16014a = C11828f.m16014a();
            c20622t.f66985a = c19964f2;
            c20622t.f66988d = 1;
            objMo10205b = interfaceC7668gM16014a.mo10205b(c19102gM25311a, c20622t);
            if (objMo10205b == enumC18475a) {
                return enumC18475a;
            }
            c19964f = c19964f2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19964f = c20622t.f66985a;
            C8541r.m11034b(objMo10205b);
        }
        AbstractC19103h abstractC19103h = (AbstractC19103h) objMo10205b;
        if (abstractC19103h instanceof C19100e) {
            Throwable th2 = ((C19100e) abstractC19103h).f61145c;
        }
        return c19964f.f64587a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: o */
    public final Object m27188o(Context context, float f10, int i10, float f11, boolean z10, AbstractC18775c abstractC18775c) {
        C20624V c20624v;
        C19964F c19964f;
        if (abstractC18775c instanceof C20624V) {
            c20624v = (C20624V) abstractC18775c;
            int i11 = c20624v.f66993d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c20624v.f66993d = i11 - Integer.MIN_VALUE;
            } else {
                c20624v = new C20624V(this, abstractC18775c);
            }
        } else {
            c20624v = new C20624V(this, abstractC18775c);
        }
        Object objMo10205b = c20624v.f66991b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c20624v.f66993d;
        if (i12 == 0) {
            C8541r.m11034b(objMo10205b);
            C4292f c4292f = new C4292f(f10);
            C4292f c4292f2 = new C4292f(C21181b.f68980A);
            if (c4292f.compareTo(c4292f2) < 0) {
                c4292f = c4292f2;
            }
            float fM19398b = C15557f1.m19398b(c4292f.f14580a, context);
            float fM19398b2 = C15557f1.m19398b(f11, context);
            C19964F c19964f2 = new C19964F();
            C19102g.a aVar = new C19102g.a(context);
            aVar.f61181c = new Integer(i10);
            aVar.f61185g = C20753b.m27344a(m27174c(context, fM19398b2, z10));
            int i13 = (int) fM19398b;
            aVar.m25314e(i13, i13);
            aVar.f61182d = new C20625W(c19964f2);
            aVar.m25313c();
            C19102g c19102gM25311a = aVar.m25311a();
            InterfaceC7668g interfaceC7668gM16014a = C11828f.m16014a();
            c20624v.f66990a = c19964f2;
            c20624v.f66993d = 1;
            objMo10205b = interfaceC7668gM16014a.mo10205b(c19102gM25311a, c20624v);
            if (objMo10205b == enumC18475a) {
                return enumC18475a;
            }
            c19964f = c19964f2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19964f = c20624v.f66990a;
            C8541r.m11034b(objMo10205b);
        }
        AbstractC19103h abstractC19103h = (AbstractC19103h) objMo10205b;
        if (abstractC19103h instanceof C19100e) {
            Throwable th2 = ((C19100e) abstractC19103h).f61145c;
        }
        return c19964f.f64587a;
    }
}
