package p712ja;

import ai.C8541r;
import android.util.Pair;
import bi.C10065d;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibrarySectionsSerializationUtils;
import com.apple.android.music.library.model.LibraryState;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p296O2.C4313h;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p507Y9.C7958i;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19412Y {

    /* JADX INFO: renamed from: A */
    public static final AbstractC4310e.a<Integer> f62165A;

    /* JADX INFO: renamed from: B */
    public static final AbstractC4310e.a<Integer> f62166B;

    /* JADX INFO: renamed from: C */
    public static final MediaLibrary.EnumC10497b f62167C;

    /* JADX INFO: renamed from: D */
    public static final AbstractC4310e.a<Integer> f62168D;

    /* JADX INFO: renamed from: E */
    public static final MediaLibrary.EnumC10496a f62169E;

    /* JADX INFO: renamed from: F */
    public static final AbstractC4310e.a<Integer> f62170F;

    /* JADX INFO: renamed from: G */
    public static final AbstractC4310e.a<Boolean> f62171G;

    /* JADX INFO: renamed from: H */
    public static volatile Boolean f62172H;

    /* JADX INFO: renamed from: I */
    public static volatile Boolean f62173I;

    /* JADX INFO: renamed from: J */
    public static final ConcurrentHashMap<LibrarySections, Integer> f62174J;

    /* JADX INFO: renamed from: K */
    public static final ConcurrentHashMap<LibrarySections, Boolean> f62175K;

    /* JADX INFO: renamed from: L */
    public static final ConcurrentHashMap<LibrarySections, Boolean> f62176L;

    /* JADX INFO: renamed from: M */
    public static volatile List<? extends Pair<Integer, Boolean>> f62177M;

    /* JADX INFO: renamed from: N */
    public static volatile boolean f62178N;

    /* JADX INFO: renamed from: O */
    public static volatile Boolean f62179O;

    /* JADX INFO: renamed from: a */
    public static final C19412Y f62180a = new C19412Y();

    /* JADX INFO: renamed from: b */
    public static final AbstractC4310e.a<Boolean> f62181b = C4313h.m6542a("key_is_automatically_download_library_pins_question_asked");

    /* JADX INFO: renamed from: c */
    public static final AbstractC4310e.a<Boolean> f62182c = C4313h.m6542a("key_is_downloaded_library_section_tapped");

    /* JADX INFO: renamed from: d */
    public static final AbstractC4310e.a<Boolean> f62183d = C4313h.m6542a("key_is_library_initial_load_optimisation");

    /* JADX INFO: renamed from: e */
    public static final AbstractC4310e.a<Boolean> f62184e = C4313h.m6542a("key_is_library_logger");

    /* JADX INFO: renamed from: f */
    public static final AbstractC4310e.a<Boolean> f62185f = C4313h.m6542a("key_is_library_pins_init");

    /* JADX INFO: renamed from: g */
    public static final AbstractC4310e.a<Boolean> f62186g = C4313h.m6542a("key_is_library_pins_tooltip_already_dismissed");

    /* JADX INFO: renamed from: h */
    public static final AbstractC4310e.a<Boolean> f62187h = C4313h.m6542a("is_updayte_library_performed_once");

    /* JADX INFO: renamed from: i */
    public static final AbstractC4310e.a<Boolean> f62188i = C4313h.m6542a("key_library_only_show_music_on_this_device");

    /* JADX INFO: renamed from: j */
    public static final AbstractC4310e.a<String> f62189j;

    /* JADX INFO: renamed from: k */
    public static final AbstractC4310e.a<String> f62190k;

    /* JADX INFO: renamed from: l */
    public static final AbstractC4310e.a<String> f62191l;

    /* JADX INFO: renamed from: m */
    public static final AbstractC4310e.a<String> f62192m;

    /* JADX INFO: renamed from: n */
    public static final AbstractC4310e.a<String> f62193n;

    /* JADX INFO: renamed from: o */
    public static final AbstractC4310e.a<Integer> f62194o;

    /* JADX INFO: renamed from: p */
    public static final AbstractC4310e.a<Boolean> f62195p;

    /* JADX INFO: renamed from: q */
    public static final AbstractC4310e.a<Boolean> f62196q;

    /* JADX INFO: renamed from: r */
    public static final AbstractC4310e.a<Boolean> f62197r;

    /* JADX INFO: renamed from: s */
    public static final AbstractC4310e.a<Boolean> f62198s;

    /* JADX INFO: renamed from: t */
    public static final AbstractC4310e.a<Boolean> f62199t;

    /* JADX INFO: renamed from: u */
    public static final AbstractC4310e.a<Integer> f62200u;

    /* JADX INFO: renamed from: v */
    public static final AbstractC4310e.a<Boolean> f62201v;

    /* JADX INFO: renamed from: w */
    public static final AbstractC4310e.a<Boolean> f62202w;

    /* JADX INFO: renamed from: x */
    public static final AbstractC4310e.a<String> f62203x;

    /* JADX INFO: renamed from: y */
    public static final AbstractC4310e.a<String> f62204y;

    /* JADX INFO: renamed from: z */
    public static final AbstractC4310e.a<String> f62205z;

    /* JADX INFO: renamed from: ja.Y$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f62206a;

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
            f62206a = iArr;
        }
    }

    /* JADX INFO: renamed from: ja.Y$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.LibraryPreferencesManager$getUserSelectedSectionsPositionBlocking$1", m24904f = "LibraryPreferencesManager.kt", m24905l = {601}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super List<? extends Pair<Integer, Boolean>>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62207a;

        public b() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super List<? extends Pair<Integer, Boolean>>> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f62207a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            C19412Y c19412y = C19412Y.f62180a;
            this.f62207a = 1;
            Object objM25734a = C19412Y.m25734a(c19412y, this);
            return objM25734a == enumC18475a ? enumC18475a : objM25734a;
        }
    }

    static {
        C4313h.m6543b("library_content_filter_selected");
        C4313h.m6543b("playlist_content_filter_selected");
        f62189j = C4313h.m6545d("library_content_user_selected_sections");
        f62190k = C4313h.m6545d("library_content_currently_displayed_sections");
        f62191l = C4313h.m6545d("library_content_currently_displayed_downloaded_sections");
        f62192m = C4313h.m6545d("library_content_currently_displayed_downloaded_sections_addmusicmode");
        f62193n = C4313h.m6545d("library_content_currently_displayed_sections_addmusicmode");
        f62194o = C4313h.m6543b("sort_library_section");
        f62195p = C4313h.m6542a("filter_favorite_library_section");
        f62196q = C4313h.m6542a("filter_favorite_library_sub_section");
        f62197r = C4313h.m6542a("is_audit_library_performed_once_beta_hatfield_sun");
        C4313h.m6542a("key_is_download_library_pins_checked");
        f62198s = C4313h.m6542a("key_has_used_mli");
        f62199t = C4313h.m6542a("key_has_user_dismissed_mli_matches_dialog");
        f62200u = C4313h.m6543b("key_mli_albums_count");
        f62201v = C4313h.m6542a("key_mli_has_pending_matches");
        f62202w = C4313h.m6542a("key_mli_has_shown_sort_tool_tip");
        f62203x = C4313h.m6545d("key_mli_initial_banner_set_date");
        f62204y = C4313h.m6545d("key_mli_matches_set_date");
        f62205z = C4313h.m6545d("key_mli_session_id");
        f62165A = C4313h.m6543b("key_mli_songs_count");
        f62166B = C4313h.m6543b("key_add_to_playlists_behavior");
        f62167C = MediaLibrary.EnumC10497b.AddToPlaylistBehaviorUndecided;
        f62168D = C4313h.m6543b("key_add_to_favorites_behavior");
        f62169E = MediaLibrary.EnumC10496a.AddToFavoritesBehaviorUndecided;
        C4313h.m6542a("key_add_to_playlists_behavior_new");
        C4313h.m6542a("key_add_to_favorites_behavior_ui");
        f62170F = C4313h.m6543b("last_upgraded_db_version");
        f62171G = C4313h.m6542a("key_sanitize_artwork_app_update");
        f62174J = new ConcurrentHashMap<>();
        f62175K = new ConcurrentHashMap<>();
        f62176L = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: A */
    public static final Object m25733A(AbstractC18775c abstractC18775c) {
        C19438h0 c19438h0;
        if (abstractC18775c instanceof C19438h0) {
            c19438h0 = (C19438h0) abstractC18775c;
            int i10 = c19438h0.f62408b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19438h0.f62408b = i10 - Integer.MIN_VALUE;
            } else {
                c19438h0 = new C19438h0(abstractC18775c);
            }
        } else {
            c19438h0 = new C19438h0(abstractC18775c);
        }
        Object objM25680e = c19438h0.f62407a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19438h0.f62408b;
        if (i11 == 0) {
            C8541r.m11034b(objM25680e);
            if (f62173I != null) {
                return Unit.f64582a;
            }
            C19412Y c19412y = f62180a;
            c19438h0.f62408b = 1;
            c19412y.getClass();
            objM25680e = m25741j().m25680e(f62188i, Boolean.FALSE, c19438h0);
            if (objM25680e == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM25680e);
        }
        Boolean bool = (Boolean) objM25680e;
        bool.booleanValue();
        synchronized (f62180a) {
            if (f62173I == null) {
                f62173I = bool;
            }
        }
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: a */
    public static final Object m25734a(C19412Y c19412y, AbstractC18775c abstractC18775c) {
        C19432f0 c19432f0;
        c19412y.getClass();
        if (abstractC18775c instanceof C19432f0) {
            c19432f0 = (C19432f0) abstractC18775c;
            int i10 = c19432f0.f62399c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19432f0.f62399c = i10 - Integer.MIN_VALUE;
            } else {
                c19432f0 = new C19432f0(c19412y, abstractC18775c);
            }
        } else {
            c19432f0 = new C19432f0(c19412y, abstractC18775c);
        }
        Object objM25681f = c19432f0.f62397a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19432f0.f62399c;
        if (i11 == 0) {
            C8541r.m11034b(objM25681f);
            C19374E0 c19374e0M25741j = m25741j();
            c19432f0.f62399c = 1;
            objM25681f = c19374e0M25741j.m25681f(f62189j, c19432f0);
            if (objM25681f == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM25681f);
        }
        String str = (String) objM25681f;
        if (str != null) {
            return LibrarySectionsSerializationUtils.deserializeSectionPositions(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC4310e.a m25735b(LibrarySections librarySections) {
        return C4313h.m6542a(f62195p.f14605a + librarySections.name());
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC4310e.a m25736c(LibrarySections librarySections) {
        return C4313h.m6542a(f62196q.f14605a + librarySections.name());
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m25737e(LibrarySections section) {
        C19981l.m26525g(section, "section");
        Boolean boolComputeIfAbsent = f62175K.computeIfAbsent(section, new C19408W(new C10065d(section, 6), 0));
        C19981l.m26524f(boolComputeIfAbsent, "computeIfAbsent(...)");
        return boolComputeIfAbsent.booleanValue();
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m25738f() {
        Boolean bool = f62173I;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f62180a) {
            Boolean bool2 = f62173I;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            Boolean bool3 = (Boolean) m25741j().m25679d(f62188i, Boolean.FALSE);
            boolean zBooleanValue = bool3.booleanValue();
            f62173I = bool3;
            return zBooleanValue;
        }
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m25739g() {
        Boolean bool = f62172H;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f62180a) {
            Boolean bool2 = f62172H;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            Boolean bool3 = (Boolean) m25741j().m25679d(f62187h, Boolean.FALSE);
            boolean zBooleanValue = bool3.booleanValue();
            f62172H = bool3;
            return zBooleanValue;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final int m25740h(LibrarySections section) {
        C19981l.m26525g(section, "section");
        ConcurrentHashMap<LibrarySections, Integer> concurrentHashMap = f62174J;
        final C7958i c7958i = new C7958i(section, 10);
        Integer numComputeIfAbsent = concurrentHashMap.computeIfAbsent(section, new Function() { // from class: ja.X
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return (Integer) c7958i.invoke(obj);
            }
        });
        C19981l.m26524f(numComputeIfAbsent, "computeIfAbsent(...)");
        return numComputeIfAbsent.intValue();
    }

    /* JADX INFO: renamed from: j */
    public static C19374E0 m25741j() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15195c().m15187e();
    }

    /* JADX INFO: renamed from: k */
    public static final String m25742k() {
        f62180a.getClass();
        return (String) m25741j().m25679d(f62205z, "");
    }

    /* JADX INFO: renamed from: l */
    public static final List<Pair<Integer, Boolean>> m25743l() {
        C7858c c7858c = C4087Y.f13770a;
        return (List) C4101g.m6222d(ExecutorC7857b.f26834b, new b(2, null));
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m25744n(LibrarySections section) {
        C19981l.m26525g(section, "section");
        f62180a.getClass();
        return ((Boolean) m25741j().m25679d(m25736c(section), Boolean.FALSE)).booleanValue();
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m25745o() {
        f62180a.getClass();
        return ((Boolean) m25741j().m25679d(f62183d, Boolean.TRUE)).booleanValue();
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m25746p() {
        f62180a.getClass();
        return ((Boolean) m25741j().m25679d(f62201v, Boolean.FALSE)).booleanValue();
    }

    /* JADX INFO: renamed from: q */
    public static final void m25747q(MediaLibrary.EnumC10497b behavior) {
        C19981l.m26525g(behavior, "behavior");
        f62180a.getClass();
        m25741j().m25683h(f62166B, Integer.valueOf(behavior.ordinal()));
    }

    /* JADX INFO: renamed from: r */
    public static final void m25748r(List<? extends LibrarySections> list, LibraryState state) {
        C19981l.m26525g(state, "state");
        String strSerializeLibrarySections = list == null ? null : LibrarySectionsSerializationUtils.serializeLibrarySections(list);
        AbstractC4310e.a<String> aVarM6545d = C4313h.m6545d(f62190k.f14605a + state.name());
        f62180a.getClass();
        m25741j().m25683h(aVarM6545d, strSerializeLibrarySections);
    }

    /* JADX INFO: renamed from: s */
    public static final void m25749s() {
        f62180a.getClass();
        m25741j().m25683h(f62182c, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: t */
    public static final void m25750t(boolean z10) {
        f62180a.getClass();
        m25741j().m25683h(f62199t, Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: u */
    public static final void m25751u(boolean z10) {
        synchronized (f62180a) {
            f62173I = Boolean.valueOf(z10);
            Unit unit = Unit.f64582a;
        }
        m25741j().m25683h(f62188i, Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: v */
    public static final void m25752v(boolean z10) {
        f62180a.getClass();
        m25741j().m25683h(f62201v, Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: w */
    public static final void m25753w() {
        Boolean bool;
        synchronized (f62180a) {
            bool = Boolean.TRUE;
            f62179O = bool;
            Unit unit = Unit.f64582a;
        }
        m25741j().m25683h(f62202w, bool);
    }

    /* JADX INFO: renamed from: x */
    public static final void m25754x(boolean z10) {
        synchronized (f62180a) {
            f62172H = Boolean.valueOf(z10);
            Unit unit = Unit.f64582a;
        }
        m25741j().m25683h(f62187h, Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: y */
    public static final void m25755y(List<? extends Pair<Integer, Boolean>> list) {
        synchronized (f62180a) {
            f62177M = list;
            f62178N = true;
            Unit unit = Unit.f64582a;
        }
        m25741j().m25683h(f62189j, list == null ? null : LibrarySectionsSerializationUtils.serializeSectionPositions(list));
    }

    /* JADX INFO: renamed from: z */
    public static AbstractC4310e.a m25756z(LibrarySections librarySections) {
        return C4313h.m6543b(f62194o.f14605a + librarySections.name());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Enum m25757d(AbstractC18775c abstractC18775c) {
        C19423c0 c19423c0;
        if (abstractC18775c instanceof C19423c0) {
            c19423c0 = (C19423c0) abstractC18775c;
            int i10 = c19423c0.f62353d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19423c0.f62353d = i10 - Integer.MIN_VALUE;
            } else {
                c19423c0 = new C19423c0(this, abstractC18775c);
            }
        } else {
            c19423c0 = new C19423c0(this, abstractC18775c);
        }
        Object objM25680e = c19423c0.f62351b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19423c0.f62353d;
        MediaLibrary.EnumC10497b enumC10497b = f62167C;
        if (i11 == 0) {
            C8541r.m11034b(objM25680e);
            C19374E0 c19374e0M25741j = m25741j();
            Integer num = new Integer(enumC10497b.ordinal());
            c19423c0.f62350a = this;
            c19423c0.f62353d = 1;
            objM25680e = c19374e0M25741j.m25680e(f62166B, num, c19423c0);
            if (objM25680e == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c19423c0.f62350a;
            C8541r.m11034b(objM25680e);
        }
        int iIntValue = ((Number) objM25680e).intValue();
        this.getClass();
        MediaLibrary.EnumC10497b[] enumC10497bArrValues = MediaLibrary.EnumC10497b.values();
        return (iIntValue < 0 || iIntValue >= enumC10497bArrValues.length) ? enumC10497b : enumC10497bArrValues[iIntValue];
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a6, code lost:
    
        if (r10 == r1) goto L34;
     */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m25758i(LibraryState libraryState, AbstractC18775c abstractC18775c) {
        C19426d0 c19426d0;
        String str;
        if (abstractC18775c instanceof C19426d0) {
            c19426d0 = (C19426d0) abstractC18775c;
            int i10 = c19426d0.f62364e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19426d0.f62364e = i10 - Integer.MIN_VALUE;
            } else {
                c19426d0 = new C19426d0(this, abstractC18775c);
            }
        } else {
            c19426d0 = new C19426d0(this, abstractC18775c);
        }
        Object objM25681f = c19426d0.f62362c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19426d0.f62364e;
        AbstractC4310e.a<String> aVarM6545d = f62190k;
        if (i11 != 0) {
            if (i11 == 1) {
                libraryState = c19426d0.f62361b;
                this = c19426d0.f62360a;
                C8541r.m11034b(objM25681f);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM25681f);
            }
            str = (String) objM25681f;
            if (str != null) {
                return LibrarySectionsSerializationUtils.deserializeLibrarySections(str);
            }
            return null;
        }
        C8541r.m11034b(objM25681f);
        AbstractC4310e.a<String> aVarM6545d2 = C4313h.m6545d(aVarM6545d.f14605a + libraryState.name());
        C19374E0 c19374e0M25741j = m25741j();
        c19426d0.f62360a = this;
        c19426d0.f62361b = libraryState;
        c19426d0.f62364e = 1;
        objM25681f = c19374e0M25741j.m25681f(aVarM6545d2, c19426d0);
        if (objM25681f != enumC18475a) {
        }
        return enumC18475a;
        str = (String) objM25681f;
        if (str == null) {
            int i12 = a.f62206a[libraryState.ordinal()];
            if (i12 != 1) {
                if (i12 == 2) {
                    aVarM6545d = f62191l;
                } else if (i12 == 3) {
                    aVarM6545d = f62193n;
                } else if (i12 != 4) {
                    libraryState.name();
                    aVarM6545d = C4313h.m6545d(libraryState.name());
                } else {
                    aVarM6545d = f62192m;
                }
            }
            this.getClass();
            C19374E0 c19374e0M25741j2 = m25741j();
            c19426d0.f62360a = null;
            c19426d0.f62361b = null;
            c19426d0.f62364e = 2;
            objM25681f = c19374e0M25741j2.m25681f(aVarM6545d, c19426d0);
        }
        if (str != null) {
            return LibrarySectionsSerializationUtils.deserializeLibrarySections(str);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: m */
    public final Object m25759m(LibrarySections librarySections, AbstractC18775c abstractC18775c) {
        C19435g0 c19435g0;
        if (abstractC18775c instanceof C19435g0) {
            c19435g0 = (C19435g0) abstractC18775c;
            int i10 = c19435g0.f62404c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19435g0.f62404c = i10 - Integer.MIN_VALUE;
            } else {
                c19435g0 = new C19435g0(this, abstractC18775c);
            }
        } else {
            c19435g0 = new C19435g0(this, abstractC18775c);
        }
        Object objM25681f = c19435g0.f62402a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19435g0.f62404c;
        if (i11 == 0) {
            C8541r.m11034b(objM25681f);
            C19374E0 c19374e0M25741j = m25741j();
            AbstractC4310e.a aVarM25735b = m25735b(librarySections);
            c19435g0.f62404c = 1;
            objM25681f = c19374e0M25741j.m25681f(aVarM25735b, c19435g0);
            if (objM25681f == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM25681f);
        }
        Boolean bool = (Boolean) objM25681f;
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }
}
