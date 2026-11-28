package p280N6;

import com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVItemQueryParams;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p259M6.C3650c;
import p259M6.C3651d;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: N6.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3918f extends AbstractC3920h {

    /* JADX INFO: renamed from: p */
    public final int f13313p;

    /* JADX INFO: renamed from: q */
    public final boolean f13314q;

    /* JADX INFO: renamed from: r */
    public final b f13315r;

    /* JADX INFO: renamed from: s */
    public final boolean f13316s;

    /* JADX INFO: renamed from: t */
    public final C3650c f13317t;

    /* JADX INFO: renamed from: u */
    public final boolean f13318u;

    /* JADX INFO: renamed from: v */
    public final int f13319v;

    /* JADX INFO: renamed from: N6.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC3920h.a {

        /* JADX INFO: renamed from: q */
        public C3650c f13324q;

        /* JADX INFO: renamed from: s */
        public int f13326s;

        /* JADX INFO: renamed from: m */
        public int f13320m = InterfaceC3919g.c.MediaTypeSong.m6009a() | InterfaceC3919g.c.MediaTypeMusicVideo.m6009a();

        /* JADX INFO: renamed from: n */
        public boolean f13321n = false;

        /* JADX INFO: renamed from: o */
        public b f13322o = b.CollectionTypeNone;

        /* JADX INFO: renamed from: p */
        public boolean f13323p = false;

        /* JADX INFO: renamed from: r */
        public boolean f13325r = false;

        public a() {
            this.f13324q = new C3650c(new ArrayList());
            this.f13324q = new C3650c(new ArrayList());
        }

        @Override // p280N6.AbstractC3920h.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC3919g mo5990a() {
            return new C3918f(this);
        }

        /* JADX INFO: renamed from: b */
        public final void m5995b(InterfaceC3919g.c mediaType) {
            C19981l.m26525g(mediaType, "mediaType");
            this.f13320m = mediaType.m6009a() | this.f13320m;
        }

        /* JADX INFO: renamed from: c */
        public final void m5996c(InterfaceC3919g.c mediaType) {
            C19981l.m26525g(mediaType, "mediaType");
            this.f13320m = mediaType.m6009a();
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
    /* JADX INFO: renamed from: N6.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        CollectionTypeNone(0),
        CollectionTypeAlbum(1),
        CollectionTypeCompilation(2),
        CollectionTypeAlbumArtist(4),
        CollectionTypePlaylist(8),
        CollectionTypeSmartPlaylist(16);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private final int collectionType;

        static {
            $ENTRIES = C17167h0.m21477e(bVarArr);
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

        /* JADX INFO: renamed from: a */
        public final int m5997a() {
            return this.collectionType;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3918f(a builder) {
        super(builder.f13342a, builder.f13343b, builder.f13344c, builder.f13345d, builder.f13346e, builder.f13347f, builder.f13348g, builder.f13350i, builder.f13349h, builder.f13351j, builder.f13353l, builder.f13352k);
        C19981l.m26525g(builder, "builder");
        this.f13313p = builder.f13320m;
        this.f13314q = builder.f13321n;
        this.f13315r = builder.f13322o;
        this.f13316s = builder.f13323p;
        this.f13317t = builder.f13324q;
        this.f13318u = builder.f13325r;
        this.f13319v = builder.f13326s;
    }

    @Override // p280N6.InterfaceC3919g
    /* JADX INFO: renamed from: i */
    public final SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr mo5988i() {
        List<C3651d> list;
        ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative = new ItemInfoVector.ItemInfoVectorNative();
        try {
            C3650c c3650c = this.f13317t;
            if (c3650c != null && (list = c3650c.f12457a) != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    itemInfoVectorNative.pushBack(((C3651d) it.next()).f12459a);
                }
            }
        } catch (Exception e10) {
            e10.toString();
        }
        itemInfoVectorNative.size();
        SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrCreate = SVItemQueryParams.SVItemQueryParamsPtr.create(this.f13313p, this.f13327a, this.f13328b, this.f13329c, this.f13330d, this.f13331e, this.f13332f, this.f13314q, this.f13315r.m5997a(), this.f13316s, this.f13333g, false, false, this.f13334h, this.f13335i, itemInfoVectorNative, this.f13318u, this.f13338l, this.f13319v, this.f13339m, this.f13340n);
        if (this.f13337k != null) {
            sVMediaLibraryQueryParamsPtrCreate.get().setItemInfo(this.f13337k.f12459a);
        }
        C19981l.m26522d(sVMediaLibraryQueryParamsPtrCreate);
        return sVMediaLibraryQueryParamsPtrCreate;
    }

    @Override // p280N6.AbstractC3920h
    public final void finalize() throws Throwable {
    }
}
