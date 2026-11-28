package N6;

import com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVItemQueryParams;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends h {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f13148p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f13149q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final b f13150r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f13151s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final M6.c f13152t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f13153u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f13154v;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends h.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public M6.c f13159q;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f13161s;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f13155m = g.c.MediaTypeSong.a() | g.c.MediaTypeMusicVideo.a();

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f13156n = false;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public b f13157o = b.CollectionTypeNone;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f13158p = false;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f13160r = false;

        public a() {
            this.f13159q = new M6.c(new ArrayList());
            this.f13159q = new M6.c(new ArrayList());
        }

        @Override // N6.h.a
        public final g a() {
            return new f(this);
        }

        public final void b(g.c mediaType) {
            kotlin.jvm.internal.l.g(mediaType, "mediaType");
            this.f13155m = mediaType.a() | this.f13155m;
        }

        public final void c(g.c mediaType) {
            kotlin.jvm.internal.l.g(mediaType, "mediaType");
            this.f13155m = mediaType.a();
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 N6.f$b[], still in use, count: 1, list:
      (r0v1 N6.f$b[]) from 0x0046: INVOKE (r0v1 N6.f$b[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:71)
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
        CollectionTypeNone(0),
        CollectionTypeAlbum(1),
        CollectionTypeCompilation(2),
        CollectionTypeAlbumArtist(4),
        CollectionTypePlaylist(8),
        CollectionTypeSmartPlaylist(16);

        private static final /* synthetic */ p169hi.a $ENTRIES;
        private final int collectionType;

        static {
            $ENTRIES = C4609h0.e(bVarArr);
        }

        public b(int i10) {
            super(str, i);
            this.collectionType = i10;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        public final int a() {
            return this.collectionType;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(a builder) {
        super(builder.f13176a, builder.f13177b, builder.f13178c, builder.f13179d, builder.f13180e, builder.f13181f, builder.f13182g, builder.f13184i, builder.f13183h, builder.f13185j, builder.l, builder.f13186k);
        kotlin.jvm.internal.l.g(builder, "builder");
        this.f13148p = builder.f13155m;
        this.f13149q = builder.f13156n;
        this.f13150r = builder.f13157o;
        this.f13151s = builder.f13158p;
        this.f13152t = builder.f13159q;
        this.f13153u = builder.f13160r;
        this.f13154v = builder.f13161s;
    }

    @Override // N6.g
    public final SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr i() {
        List<M6.d> list;
        ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative = new ItemInfoVector.ItemInfoVectorNative();
        try {
            M6.c cVar = this.f13152t;
            if (cVar != null && (list = cVar.f12305a) != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    itemInfoVectorNative.pushBack(((M6.d) it.next()).f12307a);
                }
            }
        } catch (Exception e10) {
            e10.toString();
        }
        itemInfoVectorNative.size();
        SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrCreate = SVItemQueryParams.SVItemQueryParamsPtr.create(this.f13148p, this.f13162a, this.f13163b, this.f13164c, this.f13165d, this.f13166e, this.f13167f, this.f13149q, this.f13150r.a(), this.f13151s, this.f13168g, false, false, this.f13169h, this.f13170i, itemInfoVectorNative, this.f13153u, this.l, this.f13154v, this.f13173m, this.f13174n);
        if (this.f13172k != null) {
            sVMediaLibraryQueryParamsPtrCreate.get().setItemInfo(this.f13172k.f12307a);
        }
        kotlin.jvm.internal.l.d(sVMediaLibraryQueryParamsPtrCreate);
        return sVMediaLibraryQueryParamsPtrCreate;
    }

    @Override // N6.h
    public final void finalize() throws Throwable {
    }
}
