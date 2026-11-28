package com.apple.android.music.utils;

import ai.C8541r;
import android.content.Context;
import android.util.Log;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9144N;
import androidx.lifecycle.InterfaceC9129A;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.download.EnumC12368g;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.playback.C13449BR;
import com.google.android.gms.internal.measurement.C17167h0;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25927m;
import p105Eh.EnumC1101b;
import p126Fh.C1434a;
import p167Hh.C1976i;
import p170I.C2141q0;
import p179I8.C2318c;
import p179I8.CallableC2317b;
import p195J3.C2456G;
import p230Kh.C3334o;
import p259M6.C3651d;
import p280N6.C3918f;
import p280N6.C3924l;
import p280N6.InterfaceC3919g;
import p292Nj.C4054H;
import p292Nj.C4060K;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p313Oj.AbstractC4538e;
import p436Uj.C6877d;
import p436Uj.C6890q;
import p494Xh.C7847c;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p658gc.C18715d;
import p679hi.InterfaceC18961a;
import p712ja.C19383J;
import p712ja.C19412Y;
import p766mb.C20602b;
import p766mb.InterfaceC20601a;
import p803oi.InterfaceC21237p;
import p881t8.C23301b;
import p881t8.EnumC23303d;
import p881t8.InterfaceC23302c;
import p979yh.C25431a;
import p993z9.C25772j;

/* JADX INFO: renamed from: com.apple.android.music.utils.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15585s implements InterfaceC23302c, InterfaceC9129A {

    /* JADX INFO: renamed from: c */
    public static final b f52788c = new b();

    /* JADX INFO: renamed from: d */
    public static C6877d f52789d;

    /* JADX INFO: renamed from: e */
    public static volatile C15585s f52790e;

    /* JADX INFO: renamed from: f */
    public static volatile List<BasePlaybackItem> f52791f;

    /* JADX INFO: renamed from: a */
    public C1976i f52792a;

    /* JADX INFO: renamed from: b */
    public c f52793b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.utils.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a DEBUG_SETTINGS;
        public static final a DOWNLOAD_COMPLETE_ALL;
        public static final a INVALID_STATE;
        public static final a ON_APP_UPGRADE;
        public static final a ON_CREATE_APP;
        public static final a PLAYLIST;

        static {
            a aVar = new a("ON_CREATE_APP", 0);
            ON_CREATE_APP = aVar;
            a aVar2 = new a("DOWNLOAD_COMPLETE_ALL", 1);
            DOWNLOAD_COMPLETE_ALL = aVar2;
            a aVar3 = new a("DEBUG_SETTINGS", 2);
            DEBUG_SETTINGS = aVar3;
            a aVar4 = new a("INVALID_STATE", 3);
            INVALID_STATE = aVar4;
            a aVar5 = new a("PLAYLIST", 4);
            PLAYLIST = aVar5;
            a aVar6 = new a("ON_APP_UPGRADE", 5);
            ON_APP_UPGRADE = aVar6;
            a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6};
            $VALUES = aVarArr;
            $ENTRIES = C17167h0.m21477e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public final C15585s m19476a() {
            C15585s c15585s;
            C15585s c15585s2 = C15585s.f52790e;
            if (c15585s2 != null) {
                return c15585s2;
            }
            synchronized (this) {
                c15585s = C15585s.f52790e;
                if (c15585s == null) {
                    c15585s = new C15585s();
                    c15585s.f52793b = c.IDLE;
                    C15585s.f52790e = c15585s;
                }
            }
            return c15585s;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.utils.s$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c FINISHED;
        public static final c IDLE;
        public static final c PENDING_TO_FIX;
        public static final c WAITING_TO_DOWNLOAD;

        static {
            c cVar = new c("IDLE", 0);
            IDLE = cVar;
            c cVar2 = new c("PENDING_TO_FIX", 1);
            PENDING_TO_FIX = cVar2;
            c cVar3 = new c("WAITING_TO_DOWNLOAD", 2);
            WAITING_TO_DOWNLOAD = cVar3;
            c cVar4 = new c("FINISHED", 3);
            FINISHED = cVar4;
            c[] cVarArr = {cVar, cVar2, cVar3, cVar4};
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

    /* JADX INFO: renamed from: com.apple.android.music.utils.s$d */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f52794a;

        static {
            int[] iArr = new int[EnumC23303d.values().length];
            try {
                iArr[EnumC23303d.SERVICE_CANCEL_ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC23303d.SERVICE_COMPLETE_ALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f52794a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.s$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.utils.AuditLibraryTool$performAuditInternal$1", m24904f = "AuditLibraryTool.kt", m24905l = {C13449BR.explicit, C13449BR.extendGradientColor, C13449BR.highlightScale}, m24906m = "invokeSuspend")
    public static final class e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public AbstractC10525l f52795a;

        /* JADX INFO: renamed from: b */
        public C2318c f52796b;

        /* JADX INFO: renamed from: c */
        public boolean f52797c;

        /* JADX INFO: renamed from: d */
        public boolean f52798d;

        /* JADX INFO: renamed from: e */
        public int f52799e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ a f52800f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ long f52801g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ C15585s f52802h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f52803j;

        /* JADX INFO: renamed from: com.apple.android.music.utils.s$e$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.utils.AuditLibraryTool$performAuditInternal$1$1", m24904f = "AuditLibraryTool.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C15585s f52804a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C15585s c15585s, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f52804a = c15585s;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f52804a, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                C9144N c9144n = C9144N.f31920h;
                C9144N.f31920h.f31926f.mo12769a(this.f52804a);
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(a aVar, long j10, C15585s c15585s, boolean z10, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f52800f = aVar;
            this.f52801g = j10;
            this.f52802h = c15585s;
            this.f52803j = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f52800f, this.f52801g, this.f52802h, this.f52803j, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0057 A[Catch: all -> 0x001f, Exception -> 0x0022, TryCatch #2 {Exception -> 0x0022, blocks: (B:8:0x001a, B:59:0x011d, B:16:0x002d, B:31:0x0063, B:17:0x0031, B:27:0x0054, B:20:0x0038, B:22:0x003e, B:24:0x0046, B:28:0x0057), top: B:77:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:30:0x0061  */
        /* JADX WARN: Code duplicated, block: B:31:0x0063 A[Catch: all -> 0x001f, Exception -> 0x0022, PHI: r12
          0x0063: PHI (r12v14 java.lang.Object) = (r12v4 java.lang.Object), (r12v0 java.lang.Object) binds: [B:29:0x005f, B:16:0x002d] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {Exception -> 0x0022, blocks: (B:8:0x001a, B:59:0x011d, B:16:0x002d, B:31:0x0063, B:17:0x0031, B:27:0x0054, B:20:0x0038, B:22:0x003e, B:24:0x0046, B:28:0x0057), top: B:77:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:61:0x015a  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            AbstractC10525l abstractC10525l;
            C2318c c2318c;
            boolean z10;
            boolean z11;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f52799e;
            AbstractC10525l abstractC10525l2 = null;
            try {
                try {
                    try {
                        if (i10 == 0) {
                            C8541r.m11034b(obj);
                            if (this.f52800f == a.PLAYLIST) {
                                long j10 = this.f52801g;
                                if (j10 != -1) {
                                    b bVar = C15585s.f52788c;
                                    C15585s c15585s = this.f52802h;
                                    this.f52799e = 1;
                                    obj = C15585s.m19471b(c15585s, j10, this);
                                    if (obj != enumC18475a) {
                                        abstractC10525l = (AbstractC10525l) obj;
                                    }
                                } else {
                                    C15585s c15585s2 = this.f52802h;
                                    this.f52799e = 2;
                                    obj = C15585s.m19470a(c15585s2, this);
                                    if (obj == enumC18475a) {
                                        abstractC10525l = (AbstractC10525l) obj;
                                    }
                                }
                            } else {
                                C15585s c15585s3 = this.f52802h;
                                this.f52799e = 2;
                                obj = C15585s.m19470a(c15585s3, this);
                                if (obj == enumC18475a) {
                                    abstractC10525l = (AbstractC10525l) obj;
                                }
                            }
                            return enumC18475a;
                        }
                        if (i10 == 1) {
                            C8541r.m11034b(obj);
                            abstractC10525l = (AbstractC10525l) obj;
                        } else if (i10 == 2) {
                            C8541r.m11034b(obj);
                            abstractC10525l = (AbstractC10525l) obj;
                        } else {
                            if (i10 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            z11 = this.f52798d;
                            z10 = this.f52797c;
                            c2318c = this.f52796b;
                            abstractC10525l2 = this.f52795a;
                            C8541r.m11034b(obj);
                        }
                        String str = "Cannot repair the downloads, pending execution enabled isAppConnectedToWifi " + z10 + " isAppInTheForeground " + z11 + " ItemsToRepairSize: " + c2318c.f7461f.size();
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                        AppleMusicApplication.C10541a.m15195c();
                        C15585s c15585s4 = this.f52802h;
                        a aVar = a.INVALID_STATE;
                        b bVar2 = C15585s.f52788c;
                        c15585s4.getClass();
                        C15585s.m19473d(aVar, c2318c, str);
                        this.f52802h.f52793b = c.PENDING_TO_FIX;
                        Unit unit = Unit.f64582a;
                        if (abstractC10525l2 != null) {
                            abstractC10525l2.release();
                        }
                        return unit;
                        if (abstractC10525l == null) {
                            b bVar3 = C15585s.f52788c;
                            return Unit.f64582a;
                        }
                        b bVar4 = C15585s.f52788c;
                        C15585s.f52791f.clear();
                        if (abstractC10525l.getItemCount() > 0) {
                            C2318c c2318cM3649a = CallableC2317b.a.m3649a(abstractC10525l);
                            List<BasePlaybackItem> list = c2318cM3649a.f7461f;
                            C19981l.m26525g(list, "<set-?>");
                            C15585s.f52791f = list;
                            if (!c2318cM3649a.f7461f.isEmpty() || c2318cM3649a.f7459d > 0 || c2318cM3649a.f7460e > 0) {
                                this.f52802h.getClass();
                                C18715d c18715dM24829d = C18715d.m24829d();
                                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                                Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                                c18715dM24829d.getClass();
                                boolean zMo27160a = ((C20602b) InterfaceC20601a.m27159f()).mo27160a(contextM15193a);
                                this.f52802h.getClass();
                                AbstractC9187u.b bVar5 = C9144N.f31920h.f31926f.f31896d;
                                Objects.toString(bVar5);
                                boolean zM12827a = bVar5.m12827a(AbstractC9187u.b.STARTED);
                                if (this.f52803j) {
                                    if (c2318cM3649a.f7461f.isEmpty()) {
                                        C4060K.m6151c(Log.e("s", "Nothing to repair"));
                                    } else {
                                        if (!zMo27160a || !zM12827a) {
                                            C7858c c7858c = C4087Y.f13770a;
                                            AbstractC4538e abstractC4538e = C6890q.f23247a;
                                            a aVar2 = new a(this.f52802h, null);
                                            this.f52795a = abstractC10525l;
                                            this.f52796b = c2318cM3649a;
                                            this.f52797c = zMo27160a;
                                            this.f52798d = zM12827a;
                                            this.f52799e = 3;
                                            if (C4101g.m6224f(abstractC4538e, aVar2, this) != enumC18475a) {
                                                abstractC10525l2 = abstractC10525l;
                                                c2318c = c2318cM3649a;
                                                z10 = zMo27160a;
                                                z11 = zM12827a;
                                                String str2 = "Cannot repair the downloads, pending execution enabled isAppConnectedToWifi " + z10 + " isAppInTheForeground " + z11 + " ItemsToRepairSize: " + c2318c.f7461f.size();
                                                AppleMusicApplication appleMusicApplication3 = AppleMusicApplication.f38470Q;
                                                AppleMusicApplication.C10541a.m15195c();
                                                C15585s c15585s5 = this.f52802h;
                                                a aVar3 = a.INVALID_STATE;
                                                b bVar6 = C15585s.f52788c;
                                                c15585s5.getClass();
                                                C15585s.m19473d(aVar3, c2318c, str2);
                                                this.f52802h.f52793b = c.PENDING_TO_FIX;
                                                Unit unit2 = Unit.f64582a;
                                                if (abstractC10525l2 != null) {
                                                    abstractC10525l2.release();
                                                }
                                                return unit2;
                                            }
                                            return enumC18475a;
                                        }
                                        C15585s c15585s6 = this.f52802h;
                                        a aVar4 = this.f52800f;
                                        c15585s6.getClass();
                                        C15585s.m19473d(aVar4, c2318cM3649a, "");
                                        this.f52802h.f52793b = c.WAITING_TO_DOWNLOAD;
                                        C15585s.m19472c(c2318cM3649a.f7461f);
                                    }
                                }
                            }
                        } else {
                            C4060K.m6151c(Log.d("s", "No downloaded items found in the DB"));
                        }
                        abstractC10525l.release();
                        if (this.f52800f == a.ON_CREATE_APP) {
                            C19412Y.f62180a.getClass();
                            C19412Y.m25741j().m25683h(C19412Y.f62197r, Boolean.TRUE);
                        }
                        return Unit.f64582a;
                    } catch (Exception e10) {
                        e = e10;
                        abstractC10525l2 = abstractC10525l;
                        b bVar7 = C15585s.f52788c;
                        e.getMessage();
                        Unit unit3 = Unit.f64582a;
                        if (abstractC10525l2 != null) {
                            abstractC10525l2.release();
                        }
                        return unit3;
                    } catch (Throwable th2) {
                        th = th2;
                        abstractC10525l2 = abstractC10525l;
                        if (abstractC10525l2 != null) {
                            abstractC10525l2.release();
                        }
                        throw th;
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.s$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f<T, R> implements InterfaceC0875g {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ a f52806b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f52807c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f52808d;

        public f(a aVar, long j10, boolean z10) {
            this.f52806b = aVar;
            this.f52807c = j10;
            this.f52808d = z10;
        }

        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply */
        public final Object mo32311apply(Object obj) {
            boolean z10;
            b bVar = C15585s.f52788c;
            if (((Boolean) obj).booleanValue()) {
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 == null) {
                    C1976i c1976i = C15585s.this.f52792a;
                    if (c1976i != null) {
                        EnumC1101b.m1809a(c1976i);
                    }
                    return Boolean.FALSE;
                }
                ((C10503a) mediaLibraryM15114d0).f38380p.m32278i(C25431a.m31570a()).m32279j(new C15587t(C15585s.this, this.f52806b, this.f52807c, this.f52808d), C1434a.f4452e);
                z10 = true;
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.s$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g<T> implements InterfaceC0873e {

        /* JADX INFO: renamed from: a */
        public static final g<T> f52809a = new g<>();

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) {
            Boolean it = (Boolean) obj;
            C19981l.m26525g(it, "it");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.s$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h<T> implements InterfaceC0873e {

        /* JADX INFO: renamed from: a */
        public static final h<T> f52810a = new h<>();

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            C19981l.m26525g(it, "it");
        }
    }

    static {
        C7858c c7858c = C4087Y.f13770a;
        f52789d = C4054H.m6142a(ExecutorC7857b.f26834b);
        f52791f = new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: a */
    public static final Serializable m19470a(C15585s c15585s, AbstractC18775c abstractC18775c) {
        C15589u c15589u;
        c15585s.getClass();
        if (abstractC18775c instanceof C15589u) {
            c15589u = (C15589u) abstractC18775c;
            int i10 = c15589u.f52822c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15589u.f52822c = i10 - Integer.MIN_VALUE;
            } else {
                c15589u = new C15589u(c15585s, abstractC18775c);
            }
        } else {
            c15589u = new C15589u(c15585s, abstractC18775c);
        }
        Object objM32194b = c15589u.f52820a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15589u.f52822c;
        if (i11 == 0) {
            C8541r.m11034b(objM32194b);
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 == null) {
                return null;
            }
            C3918f.a aVar = new C3918f.a();
            aVar.f13344c = InterfaceC3919g.a.Downloaded;
            aVar.f13347f = false;
            C3924l c3924lM6016a = C3924l.m6016a(C3924l.a.BY_DATE_PLAYED);
            aVar.f13342a = c3924lM6016a;
            c3924lM6016a.f13373a.setOrderingType(C3924l.b.DESCENDING_ORDER.m6019a());
            AbstractC25927m<AbstractC10525l> abstractC25927mMo15084g = ((C10503a) mediaLibraryM15114d0).mo15084g(new C3918f(aVar));
            c15589u.f52822c = 1;
            objM32194b = C25772j.m32194b(abstractC25927mMo15084g, c15589u);
            if (objM32194b == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM32194b);
        }
        C19981l.m26524f(objM32194b, "toSuspendable(...)");
        AbstractC10525l abstractC10525l = (AbstractC10525l) objM32194b;
        new Integer(abstractC10525l.getItemCount());
        return abstractC10525l;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: b */
    public static final Serializable m19471b(C15585s c15585s, long j10, AbstractC18775c abstractC18775c) {
        C15591v c15591v;
        c15585s.getClass();
        if (abstractC18775c instanceof C15591v) {
            c15591v = (C15591v) abstractC18775c;
            int i10 = c15591v.f52839c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15591v.f52839c = i10 - Integer.MIN_VALUE;
            } else {
                c15591v = new C15591v(c15585s, abstractC18775c);
            }
        } else {
            c15591v = new C15591v(c15585s, abstractC18775c);
        }
        Object objM32194b = c15591v.f52837a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15591v.f52839c;
        if (i11 == 0) {
            C8541r.m11034b(objM32194b);
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 == null) {
                return null;
            }
            C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, j10);
            C3918f.a aVar = new C3918f.a();
            aVar.f13347f = false;
            aVar.f13344c = InterfaceC3919g.a.Downloaded;
            AbstractC25927m<AbstractC10525l> abstractC25927mMo15082e = ((C10503a) mediaLibraryM15114d0).mo15082e(c3651d, new C3918f(aVar));
            c15591v.f52839c = 1;
            objM32194b = C25772j.m32194b(abstractC25927mMo15082e, c15591v);
            if (objM32194b == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM32194b);
        }
        C19981l.m26524f(objM32194b, "toSuspendable(...)");
        AbstractC10525l abstractC10525l = (AbstractC10525l) objM32194b;
        new Integer(abstractC10525l.getItemCount());
        return abstractC10525l;
    }

    /* JADX INFO: renamed from: c */
    public static void m19472c(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BaseContentItem baseContentItem = (BaseContentItem) it.next();
            baseContentItem.setNeedsRepair(true);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            C12357a.m16307c(AppleMusicApplication.C10541a.m15193a(), baseContentItem, false, true, false);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m19473d(a aVar, C2318c c2318c, String str) {
        EnumC12368g enumC12368gM25687c = C19383J.m25687c();
        C18715d c18715dM24829d = C18715d.m24829d();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        c18715dM24829d.getClass();
        boolean zMo27160a = ((C20602b) InterfaceC20601a.m27159f()).mo27160a(contextM15193a);
        AbstractC9187u.b bVar = C9144N.f31920h.f31926f.f31896d;
        Objects.toString(bVar);
        boolean zM12827a = bVar.m12827a(AbstractC9187u.b.STARTED);
        String strName = aVar.name();
        int i10 = c2318c.f7456a;
        String strName2 = enumC12368gM25687c.name();
        StringBuilder sbM3869c = C2456G.m3869c(" Downloads Audit result: source: ", i10, strName, " downloadedItemCount: ", "  numOfMissingAssets: ");
        sbM3869c.append(c2318c.f7457b);
        sbM3869c.append("  numOfCorruptedAssets: ");
        sbM3869c.append(c2318c.f7458c);
        sbM3869c.append(" numOfInvalidDownloadDates: ");
        sbM3869c.append(c2318c.f7459d);
        sbM3869c.append(" numOfInvalidAssetSize  ");
        sbM3869c.append(c2318c.f7460e);
        sbM3869c.append(" storageLocation: ");
        sbM3869c.append(strName2);
        sbM3869c.append(" isAppConnectedToWifi: ");
        sbM3869c.append(zMo27160a);
        sbM3869c.append("  isAppInTheForeground: ");
        sbM3869c.append(zM12827a);
        sbM3869c.append(" ExtraMessage: ");
        sbM3869c.append(str);
        Exception exc = new Exception(sbM3869c.toString());
        exc.toString();
        if (FirebaseCrashlytics.getInstance() != null) {
            FirebaseCrashlytics.getInstance().recordException(exc);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m19474e(a aVar, long j10, boolean z10) {
        Objects.toString(aVar);
        if (C12357a.m16316l()) {
            return;
        }
        if (!C4054H.m6148g(f52789d)) {
            C7858c c7858c = C4087Y.f13770a;
            f52789d = C4054H.m6142a(ExecutorC7857b.f26834b);
        }
        C4101g.m6221c(f52789d, null, null, new e(aVar, j10, this, z10, null), 3);
    }

    /* JADX INFO: renamed from: f */
    public final void m19475f(a aVar, long j10, boolean z10) {
        Objects.toString(aVar);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if ((mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).f38372h : null) == MediaLibrary.MediaLibraryState.INITIALIZED) {
            m19474e(aVar, -1L, z10);
            return;
        }
        C7847c c7847c = C10503a.f38360F;
        f fVar = new f(aVar, j10, z10);
        c7847c.getClass();
        this.f52792a = new C3334o(c7847c, fVar).m32279j(g.f52809a, h.f52810a);
    }

    @Override // p881t8.InterfaceC23302c
    public final String getIdForDownloadProgress() {
        return null;
    }

    @Override // androidx.lifecycle.InterfaceC9129A
    /* JADX INFO: renamed from: i */
    public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
        aVar.name();
        if (aVar != AbstractC9187u.a.ON_RESUME || f52791f.isEmpty()) {
            return;
        }
        C18715d c18715dM24829d = C18715d.m24829d();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        c18715dM24829d.getClass();
        if (((C20602b) InterfaceC20601a.m27159f()).mo27160a(contextM15193a) && this.f52793b == c.PENDING_TO_FIX) {
            this.f52793b = c.WAITING_TO_DOWNLOAD;
            m19472c(f52791f);
            C9144N.f31920h.f31926f.mo12772d(this);
        }
    }

    @Override // p881t8.InterfaceC23302c
    public final void onDownloadStateChanged(C23301b c23301b, EnumC23303d enumC23303d) {
        Objects.toString(c23301b);
        Objects.toString(enumC23303d);
        if (c23301b == null) {
            int i10 = enumC23303d == null ? -1 : d.f52794a[enumC23303d.ordinal()];
            if (i10 == 1) {
                f52791f.clear();
                C12357a.m16325u(this);
                this.f52793b = c.FINISHED;
            } else {
                if (i10 != 2) {
                    return;
                }
                Thread.currentThread().getName();
                f52791f.size();
                if (!f52791f.isEmpty()) {
                    C6877d c6877d = f52789d;
                    C2141q0 c2141q0 = new C2141q0(this, 8);
                    C19981l.m26525g(c6877d, "<this>");
                    C4101g.m6219a(c6877d, null, null, new C15499I(c2141q0, null), 3);
                }
                C12357a.m16325u(this);
                this.f52793b = c.FINISHED;
            }
        }
    }

    @Override // p881t8.InterfaceC23302c
    public final boolean shouldReceiveDownloadProgress() {
        return false;
    }

    @Override // p881t8.InterfaceC23302c
    public final void onDownloadProgressChanged(float f10) {
    }
}
