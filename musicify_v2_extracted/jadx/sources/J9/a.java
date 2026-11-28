package J9;

import J6.f;
import K9.i;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.CoverArtworkRecipe;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface a {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: J9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC0078a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ EnumC0078a[] $VALUES;
        public static final EnumC0078a END;
        public static final EnumC0078a IDLE;
        public static final EnumC0078a START;
        public static final EnumC0078a STARTED;

        static {
            EnumC0078a enumC0078a = new EnumC0078a("START", 0);
            START = enumC0078a;
            EnumC0078a enumC0078a2 = new EnumC0078a("STARTED", 1);
            STARTED = enumC0078a2;
            EnumC0078a enumC0078a3 = new EnumC0078a("END", 2);
            END = enumC0078a3;
            EnumC0078a enumC0078a4 = new EnumC0078a("IDLE", 3);
            IDLE = enumC0078a4;
            EnumC0078a[] enumC0078aArr = {enumC0078a, enumC0078a2, enumC0078a3, enumC0078a4};
            $VALUES = enumC0078aArr;
            $ENTRIES = C4609h0.e(enumC0078aArr);
        }

        public EnumC0078a() {
            throw null;
        }

        public static EnumC0078a valueOf(String str) {
            return (EnumC0078a) Enum.valueOf(EnumC0078a.class, str);
        }

        public static EnumC0078a[] values() {
            return (EnumC0078a[]) $VALUES.clone();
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
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        NEW,
        EXISTING;

        private static final /* synthetic */ p169hi.a $ENTRIES;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Enum<?> f9295e;

        static {
            $ENTRIES = C4609h0.e(bVarArr);
        }

        public b() {
            throw null;
        }

        public b() {
            super(str, i);
            this.f9295e = null;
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
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ p169hi.a $ENTRIES;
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

    static /* synthetic */ void e(a aVar, MediaEntity mediaEntity, MediaEntity mediaEntity2, int i10, int i11) {
        if ((i11 & 2) != 0) {
            mediaEntity2 = null;
        }
        if ((i11 & 4) != 0) {
            i10 = -1;
        }
        aVar.E(mediaEntity, mediaEntity2, i10);
    }

    void A(MediaApiResponse mediaApiResponse);

    boolean B();

    boolean C();

    boolean D(MediaEntity mediaEntity);

    void E(MediaEntity mediaEntity, MediaEntity mediaEntity2, int i10);

    void F(String str);

    void G();

    void a();

    Unit b();

    Unit c();

    String d();

    boolean f(MediaEntity mediaEntity);

    void g(MediaApiResponse mediaApiResponse);

    String getPlaylistProperty(f.a aVar);

    String h();

    Long i();

    boolean isPlaylistVisible();

    Unit j(String str, K9.a aVar);

    MediaEntity k(int i10);

    Object l(MediaEntity mediaEntity, PlaylistEditViewModel.l lVar);

    Object m(ArrayList arrayList, MediaEntity mediaEntity, boolean z10, int i10, int i11, boolean z11, p150gi.c cVar);

    void makePlaylistVisible(boolean z10);

    void moveItemToIdx(int i10, int i11);

    void n(MediaEntity mediaEntity, MediaEntity mediaEntity2);

    int numOfItems();

    boolean o(String str);

    boolean p();

    long playlistPersistentID();

    void q(List<Integer> list);

    Unit r(PlaylistEditViewModel.m mVar);

    void release();

    void removeItemAtIdx(int i10);

    String s();

    MutableLiveData sessionLiveData();

    SVMediaError setPlaylistProperty(f.a aVar, String str);

    void t(EnumC0078a enumC0078a);

    Unit u(PlaylistEditViewModel.s sVar);

    CoverArtworkRecipe v();

    void w(CoverArtworkRecipe coverArtworkRecipe);

    Object x(Continuation<? super com.apple.android.medialibrary.results.c> continuation);

    c y();

    i z();
}
