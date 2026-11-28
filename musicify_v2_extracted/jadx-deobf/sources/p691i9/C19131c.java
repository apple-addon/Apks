package p691i9;

import com.apple.android.music.R;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.CollectionItemView;
import p268Mf.C3723c;

/* JADX INFO: renamed from: i9.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19131c extends C12175x {

    /* JADX INFO: renamed from: c */
    public final int f61307c = -1;

    /* JADX INFO: renamed from: d */
    public final C3723c f61308d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: i9.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a DEFAULT;
        public static final a MOVIE;
        public static final a VIDEO;

        static {
            a aVar = new a("DEFAULT", 0);
            DEFAULT = aVar;
            a aVar2 = new a("VIDEO", 1);
            VIDEO = aVar2;
            a aVar3 = new a("MOVIE", 2);
            MOVIE = aVar3;
            $VALUES = new a[]{aVar, aVar2, aVar3};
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

    public C19131c() {
        C3723c c3723c = new C3723c();
        c3723c.f12639a = (Enum[]) a.class.getEnumConstants();
        this.f61308d = c3723c;
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: a */
    public final int mo5656a(CollectionItemView collectionItemView) {
        return collectionItemView != null ? mo5657b(collectionItemView.getContentType()) : this.f43898a;
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: b */
    public final int mo5657b(int i10) {
        C3723c c3723c = this.f61308d;
        int iOrdinal = i10 ^ (((Enum[]) c3723c.f12639a)[i10 >>> c3723c.m5742a()].ordinal() << c3723c.m5742a());
        if (iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5) {
            return R.layout.grid_a_c;
        }
        if (iOrdinal == 17) {
            int i11 = this.f61307c;
            return i11 != -1 ? i11 : R.layout.large_list_a_item_library;
        }
        if (iOrdinal == 26) {
            return R.layout.grid_a_c;
        }
        if (iOrdinal == 52 || iOrdinal == 58) {
            return R.layout.layout_upsell;
        }
        if (iOrdinal == 100) {
            return R.layout.header_section_a_library;
        }
        if (iOrdinal == 101) {
            return R.layout.library_update_banner;
        }
        if (iOrdinal != 1111) {
            return iOrdinal != 1112 ? this.f43898a : R.layout.subscription_upsell_button;
        }
        return R.layout.header_page_c_a;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0021  */
    /* JADX WARN: Code duplicated, block: B:14:0x0028  */
    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: d */
    public final int mo5658d(int i10, CollectionItemView collectionItemView) {
        a aVar = a.DEFAULT;
        if (collectionItemView instanceof AlbumCollectionItem) {
            AlbumCollectionItem albumCollectionItem = (AlbumCollectionItem) collectionItemView;
            if (albumCollectionItem.getItemCount() == 1) {
                int albumMediaType = albumCollectionItem.getAlbumMediaType();
                if (albumMediaType == 4) {
                    aVar = a.MOVIE;
                } else if (albumMediaType == 1) {
                    aVar = a.VIDEO;
                }
            } else if (collectionItemView != null) {
                if (collectionItemView.getContentType() == 2) {
                    aVar = a.VIDEO;
                } else if (collectionItemView.getContentType() == 30) {
                    aVar = a.MOVIE;
                }
            }
        } else if (collectionItemView != null) {
            if (collectionItemView.getContentType() == 2) {
                aVar = a.VIDEO;
            } else if (collectionItemView.getContentType() == 30) {
                aVar = a.MOVIE;
            }
        }
        int iMo7344f = this.f43899b.mo7344f(i10);
        C3723c c3723c = this.f61308d;
        c3723c.getClass();
        return (aVar.ordinal() << c3723c.m5742a()) | iMo7344f;
    }
}
