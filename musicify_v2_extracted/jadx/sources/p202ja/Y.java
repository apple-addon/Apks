package p202ja;

import Nj.C1699g;
import Nj.G;
import O2.e;
import O2.h;
import android.util.Pair;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibrarySectionsSerializationUtils;
import com.apple.android.music.library.model.LibraryState;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.C3140d;
import p150gi.c;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final e.a<Integer> f60589A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final e.a<Integer> f60590B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final MediaLibrary.b f60591C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final e.a<Integer> f60592D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final MediaLibrary.a f60593E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final e.a<Integer> f60594F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final e.a<Boolean> f60595G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static volatile Boolean f60596H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static volatile Boolean f60597I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final ConcurrentHashMap<LibrarySections, Integer> f60598J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final ConcurrentHashMap<LibrarySections, Boolean> f60599K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final ConcurrentHashMap<LibrarySections, Boolean> f60600L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static volatile List<? extends Pair<Integer, Boolean>> f60601M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static volatile boolean f60602N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static volatile Boolean f60603O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y f60604a = new Y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e.a<Boolean> f60605b = h.a("key_is_automatically_download_library_pins_question_asked");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e.a<Boolean> f60606c = h.a("key_is_downloaded_library_section_tapped");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e.a<Boolean> f60607d = h.a("key_is_library_initial_load_optimisation");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e.a<Boolean> f60608e = h.a("key_is_library_logger");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e.a<Boolean> f60609f = h.a("key_is_library_pins_init");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e.a<Boolean> f60610g = h.a("key_is_library_pins_tooltip_already_dismissed");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e.a<Boolean> f60611h = h.a("is_updayte_library_performed_once");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e.a<Boolean> f60612i = h.a("key_library_only_show_music_on_this_device");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e.a<String> f60613j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e.a<String> f60614k;
    public static final e.a<String> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final e.a<String> f60615m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final e.a<String> f60616n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final e.a<Integer> f60617o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final e.a<Boolean> f60618p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final e.a<Boolean> f60619q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final e.a<Boolean> f60620r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final e.a<Boolean> f60621s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final e.a<Boolean> f60622t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final e.a<Integer> f60623u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final e.a<Boolean> f60624v;
    public static final e.a<Boolean> w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final e.a<String> f60625x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final e.a<String> f60626y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final e.a<String> f60627z;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60628a;

        static {
            int[] iArr = new int[LibraryState.values().length];
            try {
                iArr[LibraryState.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LibraryState.DOWNLOADED_MUSIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LibraryState.ADD_MUSIC_TO_PLAYLIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f60628a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.LibraryPreferencesManager$getUserSelectedSectionsPositionBlocking$1", f = "LibraryPreferencesManager.kt", l = {601}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super List<? extends Pair<Integer, Boolean>>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60629a;

        public b() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super List<? extends Pair<Integer, Boolean>>> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f60629a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            Y y10 = Y.f60604a;
            this.f60629a = 1;
            Object objA = Y.a(y10, this);
            return objA == aVar ? aVar : objA;
        }
    }

    static {
        h.b("library_content_filter_selected");
        h.b("playlist_content_filter_selected");
        f60613j = h.d("library_content_user_selected_sections");
        f60614k = h.d("library_content_currently_displayed_sections");
        l = h.d("library_content_currently_displayed_downloaded_sections");
        f60615m = h.d("library_content_currently_displayed_downloaded_sections_addmusicmode");
        f60616n = h.d("library_content_currently_displayed_sections_addmusicmode");
        f60617o = h.b("sort_library_section");
        f60618p = h.a("filter_favorite_library_section");
        f60619q = h.a("filter_favorite_library_sub_section");
        f60620r = h.a("is_audit_library_performed_once_beta_hatfield_sun");
        h.a("key_is_download_library_pins_checked");
        f60621s = h.a("key_has_used_mli");
        f60622t = h.a("key_has_user_dismissed_mli_matches_dialog");
        f60623u = h.b("key_mli_albums_count");
        f60624v = h.a("key_mli_has_pending_matches");
        w = h.a("key_mli_has_shown_sort_tool_tip");
        f60625x = h.d("key_mli_initial_banner_set_date");
        f60626y = h.d("key_mli_matches_set_date");
        f60627z = h.d("key_mli_session_id");
        f60589A = h.b("key_mli_songs_count");
        f60590B = h.b("key_add_to_playlists_behavior");
        f60591C = MediaLibrary.b.AddToPlaylistBehaviorUndecided;
        f60592D = h.b("key_add_to_favorites_behavior");
        f60593E = MediaLibrary.a.AddToFavoritesBehaviorUndecided;
        h.a("key_add_to_playlists_behavior_new");
        h.a("key_add_to_favorites_behavior_ui");
        f60594F = h.b("last_upgraded_db_version");
        f60595G = h.a("key_sanitize_artwork_app_update");
        f60598J = new ConcurrentHashMap<>();
        f60599K = new ConcurrentHashMap<>();
        f60600L = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object A(c cVar) {
        C5118h0 c5118h0;
        if (cVar instanceof C5118h0) {
            c5118h0 = (C5118h0) cVar;
            int i10 = c5118h0.f60825b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c5118h0.f60825b = i10 - Integer.MIN_VALUE;
            } else {
                c5118h0 = new C5118h0(cVar);
            }
        } else {
            c5118h0 = new C5118h0(cVar);
        }
        Object objE = c5118h0.f60824a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c5118h0.f60825b;
        if (i11 == 0) {
            r.b(objE);
            if (f60597I != null) {
                return Unit.f62964a;
            }
            Y y10 = f60604a;
            c5118h0.f60825b = 1;
            y10.getClass();
            objE = j().e(f60612i, Boolean.FALSE, c5118h0);
            if (objE == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objE);
        }
        Boolean bool = (Boolean) objE;
        bool.booleanValue();
        synchronized (f60604a) {
            if (f60597I == null) {
                f60597I = bool;
            }
        }
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(Y y10, c cVar) {
        C5114f0 c5114f0;
        y10.getClass();
        if (cVar instanceof C5114f0) {
            c5114f0 = (C5114f0) cVar;
            int i10 = c5114f0.f60816c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c5114f0.f60816c = i10 - Integer.MIN_VALUE;
            } else {
                c5114f0 = new C5114f0(y10, cVar);
            }
        } else {
            c5114f0 = new C5114f0(y10, cVar);
        }
        Object objF = c5114f0.f60814a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c5114f0.f60816c;
        if (i11 == 0) {
            r.b(objF);
            E0 e0J = j();
            c5114f0.f60816c = 1;
            objF = e0J.f(f60613j, c5114f0);
            if (objF == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objF);
        }
        String str = (String) objF;
        if (str != null) {
            return LibrarySectionsSerializationUtils.deserializeSectionPositions(str);
        }
        return null;
    }

    public static e.a b(LibrarySections librarySections) {
        return h.a(f60618p.f14422a + librarySections.name());
    }

    public static e.a c(LibrarySections librarySections) {
        return h.a(f60619q.f14422a + librarySections.name());
    }

    public static final boolean e(LibrarySections section) {
        l.g(section, "section");
        Boolean boolComputeIfAbsent = f60599K.computeIfAbsent(section, new W(new C3140d(section, 6), 0));
        l.f(boolComputeIfAbsent, "computeIfAbsent(...)");
        return boolComputeIfAbsent.booleanValue();
    }

    public static final boolean f() {
        Boolean bool = f60597I;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f60604a) {
            Boolean bool2 = f60597I;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            Boolean bool3 = (Boolean) j().d(f60612i, Boolean.FALSE);
            boolean zBooleanValue = bool3.booleanValue();
            f60597I = bool3;
            return zBooleanValue;
        }
    }

    public static final boolean g() {
        Boolean bool = f60596H;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f60604a) {
            Boolean bool2 = f60596H;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            Boolean bool3 = (Boolean) j().d(f60611h, Boolean.FALSE);
            boolean zBooleanValue = bool3.booleanValue();
            f60596H = bool3;
            return zBooleanValue;
        }
    }

    public static final int h(LibrarySections section) {
        l.g(section, "section");
        ConcurrentHashMap<LibrarySections, Integer> concurrentHashMap = f60598J;
        final Y9.i iVar = new Y9.i(section, 10);
        Integer numComputeIfAbsent = concurrentHashMap.computeIfAbsent(section, new Function() { // from class: ja.X
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return (Integer) iVar.invoke(obj);
            }
        });
        l.f(numComputeIfAbsent, "computeIfAbsent(...)");
        return numComputeIfAbsent.intValue();
    }

    public static E0 j() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.c().e();
    }

    public static final String k() {
        f60604a.getClass();
        return (String) j().d(f60627z, "");
    }

    public static final List<Pair<Integer, Boolean>> l() {
        Xj.c cVar = Nj.Y.f13596a;
        return (List) C1699g.d(Xj.b.f26480b, new b(2, null));
    }

    public static final boolean n(LibrarySections section) {
        l.g(section, "section");
        f60604a.getClass();
        return ((Boolean) j().d(c(section), Boolean.FALSE)).booleanValue();
    }

    public static final boolean o() {
        f60604a.getClass();
        return ((Boolean) j().d(f60607d, Boolean.TRUE)).booleanValue();
    }

    public static final boolean p() {
        f60604a.getClass();
        return ((Boolean) j().d(f60624v, Boolean.FALSE)).booleanValue();
    }

    public static final void q(MediaLibrary.b behavior) {
        l.g(behavior, "behavior");
        f60604a.getClass();
        j().h(f60590B, Integer.valueOf(behavior.ordinal()));
    }

    public static final void r(List<? extends LibrarySections> list, LibraryState state) {
        l.g(state, "state");
        String strSerializeLibrarySections = list == null ? null : LibrarySectionsSerializationUtils.serializeLibrarySections(list);
        e.a<String> aVarD = h.d(f60614k.f14422a + state.name());
        f60604a.getClass();
        j().h(aVarD, strSerializeLibrarySections);
    }

    public static final void s() {
        f60604a.getClass();
        j().h(f60606c, Boolean.TRUE);
    }

    public static final void t(boolean z10) {
        f60604a.getClass();
        j().h(f60622t, Boolean.valueOf(z10));
    }

    public static final void u(boolean z10) {
        synchronized (f60604a) {
            f60597I = Boolean.valueOf(z10);
            Unit unit = Unit.f62964a;
        }
        j().h(f60612i, Boolean.valueOf(z10));
    }

    public static final void v(boolean z10) {
        f60604a.getClass();
        j().h(f60624v, Boolean.valueOf(z10));
    }

    public static final void w() {
        Boolean bool;
        synchronized (f60604a) {
            bool = Boolean.TRUE;
            f60603O = bool;
            Unit unit = Unit.f62964a;
        }
        j().h(w, bool);
    }

    public static final void x(boolean z10) {
        synchronized (f60604a) {
            f60596H = Boolean.valueOf(z10);
            Unit unit = Unit.f62964a;
        }
        j().h(f60611h, Boolean.valueOf(z10));
    }

    public static final void y(List<? extends Pair<Integer, Boolean>> list) {
        synchronized (f60604a) {
            f60601M = list;
            f60602N = true;
            Unit unit = Unit.f62964a;
        }
        j().h(f60613j, list == null ? null : LibrarySectionsSerializationUtils.serializeSectionPositions(list));
    }

    public static e.a z(LibrarySections librarySections) {
        return h.b(f60617o.f14422a + librarySections.name());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum d(c cVar) {
        C5108c0 c5108c0;
        if (cVar instanceof C5108c0) {
            c5108c0 = (C5108c0) cVar;
            int i10 = c5108c0.f60771d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c5108c0.f60771d = i10 - Integer.MIN_VALUE;
            } else {
                c5108c0 = new C5108c0(this, cVar);
            }
        } else {
            c5108c0 = new C5108c0(this, cVar);
        }
        Object objE = c5108c0.f60769b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c5108c0.f60771d;
        MediaLibrary.b bVar = f60591C;
        if (i11 == 0) {
            r.b(objE);
            E0 e0J = j();
            Integer num = new Integer(bVar.ordinal());
            c5108c0.f60768a = this;
            c5108c0.f60771d = 1;
            objE = e0J.e(f60590B, num, c5108c0);
            if (objE == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c5108c0.f60768a;
            r.b(objE);
        }
        int iIntValue = ((Number) objE).intValue();
        this.getClass();
        MediaLibrary.b[] bVarArrValues = MediaLibrary.b.values();
        return (iIntValue < 0 || iIntValue >= bVarArrValues.length) ? bVar : bVarArrValues[iIntValue];
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a6, code lost:
    
        if (r10 == r1) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(com.apple.android.music.library.model.LibraryState r9, p150gi.c r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof p202ja.C5110d0
            if (r0 == 0) goto L13
            r0 = r10
            ja.d0 r0 = (p202ja.C5110d0) r0
            int r1 = r0.f60782e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60782e = r1
            goto L18
        L13:
            ja.d0 r0 = new ja.d0
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f60780c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60782e
            O2.e$a<java.lang.String> r3 = p202ja.Y.f60614k
            r4 = 0
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L3e
            if (r2 == r6) goto L36
            if (r2 != r5) goto L2e
            p020ai.r.b(r10)
            goto La9
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            com.apple.android.music.library.model.LibraryState r9 = r0.f60779b
            ja.Y r8 = r0.f60778a
            p020ai.r.b(r10)
            goto L6b
        L3e:
            p020ai.r.b(r10)
            java.lang.String r10 = r3.f14422a
            java.lang.String r2 = r9.name()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r10)
            r7.append(r2)
            java.lang.String r10 = r7.toString()
            O2.e$a r10 = O2.h.d(r10)
            ja.E0 r2 = j()
            r0.f60778a = r8
            r0.f60779b = r9
            r0.f60782e = r6
            java.lang.Object r10 = r2.f(r10, r0)
            if (r10 != r1) goto L6b
            goto La8
        L6b:
            java.lang.String r10 = (java.lang.String) r10
            if (r10 != 0) goto Lab
            int[] r10 = ja.Y.a.f60628a
            int r2 = r9.ordinal()
            r10 = r10[r2]
            if (r10 == r6) goto L95
            if (r10 == r5) goto L93
            r2 = 3
            if (r10 == r2) goto L90
            r2 = 4
            if (r10 == r2) goto L8d
            r9.name()
            java.lang.String r9 = r9.name()
            O2.e$a r3 = O2.h.d(r9)
            goto L95
        L8d:
            O2.e$a<java.lang.String> r3 = p202ja.Y.f60615m
            goto L95
        L90:
            O2.e$a<java.lang.String> r3 = p202ja.Y.f60616n
            goto L95
        L93:
            O2.e$a<java.lang.String> r3 = p202ja.Y.l
        L95:
            r8.getClass()
            ja.E0 r8 = j()
            r0.f60778a = r4
            r0.f60779b = r4
            r0.f60782e = r5
            java.lang.Object r10 = r8.f(r3, r0)
            if (r10 != r1) goto La9
        La8:
            return r1
        La9:
            java.lang.String r10 = (java.lang.String) r10
        Lab:
            if (r10 == 0) goto Lb2
            java.util.List r8 = com.apple.android.music.library.model.LibrarySectionsSerializationUtils.deserializeLibrarySections(r10)
            return r8
        Lb2:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p202ja.Y.i(com.apple.android.music.library.model.LibraryState, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(LibrarySections librarySections, c cVar) {
        C5116g0 c5116g0;
        if (cVar instanceof C5116g0) {
            c5116g0 = (C5116g0) cVar;
            int i10 = c5116g0.f60821c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c5116g0.f60821c = i10 - Integer.MIN_VALUE;
            } else {
                c5116g0 = new C5116g0(this, cVar);
            }
        } else {
            c5116g0 = new C5116g0(this, cVar);
        }
        Object objF = c5116g0.f60819a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c5116g0.f60821c;
        if (i11 == 0) {
            r.b(objF);
            E0 e0J = j();
            e.a aVarB = b(librarySections);
            c5116g0.f60821c = 1;
            objF = e0J.f(aVarB, c5116g0);
            if (objF == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objF);
        }
        Boolean bool = (Boolean) objF;
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }
}
