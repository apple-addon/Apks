package com.apple.android.music.utils;

import I.C1260q0;
import Nj.C1699g;
import Uj.C2505d;
import android.content.Context;
import android.util.Log;
import androidx.lifecycle.AbstractC2922u;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.playback.BR;
import com.google.android.gms.internal.measurement.C4609h0;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.utils.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4172s implements p398t8.c, androidx.lifecycle.A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f51405c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static C2505d f51406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile C4172s f51407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile List<BasePlaybackItem> f51408f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Hh.i f51409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f51410b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.utils.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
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
            $ENTRIES = C4609h0.e(aVarArr);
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
        public final C4172s a() {
            C4172s c4172s;
            C4172s c4172s2 = C4172s.f51407e;
            if (c4172s2 != null) {
                return c4172s2;
            }
            synchronized (this) {
                c4172s = C4172s.f51407e;
                if (c4172s == null) {
                    c4172s = new C4172s();
                    c4172s.f51410b = c.IDLE;
                    C4172s.f51407e = c4172s;
                }
            }
            return c4172s;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.utils.s$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ p169hi.a $ENTRIES;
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

    /* JADX INFO: renamed from: com.apple.android.music.utils.s$d */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51411a;

        static {
            int[] iArr = new int[p398t8.d.values().length];
            try {
                iArr[p398t8.d.SERVICE_CANCEL_ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p398t8.d.SERVICE_COMPLETE_ALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f51411a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.s$e */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.utils.AuditLibraryTool$performAuditInternal$1", f = "AuditLibraryTool.kt", l = {BR.explicit, BR.extendGradientColor, BR.highlightScale}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.medialibrary.results.l f51412a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public I8.c f51413b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f51414c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f51415d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f51416e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ a f51417f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ long f51418g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ C4172s f51419h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ boolean f51420j;

        /* JADX INFO: renamed from: com.apple.android.music.utils.s$e$a */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.utils.AuditLibraryTool$performAuditInternal$1$1", f = "AuditLibraryTool.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C4172s f51421a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C4172s c4172s, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f51421a = c4172s;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f51421a, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                androidx.lifecycle.N n10 = androidx.lifecycle.N.f31455h;
                androidx.lifecycle.N.f31455h.f31461f.a(this.f51421a);
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(a aVar, long j10, C4172s c4172s, boolean z10, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f51417f = aVar;
            this.f51418g = j10;
            this.f51419h = c4172s;
            this.f51420j = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f51417f, this.f51418g, this.f51419h, this.f51420j, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0057 A[Catch: all -> 0x001f, Exception -> 0x0022, TryCatch #2 {Exception -> 0x0022, blocks: (B:8:0x001a, B:59:0x011d, B:16:0x002d, B:31:0x0063, B:17:0x0031, B:27:0x0054, B:20:0x0038, B:22:0x003e, B:24:0x0046, B:28:0x0057), top: B:77:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:30:0x0061  */
        /* JADX WARN: Code duplicated, block: B:31:0x0063 A[Catch: all -> 0x001f, Exception -> 0x0022, PHI: r12
          0x0063: PHI (r12v14 java.lang.Object) = (r12v4 java.lang.Object), (r12v0 java.lang.Object) binds: [B:29:0x005f, B:16:0x002d] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {Exception -> 0x0022, blocks: (B:8:0x001a, B:59:0x011d, B:16:0x002d, B:31:0x0063, B:17:0x0031, B:27:0x0054, B:20:0x0038, B:22:0x003e, B:24:0x0046, B:28:0x0057), top: B:77:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:61:0x015a  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            com.apple.android.medialibrary.results.l lVar;
            I8.c cVar;
            boolean z10;
            boolean z11;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f51416e;
            com.apple.android.medialibrary.results.l lVar2 = null;
            try {
                try {
                    try {
                        if (i10 == 0) {
                            p020ai.r.b(obj);
                            if (this.f51417f == a.PLAYLIST) {
                                long j10 = this.f51418g;
                                if (j10 != -1) {
                                    b bVar = C4172s.f51405c;
                                    C4172s c4172s = this.f51419h;
                                    this.f51416e = 1;
                                    obj = C4172s.b(c4172s, j10, this);
                                    if (obj != aVar) {
                                        lVar = (com.apple.android.medialibrary.results.l) obj;
                                    }
                                } else {
                                    C4172s c4172s2 = this.f51419h;
                                    this.f51416e = 2;
                                    obj = C4172s.a(c4172s2, this);
                                    if (obj == aVar) {
                                        lVar = (com.apple.android.medialibrary.results.l) obj;
                                    }
                                }
                            } else {
                                C4172s c4172s3 = this.f51419h;
                                this.f51416e = 2;
                                obj = C4172s.a(c4172s3, this);
                                if (obj == aVar) {
                                    lVar = (com.apple.android.medialibrary.results.l) obj;
                                }
                            }
                            return aVar;
                        }
                        if (i10 == 1) {
                            p020ai.r.b(obj);
                            lVar = (com.apple.android.medialibrary.results.l) obj;
                        } else if (i10 == 2) {
                            p020ai.r.b(obj);
                            lVar = (com.apple.android.medialibrary.results.l) obj;
                        } else {
                            if (i10 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            z11 = this.f51415d;
                            z10 = this.f51414c;
                            cVar = this.f51413b;
                            lVar2 = this.f51412a;
                            p020ai.r.b(obj);
                        }
                        String str = "Cannot repair the downloads, pending execution enabled isAppConnectedToWifi " + z10 + " isAppInTheForeground " + z11 + " ItemsToRepairSize: " + cVar.f7384f.size();
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                        AppleMusicApplication.a.c();
                        C4172s c4172s4 = this.f51419h;
                        a aVar2 = a.INVALID_STATE;
                        b bVar2 = C4172s.f51405c;
                        c4172s4.getClass();
                        C4172s.d(aVar2, cVar, str);
                        this.f51419h.f51410b = c.PENDING_TO_FIX;
                        Unit unit = Unit.f62964a;
                        if (lVar2 != null) {
                            lVar2.release();
                        }
                        return unit;
                        if (lVar == null) {
                            b bVar3 = C4172s.f51405c;
                            return Unit.f62964a;
                        }
                        b bVar4 = C4172s.f51405c;
                        C4172s.f51408f.clear();
                        if (lVar.getItemCount() > 0) {
                            I8.c cVarA = I8.b.a.a(lVar);
                            List<BasePlaybackItem> list = cVarA.f7384f;
                            kotlin.jvm.internal.l.g(list, "<set-?>");
                            C4172s.f51408f = list;
                            if (!cVarA.f7384f.isEmpty() || cVarA.f7382d > 0 || cVarA.f7383e > 0) {
                                this.f51419h.getClass();
                                p144gc.d dVarD = p144gc.d.d();
                                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                                Context contextA = AppleMusicApplication.a.a();
                                dVarD.getClass();
                                boolean zA = ((p262mb.b) p262mb.a.f()).a(contextA);
                                this.f51419h.getClass();
                                AbstractC2922u.b bVar5 = androidx.lifecycle.N.f31455h.f31461f.f31431d;
                                Objects.toString(bVar5);
                                boolean zA2 = bVar5.a(AbstractC2922u.b.STARTED);
                                if (this.f51420j) {
                                    if (cVarA.f7384f.isEmpty()) {
                                        Nj.K.c(Log.e("s", "Nothing to repair"));
                                    } else {
                                        if (!zA || !zA2) {
                                            Xj.c cVar2 = Nj.Y.f13596a;
                                            Oj.e eVar = Uj.q.f22955a;
                                            a aVar3 = new a(this.f51419h, null);
                                            this.f51412a = lVar;
                                            this.f51413b = cVarA;
                                            this.f51414c = zA;
                                            this.f51415d = zA2;
                                            this.f51416e = 3;
                                            if (C1699g.f(eVar, aVar3, this) != aVar) {
                                                lVar2 = lVar;
                                                cVar = cVarA;
                                                z10 = zA;
                                                z11 = zA2;
                                                String str2 = "Cannot repair the downloads, pending execution enabled isAppConnectedToWifi " + z10 + " isAppInTheForeground " + z11 + " ItemsToRepairSize: " + cVar.f7384f.size();
                                                AppleMusicApplication appleMusicApplication3 = AppleMusicApplication.f37873Q;
                                                AppleMusicApplication.a.c();
                                                C4172s c4172s5 = this.f51419h;
                                                a aVar4 = a.INVALID_STATE;
                                                b bVar6 = C4172s.f51405c;
                                                c4172s5.getClass();
                                                C4172s.d(aVar4, cVar, str2);
                                                this.f51419h.f51410b = c.PENDING_TO_FIX;
                                                Unit unit2 = Unit.f62964a;
                                                if (lVar2 != null) {
                                                    lVar2.release();
                                                }
                                                return unit2;
                                            }
                                            return aVar;
                                        }
                                        C4172s c4172s6 = this.f51419h;
                                        a aVar5 = this.f51417f;
                                        c4172s6.getClass();
                                        C4172s.d(aVar5, cVarA, "");
                                        this.f51419h.f51410b = c.WAITING_TO_DOWNLOAD;
                                        C4172s.c(cVarA.f7384f);
                                    }
                                }
                            }
                        } else {
                            Nj.K.c(Log.d("s", "No downloaded items found in the DB"));
                        }
                        lVar.release();
                        if (this.f51417f == a.ON_CREATE_APP) {
                            p202ja.Y.f60604a.getClass();
                            p202ja.Y.j().h(p202ja.Y.f60620r, Boolean.TRUE);
                        }
                        return Unit.f62964a;
                    } catch (Exception e10) {
                        e = e10;
                        lVar2 = lVar;
                        b bVar7 = C4172s.f51405c;
                        e.getMessage();
                        Unit unit3 = Unit.f62964a;
                        if (lVar2 != null) {
                            lVar2.release();
                        }
                        return unit3;
                    } catch (Throwable th2) {
                        th = th2;
                        lVar2 = lVar;
                        if (lVar2 != null) {
                            lVar2.release();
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
    public static final class f<T, R> implements Dh.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ a f51423b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f51424c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f51425d;

        public f(a aVar, long j10, boolean z10) {
            this.f51423b = aVar;
            this.f51424c = j10;
            this.f51425d = z10;
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final Object mo3apply(Object obj) {
            boolean z10;
            b bVar = C4172s.f51405c;
            if (((Boolean) obj).booleanValue()) {
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 == null) {
                    Hh.i iVar = C4172s.this.f51409a;
                    if (iVar != null) {
                        Eh.b.a(iVar);
                    }
                    return Boolean.FALSE;
                }
                ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37786p.i(p502yh.a.a()).j(new C4174t(C4172s.this, this.f51423b, this.f51424c, this.f51425d), Fh.a.f4432e);
                z10 = true;
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.s$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g<T> f51426a = new g<>();

        @Override // Dh.e
        public final void accept(Object obj) {
            Boolean it = (Boolean) obj;
            kotlin.jvm.internal.l.g(it, "it");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.s$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h<T> f51427a = new h<>();

        @Override // Dh.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            kotlin.jvm.internal.l.g(it, "it");
        }
    }

    static {
        Xj.c cVar = Nj.Y.f13596a;
        f51406d = Nj.H.a(Xj.b.f26480b);
        f51408f = new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Serializable a(C4172s c4172s, p150gi.c cVar) {
        C4176u c4176u;
        c4172s.getClass();
        if (cVar instanceof C4176u) {
            c4176u = (C4176u) cVar;
            int i10 = c4176u.f51439c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4176u.f51439c = i10 - Integer.MIN_VALUE;
            } else {
                c4176u = new C4176u(c4172s, cVar);
            }
        } else {
            c4176u = new C4176u(c4172s, cVar);
        }
        Object objB = c4176u.f51437a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c4176u.f51439c;
        if (i11 == 0) {
            p020ai.r.b(objB);
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 == null) {
                return null;
            }
            N6.f.a aVar2 = new N6.f.a();
            aVar2.f13178c = N6.g.a.Downloaded;
            aVar2.f13181f = false;
            N6.l lVarA = N6.l.a(N6.l.a.BY_DATE_PLAYED);
            aVar2.f13176a = lVarA;
            lVarA.f13206a.setOrderingType(N6.l.b.DESCENDING_ORDER.a());
            p522zh.m<com.apple.android.medialibrary.results.l> mVarG = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).g(new N6.f(aVar2));
            c4176u.f51439c = 1;
            objB = p515z9.j.b(mVarG, c4176u);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objB);
        }
        kotlin.jvm.internal.l.f(objB, "toSuspendable(...)");
        com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) objB;
        new Integer(lVar.getItemCount());
        return lVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Serializable b(C4172s c4172s, long j10, p150gi.c cVar) {
        C4178v c4178v;
        c4172s.getClass();
        if (cVar instanceof C4178v) {
            c4178v = (C4178v) cVar;
            int i10 = c4178v.f51456c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4178v.f51456c = i10 - Integer.MIN_VALUE;
            } else {
                c4178v = new C4178v(c4172s, cVar);
            }
        } else {
            c4178v = new C4178v(c4172s, cVar);
        }
        Object objB = c4178v.f51454a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c4178v.f51456c;
        if (i11 == 0) {
            p020ai.r.b(objB);
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 == null) {
                return null;
            }
            M6.d dVar = new M6.d(MediaLibrary.e.EntityTypeContainer, M6.d.b.ID_TYPE_PID, j10);
            N6.f.a aVar2 = new N6.f.a();
            aVar2.f13181f = false;
            aVar2.f13178c = N6.g.a.Downloaded;
            p522zh.m<com.apple.android.medialibrary.results.l> mVarE = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).e(dVar, new N6.f(aVar2));
            c4178v.f51456c = 1;
            objB = p515z9.j.b(mVarE, c4178v);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objB);
        }
        kotlin.jvm.internal.l.f(objB, "toSuspendable(...)");
        com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) objB;
        new Integer(lVar.getItemCount());
        return lVar;
    }

    public static void c(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BaseContentItem baseContentItem = (BaseContentItem) it.next();
            baseContentItem.setNeedsRepair(true);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            com.apple.android.music.download.controller.a.c(AppleMusicApplication.a.a(), baseContentItem, false, true, false);
        }
    }

    public static void d(a aVar, I8.c cVar, String str) {
        com.apple.android.music.download.g gVarC = p202ja.J.c();
        p144gc.d dVarD = p144gc.d.d();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        dVarD.getClass();
        boolean zA = ((p262mb.b) p262mb.a.f()).a(contextA);
        AbstractC2922u.b bVar = androidx.lifecycle.N.f31455h.f31461f.f31431d;
        Objects.toString(bVar);
        boolean zA2 = bVar.a(AbstractC2922u.b.STARTED);
        String strName = aVar.name();
        int i10 = cVar.f7379a;
        String strName2 = gVarC.name();
        StringBuilder sbC = J3.G.c(" Downloads Audit result: source: ", i10, strName, " downloadedItemCount: ", "  numOfMissingAssets: ");
        sbC.append(cVar.f7380b);
        sbC.append("  numOfCorruptedAssets: ");
        sbC.append(cVar.f7381c);
        sbC.append(" numOfInvalidDownloadDates: ");
        sbC.append(cVar.f7382d);
        sbC.append(" numOfInvalidAssetSize  ");
        sbC.append(cVar.f7383e);
        sbC.append(" storageLocation: ");
        sbC.append(strName2);
        sbC.append(" isAppConnectedToWifi: ");
        sbC.append(zA);
        sbC.append("  isAppInTheForeground: ");
        sbC.append(zA2);
        sbC.append(" ExtraMessage: ");
        sbC.append(str);
        Exception exc = new Exception(sbC.toString());
        exc.toString();
        if (FirebaseCrashlytics.getInstance() != null) {
            FirebaseCrashlytics.getInstance().recordException(exc);
        }
    }

    public final void e(a aVar, long j10, boolean z10) {
        Objects.toString(aVar);
        if (com.apple.android.music.download.controller.a.l()) {
            return;
        }
        if (!Nj.H.g(f51406d)) {
            Xj.c cVar = Nj.Y.f13596a;
            f51406d = Nj.H.a(Xj.b.f26480b);
        }
        C1699g.c(f51406d, null, null, new e(aVar, j10, this, z10, null), 3);
    }

    public final void f(a aVar, long j10, boolean z10) {
        Objects.toString(aVar);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if ((mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37779h : null) == MediaLibrary.MediaLibraryState.INITIALIZED) {
            e(aVar, -1L, z10);
            return;
        }
        Xh.c cVar = com.apple.android.medialibrary.library.a.f37767F;
        f fVar = new f(aVar, j10, z10);
        cVar.getClass();
        this.f51409a = new Kh.o(cVar, fVar).j(g.f51426a, h.f51427a);
    }

    @Override // p398t8.c
    public final String getIdForDownloadProgress() {
        return null;
    }

    @Override // androidx.lifecycle.A
    public final void i(androidx.lifecycle.C c10, AbstractC2922u.a aVar) {
        aVar.name();
        if (aVar != AbstractC2922u.a.ON_RESUME || f51408f.isEmpty()) {
            return;
        }
        p144gc.d dVarD = p144gc.d.d();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        dVarD.getClass();
        if (((p262mb.b) p262mb.a.f()).a(contextA) && this.f51410b == c.PENDING_TO_FIX) {
            this.f51410b = c.WAITING_TO_DOWNLOAD;
            c(f51408f);
            androidx.lifecycle.N.f31455h.f31461f.d(this);
        }
    }

    @Override // p398t8.c
    public final void onDownloadStateChanged(p398t8.b bVar, p398t8.d dVar) {
        Objects.toString(bVar);
        Objects.toString(dVar);
        if (bVar == null) {
            int i10 = dVar == null ? -1 : d.f51411a[dVar.ordinal()];
            if (i10 == 1) {
                f51408f.clear();
                com.apple.android.music.download.controller.a.u(this);
                this.f51410b = c.FINISHED;
            } else {
                if (i10 != 2) {
                    return;
                }
                Thread.currentThread().getName();
                f51408f.size();
                if (!f51408f.isEmpty()) {
                    C2505d c2505d = f51406d;
                    C1260q0 c1260q0 = new C1260q0(this, 8);
                    kotlin.jvm.internal.l.g(c2505d, "<this>");
                    C1699g.a(c2505d, null, null, new I(c1260q0, null), 3);
                }
                com.apple.android.music.download.controller.a.u(this);
                this.f51410b = c.FINISHED;
            }
        }
    }

    @Override // p398t8.c
    public final boolean shouldReceiveDownloadProgress() {
        return false;
    }

    @Override // p398t8.c
    public final void onDownloadProgressChanged(float f10) {
    }
}
