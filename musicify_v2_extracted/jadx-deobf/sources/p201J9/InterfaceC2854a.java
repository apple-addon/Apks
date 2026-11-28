package p201J9;

import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.results.C10516c;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.CoverArtworkRecipe;
import com.google.android.gms.internal.measurement.C17167h0;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p198J6.InterfaceC2836f;
import p222K9.C3252i;
import p222K9.EnumC3244a;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: J9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2854a {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: J9.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a END;
        public static final a IDLE;
        public static final a START;
        public static final a STARTED;

        static {
            a aVar = new a("START", 0);
            START = aVar;
            a aVar2 = new a("STARTED", 1);
            STARTED = aVar2;
            a aVar3 = new a("END", 2);
            END = aVar3;
            a aVar4 = new a("IDLE", 3);
            IDLE = aVar4;
            a[] aVarArr = {aVar, aVar2, aVar3, aVar4};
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

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 J9.a$b[], still in use, count: 1, list:
      (r0v1 J9.a$b[]) from 0x001a: INVOKE (r0v1 J9.a$b[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:27)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: J9.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        NEW,
        EXISTING;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES;

        /* JADX INFO: renamed from: e */
        private final Enum<?> f9407e;

        static {
            $ENTRIES = C17167h0.m21477e(bVarArr);
        }

        public b() {
            throw null;
        }

        public b() {
            super(str, i);
            this.f9407e = null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: J9.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c IDLE;
        public static final c SAVED;
        public static final c SAVING;

        static {
            c cVar = new c("IDLE", 0);
            IDLE = cVar;
            c cVar2 = new c("SAVING", 1);
            SAVING = cVar2;
            c cVar3 = new c("SAVED", 2);
            SAVED = cVar3;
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

    /* JADX INFO: renamed from: e */
    static /* synthetic */ void m4701e(InterfaceC2854a interfaceC2854a, MediaEntity mediaEntity, MediaEntity mediaEntity2, int i10, int i11) {
        if ((i11 & 2) != 0) {
            mediaEntity2 = null;
        }
        if ((i11 & 4) != 0) {
            i10 = -1;
        }
        interfaceC2854a.mo3667E(mediaEntity, mediaEntity2, i10);
    }

    /* JADX INFO: renamed from: A */
    void mo3663A(MediaApiResponse mediaApiResponse);

    /* JADX INFO: renamed from: B */
    boolean mo3664B();

    /* JADX INFO: renamed from: C */
    boolean mo3665C();

    /* JADX INFO: renamed from: D */
    boolean mo3666D(MediaEntity mediaEntity);

    /* JADX INFO: renamed from: E */
    void mo3667E(MediaEntity mediaEntity, MediaEntity mediaEntity2, int i10);

    /* JADX INFO: renamed from: F */
    void mo3668F(String str);

    /* JADX INFO: renamed from: G */
    void mo3669G();

    /* JADX INFO: renamed from: a */
    void mo3677a();

    /* JADX INFO: renamed from: b */
    Unit mo3678b();

    /* JADX INFO: renamed from: c */
    Unit mo3679c();

    /* JADX INFO: renamed from: d */
    String mo3680d();

    /* JADX INFO: renamed from: f */
    boolean mo3681f(MediaEntity mediaEntity);

    /* JADX INFO: renamed from: g */
    void mo3682g(MediaApiResponse mediaApiResponse);

    String getPlaylistProperty(InterfaceC2836f.a aVar);

    /* JADX INFO: renamed from: h */
    String mo3683h();

    /* JADX INFO: renamed from: i */
    Long mo3684i();

    boolean isPlaylistVisible();

    /* JADX INFO: renamed from: j */
    Unit mo3685j(String str, EnumC3244a enumC3244a);

    /* JADX INFO: renamed from: k */
    MediaEntity mo3686k(int i10);

    /* JADX INFO: renamed from: l */
    Object mo3687l(MediaEntity mediaEntity, PlaylistEditViewModel.C11100l c11100l);

    /* JADX INFO: renamed from: m */
    Object mo3688m(ArrayList arrayList, MediaEntity mediaEntity, boolean z10, int i10, int i11, boolean z11, AbstractC18775c abstractC18775c);

    void makePlaylistVisible(boolean z10);

    void moveItemToIdx(int i10, int i11);

    /* JADX INFO: renamed from: n */
    void mo3689n(MediaEntity mediaEntity, MediaEntity mediaEntity2);

    int numOfItems();

    /* JADX INFO: renamed from: o */
    boolean mo3690o(String str);

    /* JADX INFO: renamed from: p */
    boolean mo3691p();

    long playlistPersistentID();

    /* JADX INFO: renamed from: q */
    void mo3692q(List<Integer> list);

    /* JADX INFO: renamed from: r */
    Unit mo3693r(PlaylistEditViewModel.C11101m c11101m);

    void release();

    void removeItemAtIdx(int i10);

    /* JADX INFO: renamed from: s */
    String mo3694s();

    MutableLiveData sessionLiveData();

    SVMediaError setPlaylistProperty(InterfaceC2836f.a aVar, String str);

    /* JADX INFO: renamed from: t */
    void mo3695t(a aVar);

    /* JADX INFO: renamed from: u */
    Unit mo3696u(PlaylistEditViewModel.C11107s c11107s);

    /* JADX INFO: renamed from: v */
    CoverArtworkRecipe mo3697v();

    /* JADX INFO: renamed from: w */
    void mo3698w(CoverArtworkRecipe coverArtworkRecipe);

    /* JADX INFO: renamed from: x */
    Object mo3699x(Continuation<? super C10516c> continuation);

    /* JADX INFO: renamed from: y */
    c mo3700y();

    /* JADX INFO: renamed from: z */
    C3252i mo3701z();
}
